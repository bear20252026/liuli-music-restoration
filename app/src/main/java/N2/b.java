/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】N2.b
 */
package N2;

import B2.I;
import B2.M;
import C3.l;
import L2.CookieProvider;
import N.C0349e0;
import a4.Q;
import a4.U;
import a4.f0;
import android.content.Context;
import android.view.WindowManager;
import com.liuli.music.data.AppIconPack;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.BaseStyle;
import com.liuli.music.data.DownloadedSong;
import com.liuli.music.data.LauncherIcon;
import com.liuli.music.data.LibraryData;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.MiniStyle;
import com.liuli.music.data.NavStyle;
import com.liuli.music.data.RepeatMode;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import com.liuli.music.data.ThemeMode;
import com.liuli.music.data.UiLayout;
import com.liuli.music.data.UiPreset;
import com.liuli.music.data.source.KugouSource;
import i3.ServiceLocator;
import l3.N;
import m3.T1;
import o3.z;
import p3.C1314v;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5979n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f5980o;

    public /* synthetic */ b(int i5, Object obj) {
        this.f5979n = i5;
        this.f5980o = obj;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [B2.e0, java.lang.Object] */
    @Override // B3.c
    public final Object invoke(Object obj) {
        Y3.h h5;
        LibraryData addDownload$lambda$27;
        LibraryData addRecent$lambda$21;
        AppSettings copy;
        AppSettings copy2;
        AppSettings copy3;
        UiLayout copy4;
        AppSettings copy5;
        UiLayout copy6;
        UiLayout copy7;
        String str;
        AppSettings copy8;
        C1314v c1314v = C1314v.f13647n;
        int i5 = 1;
        z zVar = z.f13166a;
        Object obj2 = this.f5980o;
        switch (this.f5979n) {
            case 0:
                ((g) obj2).f6009x = true;
                return zVar;
            case 1:
                Y3.a aVar = (Y3.a) obj;
                l.f(aVar, "$this$buildSerialDescriptor");
                Y3.a.a(aVar, "type", f0.f8121b);
                h5 = m4.d.h("kotlinx.serialization.Polymorphic<" + ((C3.f) ((W3.d) obj2).f7676a).b() + '>', Y3.j.f7896m, new Y3.g[0], new CookieProvider(4));
                Y3.a.a(aVar, "value", h5);
                aVar.f7861b = c1314v;
                return zVar;
            case 2:
                int intValue = ((Integer) obj).intValue();
                StringBuilder sb = new StringBuilder();
                Y3.h hVar = (Y3.h) obj2;
                sb.append(hVar.f7886f[intValue]);
                sb.append(": ");
                sb.append(hVar.f7887g[intValue].b());
                return sb.toString();
            case 3:
                Y3.a aVar2 = (Y3.a) obj;
                l.f(aVar2, "$this$buildSerialDescriptor");
                ((Q) obj2).getClass();
                aVar2.f7861b = c1314v;
                return zVar;
            case 4:
                int intValue2 = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                U u4 = (U) obj2;
                sb2.append(u4.f8094e[intValue2]);
                sb2.append(": ");
                sb2.append(u4.k(intValue2).b());
                return sb2.toString();
            case AbstractC1557c.f15657f /* 5 */:
                addDownload$lambda$27 = LibraryRepo.addDownload$lambda$27((DownloadedSong) obj2, (LibraryData) obj);
                return addDownload$lambda$27;
            case AbstractC1557c.f15655d /* 6 */:
                addRecent$lambda$21 = LibraryRepo.addRecent$lambda$21((Song) obj2, (LibraryData) obj);
                return addRecent$lambda$21;
            case 7:
                return KugouSource.b((KugouSource) obj2, (K3.h) obj);
            case 8:
                AppSettings appSettings = (AppSettings) obj;
                l.f(appSettings, "it");
                copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : ((WindowManager.LayoutParams) obj2).y, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                return copy;
            case AbstractC1557c.f15654c /* 9 */:
                AppSettings appSettings2 = (AppSettings) obj;
                l.f(appSettings2, "it");
                copy2 = appSettings2.copy((r60 & 1) != 0 ? appSettings2.playQuality : null, (r60 & 2) != 0 ? appSettings2.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings2.lowDataMode : false, (r60 & 8) != 0 ? appSettings2.fadeInOut : false, (r60 & 16) != 0 ? appSettings2.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings2.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings2.autoNextOnError : false, (r60 & 128) != 0 ? appSettings2.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings2.rememberSpeed : false, (r60 & 512) != 0 ? appSettings2.speed : 0.0f, (r60 & 1024) != 0 ? appSettings2.repeatMode : (RepeatMode) obj2, (r60 & 2048) != 0 ? appSettings2.downloadQuality : null, (r60 & 4096) != 0 ? appSettings2.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings2.downloadLyric : false, (r60 & 16384) != 0 ? appSettings2.showTranslation : false, (r60 & 32768) != 0 ? appSettings2.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings2.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings2.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings2.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings2.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings2.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings2.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings2.playerStyle : null, (r60 & 8388608) != 0 ? appSettings2.themeMode : null, (r60 & 16777216) != 0 ? appSettings2.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings2.uiPreset : null, (r60 & 67108864) != 0 ? appSettings2.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings2.ui : null, (r60 & 268435456) != 0 ? appSettings2.appIcon : null, (r60 & 536870912) != 0 ? appSettings2.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings2.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings2.eqGains : null, (r61 & 1) != 0 ? appSettings2.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings2.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings2.nickname : null, (r61 & 8) != 0 ? appSettings2.signature : null, (r61 & 16) != 0 ? appSettings2.avatarPath : null, (r61 & 32) != 0 ? appSettings2.bannerIndex : 0, (r61 & 64) != 0 ? appSettings2.searchSource : null, (r61 & 128) != 0 ? appSettings2.searchHistory : null, (r61 & 256) != 0 ? appSettings2.disabledSources : null, (r61 & 512) != 0 ? appSettings2.playerShortcuts : null);
                return copy2;
            case AbstractC1557c.f15656e /* 10 */:
                B2.Q q5 = (B2.Q) obj;
                l.f(q5, "$this$navigate");
                int i6 = I.f479B;
                q5.f543d = android.support.v4.media.session.b.o(((M) obj2).g()).f467t;
                ?? obj3 = new Object();
                obj3.f579a = true;
                q5.f544e = obj3.f579a;
                q5.f541b = true;
                q5.f542c = true;
                return zVar;
            case 11:
                ((C0349e0) obj2).k(((Float) obj).floatValue());
                return zVar;
            case 12:
                AppSettings appSettings3 = (AppSettings) obj;
                l.f(appSettings3, "it");
                return ((UiPreset) obj2).applyTo(appSettings3);
            case 13:
                AppSettings appSettings4 = (AppSettings) obj;
                l.f(appSettings4, "it");
                copy3 = appSettings4.copy((r60 & 1) != 0 ? appSettings4.playQuality : null, (r60 & 2) != 0 ? appSettings4.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings4.lowDataMode : false, (r60 & 8) != 0 ? appSettings4.fadeInOut : false, (r60 & 16) != 0 ? appSettings4.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings4.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings4.autoNextOnError : false, (r60 & 128) != 0 ? appSettings4.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings4.rememberSpeed : false, (r60 & 512) != 0 ? appSettings4.speed : 0.0f, (r60 & 1024) != 0 ? appSettings4.repeatMode : null, (r60 & 2048) != 0 ? appSettings4.downloadQuality : null, (r60 & 4096) != 0 ? appSettings4.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings4.downloadLyric : false, (r60 & 16384) != 0 ? appSettings4.showTranslation : false, (r60 & 32768) != 0 ? appSettings4.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings4.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings4.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings4.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings4.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings4.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings4.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings4.playerStyle : null, (r60 & 8388608) != 0 ? appSettings4.themeMode : null, (r60 & 16777216) != 0 ? appSettings4.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings4.uiPreset : null, (r60 & 67108864) != 0 ? appSettings4.uiCustomized : true, (r60 & 134217728) != 0 ? appSettings4.ui : (UiLayout) ((B3.c) obj2).invoke(appSettings4.getUi()), (r60 & 268435456) != 0 ? appSettings4.appIcon : null, (r60 & 536870912) != 0 ? appSettings4.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings4.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings4.eqGains : null, (r61 & 1) != 0 ? appSettings4.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings4.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings4.nickname : null, (r61 & 8) != 0 ? appSettings4.signature : null, (r61 & 16) != 0 ? appSettings4.avatarPath : null, (r61 & 32) != 0 ? appSettings4.bannerIndex : 0, (r61 & 64) != 0 ? appSettings4.searchSource : null, (r61 & 128) != 0 ? appSettings4.searchHistory : null, (r61 & 256) != 0 ? appSettings4.disabledSources : null, (r61 & 512) != 0 ? appSettings4.playerShortcuts : null);
                return copy3;
            case 14:
                UiLayout uiLayout = (UiLayout) obj;
                l.f(uiLayout, "c");
                copy4 = uiLayout.copy((r73 & 1) != 0 ? uiLayout.cornerDp : 0, (r73 & 2) != 0 ? uiLayout.glassStrength : 0.0f, (r73 & 4) != 0 ? uiLayout.borderAlpha : 0.0f, (r73 & 8) != 0 ? uiLayout.blurRadiusDp : 0, (r73 & 16) != 0 ? uiLayout.backdropDim : 0.0f, (r73 & 32) != 0 ? uiLayout.aurora : false, (r73 & 64) != 0 ? uiLayout.baseStyle : null, (r73 & 128) != 0 ? uiLayout.sectionFontSp : 0, (r73 & 256) != 0 ? uiLayout.smallTagRadiusDp : 0, (r73 & 512) != 0 ? uiLayout.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? uiLayout.navStyle : (NavStyle) obj2, (r73 & 2048) != 0 ? uiLayout.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? uiLayout.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? uiLayout.showTabLabels : false, (r73 & 16384) != 0 ? uiLayout.tabIconBg : false, (r73 & 32768) != 0 ? uiLayout.tabWidthDp : 0, (r73 & 65536) != 0 ? uiLayout.miniStyle : null, (r73 & 131072) != 0 ? uiLayout.miniHeightDp : 0, (r73 & 262144) != 0 ? uiLayout.miniCornerDp : 0, (r73 & 524288) != 0 ? uiLayout.miniRoundCover : false, (r73 & 1048576) != 0 ? uiLayout.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? uiLayout.showMiniQuality : false, (r73 & 4194304) != 0 ? uiLayout.showMiniProgress : false, (r73 & 8388608) != 0 ? uiLayout.showMiniQueue : false, (r73 & 16777216) != 0 ? uiLayout.homePaddingDp : 0, (r73 & 33554432) != 0 ? uiLayout.headerFontSp : 0, (r73 & 67108864) != 0 ? uiLayout.showGreeting : false, (r73 & 134217728) != 0 ? uiLayout.showSearchBar : false, (r73 & 268435456) != 0 ? uiLayout.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? uiLayout.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? uiLayout.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? uiLayout.quickEntryWidthDp : 0, (r74 & 1) != 0 ? uiLayout.gridColumns : 0, (r74 & 2) != 0 ? uiLayout.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? uiLayout.playlistCardCornerDp : 0, (r74 & 8) != 0 ? uiLayout.rankCoverSizeDp : 0, (r74 & 16) != 0 ? uiLayout.homeBlocks : null, (r74 & 32) != 0 ? uiLayout.playerControlSizeDp : 0, (r74 & 64) != 0 ? uiLayout.playerLyricFontSp : 0, (r74 & 128) != 0 ? uiLayout.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? uiLayout.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? uiLayout.showPlayerQuality : false, (r74 & 1024) != 0 ? uiLayout.seekBarHeightDp : 0, (r74 & 2048) != 0 ? uiLayout.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? uiLayout.bearTheme : false, (r74 & 8192) != 0 ? uiLayout.catTheme : false, (r74 & 16384) != 0 ? uiLayout.whaleTheme : false, (r74 & 32768) != 0 ? uiLayout.ragdollTheme : false, (r74 & 65536) != 0 ? uiLayout.showBearHero : false, (r74 & 131072) != 0 ? uiLayout.showBearEmpty : false, (r74 & 262144) != 0 ? uiLayout.iconPack : null);
                return copy4;
            case 15:
                AppSettings appSettings5 = (AppSettings) obj;
                l.f(appSettings5, "it");
                copy5 = appSettings5.copy((r60 & 1) != 0 ? appSettings5.playQuality : null, (r60 & 2) != 0 ? appSettings5.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings5.lowDataMode : false, (r60 & 8) != 0 ? appSettings5.fadeInOut : false, (r60 & 16) != 0 ? appSettings5.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings5.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings5.autoNextOnError : false, (r60 & 128) != 0 ? appSettings5.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings5.rememberSpeed : false, (r60 & 512) != 0 ? appSettings5.speed : 0.0f, (r60 & 1024) != 0 ? appSettings5.repeatMode : null, (r60 & 2048) != 0 ? appSettings5.downloadQuality : null, (r60 & 4096) != 0 ? appSettings5.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings5.downloadLyric : false, (r60 & 16384) != 0 ? appSettings5.showTranslation : false, (r60 & 32768) != 0 ? appSettings5.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings5.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings5.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings5.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings5.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings5.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings5.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings5.playerStyle : null, (r60 & 8388608) != 0 ? appSettings5.themeMode : (ThemeMode) obj2, (r60 & 16777216) != 0 ? appSettings5.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings5.uiPreset : null, (r60 & 67108864) != 0 ? appSettings5.uiCustomized : true, (r60 & 134217728) != 0 ? appSettings5.ui : null, (r60 & 268435456) != 0 ? appSettings5.appIcon : null, (r60 & 536870912) != 0 ? appSettings5.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings5.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings5.eqGains : null, (r61 & 1) != 0 ? appSettings5.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings5.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings5.nickname : null, (r61 & 8) != 0 ? appSettings5.signature : null, (r61 & 16) != 0 ? appSettings5.avatarPath : null, (r61 & 32) != 0 ? appSettings5.bannerIndex : 0, (r61 & 64) != 0 ? appSettings5.searchSource : null, (r61 & 128) != 0 ? appSettings5.searchHistory : null, (r61 & 256) != 0 ? appSettings5.disabledSources : null, (r61 & 512) != 0 ? appSettings5.playerShortcuts : null);
                return copy5;
            case 16:
                AppIconPack appIconPack = (AppIconPack) obj;
                l.f(appIconPack, "ip");
                ServiceLocator.i().update(new N(appIconPack, i5));
                LauncherIcon.INSTANCE.apply((Context) obj2, appIconPack);
                return zVar;
            case 17:
                UiLayout uiLayout2 = (UiLayout) obj;
                l.f(uiLayout2, "c");
                copy6 = uiLayout2.copy((r73 & 1) != 0 ? uiLayout2.cornerDp : 0, (r73 & 2) != 0 ? uiLayout2.glassStrength : 0.0f, (r73 & 4) != 0 ? uiLayout2.borderAlpha : 0.0f, (r73 & 8) != 0 ? uiLayout2.blurRadiusDp : 0, (r73 & 16) != 0 ? uiLayout2.backdropDim : 0.0f, (r73 & 32) != 0 ? uiLayout2.aurora : false, (r73 & 64) != 0 ? uiLayout2.baseStyle : null, (r73 & 128) != 0 ? uiLayout2.sectionFontSp : 0, (r73 & 256) != 0 ? uiLayout2.smallTagRadiusDp : 0, (r73 & 512) != 0 ? uiLayout2.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? uiLayout2.navStyle : null, (r73 & 2048) != 0 ? uiLayout2.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? uiLayout2.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? uiLayout2.showTabLabels : false, (r73 & 16384) != 0 ? uiLayout2.tabIconBg : false, (r73 & 32768) != 0 ? uiLayout2.tabWidthDp : 0, (r73 & 65536) != 0 ? uiLayout2.miniStyle : (MiniStyle) obj2, (r73 & 131072) != 0 ? uiLayout2.miniHeightDp : 0, (r73 & 262144) != 0 ? uiLayout2.miniCornerDp : 0, (r73 & 524288) != 0 ? uiLayout2.miniRoundCover : false, (r73 & 1048576) != 0 ? uiLayout2.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? uiLayout2.showMiniQuality : false, (r73 & 4194304) != 0 ? uiLayout2.showMiniProgress : false, (r73 & 8388608) != 0 ? uiLayout2.showMiniQueue : false, (r73 & 16777216) != 0 ? uiLayout2.homePaddingDp : 0, (r73 & 33554432) != 0 ? uiLayout2.headerFontSp : 0, (r73 & 67108864) != 0 ? uiLayout2.showGreeting : false, (r73 & 134217728) != 0 ? uiLayout2.showSearchBar : false, (r73 & 268435456) != 0 ? uiLayout2.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? uiLayout2.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? uiLayout2.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? uiLayout2.quickEntryWidthDp : 0, (r74 & 1) != 0 ? uiLayout2.gridColumns : 0, (r74 & 2) != 0 ? uiLayout2.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? uiLayout2.playlistCardCornerDp : 0, (r74 & 8) != 0 ? uiLayout2.rankCoverSizeDp : 0, (r74 & 16) != 0 ? uiLayout2.homeBlocks : null, (r74 & 32) != 0 ? uiLayout2.playerControlSizeDp : 0, (r74 & 64) != 0 ? uiLayout2.playerLyricFontSp : 0, (r74 & 128) != 0 ? uiLayout2.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? uiLayout2.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? uiLayout2.showPlayerQuality : false, (r74 & 1024) != 0 ? uiLayout2.seekBarHeightDp : 0, (r74 & 2048) != 0 ? uiLayout2.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? uiLayout2.bearTheme : false, (r74 & 8192) != 0 ? uiLayout2.catTheme : false, (r74 & 16384) != 0 ? uiLayout2.whaleTheme : false, (r74 & 32768) != 0 ? uiLayout2.ragdollTheme : false, (r74 & 65536) != 0 ? uiLayout2.showBearHero : false, (r74 & 131072) != 0 ? uiLayout2.showBearEmpty : false, (r74 & 262144) != 0 ? uiLayout2.iconPack : null);
                return copy6;
            case 18:
                UiLayout uiLayout3 = (UiLayout) obj;
                l.f(uiLayout3, "c");
                copy7 = uiLayout3.copy((r73 & 1) != 0 ? uiLayout3.cornerDp : 0, (r73 & 2) != 0 ? uiLayout3.glassStrength : 0.0f, (r73 & 4) != 0 ? uiLayout3.borderAlpha : 0.0f, (r73 & 8) != 0 ? uiLayout3.blurRadiusDp : 0, (r73 & 16) != 0 ? uiLayout3.backdropDim : 0.0f, (r73 & 32) != 0 ? uiLayout3.aurora : false, (r73 & 64) != 0 ? uiLayout3.baseStyle : (BaseStyle) obj2, (r73 & 128) != 0 ? uiLayout3.sectionFontSp : 0, (r73 & 256) != 0 ? uiLayout3.smallTagRadiusDp : 0, (r73 & 512) != 0 ? uiLayout3.songCoverRadiusDp : 0, (r73 & 1024) != 0 ? uiLayout3.navStyle : null, (r73 & 2048) != 0 ? uiLayout3.bottomBarHeightDp : 0, (r73 & 4096) != 0 ? uiLayout3.bottomBarCornerDp : 0, (r73 & 8192) != 0 ? uiLayout3.showTabLabels : false, (r73 & 16384) != 0 ? uiLayout3.tabIconBg : false, (r73 & 32768) != 0 ? uiLayout3.tabWidthDp : 0, (r73 & 65536) != 0 ? uiLayout3.miniStyle : null, (r73 & 131072) != 0 ? uiLayout3.miniHeightDp : 0, (r73 & 262144) != 0 ? uiLayout3.miniCornerDp : 0, (r73 & 524288) != 0 ? uiLayout3.miniRoundCover : false, (r73 & 1048576) != 0 ? uiLayout3.miniCoverSizeDp : 0, (r73 & 2097152) != 0 ? uiLayout3.showMiniQuality : false, (r73 & 4194304) != 0 ? uiLayout3.showMiniProgress : false, (r73 & 8388608) != 0 ? uiLayout3.showMiniQueue : false, (r73 & 16777216) != 0 ? uiLayout3.homePaddingDp : 0, (r73 & 33554432) != 0 ? uiLayout3.headerFontSp : 0, (r73 & 67108864) != 0 ? uiLayout3.showGreeting : false, (r73 & 134217728) != 0 ? uiLayout3.showSearchBar : false, (r73 & 268435456) != 0 ? uiLayout3.searchBarHeightDp : 0, (r73 & 536870912) != 0 ? uiLayout3.bannerRatio : 0.0f, (r73 & 1073741824) != 0 ? uiLayout3.bannerCornerDp : 0, (r73 & Integer.MIN_VALUE) != 0 ? uiLayout3.quickEntryWidthDp : 0, (r74 & 1) != 0 ? uiLayout3.gridColumns : 0, (r74 & 2) != 0 ? uiLayout3.playlistCardRatio : 0.0f, (r74 & 4) != 0 ? uiLayout3.playlistCardCornerDp : 0, (r74 & 8) != 0 ? uiLayout3.rankCoverSizeDp : 0, (r74 & 16) != 0 ? uiLayout3.homeBlocks : null, (r74 & 32) != 0 ? uiLayout3.playerControlSizeDp : 0, (r74 & 64) != 0 ? uiLayout3.playerLyricFontSp : 0, (r74 & 128) != 0 ? uiLayout3.lyricLineSpacingSp : 0, (r74 & 256) != 0 ? uiLayout3.lyricPaddingHorizontalDp : 0, (r74 & 512) != 0 ? uiLayout3.showPlayerQuality : false, (r74 & 1024) != 0 ? uiLayout3.seekBarHeightDp : 0, (r74 & 2048) != 0 ? uiLayout3.playerBackdropDim : 0.0f, (r74 & 4096) != 0 ? uiLayout3.bearTheme : false, (r74 & 8192) != 0 ? uiLayout3.catTheme : false, (r74 & 16384) != 0 ? uiLayout3.whaleTheme : false, (r74 & 32768) != 0 ? uiLayout3.ragdollTheme : false, (r74 & 65536) != 0 ? uiLayout3.showBearHero : false, (r74 & 131072) != 0 ? uiLayout3.showBearEmpty : false, (r74 & 262144) != 0 ? uiLayout3.iconPack : null);
                return copy7;
            case 19:
                String str2 = (String) obj;
                l.f(str2, "it");
                T1 t12 = (T1) obj2;
                t12.getClass();
                t12.f12173b.setValue(str2);
                return zVar;
            default:
                AppSettings appSettings6 = (AppSettings) obj;
                l.f(appSettings6, "it");
                Source source = (Source) obj2;
                if (source == null || (str = source.name()) == null) {
                    str = "ALL";
                }
                copy8 = appSettings6.copy((r60 & 1) != 0 ? appSettings6.playQuality : null, (r60 & 2) != 0 ? appSettings6.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings6.lowDataMode : false, (r60 & 8) != 0 ? appSettings6.fadeInOut : false, (r60 & 16) != 0 ? appSettings6.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings6.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings6.autoNextOnError : false, (r60 & 128) != 0 ? appSettings6.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings6.rememberSpeed : false, (r60 & 512) != 0 ? appSettings6.speed : 0.0f, (r60 & 1024) != 0 ? appSettings6.repeatMode : null, (r60 & 2048) != 0 ? appSettings6.downloadQuality : null, (r60 & 4096) != 0 ? appSettings6.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings6.downloadLyric : false, (r60 & 16384) != 0 ? appSettings6.showTranslation : false, (r60 & 32768) != 0 ? appSettings6.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings6.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings6.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings6.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings6.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings6.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings6.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings6.playerStyle : null, (r60 & 8388608) != 0 ? appSettings6.themeMode : null, (r60 & 16777216) != 0 ? appSettings6.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings6.uiPreset : null, (r60 & 67108864) != 0 ? appSettings6.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings6.ui : null, (r60 & 268435456) != 0 ? appSettings6.appIcon : null, (r60 & 536870912) != 0 ? appSettings6.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings6.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings6.eqGains : null, (r61 & 1) != 0 ? appSettings6.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings6.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings6.nickname : null, (r61 & 8) != 0 ? appSettings6.signature : null, (r61 & 16) != 0 ? appSettings6.avatarPath : null, (r61 & 32) != 0 ? appSettings6.bannerIndex : 0, (r61 & 64) != 0 ? appSettings6.searchSource : str, (r61 & 128) != 0 ? appSettings6.searchHistory : null, (r61 & 256) != 0 ? appSettings6.disabledSources : null, (r61 & 512) != 0 ? appSettings6.playerShortcuts : null);
                return copy8;
        }
    }
}
