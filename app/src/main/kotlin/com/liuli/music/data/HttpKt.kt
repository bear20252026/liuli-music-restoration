/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.HttpKt
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * HTTP 常量（原 `HttpKt` 顶层文件类中的两个 `public static final String`）。
 *
 * 还原为顶层 `const val`：Kotlin 编译后仍生成 `HttpKt` 文件类的静态字段，
 * 同包 `Http` 直接按名引用，Java 侧 `HttpKt.UA_MOBILE` 调用保持兼容。
 */
const val UA_MOBILE: String =
    "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"

const val UA_PC: String =
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"
