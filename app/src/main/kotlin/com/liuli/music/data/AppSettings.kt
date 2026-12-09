/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】全局设置模型（主题、音源开关、播放器样式等），持久化到 DataStore/SP
 * 【判断依据】界面文案 "琉璃听众" "把喜欢的歌，都藏进琉璃里。"
 * 【原始类名】com.liuli.music.data.AppSettings
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 全局设置聚合模型（原 `AppSettings`，`@Serializable` 即原 `@W3/e` 注解）。共 42 个字段。
 *
 * 描述符来源：`_smali/com/liuli/music/data/AppSettings$$serializer.smali`
 * - `<clinit>` L39-L233：42 次 `La4/U;->m("字段名", true)`，首字段 playQuality 在 L60-L64、
 *   末字段 playerShortcuts 在 L226-L228，顺序与本类属性声明逐一对应；全部 `true`（可选/有默认，
 *   `libs/a4/U.java` L265-L272）。
 * - `childSerializers()` L245-L470：返回 42 元素数组，基本类型分别用 kotlinx.serialization 内置序列化器
 *   （Boolean 原 `a4/f`，`libs/a4/C0486f.java`；Int 原 `a4/F`、Long 原 `a4/L`、Float 原 `a4/z`/`a4/C0505z`、String 原 `a4/f0`）；枚举/对象用各自序列化器
 *   （Quality/RepeatMode/PlayerStyle/ThemeMode/UiPreset/AppIconPack/UiLayout，其中 UiLayout 在 L413-L417），
 *   集合用 ListSerializer（原 `a4/C0483c`）/MapSerializer（原 `a4/H`）。idx36 `avatarPath` 取 `La/a;->A()`（L291、L451-L453），
 *   与其余 String 字段（eqPreset/nickname/signature/searchSource 用 StringSerializer，原 `a4/f0`）不同，为可空 String 包装。
 * - `deserialize` L472-L1843：packed-switch（L1797-L1842）按 idx 分派，低 32 位 mask 存 v13、高 10 位存 v14；
 *   例如 idx0 playQuality 置 0x1（L1708）、idx31 eqGains 置 0x80000000（L781-L783）、
 *   idx32 eqPreamp 起在 v14 置 0x1（L752-L754）至 idx41 playerShortcuts 置 0x200（L611）；
 *   idx36 avatarPath 走 `Z3/a.n(...)` 可空解码（L680-L695，调用在 L685），其余非空 String 走 `m(...)`；
 *   末了 `invoke-direct/range` 调合成构造（L1769-L1793）。
 * - `serialize` L1864-L1887 委托 `AppSettings.write$Self$app_release`（L1882）。
 *
 * 默认值取自合成构造器掩码分支（Java 源 L532-L666，`(mask & bit) == 0 ? 默认值 : 入参`），与本类声明一致：
 * 如 playQuality=Quality.HIRES、fadeInOut/pauseOnUnplug/autoNextOnError/keepAliveEnabled=true、
 * lyricFontSp=17、desktopLyricsY=300、lockScreenStyle=-1、playerStyle=PlayerStyle.CARD、themeMode=ThemeMode.LIGHT、
 * accentIndex=3、uiPreset=UiPreset.NEON、ui=UiPreset.NEON.getSpec()、appIcon=AppIconPack.NEON、eqPreset="flat"、
 * eqGains=10 个 0.0f、cacheLimitMb=1024、nickname="琉璃听众"、signature="把喜欢的歌，都藏进琉璃里。"、
 * bannerIndex=4、searchSource="ALL"、searchHistory/disabledSources=emptyList、playerShortcuts=defaultPlayerShortcuts。
 * 可空性：主构造器对 16 个引用字段有 Intrinsics.checkNotNullParameter（原 `C3/l.f`）非空断言（Java 源 L670-L685），仅 `avatarPath` 无断言且默认 null
 * （Java 源 L650），故为 `String?`；其余字段均非空。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除；
 * 原 Companion.serializer() 与缓存序列化器委托按规范删除，由 [Serializable] 接管。
 */
@Serializable
data class AppSettings(
    /** 播放音质（原默认 Quality.HIRES） */
    @SerialName("playQuality") val playQuality: Quality = Quality.HIRES,
    /** 播放音质是否被用户手动定制 */
    @SerialName("playQualityCustomized") val playQualityCustomized: Boolean = false,
    /** 低流量模式 */
    @SerialName("lowDataMode") val lowDataMode: Boolean = false,
    /** 淡入淡出 */
    @SerialName("fadeInOut") val fadeInOut: Boolean = true,
    /** 拔耳机暂停 */
    @SerialName("pauseOnUnplug") val pauseOnUnplug: Boolean = true,
    /** 跳过前奏秒数 */
    @SerialName("skipIntroSec") val skipIntroSec: Int = 0,
    /** 播放出错自动下一首 */
    @SerialName("autoNextOnError") val autoNextOnError: Boolean = true,
    /** 保活播放服务 */
    @SerialName("keepAliveEnabled") val keepAliveEnabled: Boolean = true,
    /** 记住倍速 */
    @SerialName("rememberSpeed") val rememberSpeed: Boolean = false,
    /** 播放倍速 */
    @SerialName("speed") val speed: Float = 1.0f,
    /** 循环模式（原默认 RepeatMode.LIST） */
    @SerialName("repeatMode") val repeatMode: RepeatMode = RepeatMode.LIST,
    /** 下载音质（原默认 Quality.EXHIGH） */
    @SerialName("downloadQuality") val downloadQuality: Quality = Quality.EXHIGH,
    /** 下载前询问音质 */
    @SerialName("askQualityOnDownload") val askQualityOnDownload: Boolean = true,
    /** 下载歌词 */
    @SerialName("downloadLyric") val downloadLyric: Boolean = true,
    /** 显示翻译歌词 */
    @SerialName("showTranslation") val showTranslation: Boolean = true,
    /** 歌词字号 sp */
    @SerialName("lyricFontSp") val lyricFontSp: Int = 17,
    /** 桌面歌词开关 */
    @SerialName("desktopLyrics") val desktopLyrics: Boolean = false,
    /** 桌面歌词锁定 */
    @SerialName("desktopLyricsLocked") val desktopLyricsLocked: Boolean = false,
    /** 桌面歌词纵向位置 */
    @SerialName("desktopLyricsY") val desktopLyricsY: Int = 300,
    /** 桌面歌词颜色 */
    @SerialName("desktopLyricsColor") val desktopLyricsColor: Int = 0,
    /** 锁屏歌词 */
    @SerialName("lockScreenLyrics") val lockScreenLyrics: Boolean = true,
    /** 锁屏样式（-1 表示未设置） */
    @SerialName("lockScreenStyle") val lockScreenStyle: Int = -1,
    /** 播放器样式（原默认 PlayerStyle.CARD） */
    @SerialName("playerStyle") val playerStyle: PlayerStyle = PlayerStyle.CARD,
    /** 主题模式（原默认 ThemeMode.LIGHT） */
    @SerialName("themeMode") val themeMode: ThemeMode = ThemeMode.LIGHT,
    /** 主题强调色索引 */
    @SerialName("accentIndex") val accentIndex: Int = 3,
    /** 当前界面预设（原默认 UiPreset.NEON） */
    @SerialName("uiPreset") val uiPreset: UiPreset = UiPreset.NEON,
    /** 界面是否被用户自定义 */
    @SerialName("uiCustomized") val uiCustomized: Boolean = false,
    /** 界面布局规格（原默认 UiPreset.NEON.getSpec()） */
    @SerialName("ui") val ui: UiLayout = UiPreset.NEON.getSpec(),
    /** 应用图标包（原默认 AppIconPack.NEON） */
    @SerialName("appIcon") val appIcon: AppIconPack = AppIconPack.NEON,
    /** 均衡器开关 */
    @SerialName("eqEnabled") val eqEnabled: Boolean = false,
    /** 均衡器预设名（原默认 "flat"） */
    @SerialName("eqPreset") val eqPreset: String = "flat",
    /** 均衡器 10 段增益（原默认 10 个 0.0f） */
    @SerialName("eqGains") val eqGains: List<Float> = List(10) { 0.0f },
    /** 均衡器前置增益 */
    @SerialName("eqPreamp") val eqPreamp: Float = 0.0f,
    /** 缓存上限 MB（原默认 1024） */
    @SerialName("cacheLimitMb") val cacheLimitMb: Int = 1024,
    /** 昵称（原默认 "琉璃听众"） */
    @SerialName("nickname") val nickname: String = "琉璃听众",
    /** 个性签名（原默认 "把喜欢的歌，都藏进琉璃里。"） */
    @SerialName("signature") val signature: String = "把喜欢的歌，都藏进琉璃里。",
    /** 头像本地路径（唯一可空引用字段，原默认 null） */
    @SerialName("avatarPath") val avatarPath: String? = null,
    /** 首页轮播选中索引（原默认 4） */
    @SerialName("bannerIndex") val bannerIndex: Int = 4,
    /** 搜索音源（原默认 "ALL"） */
    @SerialName("searchSource") val searchSource: String = "ALL",
    /** 搜索历史（原默认 `p3/C1314v.f13647n`，混淆空列表单例，语义为 emptyList） */
    @SerialName("searchHistory") val searchHistory: List<String> = emptyList(),
    /** 被禁用的音源名列表（原默认同上空列表单例） */
    @SerialName("disabledSources") val disabledSources: List<String> = emptyList(),
    /** 播放器快捷入口（原默认 SettingsRepoKt.getDefaultPlayerShortcuts()；并行批次已还原为顶层属性 defaultPlayerShortcuts） */
    @SerialName("playerShortcuts") val playerShortcuts: List<PlayerShortcut> = defaultPlayerShortcuts,
) {

    /**
     * 可用于搜索的音源：先取「可搜索且未被禁用」的音源；
     * 若结果为空，则回退为全部可搜索音源（原 `enabledSearchSources()`）。
     */
    fun enabledSearchSources(): List<Source> {
        val enabled = Source.entries.filter { it.searchable && isSourceEnabled(it) }
        return enabled.ifEmpty { Source.entries.filter { it.searchable } }
    }

    /** 音源是否启用：不在 [disabledSources] 中（原 `isSourceEnabled(Source)`）。 */
    fun isSourceEnabled(source: Source): Boolean =
        !disabledSources.contains(source.name)
}
