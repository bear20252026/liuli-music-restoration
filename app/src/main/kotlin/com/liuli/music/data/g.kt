/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.g
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlin.jvm.functions.Function1

/**
 * 合成 lambda 分派器（原 `g implements B3.c`，即 Function1）。
 *
 * 字段 `n` 初始化为 `1`，且两个构造器都不修改它，因此 `invoke` 实际恒走 `default`
 * 分支 `LibraryRepo.i(o, p, libraryData)`；`case 0` 的 `LibraryRepo.d(...)` 为保留的
 * 历史/死分支（原 switch 仍编译在内）。
 *
 * 两个构造器 `g(String, List)` 与 `g(List, String)` 是 jadx 对两个调用点参数顺序
 * （字符串与列表先后）的还原，Kotlin 中以主构造 + 次构造表达。
 *
 * 原为编译器合成的 lambda 类；惯用等价写法为直接调用 `LibraryRepo.i(o, p, data)`。
 */
class g(
    private var o: String,
    private var p: List<*>,
) : Function1<Any?, Any?> {

    private val n: Int = 1

    constructor(list: List<*>, str: String) : this(str, list)

    override fun invoke(obj: Any?): Any? = when (n) {
        0 -> LibraryRepo.d(o, p, obj as LibraryData)
        else -> LibraryRepo.i(o, p, obj as LibraryData)
    }
}
