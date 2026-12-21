package li.gkd.app.subscription

import kotlin.test.Test
import kotlin.test.assertTrue
import li.gkd.app.model.AppInfo
import li.gkd.app.rule.RuleRuntime
import li.gkd.app.rule.RuleSummaryBuilder
import li.gkd.db.SubsItem

/**
 * v2.1.53（快照问题专项）：H5 一键保存链端到端复现。
 *
 * 用户实测 v2.1.52 实锤（#3373 引擎日志）：前程无忧被打开 8+ 次测试自定义
 * 规则，但评估组里只有 667 组、零本地自定义组——保存的规则从未进入评估。
 * 前两层（H5 表单生成 → E2E 桩验证 / 组解析 validateGroups）已经全绿；
 * 本测试覆盖第三层：H5 JSON.stringify 编码的组 → 引擎同构评估链
 * （RuleSummaryBuilder.build，与 AndroidMatchHost 消费链完全一致）。
 */
class QuickSaveChainReproTest {
    /** 模拟 H5 JSON.stringify 编码：\ → \\，" → \"。 */
    private fun jsonStr(s: String): String = s.replace("\\", "\\\\").replace("\"", "\\\"")

    private fun h5GroupJson(name: String, selector: String): String {
        val sel = jsonStr(selector)
        val nm = jsonStr(name)
        return "{\"name\":\"$nm\",\"enable\":true,\"actionCd\":2000,\"actionMaximum\":6," +
            "\"fastQuery\":false,\"rules\":[{\"key\":0,\"name\":\"点击\",\"action\":\"click\"," +
            "\"matches\":[\"$sel\"]}]}"
    }

    /** 引擎同构评估链：本地订阅（一键保存的组以解析后形态合入）→ RuleSummaryBuilder。 */
    private fun evalChain(
        label: String,
        json5: String,
        appId: String = "com.job.android",
    ) {
        // 第一步：SubscriptionInputParser.parse（与 CustomRules.upsert 同入口，fillGroupKeys 补 key）
        val parser = SubscriptionInputParser.parse(json5)
        assertTrue(parser is SubscriptionEditResult.Success, "$label 解析应成功: ${(parser as? SubscriptionEditResult.Rejected)?.readableReason()}")
        val r = (parser as SubscriptionEditResult.Success<SubscriptionInputParser>).value.parseAppGroup(appId)
        assertTrue(r is SubscriptionEditResult.Success, "$label App组解析应成功: ${(r as? SubscriptionEditResult.Rejected)?.readableReason()}")
        val g = (r as SubscriptionEditResult.Success<*>).value as RawSubscription.RawAppGroup
        println("== $label: valid=${g.valid} err=${g.validationError}")
        assertTrue(g.valid, "$label 组应 valid: ${g.validationError}")
        // 第二步：合并进本地订阅（与 CustomRules.upsert → editSubscription → mergeApp 同构——组已带 key）
        val groupJson5 = json5.substringBeforeLast("}") + ",\"key\":${g.key}}"
        val sub = RawSubscriptionParser.parse(
            "{id:-2,name:'本地订阅',version:1,apps:[{id:'$appId',name:'Test',groups:[$groupJson5]}]}"
        )
        // 第三步：引擎同构评估链（AndroidMatchHost 消费 RuleSummaryBuilder 的产物）
        val summary =
            RuleSummaryBuilder.build(
                RuleRuntime(now = { 0L }),
                listOf(UsedSubsEntry(SubsItem(-2, enable = true, order = 0), sub)),
                mapOf(appId to AppInfo(appId, "Test", 1, "1", false, 0, false, 0)),
                emptyList(),
                emptyList(),
                emptyList(),
            )
        val rules = summary.appIdToRules[appId].orEmpty()
        println("   评估链规则数=${rules.size} ${if (rules.isNotEmpty()) "OK" else "!!! 断链"}")
        rules.forEach { println("   - ${it.g.group.name} action=${it.rule.action}") }
        assertTrue(rules.isNotEmpty(), "$label 保存后必须进入评估链（用户实锤：规则在、开着、不跳）")
    }

    @Test
    fun textModeQuickSaveChain() {
        // 选择器 = E2E 浏览器真实执行 crSelector('跳过',false,'text') 的产物
        // （trim 字符类双反斜杠——GKD 选择器字面量只认 \\s 不认 \s）
        evalChain(
            "text模式",
            h5GroupJson(
                "前程无忧51Job·自动点「跳过」",
                "[text~=\"^\\\\s\\\\u3000\\\\u00A0]*跳过[\\\\s\\\\u3000\\\\u00A0]*\$\"][visibleToUser=true]",
            ),
        )
    }

    @Test
    fun shapeModeQuickSaveChainFromList() {
        evalChain("shape模式(清单)", h5GroupJson("醒图·自动点关闭钮", "@[name=\"android.widget.ImageView\"][width>=48 && width<=96][height>=48 && height<=96][visibleToUser=true]"))
    }

    @Test
    fun shapeModeQuickSaveChainClickable() {
        evalChain("shape模式(可点)", h5GroupJson("醒图·自动点关闭钮", "@[name=\"android.widget.FrameLayout\"][width>=24 && width<=72][height>=24 && height<=72][clickable=true][visibleToUser=true]"))
    }

    @Test
    fun vidModeQuickSaveChain() {
        evalChain("vid模式", h5GroupJson("醒图·自动点关闭钮", "[vid=\"close_btn\"][clickable=true][visibleToUser=true]"))
    }

    @Test
    fun shapeModeKotlinAnchorChain() {
        evalChain("shape模式(Kotlin锚)", h5GroupJson("醒图·自动点关闭钮", "@[name=\"android.widget.ImageView\"][width>=48 && width<=96][height>=48 && height<=96][clickable=true][visibleToUser=true] << [vid=\"com.demo:id/ad_container\"]"))
    }
}
