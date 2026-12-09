/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】LRC 解析器（含逐字歌词时间轴）
 * 【原始类名】com.liuli.music.data.LrcParser
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

/**
 * LRC 歌词解析器（原 `LrcParser`，`INSTANCE` 单例）。
 *
 * 支持两种输入：
 * - 带时间轴的 LRC：`[mm:ss.xx]` / `[mm:ss.xxx]`，可同时解析译文并按 ±300ms 就近对齐；
 * - 纯文本歌词（无时间标签）：按行号作为时间序，返回 `plain = true`。
 *
 * 原 `parseRaw` 返回 `List<Pair>`（混淆 `o3/j` 即 `kotlin.Pair<Long, String>`：时间毫秒 + 行文本），
 * `parse` 返回 `Pair`（原 `o3/j`；`Pair<List<LyricLine>, Boolean>`，第二分量表示是否为无时间轴纯文本）。
 * 正则 `tag` 原是 Regex（混淆 `K3/m`），这里直接用 [Regex]。
 */
object LrcParser {

    /** 时间标签：`[分:秒(.:)毫秒]`，毫秒 1~3 位可选。 */
    private val tag = Regex("\\[(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?]")

    /**
     * 解析原始 LRC 文本为「时间戳 + 行文本」列表，并按时间升序。
     * 原 `parseRaw(String)`；`K3/o.y0` 切行、`J3/m.x0(K3/m.c(tag, line))` 取全部匹配、
     * `o.N0` 去空白、`AbstractC1306n.A0(..., comparator)` 排序，均惯用化为标准库写法。
     */
    private fun parseRaw(str: String?): List<Pair<Long, String>> {
        if (str.isNullOrBlank()) return emptyList()
        val result = ArrayList<Pair<Long, String>>()
        for (rawLine in str.split('\n')) {
            val line = rawLine.trim()
            val matches = tag.findAll(line).toList()
            if (matches.isNotEmpty()) {
                // 行文本取首个时间标签结束位置之后的子串
                val content = line.substring(matches.first().range.last + 1)
                val text = content.trim()
                for (match in matches) {
                    val minute = match.groupValues[1].toLong()
                    val second = match.groupValues[2].toLong()
                    val fraction = match.groupValues[3]
                    // 毫秒位：1 位 ×100、2 位 ×10、3 位直接取前 3 位
                    val millis = when {
                        fraction.isEmpty() -> 0L
                        fraction.length == 1 -> fraction.toLong() * 100
                        fraction.length == 2 -> fraction.toLong() * 10
                        else -> fraction.take(3).toLong()
                    }
                    val timeMs = second * 1000 + minute * 60_000 + millis
                    result.add(Pair(timeMs, text))
                }
            }
        }
        return result.sortedBy { it.first }
    }

    /**
     * 解析歌词（原 `parse(String str, String str2)`）。
     *
     * @param str 主歌词文本；为空/无时间标签时走纯文本分支。
     * @param str2 译文歌词文本（可为 null）；仅在主歌词带时间轴时参与对齐。
     * @return `Pair(歌词行列表, 是否纯文本)`；纯文本时第二分量为 `true`，带时间轴为 `false`。
     */
    fun parse(str: String?, str2: String?): Pair<List<LyricLine>, Boolean> {
        val mainRaw = parseRaw(str)

        // 主歌词没有任何时间标签：按非空行顺序生成 LyricLine，时间位用行号
        if (mainRaw.isEmpty()) {
            val plainLines = if (str != null) {
                str.split('\n').map { it.trim() }.filter { it.isNotEmpty() }
            } else {
                emptyList()
            }
            val lines = plainLines.mapIndexed { index, text ->
                LyricLine(index.toLong(), text)
            }
            return Pair(lines, true)
        }

        // 译文：去掉空白行与占位行 "//"
        val translationRaw = parseRaw(str2).filter {
            it.second.isNotBlank() && it.second != "//"
        }
        // 主歌词：去掉空白行
        val mainLines = mainRaw.filter { it.second.isNotBlank() }

        val result = ArrayList<LyricLine>()
        var translationIndex = 0
        for ((timeMs, text) in mainLines) {
            // 跳过明显早于当前主行的译文（差值 > 300ms）
            while (
                translationIndex < translationRaw.size &&
                translationRaw[translationIndex].first < timeMs - 300
            ) {
                translationIndex++
            }
            // 就近取译文：候选时间差在 ±300ms 内才采用，否则译文为 null
            var translation: String? = null
            val candidate = translationRaw.getOrNull(translationIndex)
            if (candidate != null && kotlin.math.abs(candidate.first - timeMs) <= 300) {
                translation = candidate.second
            }
            // 注：jadx 反编译在匹配分支与分支外各 add 了一次（重复），按语义合并为一次
            result.add(LyricLine(timeMs, text, translation))
        }
        return Pair(result, false)
    }
}
