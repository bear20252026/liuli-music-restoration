/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】界面预设（成套主题外观）
 * 【判断依据】界面文案 "海蓝鲸语" "静谧海蓝 · 蓝发鲸尾插画与柔光图标" "黑胶夜航"
 * 【原始类名】com.liuli.music.data.UiPreset
 */
package com.liuli.music.data;

import C3.l;
import a4.S;
import java.util.List;
import p3.AbstractC1291E;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class UiPreset extends Enum<UiPreset> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ UiPreset[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final UiPreset CELADON;
    public static final Companion Companion;
    public static final UiPreset GLASS;
    public static final UiPreset MAGAZINE;
    public static final UiPreset MINIMAL;
    public static final UiPreset NEON;
    public static final UiPreset OLED;
    public static final UiPreset PAPER;
    public static final UiPreset RETRO;
    public static final UiPreset RILAKKUMA;
    public static final UiPreset VINYL_NIGHT;
    private static final List<UiPreset> featured;
    private final int accentIndex;
    private final String desc;
    private final IconPack iconPack;
    private final String label;
    private final PlayerStyle playerStyle;
    private final ThemeMode themeMode;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) UiPreset.$cachedSerializer$delegate.getValue();
        }

        public final List<UiPreset> getFeatured() {
            return UiPreset.featured;
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UiPreset.values().length];
            try {
                iArr[UiPreset.GLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UiPreset.VINYL_NIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UiPreset.PAPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UiPreset.NEON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UiPreset.MINIMAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UiPreset.MAGAZINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[UiPreset.RETRO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[UiPreset.OLED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[UiPreset.RILAKKUMA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[UiPreset.CELADON.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ UiPreset[] $values() {
        return new UiPreset[]{GLASS, VINYL_NIGHT, PAPER, NEON, MINIMAL, MAGAZINE, RETRO, OLED, RILAKKUMA, CELADON};
    }

    static {
        ThemeMode themeMode = ThemeMode.LIGHT;
        PlayerStyle playerStyle = PlayerStyle.CARD;
        IconPack iconPack = IconPack.GLASS;
        UiPreset uiPreset = new UiPreset("GLASS", 0, "海蓝鲸语", "静谧海蓝 · 蓝发鲸尾插画与柔光图标", themeMode, 0, playerStyle, iconPack);
        GLASS = uiPreset;
        ThemeMode themeMode2 = ThemeMode.DARK;
        PlayerStyle playerStyle2 = PlayerStyle.VINYL;
        VINYL_NIGHT = new UiPreset("VINYL_NIGHT", 1, "黑胶夜航", "暖调深色 · 海蓝 · 大圆角", themeMode2, 0, playerStyle2, iconPack);
        IconPack iconPack2 = IconPack.LINE;
        UiPreset uiPreset2 = new UiPreset("PAPER", 2, "纸感清爽", "浅色纸白 · 晴空蓝极简图标 · 轻玻璃", themeMode, 2, playerStyle, iconPack2);
        PAPER = uiPreset2;
        UiPreset uiPreset3 = new UiPreset("NEON", 3, "灰白涂鸦猫", "浅灰涂鸦 · 圆眼小猫专属插画与图标", themeMode, 3, playerStyle, IconPack.NEON);
        NEON = uiPreset3;
        MINIMAL = new UiPreset("MINIMAL", 4, "极简留白", "浅色极简 · 隐藏冗余模块", themeMode, 2, playerStyle, iconPack2);
        MAGAZINE = new UiPreset("MAGAZINE", 5, "卡片杂志", "浅色大图 · 海蓝 · 两列排版", themeMode, 0, playerStyle, iconPack);
        IconPack iconPack3 = IconPack.BEAR;
        RETRO = new UiPreset("RETRO", 6, "复古暖橙", "暖调深色 · 焦糖橙 · 黑胶", themeMode2, 4, playerStyle2, iconPack3);
        OLED = new UiPreset("OLED", 7, "纯黑沉浸", "纯黑无光晕 · 雾灰蓝 · 沉浸歌词", themeMode2, 3, PlayerStyle.LYRIC, iconPack);
        UiPreset uiPreset4 = new UiPreset("RILAKKUMA", 8, "奶油小熊", "奶油暖白 · 软萌棕熊双图与专属图标", themeMode, 4, playerStyle, iconPack3);
        RILAKKUMA = uiPreset4;
        UiPreset uiPreset5 = new UiPreset("CELADON", 9, "暖咖小猫", "暖咖手绘 · 蓝眼小猫涂鸦与暖调图标", themeMode, 1, playerStyle, IconPack.CREAM);
        CELADON = uiPreset5;
        UiPreset[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        featured = AbstractC1307o.W(uiPreset3, uiPreset, uiPreset5, uiPreset2, uiPreset4);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(14));
    }

    private UiPreset(String str, int i5, String str2, String str3, ThemeMode themeMode, int i6, PlayerStyle playerStyle, IconPack iconPack) {
        super(str, i5);
        this.label = str2;
        this.desc = str3;
        this.themeMode = themeMode;
        this.accentIndex = i6;
        this.playerStyle = playerStyle;
        this.iconPack = iconPack;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.UiPreset", values());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final UiLayout getBase() {
        MiniStyle miniStyle = null;
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        int i7 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        int i8 = 0;
        int i9 = 0;
        boolean z8 = false;
        boolean z9 = false;
        int i10 = 0;
        float f5 = 0.0f;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        float f6 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        List list = null;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        boolean z10 = false;
        int i20 = 0;
        float f7 = 0.0f;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        int i21 = -1;
        return new UiLayout(0, 0.0f, 0.0f, 0, 0.0f, false, (BaseStyle) null, 0, 0, 0, (NavStyle) null, 0, 0, false, false, (int) (0 == true ? 1 : 0), miniStyle, i5, i6, z4, i7, z5, z6, z7, i8, i9, z8, z9, i10, f5, i11, i12, i13, f6, i14, i15, list, i16, i17, i18, i19, z10, i20, f7, z11, z12, z13, z14, z15, z16, this.iconPack, i21, 262143, (C3.g) null);
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static UiPreset valueOf(String str) {
        return (UiPreset) Enum.valueOf(UiPreset.class, str);
    }

    public static UiPreset[] values() {
        return (UiPreset[]) $VALUES.clone();
    }

    public final AppSettings applyTo(AppSettings appSettings) {
        int i5;
        AppSettings copy;
        l.f(appSettings, "s");
        ThemeMode themeMode = this.themeMode;
        int i6 = this.accentIndex;
        PlayerStyle playerStyle = this.playerStyle;
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 7:
                i5 = 2;
                break;
            case 2:
            case 8:
            case AbstractC1557c.f15656e /* 10 */:
                i5 = 0;
                break;
            case 3:
            case AbstractC1557c.f15657f /* 5 */:
            case AbstractC1557c.f15655d /* 6 */:
                i5 = 1;
                break;
            case 4:
                i5 = 4;
                break;
            case AbstractC1557c.f15654c /* 9 */:
                i5 = 3;
                break;
            default:
                throw new RuntimeException();
        }
        copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : playerStyle, (r60 & 8388608) != 0 ? appSettings.themeMode : themeMode, (r60 & 16777216) != 0 ? appSettings.accentIndex : i6, (r60 & 33554432) != 0 ? appSettings.uiPreset : this, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : getSpec(), (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : i5, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
        return copy;
    }

    public final int getAccentIndex() {
        return this.accentIndex;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final IconPack getIconPack() {
        return this.iconPack;
    }

    public final String getLabel() {
        return this.label;
    }

    public final PlayerStyle getPlayerStyle() {
        return this.playerStyle;
    }

    public final UiLayout getSpec() {
        UiLayout copy;
        UiLayout copy2;
        UiLayout copy3;
        UiLayout copy4;
        UiLayout copy5;
        UiLayout copy6;
        UiLayout copy7;
        UiLayout copy8;
        UiLayout copy9;
        UiLayout copy10;
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                copy = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 24, (r73 & 2) != 0 ? r1.glassStrength : 0.68f, (r73 & 4) != 0 ? r1.borderAlpha : 0.85f, (r73 & 8) != 0 ? r1.blurRadiusDp : 22, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.WHALE, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 10, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 16, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.FLOAT, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 28, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.ROUND, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 26, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 18, (r73 & 33554432) != 0 ? r1.headerFontSp : 23, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 20, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 70, (r74 & 1) != 0 ? r1.gridColumns : 2, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.85f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 20, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 70, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 72, (r74 & 64) != 0 ? r1.playerLyricFontSp : 18, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 10, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 5, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : true, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : true, (r74 & 131072) != 0 ? r1.showBearEmpty : true, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy;
            case 2:
                copy2 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 26, (r73 & 2) != 0 ? r1.glassStrength : 0.82f, (r73 & 4) != 0 ? r1.borderAlpha : 0.0f, (r73 & 8) != 0 ? r1.blurRadiusDp : 80, (r73 & 16) != 0 ? r1.backdropDim : 0.92f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.WARM, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.FLOAT, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 28, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.FLOAT, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 0, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 0, (r73 & 33554432) != 0 ? r1.headerFontSp : 0, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r1.gridColumns : 0, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 0, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 0, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 0, (r74 & 64) != 0 ? r1.playerLyricFontSp : 0, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : false, (r74 & 131072) != 0 ? r1.showBearEmpty : false, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy2;
            case 3:
                copy3 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 12, (r73 & 2) != 0 ? r1.glassStrength : 0.5f, (r73 & 4) != 0 ? r1.borderAlpha : 0.6f, (r73 & 8) != 0 ? r1.blurRadiusDp : 24, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.PAPER, (r73 & 128) != 0 ? r1.sectionFontSp : 17, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 8, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.MINIMAL, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.RECT, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 12, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 0, (r73 & 33554432) != 0 ? r1.headerFontSp : 0, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r1.gridColumns : 0, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 0, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 0, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 0, (r74 & 64) != 0 ? r1.playerLyricFontSp : 0, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : false, (r74 & 131072) != 0 ? r1.showBearEmpty : false, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy3;
            case 4:
                copy4 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 24, (r73 & 2) != 0 ? r1.glassStrength : 0.65f, (r73 & 4) != 0 ? r1.borderAlpha : 0.9f, (r73 & 8) != 0 ? r1.blurRadiusDp : 18, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.CAT, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 10, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 16, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.FLOAT, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 28, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.ROUND, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 26, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 18, (r73 & 33554432) != 0 ? r1.headerFontSp : 23, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 20, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 70, (r74 & 1) != 0 ? r1.gridColumns : 2, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.85f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 20, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 70, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 72, (r74 & 64) != 0 ? r1.playerLyricFontSp : 18, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 10, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 5, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : true, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : true, (r74 & 131072) != 0 ? r1.showBearEmpty : true, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy4;
            case AbstractC1557c.f15657f /* 5 */:
                copy5 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 8, (r73 & 2) != 0 ? r1.glassStrength : 0.3f, (r73 & 4) != 0 ? r1.borderAlpha : 0.4f, (r73 & 8) != 0 ? r1.blurRadiusDp : 20, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.PAPER, (r73 & 128) != 0 ? r1.sectionFontSp : 16, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.MINIMAL, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : null, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 0, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 0, (r73 & 33554432) != 0 ? r1.headerFontSp : 0, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r1.gridColumns : 0, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 0, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 0, (r74 & 16) != 0 ? r1.homeBlocks : AbstractC1307o.W(HomeBlock.DAILY, HomeBlock.PLAYLISTS, HomeBlock.TOPLISTS), (r74 & 32) != 0 ? r1.playerControlSizeDp : 0, (r74 & 64) != 0 ? r1.playerLyricFontSp : 0, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : false, (r74 & 131072) != 0 ? r1.showBearEmpty : false, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy5;
            case AbstractC1557c.f15655d /* 6 */:
                copy6 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 10, (r73 & 2) != 0 ? r1.glassStrength : 0.7f, (r73 & 4) != 0 ? r1.borderAlpha : 0.0f, (r73 & 8) != 0 ? r1.blurRadiusDp : 30, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.PAPER, (r73 & 128) != 0 ? r1.sectionFontSp : 20, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 8, (r73 & 1024) != 0 ? r1.navStyle : null, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : null, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 0, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 0, (r73 & 33554432) != 0 ? r1.headerFontSp : 26, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r1.gridColumns : 2, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.72f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 10, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 88, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 0, (r74 & 64) != 0 ? r1.playerLyricFontSp : 0, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : false, (r74 & 131072) != 0 ? r1.showBearEmpty : false, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy6;
            case 7:
                copy7 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 28, (r73 & 2) != 0 ? r1.glassStrength : 0.9f, (r73 & 4) != 0 ? r1.borderAlpha : 0.0f, (r73 & 8) != 0 ? r1.blurRadiusDp : 70, (r73 & 16) != 0 ? r1.backdropDim : 1.0f, (r73 & 32) != 0 ? r1.aurora : true, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.WARM, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? r1.navStyle : null, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 30, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.ROUND, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 28, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 0, (r73 & 33554432) != 0 ? r1.headerFontSp : 0, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r1.gridColumns : 0, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 0, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 0, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 0, (r74 & 64) != 0 ? r1.playerLyricFontSp : 0, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : false, (r74 & 131072) != 0 ? r1.showBearEmpty : false, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy7;
            case 8:
                copy8 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 6, (r73 & 2) != 0 ? r1.glassStrength : 0.4f, (r73 & 4) != 0 ? r1.borderAlpha : 0.5f, (r73 & 8) != 0 ? r1.blurRadiusDp : 20, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.PURE_BLACK, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.MINIMAL, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.COMPACT, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 0, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 0, (r73 & 33554432) != 0 ? r1.headerFontSp : 0, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r1.gridColumns : 0, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 0, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 0, (r74 & 16) != 0 ? r1.homeBlocks : AbstractC1307o.W(HomeBlock.ENTRIES, HomeBlock.DAILY, HomeBlock.PLAYLISTS), (r74 & 32) != 0 ? r1.playerControlSizeDp : 0, (r74 & 64) != 0 ? r1.playerLyricFontSp : 0, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.6f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : false, (r74 & 131072) != 0 ? r1.showBearEmpty : false, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy8;
            case AbstractC1557c.f15654c /* 9 */:
                copy9 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 28, (r73 & 2) != 0 ? r1.glassStrength : 0.6f, (r73 & 4) != 0 ? r1.borderAlpha : 0.8f, (r73 & 8) != 0 ? r1.blurRadiusDp : 18, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.BEAR, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 10, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 18, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.FLOAT, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 30, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.ROUND, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 28, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 18, (r73 & 33554432) != 0 ? r1.headerFontSp : 23, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 20, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 72, (r74 & 1) != 0 ? r1.gridColumns : 2, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.82f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 22, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 72, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 74, (r74 & 64) != 0 ? r1.playerLyricFontSp : 18, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 10, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 5, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : true, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : false, (r74 & 65536) != 0 ? r1.showBearHero : true, (r74 & 131072) != 0 ? r1.showBearEmpty : true, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy9;
            case AbstractC1557c.f15656e /* 10 */:
                copy10 = r1.copy((r73 & 1) != 0 ? r1.cornerDp : 24, (r73 & 2) != 0 ? r1.glassStrength : 0.62f, (r73 & 4) != 0 ? r1.borderAlpha : 0.9f, (r73 & 8) != 0 ? r1.blurRadiusDp : 18, (r73 & 16) != 0 ? r1.backdropDim : 0.0f, (r73 & 32) != 0 ? r1.aurora : false, (r73 & 64) != 0 ? r1.baseStyle : BaseStyle.RAGDOLL, (r73 & 128) != 0 ? r1.sectionFontSp : 0, (r73 & 256) != 0 ? r1.smallTagRadiusDp : 10, (r73 & 512) != 0 ? r1.songCoverRadiusDp : 16, (r73 & 1024) != 0 ? r1.navStyle : NavStyle.FLOAT, (r73 & 2048) != 0 ? r1.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r1.bottomBarCornerDp : 28, (r73 & 8192) != 0 ? r1.showTabLabels : false, (r73 & 16384) != 0 ? r1.tabIconBg : false, (r73 & 32768) != 0 ? r1.tabWidthDp : 0, (r73 & 65536) != 0 ? r1.miniStyle : MiniStyle.ROUND, (r73 & 131072) != 0 ? r1.miniHeightDp : 0, (r73 & 262144) != 0 ? r1.miniCornerDp : 26, (r73 & 524288) != 0 ? r1.miniRoundCover : false, (r73 & 1048576) != 0 ? r1.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r1.showMiniQuality : false, (r73 & 4194304) != 0 ? r1.showMiniProgress : false, (r73 & 8388608) != 0 ? r1.showMiniQueue : false, (r73 & 16777216) != 0 ? r1.homePaddingDp : 18, (r73 & 33554432) != 0 ? r1.headerFontSp : 23, (r73 & 67108864) != 0 ? r1.showGreeting : false, (r73 & 134217728) != 0 ? r1.showSearchBar : false, (r73 & 268435456) != 0 ? r1.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r1.bannerRatio : 2.57f, (r73 & 1073741824) != 0 ? r1.bannerCornerDp : 20, (r73 & Integer.MIN_VALUE) != 0 ? r1.quickEntryWidthDp : 70, (r74 & 1) != 0 ? r1.gridColumns : 2, (r74 & 2) != 0 ? r1.playlistCardRatio : 0.85f, (r74 & 4) != 0 ? r1.playlistCardCornerDp : 20, (r74 & 8) != 0 ? r1.rankCoverSizeDp : 70, (r74 & 16) != 0 ? r1.homeBlocks : null, (r74 & 32) != 0 ? r1.playerControlSizeDp : 72, (r74 & 64) != 0 ? r1.playerLyricFontSp : 18, (r74 & 128) != 0 ? r1.lyricLineSpacingSp : 10, (r74 & 256) != 0 ? r1.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r1.showPlayerQuality : false, (r74 & 1024) != 0 ? r1.seekBarHeightDp : 5, (r74 & 2048) != 0 ? r1.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r1.bearTheme : false, (r74 & 8192) != 0 ? r1.catTheme : false, (r74 & 16384) != 0 ? r1.whaleTheme : false, (r74 & 32768) != 0 ? r1.ragdollTheme : true, (r74 & 65536) != 0 ? r1.showBearHero : true, (r74 & 131072) != 0 ? r1.showBearEmpty : true, (r74 & 262144) != 0 ? getBase().iconPack : null);
                return copy10;
            default:
                throw new RuntimeException();
        }
    }

    public final ThemeMode getThemeMode() {
        return this.themeMode;
    }
}
