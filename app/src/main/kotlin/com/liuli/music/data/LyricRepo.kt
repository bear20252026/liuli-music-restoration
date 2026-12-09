/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌词加载仓储：优先本地下载歌词，否则走音源聚合，LRC 解析后写入 State
 * 【判断依据】LyricState、LrcParser、SourceManager.lyric、LibraryRepo.download
 * 【原始类名】com.liuli.music.data.LyricRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import com.liuli.music.data.source.SourceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * 歌词仓储。[load] 会取消上一次加载任务，按歌曲 key 去重；
 * 加载协程体由原 `LyricRepo$load$1` 状态机内联而来。
 *
 * 依据：_smali/com/liuli/music/data/LyricRepo.smali:L37-L91（构造器）、L133-L291（`load`）；
 * _smali/com/liuli/music/data/LyricRepo$load$1.smali:L140-L345（加载协程体）。
 */
class LyricRepo(
    private val sources: SourceManager,
    private val library: LibraryRepo,
    /**
     * 协程作用域。原类型 CoroutineScope（混淆 `N3/InterfaceC0417w`，smali 名 `N3/w`）仅声明 `o(): Ls3/i;`
     * （`s3/i` 即 CoroutineContext），对应 `kotlinx.coroutines.CoroutineScope`；
     * [load] 经 `CoroutineScope.launch`（原 `N3/AbstractC0419y.s(scope, ...)`）启动加载协程。
     * 依据：_smali/com/liuli/music/data/LyricRepo.smali:L23（字段）、L37-L91（构造器描述符 `(SourceManager;LibraryRepo;LN3/w;)`）；
     * _smali/N3/w.smali:L7；调用点 app/src/main/java/com/liuli/music/App.java:L69。
     */
    private val scope: CoroutineScope
) {

    private val _state: MutableState<LyricState> = mutableStateOf(LyricState())
    val state: State<LyricState> = _state

    /**
     * 当前歌词加载任务。原类型 Job（混淆 `N3/Y`，`implements Ls3/g;`，即 CoroutineContext.Element），
     * `c(CancellationException)` 对应 `Job.cancel`，对应 `kotlinx.coroutines.Job`。
     * 依据：_smali/com/liuli/music/data/LyricRepo.smali:L19（字段 `job:LN3/Y;`）、
     * L133-L291（`load` 内 `job.c(null)` 取消旧任务、`AbstractC0419y.s` 赋值新 Job）；
     * _smali/N3/Y.smali:L29（`c`=cancel）。
     */
    private var job: Job? = null

    /**
     * 加载歌词。`song == null` 时取消任务并清空 State；否则按 `song.key` 命中去重
     * （同 key、非 loading、已有 lines 则直接返回），随后取消旧任务、置 loading 态并在 [scope] 启动 [loadLyric]。
     * 依据：_smali/com/liuli/music/data/LyricRepo.smali:L133-L291
     * （null 分支 `job.c(null)` + `new LyricState(null,null,false,false,...)`；
     * 命中分支 `songKey==key && !loading && !lines.isEmpty()` 直接 return；
     * 否则 `job.c(null)`、置 `LyricState(key, emptyList, loading=true, plainText=false)`、`AbstractC0419y.s` launch）。
     */
    fun load(song: Song?) {
        if (song == null) {
            job?.cancel()
            job = null
            _state.value = LyricState()
            return
        }
        val current = _state.value
        if (current.songKey == song.key && !current.loading && current.lines.isNotEmpty()) {
            return
        }
        job?.cancel()
        _state.value = LyricState(song.key, emptyList(), loading = true, plainText = false)
        job = scope.launch {
            loadLyric(song)
        }
    }

    /**
     * 原 `LyricRepo$load$1.invokeSuspend` 内联：
     * 1. 优先取本地下载歌曲附带的歌词（lrc/tlyric）；
     * 2. 本地没有则调用音源聚合 [SourceManager.lyric]，异常时回退 null；
     * 3. 交给 [LrcParser.parse] 解析为逐行歌词与「纯文本」标记；
     * 4. 写回 [_state]。
     *
     * 依据：_smali/com/liuli/music/data/LyricRepo$load$1.smali:L140-L345
     * （`library.download(song.key)` → `DownloadedSong.getLyric()/getTlyric()` 构造 `LyricText`；
     * 否则 `sources.lyric(song, cont)`，catch 经 `e3.d.J` 落 `o3.l` 标记后归 null；
     * `LrcParser.INSTANCE.parse(lrc, tlrc)` 返回 `o3.j` Pair：`n`=行列表、`o`=Boolean 纯文本；
     * 最后 `new LyricState(song.key, lines, false, plainText)` 写回 `_state`）。
     */
    private suspend fun loadLyric(song: Song) {
        val downloaded = library.download(song.key)
        var text: LyricText? =
            if (downloaded?.lyric != null) LyricText(downloaded.lyric!!, downloaded.tlyric) else null

        if (text == null) {
            text = try {
                sources.lyric(song)
            } catch (t: Throwable) {
                null
            }
        }

        // LrcParser.parse 返回 kotlin.Pair<List<LyricLine>, Boolean>（原 o3/j：first=行列表，second=是否纯文本）
        val parsed = LrcParser.parse(text?.lrc, text?.tlrc)
        @Suppress("UNCHECKED_CAST")
        val lines: List<LyricLine> = parsed.first as? List<LyricLine> ?: emptyList()
        val plainText: Boolean = parsed.second as? Boolean ?: false

        _state.value = LyricState(song.key, lines, loading = false, plainText = plainText)
    }
}
