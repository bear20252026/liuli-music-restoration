/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.JsonKt
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlin.jvm.functions.Function1
import kotlinx.serialization.json.ClassDiscriminatorMode
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * JSON 工具集（原 `JsonKt` 顶层文件类，全部为 `public static final` 方法）。
 *
 * （改写者注：原文件头泛标「UI 组件/辅助类」，实际为 kotlinx.serialization JSON 工具：
 *  全局 [appJson]、按 key 取数组/对象/字符串/数值、嵌套路径、JSONP 剥离、对象树遍历。）
 *
 * 原混淆包 b4 下的类型已机械替换为 kotlinx.serialization.json 真实类型：
 * x→JsonObject、e→JsonArray、C→JsonPrimitive、u→JsonNull、
 * m→JsonElement、AbstractC0551c→Json；原混淆成员名（如 f8751n）对应真实属性（如 JsonObject.values）。
 */

/**
 * 全局 JSON 实例（原 `JsonKt.AppJson`，由类 `<clinit>` 初始化）。
 *
 * 还原流程（与 `JsonKt.smali` `<clinit>` 一一对应）：
 * 1. 取默认实例 Json.Default（原 AbstractC0551c.f8696d，运行时为 C0550b/b）的配置 configuration（原 f8697a，类型 k）
 *    与模块 serializersModule（原 f8698b，`d.F`）；
 * 2. 原 `new b4/i()` 作为可变 JsonBuilder，把 k（JsonConfiguration）的 16 个字段按混淆字段名拷贝；
 * 3. 内联 `AppJson$lambda$0` 覆写 5 个布尔项（ignoreUnknownKeys/isLenient=true、explicitNulls=false、
 *    coerceInputValues/encodeDefaults=true）；
 * 4. 按 `<clinit>` 做 useArrayPolymorphism 与 prettyPrintIndent 校验；
 * 5. 原用 16 个字段 `new b4/k(...)` 构造配置，再 `new b4/q(config, module)` 得到 AbstractC0551c；
 *    现统一由公开工厂 `Json { ... }` 构造（内部实现即 JsonImpl，见回执「b4/q 专项说明」）。
 *
 * 字段真名对照来自 `libs/b4/k.java:L54-L77`（构造参数名与 toString），默认值来自
 * `libs/b4/AbstractC0551c.java:L12`（`f8696d` 的 `new k(...)` 实参）。
 *
 * 依据：_smali/com/liuli/music/data/JsonKt.smali:L11-L291（`<clinit>`）、
 *      _smali/com/liuli/music/data/JsonKt.smali:L293-L317（`AppJson$lambda$0`）、
 *      libs/b4/k.java:L54-L77、libs/b4/AbstractC0551c.java:L12、
 *      app/src/main/java/com/liuli/music/data/JsonKt.java:L29-L91。
 */
val appJson: Json = Json(from = Json.Default) {
    val defaultJson = Json.Default
    val base = defaultJson.configuration

    // —— 16 个配置字段：原 b4/k(JsonConfiguration) -> b4/i(JsonBuilder)，字段真名见 libs/b4/k.java:L54-L77 ——
    encodeDefaults = base.encodeDefaults
    explicitNulls = base.explicitNulls
    ignoreUnknownKeys = base.ignoreUnknownKeys
    isLenient = base.isLenient
    prettyPrint = base.prettyPrint
    prettyPrintIndent = base.prettyPrintIndent
    coerceInputValues = base.coerceInputValues
    classDiscriminator = base.classDiscriminator
    classDiscriminatorMode = base.classDiscriminatorMode
    useAlternativeNames = base.useAlternativeNames
    decodeEnumsCaseInsensitive = base.decodeEnumsCaseInsensitive
    allowTrailingComma = base.allowTrailingComma
    allowComments = base.allowComments
    allowSpecialFloatingPointValues = base.allowSpecialFloatingPointValues
    allowStructuredMapKeys = base.allowStructuredMapKeys
    useArrayPolymorphism = base.useArrayPolymorphism
    serializersModule = defaultJson.serializersModule // 原 f8723q（d.F，非 16 配置字段之一）

    // —— AppJson$lambda$0：覆写 5 个布尔项（JsonKt.smali:L302-L312）——
    ignoreUnknownKeys = true  // 原 f8709c
    isLenient = true          // 原 f8710d
    explicitNulls = false     // 原 f8708b
    coerceInputValues = true  // 原 f8713g
    encodeDefaults = true     // 原 f8707a

    // —— 校验（JsonKt.smali:L88-L206；JsonKt.java:L57-L76）——
    if (useArrayPolymorphism) {
        if (classDiscriminator != "type") {
            throw IllegalArgumentException(
                "Class discriminator should not be specified when array polymorphism is specified"
            )
        }
        if (classDiscriminatorMode != ClassDiscriminatorMode.POLYMORPHIC) { // 原 b4/EnumC0549a.f8694o = POLYMORPHIC（libs/b4/EnumC0549a.java:L25-L26）
            throw IllegalArgumentException(
                "useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state."
            )
        }
    }
    if (prettyPrint) {
        if (prettyPrintIndent != "    ") {
            for (ch in prettyPrintIndent) {
                if (ch != ' ' && ch != '\t' && ch != '\r' && ch != '\n') {
                    throw IllegalArgumentException(
                        "Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " +
                            prettyPrintIndent
                    )
                }
            }
        }
    } else if (prettyPrintIndent != "    ") {
        throw IllegalArgumentException("Indent should not be specified when default printing mode is used")
    }
}

/**
 * 取对象字段并要求其为 JsonArray（原 `JsonKt.a(m, key)`，返回 JsonArray）。
 * 非 JsonObject、字段缺失或值不是 JsonArray 时返回 null。
 */
fun a(m: JsonElement, key: String): JsonArray? {
    val obj = m as? JsonObject ?: return null
    return obj.get(key) as? JsonArray
}

/** 取对象字段并要求其为 JsonObject（原 `JsonKt.o(m, key)`，返回 JsonObject）。 */
fun o(m: JsonElement, key: String): JsonObject? {
    val obj = m as? JsonObject ?: return null
    return obj.get(key) as? JsonObject
}

/**
 * 取字符串字段（原 `JsonKt.s(m, key)`）。
 * 仅当值为 JsonPrimitive（原 b4/C）且不是 JsonNull（原 b4/u）、内容非空时返回其 content 文本。
 */
fun s(m: JsonElement, key: String): String? {
    val obj = m as? JsonObject ?: return null
    val primitive = obj.get(key) as? JsonPrimitive ?: return null
    if (primitive is JsonNull) return null
    val text = primitive.content
    return if (text.length > 0) text else null
}

/** 取 Long 字段（原 `JsonKt.l(m, key)`）：先取字符串，再经 String.toDoubleOrNull（原 K3/u.X）转 Double 后取整。 */
fun l(m: JsonElement, key: String): Long? {
    val text = s(m, key) ?: return null
    val doubleValue = text.toDoubleOrNull() ?: return null
    return doubleValue.toLong()
}

/** 取 Int 字段（原 `JsonKt.i(m, key)`），由 [l] 收窄。 */
fun i(m: JsonElement, key: String): Int? = l(m, key)?.toInt()

/**
 * 按多级 key 逐层下钻（原 `JsonKt.path(m, keys...)`）。
 * 任一层不是 JsonObject 或 key 缺失即返回 null；全部命中返回最终 JsonElement。
 */
fun path(m: JsonElement, vararg keys: String): JsonElement? {
    var current: JsonElement = m
    for (key in keys) {
        val obj = current as? JsonObject ?: return null
        current = obj.get(key) ?: return null
    }
    return current
}

/** 解析 JSON 文本（原 `JsonKt.parseJson(text)`）：先剥离 JSONP 外壳，再用 [appJson] 解码为 JsonElement。 */
fun parseJson(text: String): JsonElement {
    val stripped = stripJsonp(text.trim())
    return appJson.decodeFromString<JsonElement>(stripped)
}

/**
 * 剥离 JSONP 包裹（原 `JsonKt.stripJsonp(text)`）。
 * 以 `{` 或 `[` 开头视为纯 JSON 直接返回；否则取第一个 `(` 与最后一个 `)` 之间的子串。
 */
fun stripJsonp(text: String): String {
    if (text.startsWith("{") || text.startsWith("[")) {
        return text
    }
    val open = text.indexOf('(')
    val close = text.lastIndexOf(')')
    if (open < 0 || open >= close) {
        return text
    }
    return text.substring(open + 1, close)
}

/**
 * 深度遍历 JSON 对象树（原 `JsonKt.walkObjects(m, visit)`）。
 * JsonObject 先回调自身再遍历其 values；JsonArray（原 b4/e，实现 Iterable）逐元素递归。
 */
fun walkObjects(m: JsonElement, visit: Function1<JsonElement, Unit>) {
    if (m is JsonObject) {
        visit.invoke(m)
        val iterator = m.values.iterator()
        while (iterator.hasNext()) {
            walkObjects(iterator.next() as JsonElement, visit)
        }
        return
    }
    if (m is JsonArray) {
        val iterator = m.iterator()
        while (iterator.hasNext()) {
            walkObjects(iterator.next() as JsonElement, visit)
        }
    }
}
