/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.C0963e
 */
package l3;

import N.U0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.Source;
import e1.AvatarComponents;
import f0.C0702f;
import g0.C0743u;
import i0.InterfaceC0811d;
import java.util.ArrayList;
import java.util.List;
import n3.C1159d;
import p3.AbstractC1306n;

/* renamed from: l3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0963e implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11224n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f11225o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f11226p;

    public /* synthetic */ C0963e(int i5, Object obj, boolean z4) {
        this.f11224n = i5;
        this.f11225o = z4;
        this.f11226p = obj;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AppSettings copy;
        List j02;
        AppSettings copy2;
        switch (this.f11224n) {
            case 0:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d, "$this$Canvas");
                boolean z4 = this.f11225o;
                C1159d c1159d = (C1159d) this.f11226p;
                long c5 = z4 ? c1159d.f12769b : C0743u.c(0.25f, c1159d.f12773f);
                float b5 = C0702f.b(interfaceC0811d.d()) / 2;
                InterfaceC0811d.C0(interfaceC0811d, c5, 0L, 0L, AvatarComponents.b(b5, b5), 246);
                return o3.z.f13166a;
            case 1:
                AppSettings appSettings = (AppSettings) obj;
                C3.l.f(appSettings, "it");
                copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : this.f11225o, (r60 & 512) != 0 ? appSettings.speed : ((Number) ((U0) this.f11226p).getValue()).floatValue(), (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                return copy;
            default:
                AppSettings appSettings2 = (AppSettings) obj;
                C3.l.f(appSettings2, "cur");
                boolean z5 = this.f11225o;
                Source source = (Source) this.f11226p;
                if (z5) {
                    List<String> disabledSources = appSettings2.getDisabledSources();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : disabledSources) {
                        if (!C3.l.a((String) obj2, source.name())) {
                            arrayList.add(obj2);
                        }
                    }
                    j02 = arrayList;
                } else {
                    j02 = AbstractC1306n.j0(AbstractC1306n.y0(appSettings2.getDisabledSources(), source.name()));
                }
                copy2 = appSettings2.copy((r60 & 1) != 0 ? appSettings2.playQuality : null, (r60 & 2) != 0 ? appSettings2.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings2.lowDataMode : false, (r60 & 8) != 0 ? appSettings2.fadeInOut : false, (r60 & 16) != 0 ? appSettings2.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings2.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings2.autoNextOnError : false, (r60 & 128) != 0 ? appSettings2.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings2.rememberSpeed : false, (r60 & 512) != 0 ? appSettings2.speed : 0.0f, (r60 & 1024) != 0 ? appSettings2.repeatMode : null, (r60 & 2048) != 0 ? appSettings2.downloadQuality : null, (r60 & 4096) != 0 ? appSettings2.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings2.downloadLyric : false, (r60 & 16384) != 0 ? appSettings2.showTranslation : false, (r60 & 32768) != 0 ? appSettings2.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings2.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings2.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings2.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings2.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings2.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings2.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings2.playerStyle : null, (r60 & 8388608) != 0 ? appSettings2.themeMode : null, (r60 & 16777216) != 0 ? appSettings2.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings2.uiPreset : null, (r60 & 67108864) != 0 ? appSettings2.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings2.ui : null, (r60 & 268435456) != 0 ? appSettings2.appIcon : null, (r60 & 536870912) != 0 ? appSettings2.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings2.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings2.eqGains : null, (r61 & 1) != 0 ? appSettings2.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings2.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings2.nickname : null, (r61 & 8) != 0 ? appSettings2.signature : null, (r61 & 16) != 0 ? appSettings2.avatarPath : null, (r61 & 32) != 0 ? appSettings2.bannerIndex : 0, (r61 & 64) != 0 ? appSettings2.searchSource : (z5 || !C3.l.a(appSettings2.getSearchSource(), source.name())) ? appSettings2.getSearchSource() : "ALL", (r61 & 128) != 0 ? appSettings2.searchHistory : null, (r61 & 256) != 0 ? appSettings2.disabledSources : j02, (r61 & 512) != 0 ? appSettings2.playerShortcuts : null);
                return copy2;
        }
    }
}
