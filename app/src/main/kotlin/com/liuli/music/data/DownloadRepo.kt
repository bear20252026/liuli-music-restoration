/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】下载队列：任务调度、进度、落盘与状态恢复
 * 【判断依据】界面文案 "琉璃音乐" "/琉璃音乐" "无法在音乐目录创建文件"
 * 【原始类名】com.liuli.music.data.DownloadRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.ContentResolver
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import a4.ShareCardBuilder
import com.liuli.music.data.source.SourceManager
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.OutputStream
import java.util.Locale
import java.util.UUID
import java.util.concurrent.CancellationException
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlin.coroutines.coroutineContext
import kotlin.jvm.JvmStatic
import okhttp3.OkHttpClient
import okhttp3.Request

/**
 * 下载队列仓储。任务经 [start] 放入协程，由信号量限流（原 `V3/h(2, 0)`，Semaphore），
 * 协程体由原 `DownloadRepo$start$1` 内联：acquire → [run] → release + 移除 job。
 * 核心下载执行 [run] 的 suspend 状态机已按 `DownloadRepo.smali` L818-2108 逐 label 还原。
 */
class DownloadRepo(
    private val context: Context,
    // 原 e4.x = okhttp3.OkHttpClient（libs/e4/x.java：implements Cloneable, InterfaceC0693e=Call.Factory）；
    // run 中 client.a(Request)=newCall、i4/h.f()=execute（RealCall，smali L1147）。
    private val client: OkHttpClient,
    private val sources: SourceManager,
    private val library: LibraryRepo,
    private val settings: SettingsRepo,
    // 原 N3/InterfaceC0417w = kotlinx.coroutines.CoroutineScope（Java L14/L57；start 经 AbstractC0419y.s 启动协程）。
    private val scope: CoroutineScope
) {

    private val _tasks: MutableState<List<DownloadTask>> = mutableStateOf(emptyList())
    val tasks: State<List<DownloadTask>> = _tasks

    // 原 N3/Y = kotlinx.coroutines.Job；cancel 中 jobs.remove(id)?.c(null)（Java L405-408，smali cancel L2260-2345）。
    private val jobs: ConcurrentHashMap<String, Job> = ConcurrentHashMap()

    // 原 V3/e = kotlinx.coroutines.sync.Semaphore 接口、V3/h = 实现；构造 V3/h(permits=2, acquiredPermits=0)，
    // 初始可用许可 = 2 - 0 = 2（libs/V3/h.java 构造器 _availablePermits = i5 - i6）；
    // DownloadRepo$start$1 中 V3/h.a(continuation)=acquire 挂起、V3/h.c()=release（start$1 L230/L272）。
    private val semaphore: Semaphore = Semaphore(2, 0)

    /** 下载输出目标：uri + 输出流 + 成功收尾回调 + 失败中止回调。 */
    class Output(
        val uri: Uri,
        val stream: OutputStream,
        val finish: () -> Unit,
        val abort: () -> Unit
    )

    // ---- 文件 / MIME / 扩展名 ----

    private fun deleteFile(path: String) {
        try {
            val uri = Uri.parse(path)
            if (uri.scheme == "content") {
                context.contentResolver.delete(uri, null, null)
            } else {
                uri.path?.let { File(it).delete() }
            }
        } catch (t: Throwable) {
            // 原 e3.d.J(t) 吞异常
        }
    }

    private fun mimeOf(ext: String): String = when (ext) {
        "flac" -> "audio/flac"
        "wav" -> "audio/wav"
        "ogg" -> "audio/ogg"
        "m4a", "aac" -> "audio/mp4"
        else -> "audio/mpeg"
    }

    private fun openOutput(name: String, mime: String): Output {
        if (Build.VERSION.SDK_INT < 29) {
            val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_MUSIC), "琉璃音乐").apply { mkdirs() }
            val file = File(dir, name)
            val uri = Uri.fromFile(file)
            return Output(
                uri = uri,
                stream = FileOutputStream(file),
                // 原 new com.liuli.music.data.c(2)：c.a() 经 packed-switch case 2 →
                // DownloadRepo.a()（smali L138-146）→ openOutput$lambda$22()（smali L580-586），
                // 仅返回 Unit。API<29 直写应用私有目录，无 MediaStore is_pending 需清除，故 finish 为空操作。
                finish = { },
                abort = { file.delete() }
            )
        }
        val resolver: ContentResolver = context.contentResolver
        val values = ContentValues().apply {
            put("_display_name", name)
            put("mime_type", mime)
            put("relative_path", Environment.DIRECTORY_MUSIC + "/琉璃音乐")
            put("is_pending", 1)
        }
        val uri = resolver.insert(MediaStore.Audio.Media.getContentUri("external_primary"), values)
            ?: throw IOException("无法在音乐目录创建文件")
        val stream = resolver.openOutputStream(uri) ?: throw IOException("无法写入文件")
        // 原 finish 字段为 B3.a，实参 new a4.v(resolver, 3, uri)（即 a4.ShareCardBuilder，
        // 见 DownloadRepo.smali openOutput L444-L458；其 a() 在 mode 3 调 openOutput$lambda$18
        // 执行 resolver.update(is_pending=0)，smali L531-L555）。桩剥离了 implements B3.a，
        // 这里用 Kotlin lambda 包一层 invoke，行为等价（构造仅存字段，动作在 a()）。
        val finishAction = ShareCardBuilder(resolver, 3, uri)
        return Output(
            uri = uri,
            stream = stream,
            finish = { finishAction.a() },
            abort = {
                try {
                    resolver.delete(uri, null, null)
                } catch (t: Throwable) {
                    // 原 openOutput$lambda$20：删除失败静默（smali L557-578）
                }
            }
        )
    }

    /**
     * 推断下载文件扩展名：优先 Content-Type，其次文件名，再次 URL 后缀，最后回退音质默认扩展名。
     * 注：jadx 对 Content-Type 嵌套分支的还原存在 `str6 = str7` 覆盖，这里按明显的优先级链还原。
     */
    private fun pickExt(guessName: String?, contentType: String?, url: String, quality: Quality): String {
        val ct = contentType?.lowercase(Locale.ROOT) ?: ""
        val fromContentType = when {
            ct.contains("flac") -> "flac"
            ct.contains("mpeg") || ct.contains("mp3") -> "mp3"
            ct.contains("mp4") || ct.contains("m4a") || ct.contains("aac") -> "m4a"
            ct.contains("ogg") -> "ogg"
            ct.contains("wav") -> "wav"
            else -> null
        }
        val known = setOf("mp3", "flac", "m4a", "ogg", "wav", "ape", "aac")
        if (fromContentType != null) return fromContentType
        if (guessName != null) {
            val lower = guessName.lowercase(Locale.ROOT)
            if (lower in known) return lower
        }
        val urlExt = url.substringBefore('?').substringAfterLast('.', "").lowercase(Locale.ROOT)
        return if (urlExt in known) urlExt else quality.defaultExt
    }

    private fun sanitize(name: String): String =
        Regex("[\\\\/:*?\"<>|]").replace(name, "_").take(120)

    // ---- 任务状态 ----

    private fun set(task: DownloadTask) {
        _tasks.value = _tasks.value.map { if (it.id == task.id) task else it }
    }

    /** 原 `DownloadRepo$start$1.invokeSuspend` 内联：信号量限流执行，结束后释放并移除 job。 */
    private fun start(task: DownloadTask) {
        jobs[task.id] = scope.launch {
            semaphore.acquire()
            try {
                run(task)
            } finally {
                semaphore.release()
                jobs.remove(task.id)
            }
        }
    }

    fun cancel(id: String) {
        jobs.remove(id)?.cancel()
        _tasks.value = _tasks.value.filterNot { it.id == id }
    }

    fun clearFinished() {
        _tasks.value = _tasks.value.filter {
            it.state == DlState.QUEUED || it.state == DlState.RUNNING
        }
    }

    fun delete(item: DownloadedSong) {
        deleteFile(item.uri)
        library.removeDownload(item.song.key)
    }

    fun enqueue(songs: List<Song>, quality: Quality): Int {
        val activeKeys = _tasks.value
            .filter { it.state == DlState.QUEUED || it.state == DlState.RUNNING }
            .map { it.song.key }
            .toHashSet()
        var count = 0
        for (song in songs) {
            val existing = library.download(song.key)
            if ((existing == null || existing.quality.rank < quality.rank) && song.key !in activeKeys) {
                val task = DownloadTask(
                    id = UUID.randomUUID().toString(),
                    song = song,
                    quality = quality,
                    state = DlState.QUEUED,
                    progress = 0f
                )
                _tasks.value = _tasks.value + task
                start(task)
                count++
            }
        }
        return count
    }

    fun retry(id: String) {
        val task = _tasks.value.firstOrNull { it.id == id } ?: return
        val reset = task.copy(state = DlState.QUEUED, progress = 0f, error = null)
        set(reset)
        sources.invalidate(task.song)
        start(reset)
    }

    /**
     * 下载执行主流程（原 `DownloadRepo.run`，suspend 状态机，smali 1052 条指令）。
     *
     * 状态机分段（依据：_smali/com/liuli/music/data/DownloadRepo.smali:L818-2108；
     * 续体 `DownloadRepo$run$1.smali`，字段 label + L$0..L$8 保存现场）：
     *  - label 0（:cond_7c，smali L972）：任务 copy 为 RUNNING（copy$default 位掩码 0x77，仅 state 显式）并 [set]；
     *    调用 [SourceManager.resolve] 解析播放地址后挂起（smali L1034）。
     *  - label 1（:cond_64，smali L941）：resolve 恢复（:goto_c2 L1053）；校验试听/空地址，构造 OkHttp 请求
     *    （e4.z：e(url)/c(k,v)/a()，B站补 `Range: bytes=0-`，smali L1100-1145），client.a(request).f() 同步执行
     *    （smali L1147），校验 response.f()（L1158）与 body（L1164）；pickExt（L1186）→ 文件名 → 删旧文件
     *    （L1252）→ openOutput（L1282）；64KB 缓冲流式写盘（read L1333 / write L1346），每 250ms 且 total>0 节流
     *    上报 progress（L1363 起）；EOF 后 closeFinally 关流（L1466/L1471）并 output.finish()（L1473）；
     *    按 settings.downloadLyric 决定是否调用 [SourceManager.lyric]（smali L1537）后挂起。
     *  - label 2（:cond_5c，smali L932）：lyric 恢复（:goto_284 L1566），歌词异常经 e3.d.J 吞为 null（:goto_2b4 L1655）；
     *    :goto_2d2（L1710）做 flac 音质兜底、组装 [DownloadedSong]（L1808）并 library.addDownload（L1810），
     *    任务 copy 为 DONE、progress=1f、result="音质 · 扩展名 · NMB"（L1818-1883）后 [set]。
     *  - 异常统一汇入 :goto_3e4（smali L2044）：先 output.abort() 删半成品（L2051）；
     *    CancellationException 直接重抛（:cond_41b L2106），其余 copy 为 FAILED、error=message ?: "未知错误"
     *    （L2058-2094）后正常返回（:goto_418 L2101）。
     *
     * 依据：_smali/com/liuli/music/data/DownloadRepo.smali:L818-2108
     */
    private suspend fun run(task: DownloadTask) {
        // label 0：置 RUNNING（copy$default 位掩码 0x77，仅 state 显式），set 刷新 UI。
        var current = task.copy(state = DlState.RUNNING)
        set(current)

        // output 在 openOutput 成功后赋值；失败终端据此 abort 半成品。
        var output: Output? = null
        try {
            // label 0 → resolve 挂起；label 1 恢复。
            val resolved = sources.resolve(task.song, task.quality)
                ?: throw IOException("没有可下载的地址（可能是 VIP 专享或无版权）")
            if (resolved.trial) {
                throw IOException("该歌曲只提供试听片段，无法下载完整版")
            }

            // 构造请求：url + 解析头；B站源补 Range: bytes=0-（smali L1100-1145）。
            // e4.z = okhttp3.Request.Builder；e(String)=url、c(String,String)=addHeader、a()=build()。
            val request = Request.Builder().apply {
                url(resolved.url)
                resolved.headers.forEach { (key, value) -> addHeader(key, value) }
                if (resolved.from == Source.BILIBILI) {
                    addHeader("Range", "bytes=0-")
                }
            }.build()
            // e4.x.a(Request)=newCall；i4/h.f()=execute()；e4.D=Response（smali L1147）。
            val response = client.newCall(request).execute()

            // 响应校验（smali L1158-1164）：f()=isSuccessful(200..299)，q=code，t=body。
            if (!response.isSuccessful) {
                throw IOException("下载失败 HTTP ${response.code}")
            }
            val body = response.body ?: throw IOException("空响应")

            // 扩展名：ResolvedUrl.ext → Content-Type 响应头 → url → 音质默认（smali L1170-1186）。
            val ext = pickExt(
                resolved.ext,
                response.header("Content-Type"),
                resolved.url,
                resolved.quality
            )

            // 文件名：歌手 - 标题，清洗后追加扩展名（smali L1188-1224）。
            val baseName = sanitize("${task.song.artist} - ${task.song.title}")
            val fileName = "$baseName.$ext"

            // 已存在同 key 下载记录：先删除旧文件（smali L1238-1258）。
            library.download(task.song.key)?.let { existing ->
                deleteFile(existing.uri)
            }

            // 打开输出目标（MediaStore 或 API<29 直写），smali L1276-1282。
            output = openOutput(fileName, mimeOf(ext))
            val target = output

            // 流式下载（smali L1284-1456）：body.c()=contentLength，body.i()=source，r4.j.R()=InputStream。
            val total = body.contentLength()
            val outputStream = target.stream
            val input = body.source().inputStream()
            val buffer = ByteArray(0x10000) // 64KB
            var written = 0L
            var lastProgressTick = 0L
            try {
                while (true) {
                    // N3.y.h 已裁定为 CoroutineContext.ensureActive()（证据 _smali/N3/y.smali:L887-918：context[Job] 为 null 直接返回；job.b()=isActive 为 true 则返回；否则 throw job.C()=getCancellationException()）。
                    coroutineContext.ensureActive()
                    val read = input.read(buffer)
                    if (read < 0) break
                    outputStream.write(buffer, 0, read)
                    written += read
                    val now = System.currentTimeMillis()
                    // 每 250ms（0xfa）且 contentLength>0 才上报进度（smali L1363-1420）。
                    if (now - lastProgressTick > 250L && total > 0L) {
                        lastProgressTick = now
                        val progress = written.toFloat() / total.toFloat()
                        current = current.copy(progress = progress)
                        set(current)
                    }
                }
            } finally {
                // e4.l.s(closeable, null) = Closeable.closeFinally（smali L1466/L1471），这里等价 close。
                input.close()
                outputStream.close()
            }

            // 写盘成功收尾：MediaStore 置 is_pending=0；API<29 为空操作（smali L1473）。
            target.finish()

            // 歌词（可选）：settings.downloadLyric 为真才拉取；歌词异常被吞为 null（smali L1480-1695）。
            var lyric: LyricText? = null
            if (settings.getValue().downloadLyric) {
                lyric = try {
                    sources.lyric(task.song)
                } catch (t: Throwable) {
                    null
                }
            }

            // flac 且解析音质低于无损档时，落库音质兜底为 LOSSLESS（smali L1710-1745）。
            val finalQuality = if (ext == "flac" && resolved.quality.rank < Quality.LOSSLESS.rank) {
                Quality.LOSSLESS
            } else {
                resolved.quality
            }

            // 组装并写入下载记录（smali L1746-1810）：song/uri/quality/ext/size/time/lrc/tlrc。
            val downloaded = DownloadedSong(
                song = task.song,
                uri = target.uri.toString(),
                quality = finalQuality,
                ext = ext,
                size = written,
                time = System.currentTimeMillis(),
                lyric = lyric?.lrc,
                tlyric = lyric?.tlrc
            )
            library.addDownload(downloaded)

            // 任务置 DONE：progress=1f，result="音质 · 扩展名大写 · NMB"（smali L1812-1883）。
            val sizeMb = written / 1024L / 1024L
            val resultText = "${finalQuality.label} · ${ext.uppercase(Locale.ROOT)} · ${sizeMb}MB"
            current = current.copy(state = DlState.DONE, progress = 1f, result = resultText)
            set(current)
        } catch (c: CancellationException) {
            // 取消：先 abort 删半成品，再重抛（smali :goto_3e4 L2044 → :cond_41b L2106）。
            output?.abort()
            throw c
        } catch (t: Throwable) {
            // 失败终端（smali :goto_3e4 L2044）：abort 半成品，任务置 FAILED，error=message ?: "未知错误"。
            output?.abort()
            current = current.copy(
                state = DlState.FAILED,
                error = t.message ?: "未知错误"
            )
            set(current)
        }
    }

    companion object {
        /**
         * 原 public static synthetic b(DownloadRepo, ContentResolver, Uri): o3.z
         * （DownloadRepo.smali L174-L182），桥转 openOutput$lambda$20（smali L557-L578）：
         * try { resolver.delete(uri, null, null) } catch (t) { e3.d.J(t) }，返回 o3.z.a（W2 裁定 ≡ Unit）。
         * data/f.kt 分派器 case0 经此调用；同一删除逻辑在 openOutput 的 abort lambda 中已内联。
         */
        @JvmStatic
        fun b(repo: DownloadRepo, resolver: ContentResolver, uri: Uri): Any? {
            try {
                resolver.delete(uri, null, null)
            } catch (t: Throwable) {
                // 原 e3.d.J(t) 记录异常后静默（smali L568-L572）；删除失败不影响中止流程。
            }
            return Unit
        }
    }
}
