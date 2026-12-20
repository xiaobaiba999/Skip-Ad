package li.gkd.app.snapshot

/**
 * R5 快照分享的体量闸（纯函数——WebUiBridge.snapshotShareAsync 复用，jvmTest 可测）。
 *
 * 上游 GKD 的分享链（SnapshotViewModel.shareSnapshots → SnapshotActions.share）没有
 * 体量检查——Skip-Ad H5 面补一道兜底：快照 ZIP（截图 webp/png + 节点 json）正常
 * 远小于 10MB；50MB 上限针对的是病态体量（截图解码异常导致的巨型文件/节点数据爆炸），
 * 超限时宁可拒发并引导重拍，也不把明显异常的载荷塞进系统分享面板。
 *
 * 上限取 50MB 的依据：远大于任何真实快照（快照上限 12 张、单张截图 ≤ 屏幕像素量级），
 * 同时低于常见接收应用的载荷舒适区上限（IM 应用普遍在 100MB~1GB 档）——是「异常数据
 * 兜底」而非「正常数据限制」。
 */
object SnapshotShareLimits {
    const val MAX_SHARE_BYTES: Long = 50L * 1024 * 1024

    /**
     * @return null = 放行；非 null = 拒绝理由（面向用户的文案，MB 数取整数截断展示）
     */
    fun oversizeError(bytes: Long): String? {
        if (bytes <= MAX_SHARE_BYTES) return null
        val mb = bytes / (1024L * 1024L)
        return "快照包 ${mb}MB 超过分享上限 50MB——截图可能异常，请删除这张快照后重新拍一张"
    }
}
