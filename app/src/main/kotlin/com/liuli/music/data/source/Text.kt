/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.Text
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import android.util.Base64
import java.net.URLEncoder
import java.security.MessageDigest
import java.util.Locale

/**
 * 文本 / 字符串工具类（原 `Text`，Kotlin `object` 单例）。
 *
 * 原类为 `public final class Text` + `INSTANCE`，方法均为实例方法，这里收敛为顶层 `object`。
 * 各方法按反编译逻辑忠实还原：HTML 清洗、Base64 解码、URL 编码、扩展名提取、
 * 正则首组捕获、MD5、歌名归一化。
 */
object Text {

    private val tag = Regex("<[^>]+>")
    private val numEntity = Regex("&#(\\d+);")
    private val hexEntity = Regex("&#x([0-9a-fA-F]+);")

    /** 清洗 HTML：去标签 → 解码十进制 / 十六进制数字实体 → 替换常见命名实体 → trim。 */
    fun clean(str: String?): String {
        if (str.isNullOrEmpty()) return ""
        var s = tag.replace(str, "")
        // 原 clean$lambda$1：&#数字; → 字符
        s = numEntity.replace(s) { m ->
            val code = m.groupValues[1].toIntOrNull() ?: return@replace ""
            String(Character.toChars(code))
        }
        // 原 clean$lambda$3：&#x十六进制; → 字符
        s = hexEntity.replace(s) { m ->
            val code = m.groupValues[1].toIntOrNull(16) ?: return@replace ""
            String(Character.toChars(code))
        }
        s = s.replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&apos;", "'")
            .replace("&#39;", "'")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
        return s.trim()
    }

    /** Base64（flag 0 = DEFAULT）解码为 UTF-8 字符串；空串或异常返回 null。 */
    fun b64decode(str: String?): String? {
        if (str.isNullOrBlank()) return null
        return try {
            val bytes = Base64.decode(str, 0)
            String(bytes, Charsets.UTF_8)
        } catch (t: Throwable) {
            null
        }
    }

    /** URL 编码（UTF-8）。 */
    fun enc(str: String): String = URLEncoder.encode(str, "UTF-8")

    /**
     * 提取 URL 扩展名：先去掉 `?` 查询串，取最后一个 `/` 之后、最后一个 `.` 之后的片段，
     * 小写；长度需在 2..4 之间，否则返回空串。
     */
    fun extOf(url: String): String {
        val beforeQuery = url.substringBefore('?')
        val afterSlash = beforeQuery.substringAfterLast('/', beforeQuery)
        var ext = afterSlash.substringAfterLast('.', "").lowercase(Locale.ROOT)
        if (ext.length < 2 || ext.length >= 5) {
            ext = ""
        }
        return ext
    }

    /** 依次用 [patterns] 匹配 [text]，返回第一个命中的第 1 捕获组；全部未命中返回 null。 */
    fun firstRegex(text: String, vararg patterns: String): String? {
        for (pattern in patterns) {
            val match = Regex(pattern).find(text) ?: continue
            return match.groupValues[1]
        }
        return null
    }

    /** MD5 摘要，输出小写十六进制。 */
    fun md5(str: String): String {
        val digest = MessageDigest.getInstance("MD5").digest(str.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }

    /** 歌名归一化：小写 → 去掉中英文括号及其内容 → 去掉空白与标点（含中文标点 / 间隔号）。 */
    fun normTitle(str: String): String {
        val lower = str.lowercase(Locale.ROOT)
        val noBrackets = Regex("[(（\\[【].*?[)）\\]】]").replace(lower, "")
        return Regex("[\\s\\p{Punct}·・，。！？、]").replace(noBrackets, "")
    }
}
