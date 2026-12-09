/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】曲库仓储：收藏夹、喜欢、播放列表持久化
 * 【判断依据】界面文案 "新建收藏夹"
 * 【原始类名】com.liuli.music.data.LibraryRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import java.io.File
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * 曲库仓储。持有 [LibraryData] 单一数据源，所有变更经 [mutate] 在锁内完成，
 * 写盘采用「临时文件 + rename」防抖（600ms）。原 `LibraryRepo$load$2`、
 * `LibraryRepo$scheduleSave$1` 两个协程状态机已内联为 [load] 与 [scheduleSave]。
 */
class LibraryRepo(
    private val context: Context,
    /**
     * 协程作用域。原类型 CoroutineScope（混淆 `N3/InterfaceC0417w`，smali 名 `N3/w`）仅声明 `o(): Ls3/i;`
     * （`s3/i` 即 CoroutineContext），对应 `kotlinx.coroutines.CoroutineScope`；
     * [scheduleSave] 经 `CoroutineScope.launch`（原 `N3/AbstractC0419y.s(scope, ...)`）启动防抖协程。
     * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L79（字段）、L101-L205（构造器描述符 `(Landroid/content/Context;LN3/w;)V`）；
     * _smali/N3/w.smali:L7（`o()` 返回 `Ls3/i;`）；调用点 app/src/main/java/com/liuli/music/App.java:L50。
     */
    private val scope: CoroutineScope
) {

    private val file: File = File(context.filesDir, "library.json")
    private val lock = Any()

    private val _data: MutableState<LibraryData> = mutableStateOf(LibraryData())
    val data: State<LibraryData> = _data

    private val _liked: MutableState<Set<String>> = mutableStateOf(emptySet())
    val likedKeys: State<Set<String>> = _liked

    private val _downloadedKeys: MutableState<Set<String>> = mutableStateOf(emptySet())
    val downloadedKeys: State<Set<String>> = _downloadedKeys

    /**
     * 防抖写盘任务。原类型 Job（混淆 `N3/Y`，`implements Ls3/g;`，即 CoroutineContext.Element），
     * `c(Ljava/util/concurrent/CancellationException;)V` 对应 `Job.cancel`，对应 `kotlinx.coroutines.Job`。
     * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L77（字段 `saveJob:LN3/Y;`）、
     * L1618-L1649（[scheduleSave] 内先 `saveJob.c(null)` 取消旧任务，再由 launch 赋值新 Job）；
     * _smali/N3/Y.smali:L29（`c`=cancel）。
     */
    private var saveJob: Job? = null

    @Volatile
    var loaded: Boolean = false
        private set

    // ---- 加载与持久化 ----

    /**
     * 原 `LibraryRepo$load$2.invokeSuspend` 内联：读取 library.json，补齐默认「我喜欢的音乐」。
     * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L2179-L2214（`load` 入口，经 `AbstractC0419y.B` 启动 `load$2`）；
     * _smali/com/liuli/music/data/LibraryRepo$load$2.smali:L131-L344
     * （`file.exists()` → `appJson.a(z3.h.D(file), serializer)` 读盘，异常落 `o3.l` 标记；
     * 成功后遍历 `playlists` 找 `id=="liked"`，命中则跳过插入，未命中则 `p3.n.x0(listOf(默认歌单), playlists)` 前置；
     * 最后 `access$set(data, false)` 并置 `loaded=true`）。
     */
    suspend fun load() {
        if (file.exists()) {
            val loadedData = try {
                appJson.decodeFromString(LibraryData.serializer(), file.readText()) as? LibraryData
            } catch (t: Throwable) {
                null
            }
            if (loadedData != null) {
                // 原状态机在遍历到 LIKED_ID 时 break，但 jadx 丢失了「已存在则不重复插入」的分支，
                // 按语义补为 none 判断，避免每次加载都重复插入默认歌单。
                val ensured = if (loadedData.playlists.none { it.id == LIKED_ID }) {
                    loadedData.copy(
                        playlists = listOf(
                            UserPlaylist(id = LIKED_ID, name = "我喜欢的音乐")
                        ) + loadedData.playlists
                    )
                } else {
                    loadedData
                }
                set(ensured, false)
            }
        }
        loaded = true
    }

    /**
     * 原 `LibraryRepo$scheduleSave$1.invokeSuspend` 内联：防抖 600ms 后写临时文件并 rename。
     * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L1618-L1649
     * （先 `saveJob.c(null)` 取消旧 Job，再 `AbstractC0419y.s(scope, U3.d.f7299p, null, scheduleSave$1, 2)` 启动）；
     * _smali/com/liuli/music/data/LibraryRepo$scheduleSave$1.smali:L129-L244
     * （`const-wide 0x258`=600ms 经 `N3/y.g`=delay；`appJson.b(serializer, _data.value)` 序列化；
     * `new File(file.parentFile, "library.json.tmp")` 后 `z3.h.F(tmp, json)` 写盘；
     * `tmp.renameTo(file)`，失败再 `z3.h.F(file, json)` 直接覆写目标）。
     */
    private fun scheduleSave() {
        saveJob?.cancel()
        saveJob = scope.launch {
            delay(SAVE_DEBOUNCE_MS)
            val json = appJson.encodeToString(LibraryData.serializer(), _data.value)
            val tmp = File(file.parentFile, "library.json.tmp")
            tmp.writeText(json)
            if (!tmp.renameTo(file)) {
                file.writeText(json)
            }
        }
    }

    fun set(data: LibraryData, save: Boolean = true) {
        _data.value = data
        val liked = data.playlists
            .firstOrNull { it.id == LIKED_ID }
            ?.songs
            ?.map { it.key }
            ?.toSet()
            ?: emptySet()
        _liked.value = liked
        _downloadedKeys.value = data.downloads.map { it.song.key }.toSet()
        if (save) {
            scheduleSave()
        }
    }

    private fun mutate(action: (LibraryData) -> LibraryData) {
        synchronized(lock) {
            set(action(_data.value), false)
        }
    }

    // ---- 歌单 / 收藏 ----

    fun addDownload(item: DownloadedSong) {
        mutate { data ->
            data.copy(
                downloads = listOf(item) + data.downloads.filterNot { it.song.key == item.song.key }
            )
        }
    }

    fun addListen(ms: Long) {
        mutate { it.copy(listenMs = it.listenMs + ms) }
    }

    fun addRecent(song: Song) {
        mutate { data ->
            val filtered = data.recent.filterNot { it.key == song.key }
            val recent = (listOf(song) + filtered).take(RECENT_LIMIT)
            val count = (data.playCount[song.key] ?: 0) + 1
            data.copy(
                recent = recent,
                playCount = data.playCount + (song.key to count)
            )
        }
    }

    fun addToPlaylist(id: String, songs: List<Song>) {
        mutate { data ->
            data.copy(
                playlists = data.playlists.map { playlist ->
                    if (playlist.id == id) {
                        val existingKeys = playlist.songs.map { it.key }.toHashSet()
                        val fresh = songs
                            .filterNot { it.key in existingKeys }
                            .distinctBy { it.key }
                        playlist.copy(songs = fresh + playlist.songs)
                    } else {
                        playlist
                    }
                }
            )
        }
    }

    fun clearRecent() {
        mutate { it.copy(recent = emptyList()) }
    }

    fun createPlaylist(
        name: String,
        desc: String = "",
        songs: List<Song> = emptyList(),
        coverUrl: String? = null,
        from: String = ""
    ): String {
        val uuid = UUID.randomUUID().toString()
        mutate { data ->
            val deduped = songs.distinctBy { it.key }
            val displayName = name.ifBlank { "新建收藏夹" }
            data.copy(
                playlists = data.playlists + UserPlaylist(
                    id = uuid,
                    name = displayName,
                    desc = desc,
                    coverUrl = coverUrl,
                    songs = deduped,
                    importedFrom = from
                )
            )
        }
        return uuid
    }

    fun deletePlaylist(id: String) {
        if (id == LIKED_ID) return
        mutate { data ->
            data.copy(playlists = data.playlists.filterNot { it.id == id })
        }
    }

    fun download(key: String): DownloadedSong? =
        _data.value.downloads.firstOrNull { it.song.key == key }

    fun playlist(id: String): UserPlaylist? =
        _data.value.playlists.firstOrNull { it.id == id }

    fun isLiked(song: Song): Boolean = _liked.value.contains(song.key)

    fun removeDownload(key: String) {
        mutate { data ->
            data.copy(downloads = data.downloads.filterNot { it.song.key == key })
        }
    }

    fun removeFromPlaylist(id: String, keys: List<String>) {
        val keySet = keys.toHashSet()
        mutate { data ->
            data.copy(
                playlists = data.playlists.map { playlist ->
                    if (playlist.id == id) {
                        playlist.copy(songs = playlist.songs.filterNot { it.key in keySet })
                    } else {
                        playlist
                    }
                }
            )
        }
    }

    fun renamePlaylist(id: String, name: String, desc: String) {
        mutate { data ->
            data.copy(
                playlists = data.playlists.map { playlist ->
                    if (playlist.id == id) playlist.copy(name = name, desc = desc) else playlist
                }
            )
        }
    }

    fun saveQueue(queue: List<Song>, index: Int, positionMs: Long) {
        mutate { data ->
            data.copy(
                lastQueue = queue.take(QUEUE_LIMIT),
                lastIndex = index,
                lastPositionMs = positionMs
            )
        }
    }

    /** 推荐种子：全部歌单歌曲 + 最近播放按播放次数降序前 50，按 key 去重。 */
    fun tasteSeeds(): List<Song> {
        val data = _data.value
        val fromPlaylists = data.playlists.flatMap { it.songs }
        val recentSorted = data.recent
            .sortedByDescending { data.playCount[it.key] ?: 0 }
            .take(50)
        return (fromPlaylists + recentSorted).distinctBy { it.key }
    }

    fun toggleLike(song: Song): Boolean {
        val liked = isLiked(song)
        if (liked) {
            removeFromPlaylist(LIKED_ID, listOf(song.key))
        } else {
            addToPlaylist(LIKED_ID, listOf(song))
        }
        return !liked
    }

    companion object {
        const val LIKED_ID = "liked"

        private const val SAVE_DEBOUNCE_MS = 600L
        private const val RECENT_LIMIT = 300
        private const val QUEUE_LIMIT = 500

        // ---- 跨批次桥（还原保真）：原字节码 public static synthetic 桥，Kotlin 化时被内联进实例方法而丢失。
        // 纯状态变换：入参末尾携带当前 LibraryData，返回变换后的新状态，供合成 lambda 分派器
        // d.kt / h.kt / b.kt 以 LibraryRepo.x(...) 静态调用；不触碰实例 _data/落盘。
        // 签名与 smali 描述符逐字一致，@JvmStatic 生成外层类静态方法。

        /**
         * 桥 a(LibraryData):LibraryData → clearRecent$lambda$22（清空最近播放）。
         * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L207-L215（static synthetic 桥 →
         *      clearRecent$lambda$22 L797-L831）；调用点 d.kt:30 `LibraryRepo.a(obj as LibraryData)`。
         * 语义：recent 置空列表（smali 中 LibraryData.copy$default mask=0xfd，仅 recent 位显式取
         *      `Lp3/v;->n` 空表单例，其余字段走默认）。
         */
        @JvmStatic
        fun a(data: LibraryData): LibraryData = data.copy(recent = emptyList())

        /**
         * 桥 f(J,LibraryData):LibraryData → addListen$lambda$23（累加听歌时长）。
         * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L1111-L1119（static synthetic 桥 →
         *      addListen$lambda$23 L348-L386）；调用点 h.kt:38 `LibraryRepo.f(o, obj as LibraryData)`，o 为 long 增量。
         * 参数顺序 (ms, data)（smali 描述符 `(JLibraryData)`，J 占 p0/p1，data 为 p2）。
         * 语义：listenMs = 原 listenMs + ms（smali `add-long v5, v2, p0`，mask=0xf7 仅 listenMs 显式）。
         */
        @JvmStatic
        fun f(ms: Long, data: LibraryData): LibraryData =
            data.copy(listenMs = data.listenMs + ms)

        /**
         * 桥 j(String,String,String,LibraryData):LibraryData → renamePlaylist$lambda$9（重命名歌单）。
         * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L1151-L1159（static synthetic 桥 →
         *      renamePlaylist$lambda$9 L1467-L1574）；调用点 b.kt:38 `LibraryRepo.j(o, p, q, obj as LibraryData)`。
         * 参数顺序 (id, name, desc, data)。语义：playlists 中 id 命中的歌单 copy(name=name, desc=desc)，
         * 其余歌单与 LibraryData 其他字段不变（UserPlaylist.copy mask=0x79 仅 name/desc 显式；
         * 外层 LibraryData.copy mask=0xfe 仅 playlists 显式）。
         */
        @JvmStatic
        fun j(id: String, name: String, desc: String, data: LibraryData): LibraryData {
            val updatedPlaylists = data.playlists.map { playlist ->
                if (playlist.id == id) playlist.copy(name = name, desc = desc) else playlist
            }
            return data.copy(playlists = updatedPlaylists)
        }

        /**
         * 桥 d(String,List,LibraryData):LibraryData → removeFromPlaylist$lambda$19（从歌单移除歌曲）。
         * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L1012-L1020（static synthetic d，
         *      方法体 invoke-static {p1,p0,p2} → removeFromPlaylist$lambda$19(List,String,LibraryData)，
         *      外部描述符参数序为 (id, keys, data)，lambda 内部重排为 (keys, id, data)）；
         *      调用点 g.kt:34 `LibraryRepo.d(o, p, obj as LibraryData)`（g.smali :pswitch_10 L80）。
         * 语义（removeFromPlaylist$lambda$19 L1305-L1465）：L1314 `p3/n.D0(keys)` 建 keySet；
         *      遍历 playlists，id 命中者 L1395 `keySet.contains(song.key)` 取反保留未命中歌曲，
         *      UserPlaylist.copy$default mask=0x6f 仅 songs 显式（L1408）；外层 LibraryData.copy$default
         *      mask=0xfe 仅 playlists 显式（L1436）。与实例方法 [removeFromPlaylist] 同语义；
         *      本桥为纯状态变换（入参携带 data、返回新 data），不触碰实例 _data/落盘，与 a/f/j 桥一致。
         */
        @JvmStatic
        fun d(id: String, keys: List<*>, data: LibraryData): LibraryData {
            val keySet = keys.filterIsInstance<String>().toHashSet()
            val updatedPlaylists = data.playlists.map { playlist ->
                if (playlist.id == id) {
                    playlist.copy(songs = playlist.songs.filterNot { it.key in keySet })
                } else {
                    playlist
                }
            }
            return data.copy(playlists = updatedPlaylists)
        }

        /**
         * 桥 i(String,List,LibraryData):LibraryData → addToPlaylist$lambda$16（向歌单追加歌曲）。
         * 依据：_smali/com/liuli/music/data/LibraryRepo.smali:L1141-L1149（static synthetic i，
         *      方法体 invoke-static {p0,p1,p2} → addToPlaylist$lambda$16(String,List,LibraryData)，
         *      参数序 (id, songs, data) 与 lambda 一致）；调用点 g.kt:35
         *      `LibraryRepo.i(o, p, obj as LibraryData)`（g.smali default 分支 L67）。
         * 语义（addToPlaylist$lambda$16 L531-L775）：命中歌单先收集现有 songs 的 key（L588-L626）；
         *      入参 songs 过滤掉已存在 key（L634-L668），再按 key 去重保序（L670-L711）；
         *      L718 `p3/n.x0(fresh, existing)` 将新歌曲前置拼到原 songs 之前；
         *      UserPlaylist.copy$default mask=0x6f 仅 songs 显式（L734），外层 LibraryData.copy$default
         *      mask=0xfe 仅 playlists 显式（L764）。与实例方法 [addToPlaylist] 同语义；
         *      本桥为纯状态变换，不触碰实例 _data/落盘，与 a/f/j 桥一致。
         */
        @JvmStatic
        fun i(id: String, songs: List<*>, data: LibraryData): LibraryData {
            val updatedPlaylists = data.playlists.map { playlist ->
                if (playlist.id == id) {
                    val existingKeys = playlist.songs.map { it.key }.toHashSet()
                    val fresh = songs.filterIsInstance<Song>()
                        .filterNot { it.key in existingKeys }
                        .distinctBy { it.key }
                    playlist.copy(songs = fresh + playlist.songs)
                } else {
                    playlist
                }
            }
            return data.copy(playlists = updatedPlaylists)
        }
    }
}
