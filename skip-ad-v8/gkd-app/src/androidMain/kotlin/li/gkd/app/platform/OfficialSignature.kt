package li.gkd.app.platform

import android.content.pm.PackageManager
import android.content.pm.Signature
import android.os.Build
import java.security.MessageDigest
import li.gkd.app.META
import li.gkd.app.app
import li.gkd.app.logging.LogUtils

/**
 * v2.1.78 运行时自身签名校验（对照参考实现 `SignatureCheck`）：
 * 读当前安装包签名证书，交给 [OfficialSignaturePolicy] 判定是否官方发布包。
 *
 * 读取失败时：debug 包放行（本地开发）；发布包按不可信处理（fail-closed）。
 */
object OfficialSignature {

    fun isOfficialPackage(): Boolean =
        runCatching {
            val check =
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    val info =
                        app.packageManager.getPackageInfo(
                            app.packageName,
                            PackageManager.GET_SIGNING_CERTIFICATES,
                        )
                    val signing = info.signingInfo
                    val current =
                        signing?.apkContentsSigners?.map { it.sha256Hex() }?.toSet() ?: emptySet()
                    val history =
                        signing?.signingCertificateHistory?.map { it.sha256Hex() }?.toSet()
                            ?: emptySet()
                    OfficialSignaturePolicy.isTrustedSigner(META.debuggable, current, history)
                } else {
                    @Suppress("DEPRECATION")
                    val info =
                        app.packageManager.getPackageInfo(
                            app.packageName,
                            PackageManager.GET_SIGNATURES,
                        )
                    @Suppress("DEPRECATION")
                    val current = info.signatures?.map { it.sha256Hex() }?.toSet() ?: emptySet()
                    OfficialSignaturePolicy.isTrustedSigner(META.debuggable, current, emptySet())
                }
            check
        }.getOrElse {
            LogUtils.w("official signature check failed: ${it.javaClass.simpleName}")
            META.debuggable
        }

    private fun Signature.sha256Hex(): String =
        MessageDigest.getInstance("SHA-256")
            .digest(toByteArray())
            .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
}
