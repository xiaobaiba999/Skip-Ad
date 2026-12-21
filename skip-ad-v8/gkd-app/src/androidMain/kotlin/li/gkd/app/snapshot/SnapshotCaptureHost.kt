package li.gkd.app.snapshot

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import androidx.compose.ui.unit.sp
import androidx.core.graphics.createBitmap
import androidx.core.graphics.scale
import androidx.core.graphics.set
import kotlin.math.min
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import li.gkd.app.app.ActivityNames.getShowActivityId
import li.gkd.app.app.AppInfoRepository
import li.gkd.app.data.appinfo.PackageAppCatalog.selfAppInfo
import li.gkd.app.data.captureNodeInfoList
import li.gkd.app.data.currentDeviceInfo
import li.gkd.app.error.displayMessage
import li.gkd.app.inspection.InspectionException
import li.gkd.app.inspection.InspectionFailure
import li.gkd.app.logging.LogUtils
import li.gkd.app.matching.AndroidAutomationSessions
import li.gkd.app.matching.input.AndroidForegroundState
import li.gkd.app.model.ComplexSnapshot
import li.gkd.app.notif.NotificationCatalog
import li.gkd.app.platform.PlatformResult
import li.gkd.app.priv.privilegeContextFlow
import li.gkd.app.resources.*
import li.gkd.app.service.ScreenshotService
import li.gkd.app.settings.AutomatorMode
import li.gkd.app.settings.SettingsRepository.settings
import li.gkd.app.snapshot.platform.encodeSnapshotScreenshot
import li.gkd.app.util.AndroidTarget
import li.gkd.app.util.BarUtils
import li.gkd.app.util.ScreenUtils
import li.gkd.app.util.SystemServiceDump
import li.gkd.app.util.ToastUtils
import li.gkd.app.util.px
import org.jetbrains.compose.resources.getString

object SnapshotCaptureHost {
    val isCapturing: Boolean
        get() = SnapshotCaptureRepository.isCapturing

    private class ScreenResult(
        val bytes: ByteArray,
        val status: SnapshotScreenshotStatus,
        /** v2.1.51 图标钮视觉识别的灰度平面（截图降采样灰度——IconHintAnnotator
         * 采样面；截图缺失时为 null，视觉识别自动降级）。 */
        val plane: IconHintAnnotator.LuminancePlane? = null,
        /** v2.1.51：截图顶部被裁掉的高度（状态栏裁剪——节点 y 坐标需先减它再
         * 映射到 plane；未裁剪 = 0）。 */
        val cropTop: Int = 0,
    )

    /** v2.1.51：Bitmap → 灰度平面（长边≤540 降采样 + 亮度提取；视觉识别
     * 采样面。 HARDWARE 位图先转软件位图；失败返回 null = 识别降级）。 */
    private fun buildLuminancePlane(bmp: Bitmap, screenW: Int): IconHintAnnotator.LuminancePlane? =
        try {
            val targetW = min(540, bmp.width)
            val scale = targetW.toDouble() / bmp.width
            val targetH = ((bmp.height * scale).toInt()).coerceAtLeast(1)
            val scaled =
                if (targetW == bmp.width && targetH == bmp.height && bmp.config != Bitmap.Config.HARDWARE) {
                    bmp
                } else {
                    bmp.scale(targetW, targetH, false)
                }
            val software =
                if (scaled.config == Bitmap.Config.HARDWARE) {
                    val copy = scaled.copy(Bitmap.Config.ARGB_8888, false)
                    if (scaled !== bmp) scaled.recycle()
                    copy ?: return null
                } else {
                    scaled
                }
            try {
                val px = IntArray(software.width * software.height)
                software.getPixels(px, 0, software.width, 0, 0, software.width, software.height)
                val gray = IntArray(px.size)
                for (i in px.indices) {
                    val p = px[i]
                    val r = (p shr 16) and 0xff
                    val g = (p shr 8) and 0xff
                    val b = p and 0xff
                    gray[i] = (r * 299 + g * 587 + b * 114) / 1000
                }
                IconHintAnnotator.LuminancePlane(gray, software.width, software.height, screenW)
            } finally {
                if (software !== bmp) software.recycle()
            }
        } catch (e: Throwable) {
            LogUtils.e("构建灰度平面失败（视觉识别降级）", e)
            null
        }

    private fun createMissingScreenshotBitmap(): Bitmap {
        val screenSize = ScreenUtils.getSize()
        val bitmap = createBitmap(screenSize.width, screenSize.height)
        try {
            val paint =
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    textSize = 32.sp.px
                    color = Color.BLUE
                    textAlign = Paint.Align.CENTER
                }
            val canvas = Canvas(bitmap)
            val lines =
                listOf(
                    Res.string.screenshot_frame_missing.getSync(),
                    Res.string.screenshot_replace_manually.getSync(),
                )
            lines.forEachIndexed { index, line ->
                canvas.drawText(
                    line,
                    bitmap.width / 2f,
                    (bitmap.height / 2f) + (index - lines.size / 2f) * (paint.textSize + 4.sp.px),
                    paint,
                )
            }
            return bitmap
        } catch (e: Throwable) {
            bitmap.recycle()
            throw e
        }
    }

    private fun createBlankScreenshotBitmap(): Bitmap {
        val screenSize = ScreenUtils.getSize()
        val bitmap = createBitmap(screenSize.width, screenSize.height)
        try {
            bitmap.eraseColor(Color.BLACK)
            return bitmap
        } catch (e: Throwable) {
            bitmap.recycle()
            throw e
        }
    }

    private fun cropStatusBar(bitmap: Bitmap): Bitmap {
        val mutableBitmap = bitmap.run {
            if (!isMutable || config == Bitmap.Config.HARDWARE) {
                copy(Bitmap.Config.ARGB_8888, true)
            } else {
                this
            }
        }
        try {
            val barHeight = min(BarUtils.getStatusHeight(), mutableBitmap.height)
            for (x in 0 until mutableBitmap.width) {
                for (y in 0 until barHeight) {
                    mutableBitmap[x, y] = 0
                }
            }
            return mutableBitmap
        } catch (e: Throwable) {
            if (mutableBitmap !== bitmap) mutableBitmap.recycle()
            throw e
        }
    }

    private fun looksLikeBlankScreenshot(bitmap: Bitmap): Boolean {
        fun Bitmap.recycleIfTemporary() {
            if (this !== bitmap) recycle()
        }

        val size = 64
        val scaled = bitmap.scale(size, size, false)
        val softwareBitmap =
            if (scaled.config == Bitmap.Config.HARDWARE) {
                val copy =
                    try {
                        scaled.copy(Bitmap.Config.ARGB_8888, false)
                    } finally {
                        scaled.recycleIfTemporary()
                    }
                copy ?: return false
            } else {
                scaled
            }
        val pixels =
            try {
                IntArray(size * size).also {
                    softwareBitmap.getPixels(it, 0, size, 0, 0, size, size)
                }
            } finally {
                softwareBitmap.recycleIfTemporary()
            }
        val ignoredEdge = (size * 0.08).toInt()
        var sum = 0.0
        var sumSq = 0.0
        var count = 0
        var nearBlackCount = 0
        val step = 2
        for (y in ignoredEdge until size - ignoredEdge step step) {
            for (x in ignoredEdge until size - ignoredEdge step step) {
                val pixel = pixels[y * size + x]
                val red = (pixel shr 16) and 0xff
                val green = (pixel shr 8) and 0xff
                val blue = pixel and 0xff
                val luminance = 0.299 * red + 0.587 * green + 0.114 * blue
                sum += luminance
                sumSq += luminance * luminance
                count++
                if (luminance < 10) nearBlackCount++
            }
        }
        if (count == 0) return false
        val mean = sum / count
        val variance = sumSq / count - mean * mean
        val blackRatio = nearBlackCount.toDouble() / count
        return variance < 15.0 && blackRatio > 0.85 && mean < 15.0
    }

    private suspend fun queryFocusedWindowSecure(appId: String): Boolean? =
        withContext(Dispatchers.IO) {
            try {
                SystemServiceDump.isFocusedWindowSecure(appId)
            } catch (e: Exception) {
                LogUtils.e("读取前台窗口 FLAG_SECURE 失败", e)
                null
            }
        }

    private suspend fun captureScreen(
        appId: String,
        automatorMode: AutomatorMode,
        forcedCropStatusBar: Boolean,
        hideStatusBar: Boolean,
    ): ScreenResult {
        var cropTopPx = 0
        // Android 14+ 的部分 ROM（已在 Android 16 HyperOS 上复现）不会在 FLAG_SECURE
        // 窗口下回调 IWindowManager.captureDisplay 的 listener，读取 buffer 会等待系统 4 秒后超时。
        // 自动化模式先检查窗口标志，命中后跳过特权截图，避免无意义的等待。
        val checkSecureBeforeCapture =
            automatorMode == AutomatorMode.Automation && AndroidTarget.UPSIDE_DOWN_CAKE
        val focusedWindowSecure =
            if (checkSecureBeforeCapture) {
                queryFocusedWindowSecure(appId)
            } else {
                null
            }
        val a11yScreenshot =
            if (focusedWindowSecure == true) {
                null
            } else {
                try {
                    AndroidAutomationSessions.screenshot()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    LogUtils.e("无障碍截图失败", e)
                    null
                }
            }
        val rawPicture = a11yScreenshot ?: ScreenshotService.screenshot()
        var ownedBitmap = rawPicture
        try {
            val (bitmap, status) =
                when {
                    rawPicture == null && focusedWindowSecure == true -> {
                        createBlankScreenshotBitmap() to SnapshotScreenshotStatus.LikelyProtected
                    }

                    rawPicture == null -> {
                        createMissingScreenshotBitmap() to SnapshotScreenshotStatus.Unavailable
                    }

                    looksLikeBlankScreenshot(rawPicture) -> {
                        val secure =
                            if (checkSecureBeforeCapture) {
                                focusedWindowSecure
                            } else {
                                queryFocusedWindowSecure(appId)
                            }
                        val status =
                            if (secure == false) {
                                SnapshotScreenshotStatus.Captured
                            } else {
                                SnapshotScreenshotStatus.LikelyProtected
                            }
                        rawPicture to status
                    }

                    else -> {
                        rawPicture to SnapshotScreenshotStatus.Captured
                    }
                }
            ownedBitmap = bitmap
            var plane: IconHintAnnotator.LuminancePlane? = null
            val processedBitmap =
                if (
                    status == SnapshotScreenshotStatus.Captured &&
                        hideStatusBar &&
                        (forcedCropStatusBar || BarUtils.isStatusVisible() == true)
                ) {
                    cropTopPx = min(BarUtils.getStatusHeight(), bitmap.height)
                    cropStatusBar(bitmap).also { cropped ->
                        if (cropped !== bitmap) bitmap.recycle()
                    }
                } else {
                    bitmap
                }
            ownedBitmap = processedBitmap
            // v2.1.51：截图可用时同步构建灰度平面（视觉识别采样面；
            // FLAG_SECURE/黑屏等异常态不建——识别自动降级为旧行为）
            if (status == SnapshotScreenshotStatus.Captured) {
                plane = buildLuminancePlane(processedBitmap, ScreenUtils.getSize().width)
            }
            return ScreenResult(processedBitmap.encodeSnapshotScreenshot(), status, plane, cropTopPx)
        } finally {
            ownedBitmap?.recycle()
        }
    }

    suspend fun capture(
        forcedCropStatusBar: Boolean = false,
    ): SnapshotCaptureOutcome<ComplexSnapshot> {
        val service =
            AndroidAutomationSessions.service
                ?: throw InspectionException(InspectionFailure.AccessibilityAuthorizationRequired)
        val settings = settings.value
        val outcome =
            SnapshotCaptureRepository.capture(settings.autoSaveSnapshotToDownloads) {
                val rootNode =
                    service.matchHost.readActiveWindow { error ->
                        val result =
                            if (error == null) "null"
                            else "${error.javaClass.name}: ${error.message}"
                        val foreground = AndroidForegroundState.observedForegroundFlow.value
                        LogUtils.w(
                            "SCREEN_NODES_UNAVAILABLE (mode=${service.mode}, " +
                                "connectionId=${service.matchHost.connectionId}, " +
                                "task=${foreground.task}, confirmed=${foreground.confirmed}): " +
                                "rootInActiveWindow=$result",
                        )
                    } ?: throw InspectionException(InspectionFailure.SnapshotNodesUnavailable)
                val appId = rootNode.packageName.toString()
                val foreground = AndroidForegroundState.observedForegroundFlow.value
                val activityId =
                    foreground.task
                        ?.takeIf { privilegeContextFlow.value != null && it.appId == appId }
                        ?.activityId
                        ?: foreground.confirmed.takeIf { it.appId == appId }?.activityId
                val screenSize = ScreenUtils.getSize()
                val isLandscape = ScreenUtils.isLandscape()
                coroutineScope {
                    val nodes = async(Dispatchers.IO) { captureNodeInfoList(rootNode) }
                    val screenshot =
                        async(Dispatchers.Default) {
                            captureScreen(
                                appId,
                                service.mode,
                                forcedCropStatusBar,
                                settings.hideSnapshotStatusBar,
                            )
                        }
                    val screen = screenshot.await()
                    val rawNodes = nodes.await()
                    // v2.1.51 快照视觉识别（智慧树式——#3335 用户指令）：截图
                    // 灰度平面 + 三无叶子节点 → 几何识别关闭 ✕ 等自绘图标钮
                    // → iconHint 标注入节点树。降级安全：截图缺失 → 空 hint。
                    val hintedNodes =
                        IconHintAnnotator.applyHints(
                            rawNodes,
                            IconHintAnnotator.annotate(rawNodes, screen.plane, screen.cropTop),
                        )
                    SnapshotCaptureInput(
                        appId = appId,
                        activityId = activityId,
                        screenSize = screenSize,
                        isLandscape = isLandscape,
                        nodes = hintedNodes,
                        appInfo = AppInfoRepository.snapshot?.apps?.get(appId),
                        gkdAppInfo = selfAppInfo,
                        device = currentDeviceInfo(),
                        screenshot = screen.bytes,
                        screenshotStatus = screen.status,
                    )
                }
            }
        val captured =
            when (outcome) {
                SnapshotCaptureOutcome.Busy -> {
                    ToastUtils.show(getString(Res.string.snapshot_save_in_progress), forced = true)
                    return SnapshotCaptureOutcome.Busy
                }
                is SnapshotCaptureOutcome.Captured -> outcome.value
            }
        val snapshot = captured.snapshot
        val exportDetail =
            when (val exported = captured.autoExport) {
                SnapshotAutoExportResult.Disabled -> null
                SnapshotAutoExportResult.PermissionDenied ->
                    getString(Res.string.snapshot_auto_export_permission_denied)

                is SnapshotAutoExportResult.Completed ->
                    when (exported.result) {
                        is PlatformResult.Success -> null
                        PlatformResult.Unsupported ->
                            getString(Res.string.platform_action_unsupported)
                    }

                is SnapshotAutoExportResult.Failed -> {
                    LogUtils.e("自动保存快照至下载失败", exported.cause)
                    getString(
                        Res.string.snapshot_auto_export_failed,
                        exported.cause.displayMessage(),
                    )
                }
            }
        val detail =
            listOfNotNull(captured.screenshotStatus.detailText(), exportDetail)
                .joinToString(" · ")
                .takeIf { it.isNotEmpty() }
        // Notification delivery does not change the already committed capture / HTTP result.
        try {
            NotificationCatalog.snapshotSaved(
                    appName = snapshot.appInfo?.name ?: snapshot.appId,
                    activityId = getShowActivityId(snapshot.appId, snapshot.activityId),
                    screenshotStatus = captured.screenshotStatus,
                    savedToDownloads =
                        (captured.autoExport as? SnapshotAutoExportResult.Completed)?.result
                            is PlatformResult.Success,
                    exportDetail = exportDetail,
                )
                .post()
            ToastUtils.show(
                if (detail == null) getString(Res.string.snapshot_saved)
                else getString(Res.string.snapshot_saved_warning, detail),
                forced = true,
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LogUtils.e("快照已保存，发送提示失败", e)
        }
        return SnapshotCaptureOutcome.Captured(snapshot)
    }
}
