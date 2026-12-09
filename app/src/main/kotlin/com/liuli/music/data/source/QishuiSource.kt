/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】汽水音乐音源（无公开播放接口，播放时匹配同名歌曲）
 * 【判断依据】界面文案 "汽水音乐歌单" "汽水音乐分享页解析失败，请确认链接是“分享歌单”复制出来的"
 * 【原始类名】com.liuli.music.data.source.QishuiSource
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import com.liuli.music.data.Http
import com.liuli.music.data.ImportedPlaylist
import com.liuli.music.data.LyricText
import com.liuli.music.data.OriginTag
import com.liuli.music.data.Quality
import com.liuli.music.data.ResolvedUrl
import com.liuli.music.data.SearchPage
import com.liuli.music.data.Song
import com.liuli.music.data.Source
import com.liuli.music.data.a
import com.liuli.music.data.l
import com.liuli.music.data.o
import com.liuli.music.data.parseJson
import com.liuli.music.data.s
import com.liuli.music.data.walkObjects
import kotlin.jvm.functions.Function1
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * 汽水音乐音源（原 `QishuiSource`，实现 [MusicSource]）。
 *
 * 由 `QishuiSource$playlist$1` 状态机与 `parseSharePage$lambda$1` 合成 lambda 还原
 * （访问器函数已补出为成员函数，供 b.kt 分支 0 与本类 parseSharePage 共用同一实现）：
 * 歌单分享页经 `http.resolvePage` 抓 HTML，`extractRouterData` 抽取 `_ROUTER_DATA` /
 * `__INITIAL_STATE__` 脚本块，`walkObjects` 遍历 JSON 收集歌曲与歌单标题/封面。
 * 本平台无公开播放/歌词/搜索接口：`resolveUrl`/`lyric` 返回 null，`search` 返回空页。
 *
 * 混淆库类型 `b4.m/b4.x/b4.C/b4.e` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `p3.AbstractC1306n.n0` 为混淆集合取首元素工具，按原 FQN 保留。
 */
class QishuiSource(private val http: Http) : MusicSource {

    override val source: Source = Source.QISHUI

    override fun owns(url: String): Boolean =
        url.contains("qishui") || url.contains("music.douyin.com")

    override fun extractPlaylistId(url: String, html: String): String? {
        Text.firstRegex(url, "playlist_id=(\\d+)")?.let { return it }
        if (parseSharePage(html) != null) return url
        return null
    }

    /** 封面 URL 归一化（原私有 `coverOf`）：取 urls 首项，非图片后缀时拼 `~c5_375x375.jpg` 裁剪参数。 */
    private fun coverOf(x: JsonObject?): String? {
        if (x == null) return null
        val urls = a(x, "urls") ?: return null
        val first = p3.AbstractC1306n.n0(urls) as? JsonPrimitive ?: return null
        val url = first.content
        val uri = s(x, "uri")
        return if (uri == null || url.endsWith(".jpg") || url.endsWith(".png") || url.endsWith(".webp")) {
            url
        } else {
            url + uri + "~c5_375x375.jpg"
        }
    }

    /**
     * 从分享页 HTML 中抽取路由数据脚本块（原私有 `extractRouterData`）。
     * 依次匹配 `_ROUTER_DATA = ` / `_ROUTER_DATA=` / `__INITIAL_STATE__ = ` / `__INITIAL_STATE__=`，
     * 截取到 `</script>` 之间的内容并按 `;` 截断。
     */
    private fun extractRouterData(html: String): String? {
        val markers = listOf(
            "_ROUTER_DATA = ",
            "_ROUTER_DATA=",
            "__INITIAL_STATE__ = ",
            "__INITIAL_STATE__=",
        )
        val marker = markers.firstOrNull { html.contains(it) } ?: return null
        val start = marker.length + html.indexOf(marker)
        val end = html.indexOf("</script>", start)
        if (end <= 0) return null
        val substring = html.substring(start, end)
        // 原字节码 K3.o.O0(K3.o.N0(substring), ';')：N0=trim，O0=trimEnd(vararg chars)（从末尾剥离 ';'），
        // 并非 substringBefore（后者在首个 ';' 处截断）。
        // 依据：_smali/com/liuli/music/data/source/QishuiSource.smali extractRouterData L263-L281
        // （N0 后 new char[1]={0x3b} 调 O0）；libs/K3/o.java O0=L195-L227（末尾逐字符匹配剥离）、N0=L174-L193(trim)；
        // Java 反编译 QishuiSource.java L96。
        return substring.trim().trimEnd(';')
    }

    /** 把路由 JSON 中的单个歌曲对象转为 [Song]（原私有 `toSong`）。 */
    private fun toSong(x: JsonObject): Song? {
        val artists = a(x, "artists") ?: return null
        val name = s(x, "name") ?: return null
        val id = s(x, "id") ?: return null
        if (!x.containsKey("duration") && !x.containsKey("album")) return null
        val artistNames = mutableListOf<String>()
        for (artist in artists) {
            val artistName = (artist as? JsonObject)?.let { s(it, "name") }
            if (artistName != null) artistNames.add(artistName)
        }
        if (artistNames.isEmpty()) return null
        val album = o(x, "album")
        var durationMs = l(x, "duration") ?: 0L
        val title = Text.clean(name)
        val artistJoin = artistNames.joinToString("/")
        val albumName = album?.let { s(it, "name") } ?: ""
        if (durationMs in 1L until 10001L) durationMs *= 1000L
        return Song(
            source = Source.QISHUI,
            id = id,
            title = title,
            artist = artistJoin,
            album = albumName,
            durationMs = durationMs,
            coverUrl = coverOf(album?.let { o(it, "url_cover") }),
            extra = emptyMap(),
            origin = OriginTag.guess(name),
            vip = false,
        )
    }

    /**
     * 分享页 JSON 遍历访问器（原合成静态 lambda `QishuiSource.parseSharePage$lambda$1`；
     * smali 字节码名 `QishuiSource.a` 是其 public synthetic 桥，见 QishuiSource.smali L38-L46）。
     *
     * 真实语义（按 smali 逐个 put/取值还原；**不是**「遍历 map 生成 Pair」，也不是「从 LinkedHashMap
     * 按 key/位置回填结构」）：[walkObjects] 每访问一个 JSON 对象元素 [element] 回调本函数——
     * 1. 先经 [toSong] 转成 [Song]；非空则 `songs.putIfAbsent(song.id, song)` 按 id 去重写入；
     * 2. 否则仅当标题持有器 [titleHolder] 字段仍为空、元素含非空 `title` 且含 `cover_url`/`url_cover`
     *    键时，把 `title` 写入 [titleHolder].value（smali 原字段 `n`），并优先取 `url_cover`（为空再回退 `cover_url`）经
     *    [coverOf] 归一化后写入封面持有器 [coverHolder].value（smali 原字段 `n`）。
     * 两个 [Ref] 是单字段可变持有器（替代原混淆单字段持有器；smali `LC3/w;->n:Ljava/lang/Object;`，public 字段），
     * 对应 Java 反编译 `parseSharePage` 里 jadx 类型推断失败、显示为 `Object` 的 `obj`/`obj2`。
     *
     * 依据：_smali/com/liuli/music/data/source/QishuiSource.smali:L299-L378（方法体：
     * L303-L304 非空校验、L306-L308 toSong、L312-L316 getId+putIfAbsent、L321-L323 标题持有器空判断、
     * L325-L347 title 非空与 cover_url/url_cover 键判断、L350-L354 写 titleHolder 字段 n（现 Ref.value）、
     * L356-L362 url_cover→cover_url 回退、L367-L371 coverOf 写 coverHolder 字段 n（现 Ref.value）、L375-L377 返回 Unit）；
     * Java 源 app/src/main/java/com/liuli/music/data/source/QishuiSource.java:L104-L118；
     * 调用点 _smali/com/liuli/music/data/source/b.smali:L597-L622（:pswitch_227，
     * invoke-static {v3,v4,v5,v1,v2}, QishuiSource;->a(QishuiSource,LinkedHashMap,LC3/w;,LC3/w;,b4.x):o3.z）。
     */
    internal fun `parseSharePage$lambda$1`(
        songs: LinkedHashMap<String, Song>,
        titleHolder: Ref<String?>,
        coverHolder: Ref<String?>,
        element: JsonObject,
    ) {
        val song = toSong(element)
        if (song != null) {
            songs.putIfAbsent(song.id, song)
            return
        }
        // smali L321-L323：titleHolder.value 非空则跳过整个标题/封面回填分支（对应 Java else-if 首条件）。
        if (titleHolder.value != null) return
        val title = s(element, "title") ?: return
        // smali L333-L347：has("cover_url") || has("url_cover")；has 即 JsonObject.containsKey
        // （QishuiSource.smali L289-L297，Java QishuiSource.java L99-L101）。
        if (!element.containsKey("cover_url") && !element.containsKey("url_cover")) return
        // smali L350-L354：标题写入 titleHolder.value。
        titleHolder.value = title
        // smali L356-L362：优先 url_cover，为空再取 cover_url。
        var coverObj = o(element, "url_cover")
        if (coverObj == null) {
            coverObj = o(element, "cover_url")
        }
        // smali L367-L371：coverOf 结果写入 coverHolder.value。
        coverHolder.value = coverOf(coverObj)
    }

    /**
     * 解析汽水音乐分享页（原 `parseSharePage`，普通同步方法）。
     * 遍历路由 JSON 收集歌曲（按 id 去重），并在遇到带 cover_url/url_cover 的 title 对象时记录歌单标题/封面。
     */
    fun parseSharePage(html: String): ImportedPlaylist? {
        val router = extractRouterData(html) ?: return null
        val json = try {
            parseJson(router)
        } catch (t: Throwable) {
            null
        } ?: return null
        val songs = LinkedHashMap<String, Song>()
        // 原 `new b(this, linkedHashMap, obj, obj2, 0)`：obj/obj2 即两个单字段持有器（现 Ref<String?>）
        // （QishuiSource.smali L786-L792 两次 new-instance LC3/w; 后 invoke-direct Object.<init>，
        //  构造 b 于 L794/L808，walkObjects 调用在 L810），分别承载歌单标题（q）与封面（r）。
        val titleHolder = Ref<String?>(null)
        val coverHolder = Ref<String?>(null)
        // 访问器逻辑统一收敛到 parseSharePage$lambda$1：本方法与 b.kt 分支 0 共用同一函数，不保留重复内联副本。
        // 原字节码此处为 new b(this, linkedHashMap, obj, obj2, 0) 访问器对象（实现 Function1）；
        // JsonKt.walkObjects 形参为 kotlin.jvm.functions.Function1，故显式匿名对象承接，等价于原 b 实例。
        walkObjects(json, object : Function1<JsonElement, Unit> {
            override fun invoke(element: JsonElement) {
                val obj = element as? JsonObject
                if (obj != null) {
                    `parseSharePage$lambda$1`(songs, titleHolder, coverHolder, obj)
                }
            }
        })
        if (songs.isEmpty()) return null
        var finalTitle = titleHolder.value
        if (finalTitle == null) {
            val htmlTitle = Text.firstRegex(html, "<title>(.*?)</title>")
            finalTitle = htmlTitle?.let { Text.clean(it) } ?: "汽水音乐歌单"
        }
        val cover = coverHolder.value
        return ImportedPlaylist(finalTitle, cover, ArrayList(songs.values), Source.QISHUI)
    }

    override suspend fun playlist(id: String): ImportedPlaylist {
        var url = id
        if (!url.startsWith("http")) {
            url = "https://music.douyin.com/qishui/share/playlist?playlist_id=$url"
        }
        // resolvePage 返回 Pair<最终URL, HTML>，解析分享页只用 second（HTML）。
        val html = http.resolvePage(url).second
        val imported = parseSharePage(html)
        if (imported != null) return imported
        throw IllegalStateException("汽水音乐分享页解析失败，请确认链接是“分享歌单”复制出来的")
    }

    override suspend fun cover(song: Song): String? = song.coverUrl

    override suspend fun lyric(song: Song): LyricText? = null

    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? = null

    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage =
        SearchPage(emptyList(), 0, page, false)
}
