/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "%.1f亿" "%.1f万"
 * 【原始类名】com.liuli.music.data.ModelsKt
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

/**
 * 数字计数格式化（原 `ModelsKt.formatCount(long)`）：
 * 过亿显示 `%.1f亿`，过万显示 `%.1f万`，否则原样返回整数字符串。
 */
fun formatCount(count: Long): String = when {
    count >= 100_000_000L -> String.format("%.1f亿", count / 100_000_000.0f)
    count >= 10_000L -> String.format("%.1f万", count / 10_000.0f)
    else -> count.toString()
}

/**
 * 时长格式化（原 `ModelsKt.formatDuration(long)`）：
 * 非正数返回 `--:--`，否则按 `分:秒`（秒两位补零）输出。
 */
fun formatDuration(durationMs: Long): String {
    if (durationMs <= 0) {
        return "--:--"
    }
    val totalSeconds = durationMs / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return String.format("%d:%02d", minutes, seconds)
}

/**
 * 还原高清封面地址（原 `ModelsKt.originalCoverUrl(String)`）。
 *
 * 依次处理：http 协议的网易云/QQ 域名升级为 https；网易云去掉 `?` 后查询串；
 * QQ 音乐 `R\d+x\d+` 替换为 `R800x800`；酷我 `albumcover/\d+/` 替换为 `albumcover/500/`；
 * 占位符 `{size}` 替换为 `480`；酷狗 `/(150|200|240|300)/` 替换为 `/480/`；其余原样返回。
 * 入参为 null 或空白时返回 null。
 */
fun originalCoverUrl(url: String?): String? {
    if (url == null || url.isBlank()) {
        return null
    }
    var result = url
    if (result.startsWith("http://") &&
        (result.contains("music.126.net") || result.contains("y.gtimg.cn"))
    ) {
        result = "https://" + result.substringAfter("http://")
    }
    if (result.contains("music.126.net")) {
        return result.substringBefore('?')
    }
    if (result.contains("y.gtimg.cn")) {
        return Regex("R\\d+x\\d+").replace(result, "R800x800")
    }
    if (result.contains("kuwo.cn") && result.contains("albumcover/")) {
        return Regex("albumcover/\\d+/").replace(result, "albumcover/500/")
    }
    if (result.contains("{size}")) {
        return result.replace("{size}", "480")
    }
    if (!result.contains("kugou.com")) {
        return result
    }
    return Regex("/(150|200|240|300)/").replace(result, "/480/")
}

/**
 * 按指定尺寸生成封面地址（原 `ModelsKt.sizedCover(String, int)`）。
 *
 * 网易云在去掉查询串后追加 `?param={size}y{size}`；QQ 音乐按尺寸是否大于 300 选
 * `R800x800` / `R300x300`；酷我按尺寸是否大于 300 选 `albumcover/500/` / `albumcover/300/`；
 * 含 `{size}` 占位符时按尺寸是否大于 240 替换为 `480` / `240`；其余原样返回。
 * 入参为 null 或空白时返回 null。
 */
fun sizedCover(url: String?, size: Int): String? {
    if (url == null || url.isBlank()) {
        return null
    }
    if (url.contains("music.126.net")) {
        return url.substringBefore('?') + "?param=" + size + "y" + size
    }
    if (url.contains("y.gtimg.cn")) {
        val replacement = if (size > 300) "R800x800" else "R300x300"
        return Regex("R\\d+x\\d+").replace(url, replacement)
    }
    if (!url.contains("kuwo.cn") || !url.contains("albumcover/")) {
        if (url.contains("{size}")) {
            val replacement = if (size > 240) "480" else "240"
            return url.replace("{size}", replacement)
        }
        return url
    }
    val replacement = if (size > 300) "albumcover/500/" else "albumcover/300/"
    return Regex("albumcover/\\d+/").replace(url, replacement)
}
