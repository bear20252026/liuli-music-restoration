/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheRepoKt
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

/**
 * 字节数格式化（原 `CacheRepoKt.formatSize(long)`）。
 *
 * 原实现按 GB / MB / KB / B 分级，用 `String.format` + `Arrays.copyOf` 装箱浮点；
 * 这里改为 `when` 分支与直接浮点除法，阈值、格式串与单位换算保持一致：
 * - `>= 1073741824`（1 GiB）→ `%.2f GB`，除以 1024³；
 * - `>= CacheRepo.MB`（1 MiB）→ `%.1f MB`，除以 1024²；
 * - `>= 1024` → `%.0f KB`，除以 1024；
 * - 其余 → `$bytes B`。
 */
fun formatSize(bytes: Long): String = when {
    bytes >= 1_073_741_824L -> String.format("%.2f GB", bytes / 1024.0 / 1024.0 / 1024.0)
    bytes >= CacheRepo.MB -> String.format("%.1f MB", bytes / 1024.0 / 1024.0)
    bytes >= 1024L -> String.format("%.0f KB", bytes / 1024.0)
    else -> "$bytes B"
}
