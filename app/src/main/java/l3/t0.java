/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.t0
 */
package l3;

import com.liuli.music.data.AppSettings;
import com.liuli.music.data.IconPack;
import com.liuli.music.data.UiLayout;

/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11349n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ IconPack f11350o;

    public /* synthetic */ t0(IconPack iconPack, int i5) {
        this.f11349n = i5;
        this.f11350o = iconPack;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        UiLayout copy;
        AppSettings copy2;
        UiLayout copy3;
        switch (this.f11349n) {
            case 0:
                AppSettings appSettings = (AppSettings) obj;
                C3.l.f(appSettings, "st");
                copy = r3.copy((r73 & 1) != 0 ? r3.cornerDp : 0, (r73 & 2) != 0 ? r3.glassStrength : 0.0f, (r73 & 4) != 0 ? r3.borderAlpha : 0.0f, (r73 & 8) != 0 ? r3.blurRadiusDp : 0, (r73 & 16) != 0 ? r3.backdropDim : 0.0f, (r73 & 32) != 0 ? r3.aurora : false, (r73 & 64) != 0 ? r3.baseStyle : null, (r73 & 128) != 0 ? r3.sectionFontSp : 0, (r73 & 256) != 0 ? r3.smallTagRadiusDp : 0, (r73 & 512) != 0 ? r3.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? r3.navStyle : null, (r73 & 2048) != 0 ? r3.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? r3.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? r3.showTabLabels : false, (r73 & 16384) != 0 ? r3.tabIconBg : false, (r73 & 32768) != 0 ? r3.tabWidthDp : 0, (r73 & 65536) != 0 ? r3.miniStyle : null, (r73 & 131072) != 0 ? r3.miniHeightDp : 0, (r73 & 262144) != 0 ? r3.miniCornerDp : 0, (r73 & 524288) != 0 ? r3.miniRoundCover : false, (r73 & 1048576) != 0 ? r3.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? r3.showMiniQuality : false, (r73 & 4194304) != 0 ? r3.showMiniProgress : false, (r73 & 8388608) != 0 ? r3.showMiniQueue : false, (r73 & 16777216) != 0 ? r3.homePaddingDp : 0, (r73 & 33554432) != 0 ? r3.headerFontSp : 0, (r73 & 67108864) != 0 ? r3.showGreeting : false, (r73 & 134217728) != 0 ? r3.showSearchBar : false, (r73 & 268435456) != 0 ? r3.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? r3.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? r3.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? r3.quickEntryWidthDp : 0, (r74 & 1) != 0 ? r3.gridColumns : 0, (r74 & 2) != 0 ? r3.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? r3.playlistCardCornerDp : 0, (r74 & 8) != 0 ? r3.rankCoverSizeDp : 0, (r74 & 16) != 0 ? r3.homeBlocks : null, (r74 & 32) != 0 ? r3.playerControlSizeDp : 0, (r74 & 64) != 0 ? r3.playerLyricFontSp : 0, (r74 & 128) != 0 ? r3.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? r3.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? r3.showPlayerQuality : false, (r74 & 1024) != 0 ? r3.seekBarHeightDp : 0, (r74 & 2048) != 0 ? r3.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? r3.bearTheme : false, (r74 & 8192) != 0 ? r3.catTheme : false, (r74 & 16384) != 0 ? r3.whaleTheme : false, (r74 & 32768) != 0 ? r3.ragdollTheme : false, (r74 & 65536) != 0 ? r3.showBearHero : false, (r74 & 131072) != 0 ? r3.showBearEmpty : false, (r74 & 262144) != 0 ? appSettings.getUi().iconPack : this.f11350o);
                copy2 = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : true, (r60 & 134217728) != 0 ? appSettings.ui : copy, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                return copy2;
            default:
                UiLayout uiLayout = (UiLayout) obj;
                C3.l.f(uiLayout, "c");
                copy3 = uiLayout.copy((r73 & 1) != 0 ? uiLayout.cornerDp : 0, (r73 & 2) != 0 ? uiLayout.glassStrength : 0.0f, (r73 & 4) != 0 ? uiLayout.borderAlpha : 0.0f, (r73 & 8) != 0 ? uiLayout.blurRadiusDp : 0, (r73 & 16) != 0 ? uiLayout.backdropDim : 0.0f, (r73 & 32) != 0 ? uiLayout.aurora : false, (r73 & 64) != 0 ? uiLayout.baseStyle : null, (r73 & 128) != 0 ? uiLayout.sectionFontSp : 0, (r73 & 256) != 0 ? uiLayout.smallTagRadiusDp : 0, (r73 & 512) != 0 ? uiLayout.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? uiLayout.navStyle : null, (r73 & 2048) != 0 ? uiLayout.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? uiLayout.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? uiLayout.showTabLabels : false, (r73 & 16384) != 0 ? uiLayout.tabIconBg : false, (r73 & 32768) != 0 ? uiLayout.tabWidthDp : 0, (r73 & 65536) != 0 ? uiLayout.miniStyle : null, (r73 & 131072) != 0 ? uiLayout.miniHeightDp : 0, (r73 & 262144) != 0 ? uiLayout.miniCornerDp : 0, (r73 & 524288) != 0 ? uiLayout.miniRoundCover : false, (r73 & 1048576) != 0 ? uiLayout.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? uiLayout.showMiniQuality : false, (r73 & 4194304) != 0 ? uiLayout.showMiniProgress : false, (r73 & 8388608) != 0 ? uiLayout.showMiniQueue : false, (r73 & 16777216) != 0 ? uiLayout.homePaddingDp : 0, (r73 & 33554432) != 0 ? uiLayout.headerFontSp : 0, (r73 & 67108864) != 0 ? uiLayout.showGreeting : false, (r73 & 134217728) != 0 ? uiLayout.showSearchBar : false, (r73 & 268435456) != 0 ? uiLayout.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? uiLayout.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? uiLayout.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? uiLayout.quickEntryWidthDp : 0, (r74 & 1) != 0 ? uiLayout.gridColumns : 0, (r74 & 2) != 0 ? uiLayout.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? uiLayout.playlistCardCornerDp : 0, (r74 & 8) != 0 ? uiLayout.rankCoverSizeDp : 0, (r74 & 16) != 0 ? uiLayout.homeBlocks : null, (r74 & 32) != 0 ? uiLayout.playerControlSizeDp : 0, (r74 & 64) != 0 ? uiLayout.playerLyricFontSp : 0, (r74 & 128) != 0 ? uiLayout.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? uiLayout.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? uiLayout.showPlayerQuality : false, (r74 & 1024) != 0 ? uiLayout.seekBarHeightDp : 0, (r74 & 2048) != 0 ? uiLayout.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? uiLayout.bearTheme : false, (r74 & 8192) != 0 ? uiLayout.catTheme : false, (r74 & 16384) != 0 ? uiLayout.whaleTheme : false, (r74 & 32768) != 0 ? uiLayout.ragdollTheme : false, (r74 & 65536) != 0 ? uiLayout.showBearHero : false, (r74 & 131072) != 0 ? uiLayout.showBearEmpty : false, (r74 & 262144) != 0 ? uiLayout.iconPack : this.f11350o);
                return copy3;
        }
    }
}
