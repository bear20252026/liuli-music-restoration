/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.M0
 */
package m3;

import com.liuli.music.data.AppSettings;
import com.liuli.music.data.SettingsRepoKt;
import com.liuli.music.data.Source;
import com.liuli.music.data.UserPlaylist;
import e1.AvatarComponents;
import e4.PlaylistImportScreen;
import f0.C0702f;
import g0.C0743u;
import i0.C0814g;
import i0.C0815h;
import i0.InterfaceC0811d;
import i3.ServiceLocator;
import j3.PlaybackController;
import o.AbstractC1166E;
import o.C1201o;
import p.AbstractC1244d;
import p3.AbstractC1307o;
import p3.C1314v;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class M0 implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12055n;

    public /* synthetic */ M0(int i5) {
        this.f12055n = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AppSettings copy;
        String name;
        AppSettings copy2;
        AppSettings copy3;
        AppSettings copy4;
        AppSettings copy5;
        switch (this.f12055n) {
            case 0:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(AbstractC1244d.r(260, 0, null, 6), 2).a(AbstractC1166E.d(AbstractC1244d.r(260, 0, null, 6), 0.94f, 4)), AbstractC1166E.c(AbstractC1244d.r(180, 0, null, 6), 2).a(AbstractC1166E.e(AbstractC1244d.r(180, 0, null, 6), 0.96f, 4)));
            case 1:
                ServiceLocator.h().f10490b.f10389f.V0(((Long) obj).longValue(), 5);
                return o3.z.f13166a;
            case 2:
                AppSettings appSettings = (AppSettings) obj;
                C3.l.f(appSettings, "it");
                copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : SettingsRepoKt.getDefaultPlayerShortcuts());
                return copy;
            case 3:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d, "$this$Canvas");
                float c5 = C0702f.c(interfaceC0811d.d()) / 2;
                interfaceC0811d.R(g0.L.c(872415231), c5, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                float f5 = c5 * 0.97f;
                InterfaceC0811d.f0(interfaceC0811d, d.F.E(AbstractC1307o.W(new C0743u(g0.L.d(4280953390L)), new C0743u(g0.L.d(4278913805L))), 0L, f5, 10), f5, 0L, 124);
                for (float f6 = 0.95f * c5; f6 > 0.66f * c5; f6 -= 4.5f) {
                    interfaceC0811d.R(g0.L.c(352321535), f6, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : new C0815h(1.0f, 0.0f, 0, 0, 30), null, 3);
                }
                long j5 = C0743u.f9686f;
                interfaceC0811d.W(d.F.F(AbstractC1307o.W(new C0743u(j5), new C0743u(g0.L.c(587202559)), new C0743u(j5), new C0743u(j5), new C0743u(g0.L.c(419430399)), new C0743u(j5))), 0L, InterfaceC0811d.B0(interfaceC0811d.d(), 0L), 1.0f, C0814g.f9978a, null, 3);
                return o3.z.f13166a;
            case 4:
                InterfaceC0811d interfaceC0811d2 = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d2, "$this$Canvas");
                float d5 = C0702f.d(interfaceC0811d2.d()) * 0.15f;
                float b5 = C0702f.b(interfaceC0811d2.d()) * 0.06f;
                interfaceC0811d2.R(g0.L.d(4293519854L), 0.12f * C0702f.d(interfaceC0811d2.d()), (r19 & 4) != 0 ? interfaceC0811d2.Y() : e3.d.r(d5, b5), 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                interfaceC0811d2.R(g0.L.d(4290361794L), C0702f.d(interfaceC0811d2.d()) * 0.06f, (r19 & 4) != 0 ? interfaceC0811d2.Y() : e3.d.r(d5, b5), 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                interfaceC0811d2.I(g0.L.d(4293519854L), e3.d.r(d5, b5), e3.d.r(C0702f.d(interfaceC0811d2.d()) * 0.55f, C0702f.b(interfaceC0811d2.d()) * 0.78f), C0702f.d(interfaceC0811d2.d()) * 0.07f, (r22 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                interfaceC0811d2.I(g0.L.d(4293519854L), e3.d.r(C0702f.d(interfaceC0811d2.d()) * 0.55f, C0702f.b(interfaceC0811d2.d()) * 0.78f), e3.d.r(C0702f.d(interfaceC0811d2.d()) * 0.62f, C0702f.b(interfaceC0811d2.d()) * 0.92f), C0702f.d(interfaceC0811d2.d()) * 0.07f, (r22 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                InterfaceC0811d.C0(interfaceC0811d2, g0.L.d(4291809238L), e3.d.r(C0702f.d(interfaceC0811d2.d()) * 0.48f, C0702f.b(interfaceC0811d2.d()) * 0.88f), PlaylistImportScreen.i(C0702f.d(interfaceC0811d2.d()) * 0.3f, C0702f.b(interfaceC0811d2.d()) * 0.11f), AvatarComponents.b(6.0f, 6.0f), 240);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                UserPlaylist userPlaylist = (UserPlaylist) obj;
                C3.l.f(userPlaylist, "it");
                return userPlaylist.getId();
            case AbstractC1557c.f15655d /* 6 */:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(null, 3), AbstractC1166E.c(null, 3));
            case 7:
                Source source = (Source) obj;
                return (source == null || (name = source.name()) == null) ? "ALL" : name;
            case 8:
                AppSettings appSettings2 = (AppSettings) obj;
                C3.l.f(appSettings2, "it");
                copy2 = appSettings2.copy((r60 & 1) != 0 ? appSettings2.playQuality : null, (r60 & 2) != 0 ? appSettings2.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings2.lowDataMode : false, (r60 & 8) != 0 ? appSettings2.fadeInOut : false, (r60 & 16) != 0 ? appSettings2.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings2.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings2.autoNextOnError : false, (r60 & 128) != 0 ? appSettings2.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings2.rememberSpeed : false, (r60 & 512) != 0 ? appSettings2.speed : 0.0f, (r60 & 1024) != 0 ? appSettings2.repeatMode : null, (r60 & 2048) != 0 ? appSettings2.downloadQuality : null, (r60 & 4096) != 0 ? appSettings2.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings2.downloadLyric : false, (r60 & 16384) != 0 ? appSettings2.showTranslation : false, (r60 & 32768) != 0 ? appSettings2.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings2.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings2.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings2.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings2.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings2.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings2.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings2.playerStyle : null, (r60 & 8388608) != 0 ? appSettings2.themeMode : null, (r60 & 16777216) != 0 ? appSettings2.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings2.uiPreset : null, (r60 & 67108864) != 0 ? appSettings2.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings2.ui : null, (r60 & 268435456) != 0 ? appSettings2.appIcon : null, (r60 & 536870912) != 0 ? appSettings2.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings2.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings2.eqGains : null, (r61 & 1) != 0 ? appSettings2.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings2.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings2.nickname : null, (r61 & 8) != 0 ? appSettings2.signature : null, (r61 & 16) != 0 ? appSettings2.avatarPath : null, (r61 & 32) != 0 ? appSettings2.bannerIndex : 0, (r61 & 64) != 0 ? appSettings2.searchSource : null, (r61 & 128) != 0 ? appSettings2.searchHistory : C1314v.f13647n, (r61 & 256) != 0 ? appSettings2.disabledSources : null, (r61 & 512) != 0 ? appSettings2.playerShortcuts : null);
                return copy2;
            case AbstractC1557c.f15654c /* 9 */:
                Source source2 = (Source) obj;
                C3.l.f(source2, "it");
                return source2.name();
            case AbstractC1557c.f15656e /* 10 */:
                ServiceLocator.i().update(new l3.S(13, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 11:
                ServiceLocator.i().update(new l3.S(11, ((Boolean) obj).booleanValue()));
                j3.x h5 = ServiceLocator.h();
                D1.M m2 = h5.f10490b.f10389f;
                boolean pauseOnUnplug = h5.f10492d.getValue().getPauseOnUnplug();
                m2.y1();
                m2.f1399x.p(pauseOnUnplug);
                return o3.z.f13166a;
            case 12:
                ServiceLocator.i().update(new l3.S(10, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 13:
                AppSettings appSettings3 = (AppSettings) obj;
                C3.l.f(appSettings3, "it");
                copy3 = appSettings3.copy((r60 & 1) != 0 ? appSettings3.playQuality : null, (r60 & 2) != 0 ? appSettings3.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings3.lowDataMode : false, (r60 & 8) != 0 ? appSettings3.fadeInOut : false, (r60 & 16) != 0 ? appSettings3.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings3.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings3.autoNextOnError : false, (r60 & 128) != 0 ? appSettings3.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings3.rememberSpeed : false, (r60 & 512) != 0 ? appSettings3.speed : 0.0f, (r60 & 1024) != 0 ? appSettings3.repeatMode : null, (r60 & 2048) != 0 ? appSettings3.downloadQuality : null, (r60 & 4096) != 0 ? appSettings3.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings3.downloadLyric : false, (r60 & 16384) != 0 ? appSettings3.showTranslation : false, (r60 & 32768) != 0 ? appSettings3.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings3.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings3.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings3.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings3.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings3.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings3.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings3.playerStyle : null, (r60 & 8388608) != 0 ? appSettings3.themeMode : null, (r60 & 16777216) != 0 ? appSettings3.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings3.uiPreset : null, (r60 & 67108864) != 0 ? appSettings3.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings3.ui : null, (r60 & 268435456) != 0 ? appSettings3.appIcon : null, (r60 & 536870912) != 0 ? appSettings3.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings3.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings3.eqGains : null, (r61 & 1) != 0 ? appSettings3.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings3.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings3.nickname : null, (r61 & 8) != 0 ? appSettings3.signature : null, (r61 & 16) != 0 ? appSettings3.avatarPath : null, (r61 & 32) != 0 ? appSettings3.bannerIndex : 0, (r61 & 64) != 0 ? appSettings3.searchSource : null, (r61 & 128) != 0 ? appSettings3.searchHistory : null, (r61 & 256) != 0 ? appSettings3.disabledSources : C1314v.f13647n, (r61 & 512) != 0 ? appSettings3.playerShortcuts : null);
                return copy3;
            case 14:
                ServiceLocator.i().update(new l3.S(15, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 15:
                ServiceLocator.i().update(new l3.S(14, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 16:
                ServiceLocator.i().update(new l3.S(16, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 17:
                AppSettings appSettings4 = (AppSettings) obj;
                C3.l.f(appSettings4, "it");
                copy4 = appSettings4.copy((r60 & 1) != 0 ? appSettings4.playQuality : null, (r60 & 2) != 0 ? appSettings4.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings4.lowDataMode : false, (r60 & 8) != 0 ? appSettings4.fadeInOut : false, (r60 & 16) != 0 ? appSettings4.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings4.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings4.autoNextOnError : false, (r60 & 128) != 0 ? appSettings4.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings4.rememberSpeed : false, (r60 & 512) != 0 ? appSettings4.speed : 0.0f, (r60 & 1024) != 0 ? appSettings4.repeatMode : null, (r60 & 2048) != 0 ? appSettings4.downloadQuality : null, (r60 & 4096) != 0 ? appSettings4.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings4.downloadLyric : false, (r60 & 16384) != 0 ? appSettings4.showTranslation : false, (r60 & 32768) != 0 ? appSettings4.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings4.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings4.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings4.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings4.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings4.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings4.lockScreenStyle : -1, (r60 & 4194304) != 0 ? appSettings4.playerStyle : null, (r60 & 8388608) != 0 ? appSettings4.themeMode : null, (r60 & 16777216) != 0 ? appSettings4.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings4.uiPreset : null, (r60 & 67108864) != 0 ? appSettings4.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings4.ui : null, (r60 & 268435456) != 0 ? appSettings4.appIcon : null, (r60 & 536870912) != 0 ? appSettings4.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings4.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings4.eqGains : null, (r61 & 1) != 0 ? appSettings4.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings4.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings4.nickname : null, (r61 & 8) != 0 ? appSettings4.signature : null, (r61 & 16) != 0 ? appSettings4.avatarPath : null, (r61 & 32) != 0 ? appSettings4.bannerIndex : 0, (r61 & 64) != 0 ? appSettings4.searchSource : null, (r61 & 128) != 0 ? appSettings4.searchHistory : null, (r61 & 256) != 0 ? appSettings4.disabledSources : null, (r61 & 512) != 0 ? appSettings4.playerShortcuts : null);
                return copy4;
            case 18:
                AppSettings appSettings5 = (AppSettings) obj;
                C3.l.f(appSettings5, "it");
                copy5 = appSettings5.copy((r60 & 1) != 0 ? appSettings5.playQuality : null, (r60 & 2) != 0 ? appSettings5.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings5.lowDataMode : false, (r60 & 8) != 0 ? appSettings5.fadeInOut : false, (r60 & 16) != 0 ? appSettings5.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings5.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings5.autoNextOnError : false, (r60 & 128) != 0 ? appSettings5.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings5.rememberSpeed : false, (r60 & 512) != 0 ? appSettings5.speed : 0.0f, (r60 & 1024) != 0 ? appSettings5.repeatMode : null, (r60 & 2048) != 0 ? appSettings5.downloadQuality : null, (r60 & 4096) != 0 ? appSettings5.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings5.downloadLyric : false, (r60 & 16384) != 0 ? appSettings5.showTranslation : false, (r60 & 32768) != 0 ? appSettings5.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings5.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings5.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings5.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings5.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings5.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings5.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings5.playerStyle : null, (r60 & 8388608) != 0 ? appSettings5.themeMode : null, (r60 & 16777216) != 0 ? appSettings5.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings5.uiPreset : null, (r60 & 67108864) != 0 ? appSettings5.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings5.ui : null, (r60 & 268435456) != 0 ? appSettings5.appIcon : null, (r60 & 536870912) != 0 ? appSettings5.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings5.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings5.eqGains : null, (r61 & 1) != 0 ? appSettings5.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings5.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings5.nickname : null, (r61 & 8) != 0 ? appSettings5.signature : null, (r61 & 16) != 0 ? appSettings5.avatarPath : null, (r61 & 32) != 0 ? appSettings5.bannerIndex : 0, (r61 & 64) != 0 ? appSettings5.searchSource : null, (r61 & 128) != 0 ? appSettings5.searchHistory : C1314v.f13647n, (r61 & 256) != 0 ? appSettings5.disabledSources : null, (r61 & 512) != 0 ? appSettings5.playerShortcuts : null);
                return copy5;
            case 19:
                ServiceLocator.i().update(new l3.S(18, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 20:
                ServiceLocator.i().update(new l3.S(19, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            default:
                ServiceLocator.i().update(new PlaybackController(((Float) obj).floatValue(), 3));
                return o3.z.f13166a;
        }
    }
}
