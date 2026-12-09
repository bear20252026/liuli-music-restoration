/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】Cookie 可用性测试
 * 【判断依据】界面文案 "晴天" "通道可用 · 含 " "搜索接口带 Cookie 返回正常（status="
 * 【原始类名】com.liuli.music.data.source.CookieTester
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import com.liuli.music.data.AccountRepo
import com.liuli.music.data.a
import com.liuli.music.data.i
import com.liuli.music.data.o
import com.liuli.music.data.parseJson
import com.liuli.music.data.s
import java.net.URLEncoder

/**
 * 各平台 Cookie 有效性一键测试工具（原 `CookieTester`，单例 `INSTANCE`）。
 *
 * 由 `CookieTester$test$2` 状态机内联还原：[test] 按 platform 字符串分发到
 * [kugou] / [kuwo] / [netease] / [qq] 四个同步探测方法，结果统一为 [CookieTestResult]。
 * 原文件内未定义平台枚举（平台以字符串字面量分发），[CookieTestResult] 由其他批次提供，此处直接引用。
 *
 * 注意：原 `test` 仅做单平台顺序探测（`AbstractC0419y.B(U3.d.f7299p, test$2, cont)`），
 * 文件内不存在 coroutineScope/async 并发批量测试逻辑，故未臆造并发。
 *
 * 原私有 OkHttp 客户端与 `request` 同步执行链（含 JSON RequestBody 门面、表单编码、响应关闭）
 * 已整体迁入 [ObfuscatedWeapiClient]（[WeapiClient] 接口实现）；本对象只保留平台分发与结果判定，
 * 不再直接引用任何混淆传输 FQN。`K3.o.M0` 为混淆字符串截断工具，仍按原 FQN 调用。
 */
object CookieTester {

    /** 传输门面：酷狗/酷我走 GET、网易云走加密表单 POST、QQ 走 JSON POST（实现见适配器）。 */
    private val transport: WeapiClient = ObfuscatedWeapiClient()

    /** 酷狗探测（原私有 `kugou`）：在候选 Cookie 键中找首个非空值，请求搜索接口并校验 status/errcode/data。 */
    private fun kugou(cookie: String): CookieTestResult {
        val keys = listOf("kg_mid", "KugooID", "kugou_token", "token", "userid")
        var matchedKey: String? = null
        for (key in keys) {
            if (AccountRepo.cookieValue(cookie, key) != null) {
                matchedKey = key
                break
            }
        }
        val url = "http://mobilecdn.kugou.com/api/v3/search/song?format=json&keyword=" +
            URLEncoder.encode("晴天", "UTF-8") + "&page=1&pagesize=2&showtype=1"
        val json = parseJson(transport.get(url, cookie, emptyMap()))
        val status = i(json, "status")
        val errcode = i(json, "errcode")
        val ok = ((status != null && status == 1) || (errcode != null && errcode == 0)) &&
            o(json, "data") != null
        return when {
            ok && matchedKey != null -> CookieTestResult(
                true,
                "通道可用 · 含 $matchedKey",
                "搜索接口带 Cookie 返回正常（status=$status）；酷狗无公开用户信息接口，VIP 歌曲请点播放确认",
            )
            ok -> CookieTestResult(
                false,
                "缺少关键字段",
                "搜索通道正常但 Cookie 里未找到 kg_mid / KugooID / kugou_token，可能是游客态；请复制登录后的完整 Cookie",
            )
            else -> CookieTestResult(
                false,
                "通道异常",
                "搜索接口返回 status=$status errcode=$errcode，网络或被拦截",
            )
        }
    }

    /** 酷我探测（原私有 `kuwo`）：候选键 kwmid/kwtoken/Hm_token/token/userid，校验 TOTAL/HIT 与 abslist。 */
    private fun kuwo(cookie: String): CookieTestResult {
        val keys = listOf("kwmid", "kwtoken", "Hm_token", "token", "userid")
        var matchedKey: String? = null
        for (key in keys) {
            if (AccountRepo.cookieValue(cookie, key) != null) {
                matchedKey = key
                break
            }
        }
        val url = "http://search.kuwo.cn/r.s?client=kt&all=" +
            URLEncoder.encode("晴天", "UTF-8") + "&pn=0&rn=2"
        val json = parseJson(transport.get(url, cookie, emptyMap()))
        var total = s(json, "TOTAL")
        if (total == null) total = s(json, "HIT")
        val abslist = a(json, "abslist")
        val hasResult = !(total == null || total == "0") || (abslist != null && abslist.isNotEmpty())
        return when {
            !hasResult -> CookieTestResult(
                false,
                "通道异常",
                "搜索接口未返回有效结果（TOTAL=$total），网络或被拦截",
            )
            matchedKey == null -> CookieTestResult(
                false,
                "缺少关键字段",
                "搜索通道正常但 Cookie 里未找到 kwmid / kwtoken / Hm_token，可能是游客态；请复制登录后的完整 Cookie",
            )
            else -> CookieTestResult(
                true,
                "通道可用 · 含 $matchedKey",
                "搜索接口带 Cookie 返回 $total 条结果；酷我无公开用户信息接口，VIP 歌曲请点播放确认",
            )
        }
    }

    /**
     * 网易云探测（原私有 `netease`）：取 __csrf，经 Weapi 加密后 POST account/get，校验 profile/account。
     *
     * 参数构造与加密前序列化走 [WeapiClient]（适配器内部保留原字节码写入与 entry 格式化链）；
     * 依据：_smali/com/liuli/music/data/source/CookieTester.smali:L553-L824（netease 方法体，
     * L566-L624 为 csrf_token 入参、entry 序列化与 Weapi.encrypt 调用）；
     * 序列化 entry 格式化见 app/src/main/java/L2/CookieProvider.java:L85-L96（case 6）。
     */
    private fun netease(cookie: String): CookieTestResult {
        val csrf = AccountRepo.neteaseCsrf(cookie)
        val params = transport.newParams()
        params.putString("csrf_token", csrf)
        val encryptInput = transport.toEncryptJson(params)
        val encrypted = Weapi.encrypt(encryptInput)
        val headers = mapOf(
            "Referer" to "https://music.163.com/",
            "Origin" to "https://music.163.com",
        )
        val json = parseJson(
            transport.postForm(
                "https://music.163.com/weapi/w/nuser/account/get",
                cookie,
                headers,
                encrypted,
            ),
        )
        val code = i(json, "code")
        val profile = o(json, "profile")
        val account = o(json, "account")
        if (profile == null && account == null) {
            return CookieTestResult(
                false,
                "未登录 / Cookie 已失效",
                "接口返回 account=null、profile=null（code=$code），请重新登录网页版复制 Cookie",
            )
        }
        var nickname = profile?.let { s(it, "nickname") }
        if (nickname == null) {
            nickname = account?.let { s(it, "userName") }
        }
        if (nickname == null) nickname = "已登录"
        var vipType = 0
        if (profile != null) {
            vipType = i(profile, "vipType") ?: 0
        }
        val vipText = if (vipType > 0) " · 黑胶VIP" else " · 非会员"
        var uid: Int? = null
        if (account != null) {
            uid = i(account, "id")
        } else if (profile != null) {
            uid = i(profile, "userId")
        }
        val uidText = if (uid != null) " · uid=$uid" else ""
        return CookieTestResult(true, "可用 · $nickname", "登录态有效$vipText$uidText")
    }

    /** QQ 音乐探测（原私有 `qq`）：GetLoginUserInfo JSON POST，校验 req.code 与 nick/nickname。 */
    private fun qq(cookie: String): CookieTestResult {
        var uin = AccountRepo.qqUin(cookie)
        if (uin == null) uin = "0"
        val body = "{\"comm\":{\"ct\":19,\"cv\":1859,\"uin\":\"$uin\"}," +
            "\"req\":{\"module\":\"music.UserInfo.Server\",\"method\":\"GetLoginUserInfo\",\"param\":{}}}"
        val headers = mapOf(
            "Referer" to "https://y.qq.com/",
            "Origin" to "https://y.qq.com",
        )
        val req = o(
            parseJson(
                transport.postJson("https://u.y.qq.com/cgi-bin/musicu.fcg", cookie, headers, body),
            ),
            "req",
        )
        val code = req?.let { i(it, "code") }
        if (code == null || code != 0) {
            return CookieTestResult(
                false,
                "未登录 / Cookie 已失效",
                "GetLoginUserInfo 返回 code=$code（uin=$uin），请重新登录 QQ音乐网页版复制 Cookie",
            )
        }
        var nick = req?.let { o(it, "data") }?.let { s(it, "nick") }
        if (nick == null) {
            nick = req?.let { o(it, "data") }?.let { s(it, "nickname") }
        }
        if (nick == null) nick = "QQ 账号"
        return CookieTestResult(true, "可用 · $nick", "登录态有效 · uin=$uin；VIP 歌曲请点播放确认")
    }

    /**
     * 测试单个平台 Cookie（原 `test`，suspend；由 `CookieTester$test$2` 状态机内联）。
     * 平台名：qq / kuwo / kugou / netease；空 Cookie 与未知平台、网络异常均返回结构化 [CookieTestResult]。
     */
    suspend fun test(platform: String, cookie: String): CookieTestResult {
        val trimmed = cookie.trim()
        if (trimmed.isEmpty()) {
            return CookieTestResult(false, "Cookie 为空", "先粘贴完整 Cookie 再测试")
        }
        return try {
            when (platform) {
                "qq" -> qq(trimmed)
                "kuwo" -> kuwo(trimmed)
                "kugou" -> kugou(trimmed)
                "netease" -> netease(trimmed)
                else -> CookieTestResult(false, "未知平台", "platform=$platform")
            }
        } catch (t: Throwable) {
            val detail = t.message?.let { K3.o.M0(80, it) } ?: t.javaClass.simpleName
            CookieTestResult(false, "网络失败", detail)
        }
    }
}
