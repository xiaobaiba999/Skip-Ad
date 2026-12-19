package li.gkd.app.subscription

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlinx.coroutines.runBlocking
import li.gkd.app.model.ExcludeData

/**
 * v2.1.49（阶段十六 R3）：全局组按应用排除——纯函数面测试。
 *
 * 被测对象：[SubsCategoryControls.buildGlobalGroupAppsJson]（单全局组
 * 「按应用排除」行清单组装——不触 Db/仓库的纯函数核心）。
 *
 * 完整业务链测试（组清单/三态写入/确认闸/exclude 字段闭环）在同域
 * [SubscriptionAddIntegrationTest]（共享其唯一 DesktopRuntime 夹具——
 * 一类一 runtime 的 JVM 会话纪律，避免 Db 关闭实例跨类复用问题）。
 *
 * 覆盖：
 * ① 组声明宇宙（group.apps 显式 enable 标记 + rules' apps 声明）；
 * ② ExcludeData 覆写行三态（「pkg」=off/「!pkg」=on——上游
 *    [li.gkd.app.rule.RuleGroupPolicy.getGlobalGroupChecked] `.not()` 消费语义）；
 * ③ 查询过滤（包名/应用名 contains；未命中行不出现）；
 * ④ 安装目录命中行（declared=false）+ 空查询不倾倒全量目录；
 * ⑤ nameDisabled 标记（globalGroupAppGroupNameDisableMap 覆盖行）。
 */
class GlobalGroupExcludeTest {
    @Test
    fun buildGlobalGroupAppsJsonUniverseContract() = runBlocking {
        val sub =
            RawSubscriptionParser.parse(
                """
                {id: 42, name: 'P', version: 1,
                 apps: [{id: 'com.a.one', name: '甲应用', groups: [{key: 1, name: '同名组'}]}],
                 globalGroups: [{key: 0, name: '全局排除测试组', matchAnyApp: true,
                   apps: [{id: 'com.a.one', enable: false}, {id: 'com.b.two', enable: true}],
                   rules: [{key: 0, name: '跳过', matches: '[text*="跳过"]',
                     apps: [{id: 'com.c.three'}]}]}]}
                """.trimIndent(),
            )
        val group = sub.globalGroups.first { it.key == 0 }

        // ① 声明宇宙：group.apps（含作者停用标记）+ rules' apps
        val json = SubsCategoryControls.buildGlobalGroupAppsJson(sub, group, ExcludeData.parse(null), "", emptyList())
        assertTrue(json.contains("\"appId\":\"com.a.one\"") && json.contains("\"authorDisabled\":true"), "group.apps 停用标记：$json")
        assertTrue(json.contains("\"appId\":\"com.b.two\"") && json.contains("\"authorDisabled\":false"), "group.apps 启用：$json")
        assertTrue(json.contains("\"appId\":\"com.c.three\"") && json.contains("\"declared\":true"), "rules' apps 声明：$json")

        // ② 覆写宇宙：ExcludeData 键（pkg=off / !pkg=on）
        val exclude = ExcludeData.parse("com.b.two\n!com.c.three")
        val json2 = SubsCategoryControls.buildGlobalGroupAppsJson(sub, group, exclude, "", emptyList())
        assertTrue(json2.contains("\"appId\":\"com.b.two\"") && json2.contains("\"override\":\"off\""), "pkg=off 覆写：$json2")
        assertTrue(json2.contains("\"appId\":\"com.c.three\"") && json2.contains("\"override\":\"on\""), "!pkg=on 覆写：$json2")

        // ③ 查询过滤：name 命中（订阅 apps 目录名）
        val json3 = SubsCategoryControls.buildGlobalGroupAppsJson(sub, group, exclude, "甲", emptyList())
        assertTrue(json3.contains("\"appId\":\"com.a.one\""), "应用名查询命中：$json3")
        assertFalse(json3.contains("\"appId\":\"com.b.two\""), "未命中过滤：$json3")

        // ④ 安装目录命中：query 命中目录行（非订阅声明应用）；空查询不倾倒
        val installed = listOf<Pair<String, String?>>("com.x.y" to "未知应用")
        val json4 = SubsCategoryControls.buildGlobalGroupAppsJson(sub, group, exclude, "未知", installed)
        assertTrue(json4.contains("\"appId\":\"com.x.y\"") && json4.contains("\"declared\":false"), "目录命中行：$json4")
        val json5 = SubsCategoryControls.buildGlobalGroupAppsJson(sub, group, exclude, "", installed)
        assertFalse(json5.contains("\"appId\":\"com.x.y\""), "空查询不倒全量目录：$json5")

        // ⑤ nameDisabled：同名应用组 + disableIfAppGroupMatch 声明时
        //    （globalGroupAppGroupNameDisableMap 覆盖行标记——上游同源语义）
        val sub2 =
            RawSubscriptionParser.parse(
                """
                {id: 43, name: 'Q', version: 1,
                 apps: [{id: 'com.a.one', name: '甲应用', groups: [{key: 1, name: '全局排除测试组'}]}],
                 globalGroups: [{key: 0, name: '全局排除测试组', matchAnyApp: true,
                   disableIfAppGroupMatch: '全局排除测试组',
                   rules: [{key: 0, name: '跳过', matches: '[text*="跳过"]'}]}]}
                """.trimIndent(),
            )
        val group2 = sub2.globalGroups.first { it.key == 0 }
        val json6 = SubsCategoryControls.buildGlobalGroupAppsJson(sub2, group2, ExcludeData.parse(null), "", emptyList())
        // com.a.one 有同名应用组「全局排除测试组」且组声明 disableIfAppGroupMatch
        // ——不在组声明内（组 apps 空），仅当覆写键存在时才进宇宙；
        // nameDisabled 断言经覆写行验证：
        val json7 = SubsCategoryControls.buildGlobalGroupAppsJson(sub2, group2, ExcludeData.parse("com.a.one"), "", emptyList())
        assertTrue(json7.contains("\"appId\":\"com.a.one\"") && json7.contains("\"nameDisabled\":true"),
            "同名应用组覆盖行 nameDisabled 标记：$json7")
        assertTrue(json7.contains("\"override\":\"off\""), "pkg 覆写行 override=off：$json7")
    }
}
