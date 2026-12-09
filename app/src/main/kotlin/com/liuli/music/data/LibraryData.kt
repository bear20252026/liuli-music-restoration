/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】本地曲库聚合数据结构：歌单、最近播放、下载、播放统计、上次播放队列
 * 【判断依据】字段 playlists/recent/downloads/listenMs/playCount/lastQueue/lastIndex/lastPositionMs
 * 【原始类名】com.liuli.music.data.LibraryData
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 曲库聚合快照。原类为 `@Serializable` data class，共 8 个字段。
 *
 * 描述符来源：`_smali/com/liuli/music/data/LibraryData$$serializer.smali`
 * - `<clinit>` L39-L95：按序 `m("playlists", true)` L58-L62、`recent` L64-L66、`downloads` L68-L70、
 *   `listenMs` L72-L74、`playCount` L76-L78、`lastQueue` L80-L82、`lastIndex` L84-L86、`lastPositionMs` L88-L90；
 *   全部 `true`（可选/有默认，`libs/a4/U.java` L265-L272）。
 * - `childSerializers()` L107-L172：[0]=ListSerializer（原 `a4/C0483c`，UserPlaylist$$serializer）、[1]=ListSerializer（Song$$serializer）、
 *   [2]=ListSerializer（DownloadedSong$$serializer）、[3]=LongSerializer（原 `a4/L`）、[4]=MapSerializer（原 `a4/H`，值为 IntSerializer 原 `a4/F`；Map<String,Int>）、
 *   [5]=ListSerializer（Song$$serializer）、[6]=IntSerializer（原 `a4/F`）、[7]=LongSerializer（原 `a4/L`）。
 * - `deserialize` L174-L380：idx0 playlists 置 mask 0x1（L333-L344）、idx1 recent 0x2（L318-L329）、
 *   idx2 downloads 0x4（L301-L314）、idx3 listenMs 经 `e` 取 long 置 0x8（L290-L297）、
 *   idx4 playCount 0x10（L273-L286）、idx5 lastQueue 0x20（L258-L269）、
 *   idx6 lastIndex 经 `q` 取 int 置 0x40（L247-L254）、idx7 lastPositionMs 经 `e` 置 0x80（L236-L243），
 *   末了 `invoke-direct/range` 调合成构造（L356-L364）。
 * - `serialize` L401-L424 委托 `LibraryData.write$Self$app_release`（L419）。
 *
 * 默认值由合成构造位掩码回填（Java 源 L197-L228）：playlists 默认内置
 * `UserPlaylist(id = LibraryRepo.LIKED_ID, name = "我喜欢的音乐")`（desc/coverUrl/songs/createdAt/importedFrom
 * 均走 UserPlaylist 自身默认，见 Java 源 L198 与 L257-L268 的 mask=124）；recent/downloads/lastQueue=emptyList、
 * playCount=emptyMap、listenMs/lastPositionMs=0L、lastIndex=0。字段均非空（主构造 Intrinsics.checkNotNullParameter（原 `C3/l.f`）校验，Java 源 L231-L235）。
 */
@Serializable
data class LibraryData(
    @SerialName("playlists")
    val playlists: List<UserPlaylist> = listOf(
        UserPlaylist(id = LibraryRepo.LIKED_ID, name = "我喜欢的音乐")
    ),
    @SerialName("recent")
    val recent: List<Song> = emptyList(),
    @SerialName("downloads")
    val downloads: List<DownloadedSong> = emptyList(),
    @SerialName("listenMs")
    val listenMs: Long = 0L,
    @SerialName("playCount")
    val playCount: Map<String, Int> = emptyMap(),
    @SerialName("lastQueue")
    val lastQueue: List<Song> = emptyList(),
    @SerialName("lastIndex")
    val lastIndex: Int = 0,
    @SerialName("lastPositionMs")
    val lastPositionMs: Long = 0L
)
