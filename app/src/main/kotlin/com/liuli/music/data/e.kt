/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.e
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import java.io.File
import java.io.FileFilter

/**
 * 合成 FileFilter lambda 类（原 `e implements java.io.FileFilter`）。
 *
 * 唯一分派到 `CacheRepo$autoClean$2.invokeSuspend$lambda$0(file)`，
 * 其实现为 `file.name.endsWith(".tmp")`，用于 `cacheDir.listFiles(filter)`
 * 筛选残留的 `.tmp` 临时文件并删除。
 *
 * 原为编译器合成的 lambda 类；惯用等价写法：
 * ```
 * FileFilter { it.name.endsWith(".tmp") }
 * ```
 */
class e : FileFilter {

    override fun accept(file: File): Boolean = file.name.endsWith(".tmp")
}
