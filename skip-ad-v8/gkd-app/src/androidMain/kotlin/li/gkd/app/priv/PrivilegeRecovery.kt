package li.gkd.app.priv

import android.os.SystemClock
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import li.gkd.app.appScope
import li.gkd.app.util.launchLogged
import priv.kit.core.Privilege
import priv.kit.ui.PrivilegeUi

private const val RECOVERY_INITIAL_MILLIS = 3_000L
private const val RECOVERY_MAX_MILLIS = 30_000L
private val recoveryMutex = Mutex()
private var recoveryAllowedAt = 0L
private var recoveryDelayMillis = RECOVERY_INITIAL_MILLIS

fun requestPrivilegeRecovery() {
    appScope.launchLogged(Dispatchers.IO) { recoverPrivilege() }
}

/**
 * 对照上游 2.6.219/2.6.226「特权断开后自动恢复、避免重复操作」：
 * 恢复失败按 3s → 6s → 12s → 24s → 30s 指数退避，避免服务不可用期间每 3 秒反复
 * 拉起特权进程/Binder 造成额外耗电与日志刷屏；连接成功或手动重置时归零。
 */
suspend fun recoverPrivilege(ignoreCooldown: Boolean = false) = recoveryMutex.withLock {
    Privilege.serverState.value?.let {
        recoveryDelayMillis = RECOVERY_INITIAL_MILLIS
        return@withLock it
    }
    if (
        !PrivilegeUi.desiredEnabled.value ||
            (!ignoreCooldown && SystemClock.elapsedRealtime() < recoveryAllowedAt)
    ) {
        return@withLock null
    }
    val serverInfo = PrivilegeUi.startSilently(gkdPrivilegeUiConfig)
    if (serverInfo != null) {
        recoveryDelayMillis = RECOVERY_INITIAL_MILLIS
    } else if (PrivilegeUi.desiredEnabled.value) {
        recoveryAllowedAt = SystemClock.elapsedRealtime() + recoveryDelayMillis
        recoveryDelayMillis = (recoveryDelayMillis * 2).coerceAtMost(RECOVERY_MAX_MILLIS)
    }
    serverInfo
}

suspend fun clearPrivilegeRecoveryCooldown() {
    recoveryMutex.withLock {
        recoveryAllowedAt = 0L
        recoveryDelayMillis = RECOVERY_INITIAL_MILLIS
    }
}
