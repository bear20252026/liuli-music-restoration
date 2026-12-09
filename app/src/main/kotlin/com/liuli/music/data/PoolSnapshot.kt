/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PoolSnapshot
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 账号池快照（原 `PoolSnapshot`，`@Serializable` 即原 `@W3/e` 注解）。
 *
 * 描述符来源：`_smali/com/liuli/music/data/PoolSnapshot$$serializer.smali`
 * - `<clinit>` L39-L73：`La4/U;->m("pools", true)`（L60-L64）、`m("active", true)`（L66-L68），
 *   顺序 0=pools、1=active；第二参 `true` 表示该元素可选（有默认值，`libs/a4/U.java` L265-L272 写入 `isOptional`）。
 * - `childSerializers()` L85-L116：[0]=MapSerializer（原 `a4/H`，值为 ListSerializer 原 `a4/C0483c`，CookieAccount$$serializer）
 *   （Map<String, List<CookieAccount>>；`a4/H` 为 Map 序列化器、`a4/C0483c` 为 List 序列化器），
 *   [1]=MapSerializer（原 `a4/H`，值为 StringSerializer 原 `a4/f0`；Map<String, String>）。
 * - `deserialize` L118-L211：idx0 经 `r(...)` 取 Map 并置 mask 0x1（L185-L196），
 *   idx1 置 mask 0x2（L164-L176），末了以 `(mask, pools, active, null)` 调合成构造（L206-L208）；缺省回填由合成构造完成。
 * - `serialize` L232-L255 委托 `PoolSnapshot.write$Self$app_release`（L250），与 Java 源 L57-L68 的 idx 0/1 一致。
 *
 * 两字段均非空（主构造 Intrinsics.checkNotNullParameter（原 `C3/l.f`）校验，Java 源 L128-L129）；合成构造缺省置 `p3/C1315w.f13648n` 空 Map 单例
 * （Java 源 L111-L124），故均为非空 Map 且默认 emptyMap()。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class PoolSnapshot(
    @SerialName("pools") val pools: Map<String, List<CookieAccount>> = emptyMap(),
    @SerialName("active") val active: Map<String, String> = emptyMap(),
)
