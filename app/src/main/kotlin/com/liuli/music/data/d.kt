/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.d
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import java.io.File
import kotlin.jvm.functions.Function1

/**
 * 合成 lambda 分派器（原 `d implements B3.c`，即 Function1）。
 *
 * 按构造参数 `n` 分派：
 * - `n = 0` → `CacheRepo.dirSize$lambda$0(file)`（目录大小统计的 FileFilter 谓词，返回 Boolean）；
 * - `n = 1` → `LibraryRepo.clearRecent$lambda$22(libraryData)`（清空最近播放）；
 * - `default` → `RecommendEngine.a(source)`（按音源触发推荐/构建）。
 *
 * 原为编译器合成的 lambda 类；惯用等价写法为按 `n` 分支返回对应 lambda。
 */
class d(private val n: Int) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (n) {
        // 依据 d.smali invoke packed-switch：case0→CacheRepo.a(File)Z（:pswitch_13，
        // 桥转 dirSize$lambda$0 = file.isFile 谓词）；case1→LibraryRepo.a(LibraryData)（:pswitch_c）；
        // default→RecommendEngine.a(Source):CharSequence（fall-through）。
        0 -> CacheRepo.a(obj as File)
        1 -> LibraryRepo.a(obj as LibraryData)
        else -> RecommendEngine.a(obj as Source)
    }
}
