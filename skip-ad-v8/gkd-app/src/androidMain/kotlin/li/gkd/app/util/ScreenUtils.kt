package li.gkd.app.util

import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Point
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext
import li.gkd.app.app
import li.gkd.app.model.ScreenSize

object ScreenUtils {
    /** One action owns its dimensions across suspension, position checks and transport fallback. */
    class Snapshot(val size: ScreenSize, val source: String) :
        AbstractCoroutineContextElement(Key) {
        companion object Key : CoroutineContext.Key<Snapshot>
    }

    internal data class Selection(val size: ScreenSize, val source: String)

    /**
     * 对照上游 2.6.226 屏幕几何分流：API 30+ 只读 currentWindowMetrics，
     * 低版本或无有效窗口度量时回退 getRealSize，再回退 resources，不取最大值也不缩放节点。
     */
    internal fun selectSize(
        api: Int,
        current: ScreenSize?,
        legacy: () -> ScreenSize?,
        resources: () -> ScreenSize,
    ): Selection {
        if (api >= 30 && current != null && current.width > 0 && current.height > 0) {
            return Selection(current, "window_metrics")
        }
        val old = legacy()
        if (old != null && old.width > 0 && old.height > 0) {
            return Selection(old, if (api >= 30) "legacy_fallback" else "legacy_display")
        }
        return Selection(resources(), "resources_fallback")
    }

    fun snapshot(): Snapshot {
        val manager = app.windowManager
        val current =
            if (AndroidTarget.R) {
                runCatching {
                        val bounds = manager.currentWindowMetrics.bounds
                        ScreenSize(bounds.width(), bounds.height())
                    }
                    .getOrNull()
            } else {
                null
            }
        val legacy by lazy {
            runCatching {
                    val point = Point()
                    @Suppress("DEPRECATION") app.compatDisplay.getRealSize(point)
                    ScreenSize(point.x, point.y)
                }
                .getOrNull()
        }
        val selected =
            selectSize(
                android.os.Build.VERSION.SDK_INT,
                current,
                { legacy },
                {
                    val metrics = Resources.getSystem().displayMetrics
                    ScreenSize(metrics.widthPixels, metrics.heightPixels)
                },
            )
        return Snapshot(selected.size, selected.source)
    }

    fun getSize(): ScreenSize = snapshot().size

    fun getDensityDpi(): Int = Resources.getSystem().displayMetrics.densityDpi

    fun isLandscape(): Boolean {
        return app.resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    }

    @Suppress("DEPRECATION")
    fun isLocked(): Boolean = app.keyguardManager.inKeyguardRestrictedInputMode()

    fun contains(x: Float, y: Float, size: ScreenSize = getSize()): Boolean =
        x.isFinite() && y.isFinite() && x >= 0 && y >= 0 && x < size.width && y < size.height
}
