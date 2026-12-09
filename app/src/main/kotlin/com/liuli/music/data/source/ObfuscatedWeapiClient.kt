/*
 * 【Kotlin 改写】P3_weapi 批次新增
 * 【替代语义】[WeapiClient] 的混淆字节码适配器。data 层（NeteaseSource / CookieTester）只依赖接口；
 *   本类是全工程唯一允许引用 e3.g / e3.d / J2.a / L2.CookieProvider（以及传输实现 e4.* / f4.b / p3.* / b4.*）的地方。
 * 【保真原则】每个混淆调用点上方标注 smali / 只读 Java 依据；方法体按原 CookieTester.request 与
 *   NeteaseSource.weapi 的调用顺序逐行搬迁，不改变字段名、键序、URL、加密调用顺序与 Cookie 取值方式。
 * 【只读参考】app/src/main/java/e3/g.java、e3/d.java、L2/CookieProvider.java 一个字未改；
 *   适配器是“包”它们，而不是让它们实现本接口（它们是只读 Java 门面，无法反向实现）。
 */
package com.liuli.music.data.source

import java.util.concurrent.TimeUnit

class ObfuscatedWeapiClient : WeapiClient {

    /**
     * 原 `CookieTester.client`（smali `_smali/com/liuli/music/data/source/CookieTester.smali` <clinit> L15-L69）：
     * 独立 OkHttpClient，连接 10s / 读取 20s，重试与重定向全开。
     * 依据：原 CookieTester.kt 客户端构造；libs/e4/w.java:L9-L45（f9466r/f9467s 超时、f9454f/f9456h/f9457i 开关）。
     */
    private val client: e4.x = run {
        val builder = e4.w()
        // 依据：CookieTester.smali <clinit>：builder.f9466r = f4.b.b(10L, SECONDS)；f9467s = f4.b.b(20L, SECONDS)。
        builder.f9466r = f4.b.b(10L, TimeUnit.SECONDS)
        builder.f9467s = f4.b.b(20L, TimeUnit.SECONDS)
        builder.f9456h = true
        builder.f9457i = true
        builder.f9454f = true
        e4.x(builder)
    }

    /**
     * 适配器内部参数构建器：持有原 `b4.y`（其 public 字段 `f8752a` 为 LinkedHashMap<String,b4.m>，
     * 见 libs/b4/y.java:L9-L14）。写入方法直接复用原 J2.a / b4.r 调用，保证与字节码写入路径一致。
     */
    private class ObfuscatedWeapiParams : WeapiParams {
        val raw: b4.y = b4.y()

        override fun putString(key: String, value: String): WeapiParams {
            // 依据：libs/J2/a.java:L681-L684（p0 → yVar.a(b4.n.a(str2), str)）；
            // smali _smali/J2/a.smali:L2799-L2813（invoke-static b4/n.a(String)Lb4/C; 后 invoke-virtual b4/y.a）。
            // b4.n.a(String)（libs/b4/n.java:L16-L18）对非 null 串返回 new b4.r(str, true)，即带引号 JSON 原语。
            J2.a.p0(raw, key, value)
            return this
        }

        override fun putInt(key: String, value: Int): WeapiParams {
            // 依据：libs/J2/a.java:L675-L679（o0 → yVar.a(new b4.r(number, false), str)）；
            // smali _smali/J2/a.smali:L2779-L2797（new-instance b4/r，const/4 v1,0x0 作 isString=false，后 b4/y.a）。
            J2.a.o0(raw, key, value)
            return this
        }

        override fun putBoolean(key: String, value: Boolean): WeapiParams {
            // 依据：原 NeteaseSource.topPlaylists$lambda$17 末行 `y.a(b4.r(true, false), "total")`；
            // libs/b4/r.java:L15-L22（isString=false 时 toString() 原样返回 body，布尔输出裸 true/false）。
            raw.a(b4.r(value.toString(), false), key)
            return this
        }
    }

    override fun newParams(): WeapiParams = ObfuscatedWeapiParams()

    override fun toEncryptJson(params: WeapiParams): String {
        val builder = (params as ObfuscatedWeapiParams).raw
        // 原字节码：p3.AbstractC1306n.s0(builder.f8752a.entries, ",", "{", "}", new L2.CookieProvider(6), 24)。
        // 依据 1：_smali/com/liuli/music/data/source/CookieTester.smali:L600-L625
        //   （entrySet → check-cast Iterable → new L2/c(6) → const-string ","/"{"/"}" → invoke-static p3/n.s0，末参 0x18=24）。
        // 依据 2：_smali/L2/c.smali:L2-L6（L2.c implements B3.c，即 app 自有合成 Function1）；
        //   app/src/main/java/L2/CookieProvider.java:L5 头注 `renamed from: L2.c`（L2.c 与 L2.CookieProvider 是同一 app 类）。
        // 依据 3：app/src/main/java/L2/CookieProvider.java:L85-L96（case 6：c4.w.a(sb,key) 转义并加引号 + ":" + value.toString()）。
        // 依据 4：libs/p3/AbstractC1306n.java:L360-L377（s0 为 joinToString 合并 facade；末参 i5 是默认参数位掩码，
        //   24=0b11000 不命中 bit0(分隔符)/bit1(前缀)/bit2(后缀)/bit5(transform 置空)，故输出即 "," 连接、"{" "}" 包裹）。
        return p3.AbstractC1306n.s0(
            builder.f8752a.entries, ",", "{", "}", L2.CookieProvider(6), 24,
        )
    }

    override fun get(url: String, cookie: String, headers: Map<String, String>): String =
        execute(url, cookie, headers, null, null)

    override fun postForm(url: String, cookie: String, headers: Map<String, String>, form: Map<String, String>): String =
        execute(url, cookie, headers, form, null)

    override fun postJson(url: String, cookie: String, headers: Map<String, String>, json: String): String =
        execute(url, cookie, headers, null, json)

    /**
     * 供 data 层 `Http.postJson`（真实 okhttp3 异步封装）使用的 JSON 请求体构造。
     *
     * 这是 P3 批次留在 `Http.kt` 内的最后两处 weapi 混淆门面（`e3.d.M` / `e3.g.y`）的整体迁入点。
     *
     * 原始顺序（只读反编译 `app/src/main/java/com/liuli/music/data/Http.java:L473-L481`，
     * 对应原 `Http.postJson` 字节码；本检出未包含 `_smali/` 树，故以只读 Java 反编译行号为证）：
     * 1. `e3.d.M("application/json; charset=utf-8")` → `e4.v` MediaType；
     * 2. `e3.g.y(json, mediaType)` → `e4.B` RequestBody（内部按 mediaType 字符集 `String.getBytes`，
     *    无 charset 参数时回退 UTF-8，见 `app/src/main/java/e3/g.java:L1608-L1630`）；
     * 3. 从返回的 `e4.B` 取 `f9302c`（字节）与 `f9300a.f9447a`（完整 MediaType 串）回传，
     *    由 `Http` 在真实 okhttp3 栈用 `RequestBody.create(bytes, MediaType.parse(mediaType))` 重建；
     *    请求方法、URL、header、body 字节与后续 executeAsync 执行顺序均不变。
     *
     * 切法说明（只搬 body 序列化，不搬执行）：`Http.postJson` 的请求执行依赖 `Http` 自有的共享
     * OkHttpClient（连接 8s/读 15s、重试/重定向、UA+Cookie 拦截器、`executeAsync` 挂起桥、
     * 非 2xx 抛 `IOException`）；而本类 [postJson] 走独立同步 `e4.x` 客户端（10s/20s、显式 UA/Cookie、
     * 非 2xx 抛 `IllegalStateException`）。若把整个执行委托给 [postJson] 会改变客户端/超时/拦截器/
     * 异常类型与线程模型，违反行为等价；故此处只承接 `e3.d.M`+`e3.g.y` 的 body 构造（序列化），
     * Request 组装与网络执行仍留在 `Http`。本类不 import、也不持有 `Http` 类型，依赖方向单向，无循环依赖。
     */
    override fun buildJsonBody(json: String): WeapiJsonBody {
        val body = buildObfuscatedJsonBody(json)
        // 依据：libs/e4/B.java:L14-L22（f9300a=e4.v MediaType、f9302c=byte[] 请求体字节）；
        //   libs/e4/v.java:L10（f9447a 为 e3.d.M 入参原样保存的完整 MediaType 串）。
        return WeapiJsonBody(body.f9302c, body.f9300a.f9447a)
    }

    /**
     * 原 `e3.g.y(json, e3.d.M("application/json; charset=utf-8"))` 的统一构造点，
     * 供 [postJson]（CookieTester 同步链路）与 [buildJsonBody]（Http 异步链路）复用。
     *
     * 依据：
     * - `app/src/main/java/e3/d.java:L240-L278`：`public static e4.v M(String)`，
     *   用 `e4.v.f9445c`/`f9446d` 正则解析 type/subtype 与 `;key=value` 参数，返回 `new e4.v(原串, 参数数组)`；
     * - `app/src/main/java/e3/g.java:L1608-L1630`：`public static e4.B y(String, e4.v)`，
     *   `vVar.a(null)` 取字符集（无 charset 时为 null → 回退 `K3.a.f4666a`=UTF-8），
     *   `json.getBytes(charset)` 后 `new e4.B(vVar, length, bytes, 0)`。
     */
    private fun buildObfuscatedJsonBody(json: String): e4.B {
        val mediaType = e3.d.M(JSON_MEDIA_TYPE)
        return e3.g.y(json, mediaType)
    }

    /**
     * 原 `CookieTester.request`（smali `_smali/com/liuli/music/data/source/CookieTester.smali:L1030-L1339`）。
     *
     * 分支（与 smali 一致）：
     * - form != null：字段名/值经 `e4.C0690b.b(...)` canonicalize 后构造 `e4.n`（FormBody），POST；
     * - 否则 json != null：`e3.g.y(json, e3.d.M("application/json; charset=utf-8"))` 构造 RequestBody，POST；
     * - 两者皆空：不调用 method（OkHttp 默认 GET）。
     * 成功返回响应体字符串（body 为 null 时为空串），非 2xx 抛 `IllegalStateException("HTTP <code>")`。
     */
    private fun execute(
        url: String,
        cookie: String,
        headers: Map<String, String>,
        form: Map<String, String>?,
        json: String?,
    ): String {
        val builder = e4.z().apply {
            e(url)
            c("User-Agent", UA)
            c("Cookie", cookie)
            for ((key, value) in headers) {
                c(key, value)
            }
        }
        if (form != null) {
            val names = ArrayList<String>()
            val values = ArrayList<String>()
            for ((key, value) in form) {
                // 依据：CookieTester.smali:L1090-L1135（name 与 value 均 invoke-static e4/b.b，
                //   实参 (key/value, 0,0, encodeSet, false,false,true,false, null, 91)）。
                names.add(
                    e4.C0690b.b(
                        key, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~",
                        false, false, true, false, null, 91,
                    ),
                )
                values.add(
                    e4.C0690b.b(
                        value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~",
                        false, false, true, false, null, 91,
                    ),
                )
            }
            builder.d("POST", e4.n(names, values))
        } else if (json != null) {
            // 依据：CookieTester.smali:L1140-L1156（e3/d.M 构造 MediaType、e3/g.y 构造 RequestBody）；
            // 只读 Java：app/src/main/java/e3/d.java:L240-L278、app/src/main/java/e3/g.java:L1608-L1630。
            // 与 Http.postJson 共用 buildObfuscatedJsonBody，保证两条 JSON 链路走同一混淆门面路径。
            builder.d("POST", buildObfuscatedJsonBody(json))
        }
        val response = client.a(builder.a()).f()
        // 原 CookieTester.smali 有两处 e4.l.s（L1295 成功路径 th=null；L1336 异常路径 th=原异常）。
        // 成功：读 body 后在 try 外 response.close()（等价 th=null 分支，close 异常原样上抛、不吞）。
        // 失败/读 body 异常：进 catch 走 closeResponseWithSuppression（等价 th!=null 分支，close 异常 addSuppressed 后再抛原异常）。
        val text = try {
            if (response.f()) {
                response.f9324t?.j() ?: ""
            } else {
                throw IllegalStateException("HTTP " + response.f9321q)
            }
        } catch (failure: Throwable) {
            closeResponseWithSuppression(response, failure)
        }
        response.close()
        return text
    }

    /**
     * 等价 app/src/main/java/e4/l.java:L1237-L1241 `e4.l.s(Closeable, Throwable)` 的 th!=null 分支：
     * 先 [e4.D.close]；若 close 抛异常则 `failure.addSuppressed(closeFailure)`，再原样抛出 [failure]。
     * th==null 分支即直接 close()，由调用方成功路径处理（不在此方法内）。
     */
    private fun closeResponseWithSuppression(response: e4.D, failure: Throwable): Nothing {
        try {
            response.close()
        } catch (closeFailure: Throwable) {
            failure.addSuppressed(closeFailure)
        }
        throw failure
    }

    companion object {
        private const val UA =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"

        /** 原 `Http.postJson` / `CookieTester.request` 中硬编码的 JSON MediaType（e3.d.M 入参）。 */
        private const val JSON_MEDIA_TYPE = "application/json; charset=utf-8"
    }
}
