import com.android.build.api.artifact.SingleArtifact
import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import com.android.build.api.variant.ApplicationVariant
import com.android.build.api.variant.impl.VariantOutputImpl
import li.gkd.gradle.BuildAssetAdapter
import li.gkd.gradle.BuildAssetVariant
import li.gkd.gradle.GenerateSourcePathsTask
import li.gkd.gradle.buildProperty
import li.gkd.gradle.configureBuildAssets
import li.gkd.gradle.getOrCreateSigningConfigs
import li.gkd.gradle.gitInfo
import li.gkd.gradle.releaseBuildKey

val gitInfo = project.gitInfo

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.codeorigin)
}

android {
    namespace = "li.gkd.android"
    defaultConfig {
        applicationId = "com.zai.adshield"
        versionCode = rootProject.extra["gkdVersionCode"] as Int
        versionName = rootProject.extra["gkdVersionName"] as String

        androidResources {
            localeFilters += listOf("zh", "en")
        }
        ndk {
            abiFilters += listOf("arm64-v8a", "x86_64")
        }

        manifestPlaceholders["buildKey"] = ""
        manifestPlaceholders["commitId"] = gitInfo.commitId
        manifestPlaceholders["commitTime"] = gitInfo.commitTime
        manifestPlaceholders["tagName"] = gitInfo.tagName.orEmpty()
    }

    val signing = project.getOrCreateSigningConfigs(signingConfigs)

    buildTypes {
        all {
            vcsInfo.include = false
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        debug {
            /* 阶段九 P0 修复（Debug/Release 签名隔离）：Debug 变体恒用 AGP
             * 标准 debug 身份（~/.android/debug.keystore，自动生成）。
             * 旧 wiring（signingConfig = signing.gkd）在 GKD_* 属性被注入时
             * （如 release-build.sh 同轮次或 CI），Debug 构建会被官方 keystore
             * 签名——阶段八实测：Debug APK 证书 = CN=AdShield 官方基线。
             * 官方签名身份只属于 release 变体（由下方签名铁闸校验）。 */
            signingConfig = signingConfigs.getByName("debug")
            applicationIdSuffix = ".debug"
        }
    }

    /* ═══ v2.1.32 签名铁闸（v2.1.31 召回事故根治 · 用户指令「永久记录
     * 此问题，不要再出现」）═══
     * 事故：GKD_STORE_FILE 构建属性缺失时 GkdSigning.resolveSigningConfig
     * 静默回退 debug keystore → v2.1.31 以 CN=Android Debug 签名发布 →
     * 全体用户覆盖安装 INSTALL_FAILED_UPDATE_INCOMPATIBLE(-7) 被迫召回。
     * v8.1.8 同型事故后仅靠发布流程人工注入属性（纪律未硬化），本次升级
     * 为构建期硬闸：**任何 release 变体构建，gkd 签名 storeFile 必须指向
     * android-app/keystore/adshield.keystore（官方证书
     * 05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79），
     * 否则配置阶段直接失败**——不允许任何路径产出非官方签名的 release。
     * 正确构建入口：scripts/release-build.sh（GKD_* 四属性注入 + 构建后
     * 证书/versionName 无后缀/versionCode 递增三验证，唯一发布通道）。
     * debug buildType 不受影响（开发调试照常）。
     *
     * ═══ 阶段九修订（铁闸触发面收窄）═══
     * 旧实现在配置期无条件校验——任何任务（含 jvmTest、assembleGkdDebug）
     * 都被迫注入 GKD_* 官方凭据，这正是「Debug 构建被官方证书签名」的
     * 结构性根因（阶段八实测 P0）。修订后铁闸只在「本轮调用会产出
     * release 产物」时生效：
     *   - 请求任务名含 release / build / assemble / bundle / publish → 全量硬闸
     *     （v2.1.31 事故根治语义不变：缺凭据即配置期失败，绝无静默回退）；
     *   - 纯 debug/test/jvm 任务（assembleGkdDebug、jvmTest、compileDebug 等）
     *     → 铁闸不触发，无需任何签名凭据；
     *   - 空任务名（./gradlew 裸调 = :help；IDE sync = Tooling API 取模型）
     *     → 不产出任何产物，铁闸不触发。
     * 结论：Debug 隔离（上方 debug 块改动）+ 铁闸收窄，两者合并满足
     * 「Debug 构建绝不触碰官方 keystore、Release 缺凭据明确失败」。 */
    /* ═══ 阶段十补丁（聚合任务绕过封堵）═══
     * 阶段十独立复核实测：`./gradlew :gkd-android:assembleGkd`（flavor 级聚合
     * 任务，产出 gkdDebug + gkdRelease 两个变体）不命中上述任何关键词——铁闸
     * 未触发，release 变体被 GkdSigning 静默回退 debug 签名完成构建（v2.1.31
     * 事故形态复现：CN=Android Debug 的 release APK 产出，BUILD SUCCESSFUL）。
     * 补丁规则：assemble/package 前缀且任务名不含 debug = 覆盖 release 变体
     * 的聚合任务（assembleGkd / packageGkd 等）——同样视为 release-producing，
     * 必须过闸；变体名带 debug 后缀的任务（assembleGkdDebug 等）不受影响。 */
    afterEvaluate {
        // 任务名规范化：剥离模块路径前缀（":gkd-android:assembleGkd" → "assembleGkd"）
        // ——阶段十实测：带前缀的任务名使 startsWith 系列判定失效（聚合任务绕过的第二成因）。
        val requestedTasks = gradle.startParameter.taskNames.map {
            it.substringAfterLast(':').lowercase()
        }
        val releaseProducing = requestedTasks.any { task ->
            task.contains("release") || task == "build" || task == "assemble" ||
                task.contains("bundle") || task.startsWith("publish") ||
                (task.startsWith("assemble") && !task.contains("debug")) ||
                (task.startsWith("package") && !task.contains("debug"))
        }
        if (releaseProducing) {
            val officialStore = rootProject.file("../android-app/keystore/adshield.keystore")
            if (!officialStore.isFile) {
                throw GradleException(
                    "签名铁闸：官方 keystore 缺失（$officialStore）——" +
                        "请确认仓库完整克隆（keystore 实际被 git 跟踪〔R2 已知暴露〕，见 docs/SECURITY.md）",
                )
            }
            val gkdStore = signing.gkd.storeFile
            val isDebugFallback = gkdStore == null ||
                gkdStore == signingConfigs.getByName("debug").storeFile ||
                gkdStore.absolutePath.contains(".android/debug.keystore")
            if (isDebugFallback || gkdStore?.canonicalFile != officialStore.canonicalFile) {
                throw GradleException(
                    "签名铁闸（v2.1.31 事故根治）：release 变体签名不是官方 keystore。\n" +
                        "  当前 gkd.storeFile = ${gkdStore}\n" +
                        "  要求 = $officialStore\n" +
                        "  根因：GKD_STORE_FILE 构建属性未注入时 GkdSigning 静默回退 debug 签名。\n" +
                        "  修复：用 scripts/release-build.sh 构建（自动注入 GKD_* 四属性），或手动注入\n" +
                        "  GKD_STORE_FILE/GKD_STORE_PASSWORD/GKD_KEY_ALIAS/GKD_KEY_PASSWORD 四属性\n" +
                        "  （口令值见 scripts/release-build.sh，禁止在日志/终端回显口令）",
                )
            }
        }
    }
    productFlavors {
        flavorDimensions += "channel"
        create("gkd") {
            isDefault = true
            signingConfig = signing.gkd
        }
        create("play") {
            signingConfig = signing.play
        }
        all {
            dimension = flavorDimensions.first()
            manifestPlaceholders["channel"] = name
        }
    }

    // https://github.com/LSPosed/AndroidHiddenApiBypass
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
    // https://priv-kit.pages.dev/zh/guide/getting-started#native-library-packaging
    packaging.jniLibs.useLegacyPackaging = true
    packaging.resources.excludes +=
        setOf(
            "META-INF/**",
            "DebugProbesKt.bin",
        )
}

val androidBuildAssetAdapter =
    BuildAssetAdapter<ApplicationAndroidComponentsExtension, ApplicationVariant>(
        onVariants = { components, buildType, action ->
            val selector =
                if (buildType == null) {
                    components.selector().all()
                } else {
                    components.selector().withBuildType(buildType)
                }
            components.onVariants(selector, action)
        },
        addGeneratedSourceDirectory = { variant, task ->
            variant.sources.assets?.addGeneratedSourceDirectory(
                task,
                GenerateSourcePathsTask::outputDirectory,
            )
        },
        describe = { variant ->
            val flavorName = variant.productFlavors.single { it.first == "channel" }.second
            val mainOutput = variant.outputs.single()
            BuildAssetVariant(
                name = variant.name,
                flavor = flavorName,
                buildType = requireNotNull(variant.buildType),
                mappingFile =
                    variant.artifacts.get(
                        SingleArtifact.OBFUSCATION_MAPPING_FILE,
                    ),
                versionCode = mainOutput.versionCode,
                versionName = mainOutput.versionName,
            )
        },
        computeTaskName = { variant, action, subject ->
            variant.computeTaskName(action, subject)
        },
    )

configureBuildAssets(
    androidComponents = androidComponents,
    adapter = androidBuildAssetAdapter,
)

androidComponents.onVariants(
    androidComponents.selector().withBuildType("release"),
) { variant ->
    val flavorName = variant.productFlavors.single { it.first == "channel" }.second
    variant.manifestPlaceholders.put(
        "buildKey",
        project.releaseBuildKey(flavorName, gitInfo.commitId),
    )
}

if (buildProperty("GKD_RENAME_PACKAGE_FLAG").isPresent) {
    androidComponents.onVariants { variant ->
        variant.outputs.onEach { output ->
            output as VariantOutputImpl
            output.outputFileName = "gkd-v${output.versionName.get()}.apk"
        }
    }
}

dependencies {
    implementation(project(":gkd-app"))
}
