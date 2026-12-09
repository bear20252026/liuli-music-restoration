/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】服务端下发的界面布局配置模型
 * 【原始类名】com.liuli.music.data.UiLayout
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 界面布局描述（原 `UiLayout`，`@W3.e` 即 [Serializable]）。
 *
 * 字段名与顺序严格以 UiLayout 序列化器描述符为准，共 51 个字段（描述符 u4.m(name, true)
 * 表示全部字段都有默认值）；默认值同时由合成构造器掩码分支与 write$Self$app_release 的
 * “与默认值不同才编码”条件交叉确认。所有引用字段（baseStyle/navStyle/miniStyle/homeBlocks/iconPack）
 * 在主构造器均有非空断言，故全部非空。
 *
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除；
 * 原 Companion.serializer() 与 `$childSerializers` 按规范删除，由 [Serializable] 接管。
 * 本类为纯数据结构，不含 Compose 渲染逻辑。
 */
@Serializable
data class UiLayout(
    /** 卡片圆角 dp（默认 20） */
    @SerialName("cornerDp") val cornerDp: Int = 20,
    /** 玻璃强度（默认 1.0f） */
    @SerialName("glassStrength") val glassStrength: Float = 1.0f,
    /** 边框透明度（默认 1.0f） */
    @SerialName("borderAlpha") val borderAlpha: Float = 1.0f,
    /** 模糊半径 dp（默认 60） */
    @SerialName("blurRadiusDp") val blurRadiusDp: Int = 60,
    /** 背景压暗度（默认 1.0f） */
    @SerialName("backdropDim") val backdropDim: Float = 1.0f,
    /** 极光效果（默认 true） */
    @SerialName("aurora") val aurora: Boolean = true,
    /** 基础风格（默认 BaseStyle.DEFAULT） */
    @SerialName("baseStyle") val baseStyle: BaseStyle = BaseStyle.DEFAULT,
    /** 区块标题字号 sp（默认 18） */
    @SerialName("sectionFontSp") val sectionFontSp: Int = 18,
    /** 小标签圆角 dp（默认 4） */
    @SerialName("smallTagRadiusDp") val smallTagRadiusDp: Int = 4,
    /** 歌曲封面圆角 dp（默认 10） */
    @SerialName("songCoverRadiusDp") val songCoverRadiusDp: Int = 10,
    /** 底部导航样式（默认 NavStyle.GLASS） */
    @SerialName("navStyle") val navStyle: NavStyle = NavStyle.GLASS,
    /** 底部栏高度 dp（默认 64） */
    @SerialName("bottomBarHeightDp") val bottomBarHeightDp: Int = 64,
    /** 底部栏圆角 dp（默认 22） */
    @SerialName("bottomBarCornerDp") val bottomBarCornerDp: Int = 22,
    /** 显示导航文字标签（默认 true） */
    @SerialName("showTabLabels") val showTabLabels: Boolean = true,
    /** 导航图标底色（默认 true） */
    @SerialName("tabIconBg") val tabIconBg: Boolean = true,
    /** 导航项宽度 dp（默认 80） */
    @SerialName("tabWidthDp") val tabWidthDp: Int = 80,
    /** 迷你播放器样式（默认 MiniStyle.ROUND） */
    @SerialName("miniStyle") val miniStyle: MiniStyle = MiniStyle.ROUND,
    /** 迷你播放器高度 dp（默认 60） */
    @SerialName("miniHeightDp") val miniHeightDp: Int = 60,
    /** 迷你播放器圆角 dp（默认 30） */
    @SerialName("miniCornerDp") val miniCornerDp: Int = 30,
    /** 迷你封面是否圆形（默认 true） */
    @SerialName("miniRoundCover") val miniRoundCover: Boolean = true,
    /** 迷你封面尺寸 dp（默认 44） */
    @SerialName("miniCoverSizeDp") val miniCoverSizeDp: Int = 44,
    /** 迷你播放器显示音质（默认 true） */
    @SerialName("showMiniQuality") val showMiniQuality: Boolean = true,
    /** 迷你播放器显示进度（默认 true） */
    @SerialName("showMiniProgress") val showMiniProgress: Boolean = true,
    /** 迷你播放器显示队列（默认 true） */
    @SerialName("showMiniQueue") val showMiniQueue: Boolean = true,
    /** 首页内边距 dp（默认 16） */
    @SerialName("homePaddingDp") val homePaddingDp: Int = 16,
    /** 首页大标题字号 sp（默认 22） */
    @SerialName("headerFontSp") val headerFontSp: Int = 22,
    /** 显示问候语（默认 true） */
    @SerialName("showGreeting") val showGreeting: Boolean = true,
    /** 显示搜索栏（默认 true） */
    @SerialName("showSearchBar") val showSearchBar: Boolean = true,
    /** 搜索栏高度 dp（默认 44） */
    @SerialName("searchBarHeightDp") val searchBarHeightDp: Int = 44,
    /** 轮播图宽高比（默认 2.57f） */
    @SerialName("bannerRatio") val bannerRatio: Float = 2.57f,
    /** 轮播图圆角 dp（默认 18） */
    @SerialName("bannerCornerDp") val bannerCornerDp: Int = 18,
    /** 快捷入口宽度 dp（默认 66） */
    @SerialName("quickEntryWidthDp") val quickEntryWidthDp: Int = 66,
    /** 首页网格列数（默认 3） */
    @SerialName("gridColumns") val gridColumns: Int = 3,
    /** 歌单卡片宽高比（默认 1.0f） */
    @SerialName("playlistCardRatio") val playlistCardRatio: Float = 1.0f,
    /** 歌单卡片圆角 dp（默认 14） */
    @SerialName("playlistCardCornerDp") val playlistCardCornerDp: Int = 14,
    /** 排行榜封面尺寸 dp（默认 64） */
    @SerialName("rankCoverSizeDp") val rankCoverSizeDp: Int = 64,
    /** 首页区块顺序（原默认 AppearanceKt.getDefaultHomeBlocks()；并行批次已还原为顶层属性 defaultHomeBlocks） */
    @SerialName("homeBlocks") val homeBlocks: List<HomeBlock> = defaultHomeBlocks,
    /** 播放器控制按钮尺寸 dp（默认 70） */
    @SerialName("playerControlSizeDp") val playerControlSizeDp: Int = 70,
    /** 播放器歌词字号 sp（默认 17） */
    @SerialName("playerLyricFontSp") val playerLyricFontSp: Int = 17,
    /** 歌词行间距 sp（默认 8） */
    @SerialName("lyricLineSpacingSp") val lyricLineSpacingSp: Int = 8,
    /** 歌词水平内边距 dp（默认 30） */
    @SerialName("lyricPaddingHorizontalDp") val lyricPaddingHorizontalDp: Int = 30,
    /** 播放器显示音质（默认 true） */
    @SerialName("showPlayerQuality") val showPlayerQuality: Boolean = true,
    /** 进度条高度 dp（默认 4） */
    @SerialName("seekBarHeightDp") val seekBarHeightDp: Int = 4,
    /** 播放器背景压暗度（默认 0.85f） */
    @SerialName("playerBackdropDim") val playerBackdropDim: Float = 0.85f,
    /** 小熊主题（默认 false） */
    @SerialName("bearTheme") val bearTheme: Boolean = false,
    /** 猫咪主题（默认 false） */
    @SerialName("catTheme") val catTheme: Boolean = false,
    /** 鲸鱼主题（默认 false） */
    @SerialName("whaleTheme") val whaleTheme: Boolean = false,
    /** 布偶猫主题（默认 false） */
    @SerialName("ragdollTheme") val ragdollTheme: Boolean = false,
    /** 显示小熊主视觉（默认 true） */
    @SerialName("showBearHero") val showBearHero: Boolean = true,
    /** 显示小熊空状态（默认 true） */
    @SerialName("showBearEmpty") val showBearEmpty: Boolean = true,
    /** 图标包（默认 IconPack.GLASS；原 write$Self 中等于默认值时跳过编码） */
    @SerialName("iconPack") val iconPack: IconPack = IconPack.GLASS,
)
