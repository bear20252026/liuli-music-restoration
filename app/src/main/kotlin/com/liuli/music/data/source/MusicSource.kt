/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.MusicSource
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import com.liuli.music.data.ImportedPlaylist
import com.liuli.music.data.LyricText
import com.liuli.music.data.Quality
import com.liuli.music.data.ResolvedUrl
import com.liuli.music.data.SearchPage
import com.liuli.music.data.Song
import com.liuli.music.data.Source

/**
 * 音源适配核心接口（原 `MusicSource`，jadx 反编译为 interface + `DefaultImpls`）。
 *
 * 各音乐平台（网易云 / QQ / 酷狗 / 酷我 / B 站 / 咪咕 / 五音 / 汽水 / 千千）实现本接口。
 * - 所有带 `s3.InterfaceC1488d` 续体参数的方法均为 `suspend fun`；
 * - 原 `DefaultImpls.cover` 仅返回 `song.coverUrl`，这里用 Kotlin 默认实现表达；
 * - `extractPlaylistId` 原 Java 签名为非空 `String`，但运行时可能返回 null，故声明为 `String?`。
 */
interface MusicSource {

    /** 取歌曲封面 URL；默认直接用 [Song.coverUrl]，平台可覆写为在线解析。 */
    suspend fun cover(song: Song): String? = song.coverUrl

    /** 从分享链接 / 页面 HTML 中提取平台歌单 ID；无法识别时返回 null。 */
    fun extractPlaylistId(url: String, html: String): String?

    /** 该音源对应的平台枚举。 */
    val source: Source

    /** 取歌词（含翻译）；无歌词或失败时返回 null。 */
    suspend fun lyric(song: Song): LyricText?

    /** 判断给定 URL 是否属于本平台。 */
    fun owns(url: String): Boolean

    /** 解析歌单分享链接 / ID，返回导入用的歌单（含歌曲列表）。 */
    suspend fun playlist(id: String): ImportedPlaylist

    /** 解析歌曲在指定音质下的播放地址；失败返回 null。 */
    suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl?

    /** 分页搜索；[page] 从 1 开始，[pageSize] 为每页条数。 */
    suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage
}
