/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricState
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

/**
 * 歌词播放状态（原 `LyricState`，纯 POJO，无序列化器）。
 *
 * 字段顺序与主构造一致：songKey / lines / loading / plainText。
 * 原无参构造等价于 songKey=null、lines=空列表、loading=false、plainText=false；
 * `lines` 在原构造中有非空校验，故为非空集合。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class LyricState(
    /** 对应歌曲的缓存键，无歌曲时为 null */
    val songKey: String? = null,
    /** 解析出的歌词行列表 */
    val lines: List<LyricLine> = emptyList(),
    /** 是否正在加载歌词 */
    val loading: Boolean = false,
    /** 是否为纯文本歌词（无时间轴） */
    val plainText: Boolean = false,
) {
    /**
     * 按播放位置二分查找当前歌词行下标（原 `indexAt(long)`）。
     *
     * 仅在歌词非空且非纯文本时查找；比较阈值为 `line.timeMs <= positionMs + 150`，
     * 命中后继续向右收敛，返回最后一个满足条件的行下标；无命中返回 -1。
     */
    fun indexAt(positionMs: Long): Int {
        var result = -1
        if (lines.isNotEmpty() && !plainText) {
            var low = 0
            var high = lines.lastIndex
            while (low <= high) {
                val mid = (low + high) ushr 1
                if (lines[mid].timeMs <= 150 + positionMs) {
                    low = mid + 1
                    result = mid
                } else {
                    high = mid - 1
                }
            }
        }
        return result
    }
}
