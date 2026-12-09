/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】界面预设（成套主题外观）
 * 【判断依据】界面文案 "海蓝鲸语" "静谧海蓝 · 蓝发鲸尾插画与柔光图标" "黑胶夜航"
 * 【原始类名】com.liuli.music.data.UiPreset
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 界面预设枚举（原 `UiPreset extends Enum<UiPreset>`，`@W3.e` 即 [Serializable]）。
 *
 * 10 个枚举项的构造参数（label/desc/themeMode/accentIndex/playerStyle/iconPack）
 * 与静态初始化块（原 UiPreset.java 第 120-141 行）逐一对应；`featured` 为首页推荐预设序列。
 * 原 Companion.serializer()、缓存序列化器委托、`$VALUES/$ENTRIES/values/valueOf/getEntries`
 * 等合成成员按规范删除，由 Kotlin enum 与 [Serializable] 接管。
 *
 * `applyTo`、`getBase` 与 `getSpec` 均已还原：`getSpec` 依据 smali 掩码逐预设重建显式覆盖字段（见方法 KDoc）。
 */
@Serializable
enum class UiPreset(
    /** 界面展示名，如 "海蓝鲸语" */
    val label: String,
    /** 界面副标题描述 */
    val desc: String,
    /** 该预设使用的主题模式 */
    val themeMode: ThemeMode,
    /** 强调色索引 */
    val accentIndex: Int,
    /** 播放器样式 */
    val playerStyle: PlayerStyle,
    /** 图标包 */
    val iconPack: IconPack,
) {
    GLASS("海蓝鲸语", "静谧海蓝 · 蓝发鲸尾插画与柔光图标", ThemeMode.LIGHT, 0, PlayerStyle.CARD, IconPack.GLASS),
    VINYL_NIGHT("黑胶夜航", "暖调深色 · 海蓝 · 大圆角", ThemeMode.DARK, 0, PlayerStyle.VINYL, IconPack.GLASS),
    PAPER("纸感清爽", "浅色纸白 · 晴空蓝极简图标 · 轻玻璃", ThemeMode.LIGHT, 2, PlayerStyle.CARD, IconPack.LINE),
    NEON("灰白涂鸦猫", "浅灰涂鸦 · 圆眼小猫专属插画与图标", ThemeMode.LIGHT, 3, PlayerStyle.CARD, IconPack.NEON),
    MINIMAL("极简留白", "浅色极简 · 隐藏冗余模块", ThemeMode.LIGHT, 2, PlayerStyle.CARD, IconPack.LINE),
    MAGAZINE("卡片杂志", "浅色大图 · 海蓝 · 两列排版", ThemeMode.LIGHT, 0, PlayerStyle.CARD, IconPack.GLASS),
    RETRO("复古暖橙", "暖调深色 · 焦糖橙 · 黑胶", ThemeMode.DARK, 4, PlayerStyle.VINYL, IconPack.BEAR),
    OLED("纯黑沉浸", "纯黑无光晕 · 雾灰蓝 · 沉浸歌词", ThemeMode.DARK, 3, PlayerStyle.LYRIC, IconPack.GLASS),
    RILAKKUMA("奶油小熊", "奶油暖白 · 软萌棕熊双图与专属图标", ThemeMode.LIGHT, 4, PlayerStyle.CARD, IconPack.BEAR),
    CELADON("暖咖小猫", "暖咖手绘 · 蓝眼小猫涂鸦与暖调图标", ThemeMode.LIGHT, 1, PlayerStyle.CARD, IconPack.CREAM),
    ;

    companion object {
        /** 首页推荐展示的预设顺序（原静态字段 `featured`，由 `AbstractC1307o.W(...)` 构造） */
        val featured: List<UiPreset> =
            listOf(NEON, GLASS, CELADON, PAPER, RILAKKUMA)
    }

    /**
     * 把本预设应用到给定设置：仅覆盖播放器样式、主题、强调色、预设、界面规格与轮播索引，
     * 其余字段保持原值（原 `applyTo(AppSettings)`，内部经 data class copy 的默认参数掩码实现）。
     *
     * 轮播索引 `bannerIndex` 由原 `WhenMappings.$EnumSwitchMapping$0`  switch 还原：
     * GLASS/RETRO→2；VINYL_NIGHT/OLED/CELADON→0；PAPER/MINIMAL/MAGAZINE→1；NEON→4；RILAKKUMA→3。
     */
    fun applyTo(appSettings: AppSettings): AppSettings {
        val bannerIndex = when (this) {
            GLASS, RETRO -> 2
            VINYL_NIGHT, OLED, CELADON -> 0
            PAPER, MINIMAL, MAGAZINE -> 1
            NEON -> 4
            RILAKKUMA -> 3
        }
        return appSettings.copy(
            playerStyle = playerStyle,
            themeMode = themeMode,
            accentIndex = accentIndex,
            uiPreset = this,
            ui = getSpec(),
            bannerIndex = bannerIndex,
        )
    }

    /**
     * 预设规格的基底：除图标包取本预设的 [iconPack] 外，其余 50 个字段全部取 [UiLayout] 默认值。
     *
     * 原 `getBase()` 调用 UiLayout 合成构造器时传入全 1 掩码（i29=-1、i30=262143），
     * 仅 iconPack 位（i30 的第 18 位）未置位而使用显式入参 `this.iconPack`，故等价于
     * `UiLayout(iconPack = iconPack)`。
     */
    private fun getBase(): UiLayout = UiLayout(iconPack = iconPack)

    /**
     * 生成该预设对应的完整界面布局规格（原 `getSpec()`）。
     *
     * 原方法按枚举 switch 出 10 个分支，每分支先取 [getBase]()（等价 `UiLayout(iconPack = iconPack)`，
     * 其余 50 个字段取 UiLayout 默认值），再调用 UiLayout.copy 的默认参数合成方法覆盖该预设显式赋值的字段。
     * jadx 把 copy 默认参数合成调用内联成 `(mask & bit) != 0 ? receiver.field : 显式值` 三元式，
     * 但丢失了掩码局部变量；此处依据 smali 中各分支传给合成方法的两个掩码常量
     * （v53=低 32 位、v54=高 19 位；位=1 表示该字段省略并回填 getBase() 现值，位=0 表示显式覆盖）
     * 逐预设重建，只保留掩码清零（显式传入）的字段。10 个分支掩码均为静态常量，无运行期寄存器计算，
     * 故不存在「无法静态求值」的预设。
     *
     * 依据（_smali/com/liuli/music/data/UiPreset.smali，getSpec 方法 L868-L2117）：
     * - GLASS       : 分支 L1982-L2095，maskLow=L2093 0x1cfae890，maskHigh=L1993 0x4bb10，copy 调用=L2095
     * - VINYL_NIGHT : 分支 L1863-L1976，maskLow=L1974 0xfffeeba4，maskHigh=L1874 0x7ffff，copy 调用=L1976
     * - PAPER       : 分支 L1744-L1857，maskLow=L1855 0xdffaf910，maskHigh=L1755 0x7ffff，copy 调用=L1857
     * - NEON        : 分支 L1625-L1738，maskLow=L1736 0x1cfae890，maskHigh=L1636 0x4db10，copy 调用=L1738
     * - MINIMAL     : 分支 L1494-L1619，maskLow=L1617 0xdb3f9b10，maskHigh=L1517 0x7ffef，copy 调用=L1619
     * - MAGAZINE    : 分支 L1375-L1488，maskLow=L1486 0xddfffd34，maskHigh=L1382 0x7fff0，copy 调用=L1488
     * - RETRO       : 分支 L1256-L1369，maskLow=L1367 0xfffaef84，maskHigh=L1265 0x7ffff，copy 调用=L1369
     * - OLED        : 分支 L1125-L1250，maskLow=L1248 0xfffedb90，maskHigh=L1150 0x7f7ef，copy 调用=L1250
     * - RILAKKUMA   : 分支 L1006-L1119，maskLow=L1117 0x1cfae890，maskHigh=L1017 0x4eb10，copy 调用=L1119
     * - CELADON     : 分支 L887-L1000，maskLow=L998 0x1cfae890，maskHigh=L898 0x47b10，copy 调用=L1000
     */
    fun getSpec(): UiLayout = when (this) {
        GLASS -> getBase().copy(
            cornerDp = 24,
            glassStrength = 0.68f,
            borderAlpha = 0.85f,
            blurRadiusDp = 22,
            aurora = false,
            baseStyle = BaseStyle.WHALE,
            smallTagRadiusDp = 10,
            songCoverRadiusDp = 16,
            navStyle = NavStyle.FLOAT,
            bottomBarCornerDp = 28,
            miniStyle = MiniStyle.ROUND,
            miniCornerDp = 26,
            homePaddingDp = 18,
            headerFontSp = 23,
            bannerRatio = 2.57f,
            bannerCornerDp = 20,
            quickEntryWidthDp = 70,
            gridColumns = 2,
            playlistCardRatio = 0.85f,
            playlistCardCornerDp = 20,
            rankCoverSizeDp = 70,
            playerControlSizeDp = 72,
            playerLyricFontSp = 18,
            lyricLineSpacingSp = 10,
            seekBarHeightDp = 5,
            whaleTheme = true,
            showBearHero = true,
            showBearEmpty = true,
        )
        VINYL_NIGHT -> getBase().copy(
            cornerDp = 26,
            glassStrength = 0.82f,
            blurRadiusDp = 80,
            backdropDim = 0.92f,
            baseStyle = BaseStyle.WARM,
            navStyle = NavStyle.FLOAT,
            bottomBarCornerDp = 28,
            miniStyle = MiniStyle.FLOAT,
        )
        PAPER -> getBase().copy(
            cornerDp = 12,
            glassStrength = 0.5f,
            borderAlpha = 0.6f,
            blurRadiusDp = 24,
            aurora = false,
            baseStyle = BaseStyle.PAPER,
            sectionFontSp = 17,
            songCoverRadiusDp = 8,
            navStyle = NavStyle.MINIMAL,
            miniStyle = MiniStyle.RECT,
            miniCornerDp = 12,
            bannerRatio = 2.57f,
        )
        NEON -> getBase().copy(
            cornerDp = 24,
            glassStrength = 0.65f,
            borderAlpha = 0.9f,
            blurRadiusDp = 18,
            aurora = false,
            baseStyle = BaseStyle.CAT,
            smallTagRadiusDp = 10,
            songCoverRadiusDp = 16,
            navStyle = NavStyle.FLOAT,
            bottomBarCornerDp = 28,
            miniStyle = MiniStyle.ROUND,
            miniCornerDp = 26,
            homePaddingDp = 18,
            headerFontSp = 23,
            bannerRatio = 2.57f,
            bannerCornerDp = 20,
            quickEntryWidthDp = 70,
            gridColumns = 2,
            playlistCardRatio = 0.85f,
            playlistCardCornerDp = 20,
            rankCoverSizeDp = 70,
            playerControlSizeDp = 72,
            playerLyricFontSp = 18,
            lyricLineSpacingSp = 10,
            seekBarHeightDp = 5,
            catTheme = true,
            showBearHero = true,
            showBearEmpty = true,
        )
        MINIMAL -> getBase().copy(
            cornerDp = 8,
            glassStrength = 0.3f,
            borderAlpha = 0.4f,
            blurRadiusDp = 20,
            aurora = false,
            baseStyle = BaseStyle.PAPER,
            sectionFontSp = 16,
            navStyle = NavStyle.MINIMAL,
            showTabLabels = false,
            tabIconBg = false,
            showMiniProgress = false,
            showMiniQueue = false,
            showGreeting = false,
            bannerRatio = 2.57f,
            homeBlocks = listOf(HomeBlock.DAILY, HomeBlock.PLAYLISTS, HomeBlock.TOPLISTS),
        )
        MAGAZINE -> getBase().copy(
            cornerDp = 10,
            glassStrength = 0.7f,
            blurRadiusDp = 30,
            baseStyle = BaseStyle.PAPER,
            sectionFontSp = 20,
            songCoverRadiusDp = 8,
            headerFontSp = 26,
            bannerRatio = 2.57f,
            gridColumns = 2,
            playlistCardRatio = 0.72f,
            playlistCardCornerDp = 10,
            rankCoverSizeDp = 88,
        )
        RETRO -> getBase().copy(
            cornerDp = 28,
            glassStrength = 0.9f,
            blurRadiusDp = 70,
            backdropDim = 1.0f,
            aurora = true,
            baseStyle = BaseStyle.WARM,
            bottomBarCornerDp = 30,
            miniStyle = MiniStyle.ROUND,
            miniCornerDp = 28,
        )
        OLED -> getBase().copy(
            cornerDp = 6,
            glassStrength = 0.4f,
            borderAlpha = 0.5f,
            blurRadiusDp = 20,
            aurora = false,
            baseStyle = BaseStyle.PURE_BLACK,
            navStyle = NavStyle.MINIMAL,
            showTabLabels = false,
            miniStyle = MiniStyle.COMPACT,
            homeBlocks = listOf(HomeBlock.ENTRIES, HomeBlock.DAILY, HomeBlock.PLAYLISTS),
            playerBackdropDim = 0.6f,
        )
        RILAKKUMA -> getBase().copy(
            cornerDp = 28,
            glassStrength = 0.6f,
            borderAlpha = 0.8f,
            blurRadiusDp = 18,
            aurora = false,
            baseStyle = BaseStyle.BEAR,
            smallTagRadiusDp = 10,
            songCoverRadiusDp = 18,
            navStyle = NavStyle.FLOAT,
            bottomBarCornerDp = 30,
            miniStyle = MiniStyle.ROUND,
            miniCornerDp = 28,
            homePaddingDp = 18,
            headerFontSp = 23,
            bannerRatio = 2.57f,
            bannerCornerDp = 20,
            quickEntryWidthDp = 72,
            gridColumns = 2,
            playlistCardRatio = 0.82f,
            playlistCardCornerDp = 22,
            rankCoverSizeDp = 72,
            playerControlSizeDp = 74,
            playerLyricFontSp = 18,
            lyricLineSpacingSp = 10,
            seekBarHeightDp = 5,
            bearTheme = true,
            showBearHero = true,
            showBearEmpty = true,
        )
        CELADON -> getBase().copy(
            cornerDp = 24,
            glassStrength = 0.62f,
            borderAlpha = 0.9f,
            blurRadiusDp = 18,
            aurora = false,
            baseStyle = BaseStyle.RAGDOLL,
            smallTagRadiusDp = 10,
            songCoverRadiusDp = 16,
            navStyle = NavStyle.FLOAT,
            bottomBarCornerDp = 28,
            miniStyle = MiniStyle.ROUND,
            miniCornerDp = 26,
            homePaddingDp = 18,
            headerFontSp = 23,
            bannerRatio = 2.57f,
            bannerCornerDp = 20,
            quickEntryWidthDp = 70,
            gridColumns = 2,
            playlistCardRatio = 0.85f,
            playlistCardCornerDp = 20,
            rankCoverSizeDp = 70,
            playerControlSizeDp = 72,
            playerLyricFontSp = 18,
            lyricLineSpacingSp = 10,
            seekBarHeightDp = 5,
            ragdollTheme = true,
            showBearHero = true,
            showBearEmpty = true,
        )
    }
}
