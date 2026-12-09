/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.CookieTestResult
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

/**
 * Cookie 连通性测试结果（原 `CookieTestResult`，无 `@Serializable`，故不加序列化注解）。
 *
 * 原类为普通不可变数据类，构造参数顺序：ok / title / detail；
 * `componentN/copy/equals/hashCode/toString` 由 data class 生成，合成 `copy$default` 已删除。
 *
 * @property ok 测试是否通过（原 `ok`，构造时非空布尔）。
 * @property title 结果标题（原 `title`，构造时经 `l.f` 非空校验），如「Cookie 有效」/「Cookie 失效」。
 * @property detail 结果详情（原 `detail`，构造时经 `l.f` 非空校验），通常为接口返回或异常信息。
 */
data class CookieTestResult(
    val ok: Boolean,
    val title: String,
    val detail: String,
)
