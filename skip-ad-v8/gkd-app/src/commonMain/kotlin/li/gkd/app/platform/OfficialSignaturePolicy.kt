package li.gkd.app.platform

/**
 * v2.1.78 运行时自身签名校验策略（对照参考实现的安装来源校验）。
 *
 * 背景：多家第三方下载站/网盘仍在分发本应用旧包（v8.x 等），若其中夹杂被
 * 重新签名、加料的改版，被举报/查杀后会把同一包名 `com.zai.adshield` 拉进
 * 反诈/病毒名单，连带官方新版安装被系统拦截（v2.2.0 起改用新包名
 * `com.kpws.adshield` 脱离旧包名标记）。参考实现在无障碍服务启动时
 * 校验自身签名，对不上官方证书就不启动规则引擎。
 *
 * 本策略只做纯判定（无 Android 依赖，jvmTest 可直测）：
 *  - 发布包（非 debuggable）：当前签名证书或轮换链历史中必须包含官方证书；
 *    v3.1 分级签名的历史证书也受 Android 签名校验保护，伪造成本等同伪造官方私钥；
 *  - 调试包（debuggable）：放行，避免本地开发/测试被拦。
 */
object OfficialSignaturePolicy {
    /** 官方发布签名证书指纹基线（与发布脚本选证书/UpdateApkVerifier 同源）。 */
    const val OFFICIAL_CERT_SHA256 =
        "05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79"

    fun isTrustedSigner(
        debuggable: Boolean,
        current: Set<String>,
        history: Set<String>,
    ): Boolean {
        if (debuggable) return true
        return OFFICIAL_CERT_SHA256 in current || OFFICIAL_CERT_SHA256 in history
    }
}
