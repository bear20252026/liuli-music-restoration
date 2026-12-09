/*
 * 【Kotlin 改写】P3_weapi 批次新增
 * 【替代语义】把原散落在 NeteaseSource / CookieTester 中、与混淆类互相咬合的 weapi 请求链抽成传输接口：
 *   1. weapi 有序参数累积 + 加密前紧凑 JSON 序列化（原混淆 JSON 累积器、字符串/数字/布尔写入器、
 *      entry 级 `"key":value` 格式化与 joinToString 连接）；
 *   2. CookieTester 同步 HTTP 执行（原 OkHttp 混淆表单链，以及 JSON RequestBody / MediaType 门面）。
 * 实现见 [ObfuscatedWeapiClient]；data 层只依赖本接口与 [WeapiParams]，不直接引用任何混淆 FQN。
 * 方法签名全部使用真实 Kotlin 类型（String / Map / 可空 Map / ByteArray / 具名描述类 [WeapiJsonBody]），不使用 Any? 或动态类型。
 */
package com.liuli.music.data.source

/**
 * weapi / Cookie 探测传输门面。
 *
 * 三个 HTTP 方法严格对应原 `CookieTester.request(url, cookie, headers, form, json)` 的三种分支：
 * - [get]：form 与 json 均为 null（原酷狗/酷我搜索探测，OkHttp 默认 GET，无 body）；
 * - [postForm]：form 非空（原网易云 weapi 加密表单 params/encSecKey，以及空表单 POST）；
 * - [postJson]：json 非空（原 QQ 音乐 GetLoginUserInfo JSON POST）。
 */
interface WeapiClient {

    /** 新建有序 weapi 参数构建器（按插入序保留键序；适配器内部映射原混淆 builder 与写入器）。 */
    fun newParams(): WeapiParams

    /** 把参数构建器序列化为 weapi 加密前的紧凑 JSON 串（原 entry 级 `"key":value` 格式化 + 逗号连接 + 花括号包裹）。 */
    fun toEncryptJson(params: WeapiParams): String

    /** 同步 GET，返回响应体字符串；非 2xx 由实现抛 IllegalStateException("HTTP <code>")。 */
    fun get(url: String, cookie: String, headers: Map<String, String>): String

    /** 同步 form POST（字段名/值编码与原 e4.C0690b canonicalize 一致），返回响应体字符串。 */
    fun postForm(url: String, cookie: String, headers: Map<String, String>, form: Map<String, String>): String

    /** 同步 JSON POST（Content-Type: application/json; charset=utf-8），返回响应体字符串。 */
    fun postJson(url: String, cookie: String, headers: Map<String, String>, json: String): String

    /**
     * 构造 JSON POST 请求体的中性描述（原混淆 MediaType 工厂 + JSON RequestBody 工厂两步的等价物）。
     *
     * 背景：`data.Http` 走真实 `okhttp3` 栈并保留自己的异步客户端（超时/重试/重定向、UA+Cookie
     * 拦截器、`executeAsync` 挂起桥、非 2xx 抛 IOException）；而 [ObfuscatedWeapiClient] 是混淆
     * 传输适配器，且不得反向依赖 `data.Http`（否则成环）。因此适配器只负责把 JSON 串按原门面
     * 编码成「字节 + MediaType」（[WeapiJsonBody]），由 `Http` 用
     * `bytes.toRequestBody(mediaType.toMediaType())` 重建请求体；Request 组装、
     * 入队、响应关闭等执行部分仍留在 `Http`，两套客户端/超时/异常语义互不改变。
     *
     * 该方法是纯同步序列化（不发起网络请求），故非 suspend。具体混淆调用与只读源码行号证据见实现类。
     */
    fun buildJsonBody(json: String): WeapiJsonBody
}

/**
 * JSON 请求体的跨栈中性描述（原混淆 RequestBody 的可移植等价物）。
 *
 * @property bytes 已按 MediaType 字符集编码的请求体字节（由原 JSON RequestBody 工厂内部
 *   `String.getBytes(charset)` 得到，缺省 UTF-8）。
 * @property mediaType 完整 MediaType 串（原 MediaType 工厂入参原样回显，如 `application/json; charset=utf-8`）。
 */
class WeapiJsonBody(
    val bytes: ByteArray,
    val mediaType: String,
)

/**
 * weapi 有序参数构建器（真实 Kotlin 类型，替代原混淆 JSON 累积器）。
 *
 * 写入语义与原字节码一一对应（具体混淆调用见 [ObfuscatedWeapiClient]）：
 * - [putString]：字符串写成带引号 JSON 原语；
 * - [putInt]：数字写成裸数字字面量；
 * - [putBoolean]：布尔写成裸 true/false。
 *
 * 实现必须保证键序 = 调用顺序（原底层为 LinkedHashMap），因为加密输入字符串逐字符参与 AES/RSA。
 */
interface WeapiParams {
    fun putString(key: String, value: String): WeapiParams
    fun putInt(key: String, value: Int): WeapiParams
    fun putBoolean(key: String, value: Boolean): WeapiParams
}
