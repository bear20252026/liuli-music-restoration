/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.V
 */
package l3;

import N.U0;
import com.liuli.music.data.AppSettings;
import g0.C0743u;
import i0.C0814g;
import i0.C0815h;
import i0.InterfaceC0811d;
import java.util.List;
import m3.NowPlayingScreen;
import n3.C1159d;

/* loaded from: classes.dex */
public final /* synthetic */ class V implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11159n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f11160o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f11161p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11162q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11163r;

    public /* synthetic */ V(float f5, boolean z4, C1159d c1159d, p.G g5) {
        this.f11160o = f5;
        this.f11161p = z4;
        this.f11162q = c1159d;
        this.f11163r = g5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AppSettings copy;
        Object obj2 = this.f11162q;
        Object obj3 = this.f11163r;
        switch (this.f11159n) {
            case 0:
                AppSettings appSettings = (AppSettings) obj;
                C3.l.f(appSettings, "it");
                copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : this.f11161p, (r60 & 1073741824) != 0 ? appSettings.eqPreset : (String) obj2, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : (List) obj3, (r61 & 1) != 0 ? appSettings.eqPreamp : this.f11160o, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                return copy;
            default:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d, "$this$Canvas");
                float B4 = interfaceC0811d.B(this.f11160o) / 2;
                for (int i5 = 0; i5 < 3; i5++) {
                    List list = NowPlayingScreen.f12327a;
                    float floatValue = ((i5 / 3.0f) + ((Number) ((U0) obj3).getValue()).floatValue()) % 1.0f;
                    interfaceC0811d.R(C0743u.c(this.f11161p ? (1.0f - floatValue) * 0.45f : 0.08f, ((C1159d) obj2).f12769b), (floatValue * B4 * 0.6f) + B4, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : new C0815h(((1 - floatValue) * 6.0f) + 3.0f, 0.0f, 0, 0, 30), null, 3);
                }
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ V(boolean z4, String str, List list, float f5) {
        this.f11161p = z4;
        this.f11162q = str;
        this.f11163r = list;
        this.f11160o = f5;
    }
}
