/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】OkHttp 封装：统一 UA、Cookie 注入、挂起式请求
 * 【原始类名】com.liuli.music.data.Http
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import com.liuli.music.data.source.ObfuscatedWeapiClient
import com.liuli.music.data.source.WeapiClient
import kotlin.jvm.functions.Function1
import kotlinx.serialization.json.JsonElement
import okhttp3.Call
import okhttp3.Callback
import okhttp3.FormBody
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * OkHttp 封装（原 `Http`）。
 *
 * 构造时构建 `e4.x`（OkHttpClient）：连接超时 8s、读超时 15s，开启重试/重定向，
 * 并注册一个拦截器 `e4.u`：请求未带 `User-Agent` 时补 PC 端 UA，未带 `Cookie` 且
 * [cookieProvider] 非空时按请求 URL 注入 Cookie。
 *
 * `get` / `getJson` / `postForm` / `postJson` 四个 `suspend` 方法原被编译成
 * `Http$get$1` / `Http$getJson$1` / `Http$postForm$1` / `Http$postJson$1` 状态机
 * （这些内部类的 `invokeSuspend` 仅以 null 实参回调外层方法，真实逻辑在外层 smali 注释中），
 * 这里已把真实逻辑内联回函数体，不再生成状态机文件；`$default` 合成方法由 Kotlin 默认参数取代。
 */
class Http(
    /**
     * weapi/JSON body 传输适配（默认 [ObfuscatedWeapiClient]）。
     * 仅用于把 JSON 请求体的混淆门面构造（原 MediaType/RequestBody 工厂）收口到适配器；
     * 带默认值，既有 `Http(...)` 调用点（如 SourceManager 注入）无需改动。
     */
    private val transport: WeapiClient = ObfuscatedWeapiClient(),
) {

    /** 底层 OkHttpClient（原 `private final x client`）。 */
    val client: OkHttpClient

    /** Cookie 提供者（原 `B3/c cookieProvider`，Function1：URL -> Cookie 头值）。 */
    var cookieProvider: Function1<String, String?>? = null

    init {
        val builder = OkHttpClient.Builder()
        builder.connectTimeout(8L, TimeUnit.SECONDS)
        builder.readTimeout(15L, TimeUnit.SECONDS)
        builder.retryOnConnectionFailure(true) // retryOnConnectionFailure
        builder.followRedirects(true) // followRedirects
        builder.followSslRedirects(true) // followSslRedirects
        builder.addInterceptor(Interceptor { chain ->
            val realChain = chain
            val request = realChain.request()
            val newBuilder = request.newBuilder()
            val headers = request.headers
            if (headers.get("User-Agent") == null) {
                newBuilder.addHeader("User-Agent", UA_PC)
            }
            val provider = cookieProvider
            if (headers.get("Cookie") == null && provider != null) {
                val cookie = provider.invoke(request.url.host) as String?
                if (cookie != null) {
                    newBuilder.addHeader("Cookie", cookie)
                }
            }
            realChain.proceed(newBuilder.build())
        })
        client = builder.build()
    }

    /** 把 headers 逐个写入请求构造器（原 `withHeaders(z, Map)`）。 */
    private fun withHeaders(builder: Request.Builder, headers: Map<String, String>): Request.Builder {
        for ((key, value) in headers) {
            builder.addHeader(key, value)
        }
        return builder
    }

    /**
     * GET 请求，返回响应体字符串（原 `get(String, Map, cont)`，默认 headers 为空）。
     * 由 `Http$get$1` 状态机还原：构建 `e4.z` 请求 → `executeAsync(..., requireSuccessful = true)`，
     * 取返回 Pair（原 `o3/j`）的第二分量 `f13146o`。
     */
    suspend fun get(url: String, headers: Map<String, String> = emptyMap()): String {
        val builder = Request.Builder().apply { url(url) }
        val request = withHeaders(builder, headers).build()
        return executeAsync(request, requireSuccessful = true).second
    }

    /**
     * GET 并解析为 JSON 元素（原 `getJson(String, Map, cont)`）。
     * 由 `Http$getJson$1` 状态机还原：先 [get] 取字符串，再 [parseJson]。
     */
    suspend fun getJson(url: String, headers: Map<String, String> = emptyMap()): JsonElement =
        parseJson(get(url, headers))

    /**
     * POST 表单（原 `postForm(String, Map, Map, cont)`，第二参为表单字段、第三参为请求头）。
     * 由 `Http$postForm$1` 状态机还原：字段名/值经 `e4.C0690b.b(...)`（OkHttp HttpUrl.canonicalize
     * 的混淆形态，末位 91 为编码标志）编码后构造 `e4.n`（FormBody），以 `POST` 发出。
     */
    suspend fun postForm(
        url: String,
        form: Map<String, String>,
        headers: Map<String, String> = emptyMap(),
    ): String {
        // 原实现先把每个 name/value 经 e4.C0690b.b（okhttp HttpUrl.canonicalize 的混淆形态，
        // 编码集即 HttpUrl.FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~"，plusIsSpace=true，
        // flags=91 强制 pos=0/limit=全长/alreadyEncoded=false/strict=false/asciiOnly=false/charset=UTF-8）
        // 编码进两个 list，再走 e4.n(encodedNames, encodedValues) 内部构造器（e4.n 即 FormBody，
        // 其 q() 返回 e3.d.M("application/x-www-form-urlencoded")，见 libs/e4/n.java 静态块）。
        // 真实 okhttp 4.12 中该双 list 构造器为 internal，外部不可访问；改用公开 FormBody.Builder：
        // add(name, value) 仅存原始键值，build() 内部以同一 FORM_ENCODE_SET、plusIsSpace=true 调
        // HttpUrl.canonicalize（okhttp-4.12.0.jar FormBody$Builder.build 引用 canonicalize$okhttp$default），
        // 产出的 body 字节（name=value 以 & 连接、空格编码为 +）与 Content-Type
        // （application/x-www-form-urlencoded，FormBody 常量无 charset 后缀，与 e4.n 一致）完全等价。
        val formBody = FormBody.Builder().apply {
            for ((name, value) in form) {
                add(name, value)
            }
        }.build()
        val builder = Request.Builder().apply {
            url(url)
            method("POST", formBody)
        }
        val request = withHeaders(builder, headers).build()
        return executeAsync(request, requireSuccessful = true).second
    }

    /**
     * POST JSON 文本（原 `postJson(String, String, Map, cont)`，第二参为 JSON 字符串）。
     * 由 `Http$postJson$1` 状态机还原：原混淆 MediaType 工厂 + JSON RequestBody 工厂的两步 body
     * 序列化已整体迁入 [WeapiClient.buildJsonBody]（实现 [ObfuscatedWeapiClient]，其内附只读
     * Java/smali 行号证据）；本方法用返回的字节与 MediaType 在真实 okhttp3 栈重建请求体，
     * 再以 `POST` 经 [executeAsync] 发出。请求方法、URL、header 键值、body 字节与原顺序保持一致。
     */
    suspend fun postJson(
        url: String,
        json: String,
        headers: Map<String, String> = emptyMap(),
    ): String {
        // body 构造（原混淆 MediaType/RequestBody 门面）已收口到 transport，Http 不再直接引用混淆 FQN。
        // 适配器返回已编码字节 + MediaType 串；这里用 okhttp3 官方扩展重建请求体（字节不再二次编码）。
        val jsonBody = transport.buildJsonBody(json)
        val body = jsonBody.bytes.toRequestBody(jsonBody.mediaType.toMediaType())
        val builder = Request.Builder().apply {
            url(url)
            method("POST", body)
        }
        val request = withHeaders(builder, headers).build()
        return executeAsync(request, requireSuccessful = true).second
    }

    /**
     * 抓取页面 HTML（原 `resolvePage(String, Map, cont)`），返回 `Pair<最终URL, HTML>`。
     * 与 [get] 的区别：固定使用移动端 UA（[UA_MOBILE]），且 `requireSuccessful = false`
     * （非 2xx 也返回响应体，供音源解析页面）。
     *
     * 两个分量（依据 `_smali/com/liuli/music/data/Http$executeAsync$2$2.smali` onResponse L167-L199，
     * 以及 Java 反编译 `app/src/main/java/com/liuli/music/data/Http.java` L120-L124）：
     * - `first`：`response.request.url`（smali `e4.D.n` → `e4.A.a` → `e4.s.h`，即 `f9318n.f9294a.f9443h`），
     *   为跟随重定向后实际请求的最终 URL；
     * - `second`：响应体字符串（smali `e4.D.t` → ResponseBody.string（原 `M2/n.j()`），即 `f9324t.j()`；body 为 null 时为空串）。
     * 原方法直接 `return executeAsync(withHeaders(zVar, map).a(), false, cont)`，故返回类型即 [executeAsync] 的 Pair。
     */
    suspend fun resolvePage(url: String, headers: Map<String, String> = emptyMap()): Pair<String, String> {
        val builder = Request.Builder().apply {
            url(url)
            addHeader("User-Agent", UA_MOBILE)
        }
        val request = withHeaders(builder, headers).build()
        return executeAsync(request, requireSuccessful = false)
    }

    /**
     * 回调式 OkHttp 入队 → 挂起桥接（原 `executeAsync(A, boolean, cont)`）。
     *
     * 原实现用协程 Continuation 包装（原 `N3/C0403h`）+ `e4.l.F(cont)` 与 `e4.l.s(response, null)`
     * （关闭响应）完成挂起/恢复；这里惯用化为 `suspendCancellableCoroutine`：
     * - `onFailure` → `resumeWithException`；
     * - `onResponse` 且 `requireSuccessful=true` 时，非成功状态码以 `IOException("HTTP " + code)` 恢复；
     * - 成功时恢复 `Pair(first, second)`（对应原 `o3/j(str, j5)`）；
     * - 取消时 `call.d()`（原 `invokeOnCancellation` 回调里吞掉异常，混淆异常助手调用已删除）。
     *
     * 依据：`_smali/com/liuli/music/data/Http$executeAsync$2$2.smali` onResponse L167-L199
     * （`new o3/j(p1=response.n.a.h 请求URL, v0=response.t.j() 响应体)`）；
     * Java 反编译 `Http.java` L120-L124；libs `e4/D.java` L12/L30、`e4/A.java` L12、`e4/s.java` L37、`M2/n.java` L43。
     */
    private suspend fun executeAsync(request: Request, requireSuccessful: Boolean): Pair<String, String> =
        suspendCancellableCoroutine { cont ->
            val call = client.newCall(request)
            call.enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    if (cont.isActive) {
                        cont.resumeWithException(e)
                    }
                }

                override fun onResponse(call: Call, response: Response) {
                    try {
                        if (requireSuccessful && !response.isSuccessful) {
                            if (cont.isActive) {
                                cont.resumeWithException(IOException("HTTP " + response.code))
                            }
                            // 依据：_smali/e4/l.smali:L14236-L14263（s(response,null)≡Closeable.close()，th=null 不吞异常）；
                            // okhttp3.Response.close() 等价释放响应体。
                            response.close()
                            return
                        }
                        // first=最终请求 URL（response.request.url），second=响应体字符串；与 smali 取值顺序一致。
                        val first = response.request.url.toString()
                        val responseBody = response.body
                        val second = if (responseBody != null) responseBody.string() else ""
                        if (cont.isActive) {
                            cont.resume(Pair(first, second))
                        }
                        // 依据：_smali/e4/l.smali:L14236-L14263（s(response,null)≡response.close()）。
                        response.close()
                    } catch (t: Throwable) {
                        // 依据：_smali/com/liuli/music/data/Http$executeAsync$2$2.smali L221
                        // （异常路径 e4.l.s(response, p1)，p1 即本 catch 捕获的 t）；
                        // e4.l.s 语义见 _smali/e4/l.smali L14247-L14259：th != null 时先 response.close()，
                        // close 抛出的异常经 e1.c.k(th, closeEx)（≡ Throwable.addSuppressed）挂到 t 上，
                        // 不覆盖原异常；随后仍由 cont.resumeWithException(t) 恢复。
                        try {
                            response.close()
                        } catch (closeEx: Throwable) {
                            t.addSuppressed(closeEx)
                        }
                        if (cont.isActive) {
                            cont.resumeWithException(t)
                        }
                    }
                }
            })
            cont.invokeOnCancellation {
                try {
                    call.cancel()
                } catch (_: Throwable) {
                    // 原混淆异常吞掉助手：取消时关闭 Call 的异常直接忽略
                }
            }
        }
}
