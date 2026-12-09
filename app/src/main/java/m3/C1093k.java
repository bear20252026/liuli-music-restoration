/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1093k
 */
package m3;

import com.liuli.music.data.AppSettings;
import com.liuli.music.data.BaseStyle;
import com.liuli.music.data.DownloadTask;
import com.liuli.music.data.MiniStyle;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.Song;
import com.liuli.music.data.StyleDef;
import com.liuli.music.data.ThemeMode;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0743u;
import i0.C0814g;
import i0.C0815h;
import i0.InterfaceC0811d;
import i3.ServiceLocator;
import j3.PlaybackController;
import java.util.List;
import o.AbstractC1166E;
import o.C1201o;
import p.AbstractC1244d;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import v.AbstractC1557c;

/* renamed from: m3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1093k implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12441n;

    public /* synthetic */ C1093k(int i5) {
        this.f12441n = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AppSettings copy;
        switch (this.f12441n) {
            case 0:
                AbstractC1111q.g(new l3.S(5, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 1:
                AbstractC1111q.g(new l3.S(7, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 2:
                AbstractC1111q.g(new l3.S(6, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case 3:
                ThemeMode themeMode = (ThemeMode) obj;
                C3.l.f(themeMode, "m");
                ServiceLocator.i().update(new N2.b(15, themeMode));
                return o3.z.f13166a;
            case 4:
                BaseStyle baseStyle = (BaseStyle) obj;
                C3.l.f(baseStyle, "it");
                return baseStyle.getLabel();
            case AbstractC1557c.f15657f /* 5 */:
                BaseStyle baseStyle2 = (BaseStyle) obj;
                C3.l.f(baseStyle2, "it");
                AbstractC1111q.g(new N2.b(18, baseStyle2));
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                MiniStyle miniStyle = (MiniStyle) obj;
                C3.l.f(miniStyle, "it");
                return miniStyle.getLabel();
            case 7:
                MiniStyle miniStyle2 = (MiniStyle) obj;
                C3.l.f(miniStyle2, "it");
                AbstractC1111q.g(new N2.b(17, miniStyle2));
                return o3.z.f13166a;
            case 8:
                AbstractC1111q.g(new l3.S(9, ((Boolean) obj).booleanValue()));
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                AbstractC1111q.g(new l3.Y(((Integer) obj).intValue(), 4));
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                AbstractC1111q.g(new PlaybackController(((Float) obj).floatValue(), 2));
                return o3.z.f13166a;
            case 11:
                AbstractC1111q.g(new l3.Y(((Integer) obj).intValue(), 5));
                return o3.z.f13166a;
            case 12:
                List list = (List) obj;
                C3.l.f(list, "row");
                return ((PlaylistInfo) AbstractC1306n.m0(list)).getId();
            case 13:
                DownloadTask downloadTask = (DownloadTask) obj;
                C3.l.f(downloadTask, "it");
                return downloadTask.getId();
            case 14:
                List list2 = (List) obj;
                C3.l.f(list2, "row");
                return AbstractC0703a.h("top_row_", ((PlaylistInfo) AbstractC1306n.m0(list2)).getId());
            case 15:
                PlaylistInfo playlistInfo = (PlaylistInfo) obj;
                C3.l.f(playlistInfo, "it");
                return AbstractC0703a.h("top_", playlistInfo.getId());
            case 16:
                Song song = (Song) obj;
                C3.l.f(song, "it");
                return song.getKey();
            case 17:
                StyleDef styleDef = (StyleDef) obj;
                C3.l.f(styleDef, "it");
                return styleDef.getId();
            case 18:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(null, 3), AbstractC1166E.c(null, 3));
            case 19:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(null, 3), AbstractC1166E.c(null, 3));
            case 20:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.d(AbstractC1244d.r(200, 0, null, 6), 0.0f, 6).a(AbstractC1166E.b(null, 3)), AbstractC1166E.e(AbstractC1244d.r(150, 0, null, 6), 0.0f, 6).a(AbstractC1166E.c(null, 3)));
            case 21:
                g0.O o5 = (g0.O) obj;
                C3.l.f(o5, "$this$graphicsLayer");
                o5.f(1);
                return o3.z.f13166a;
            case 22:
                y0.F f5 = (y0.F) obj;
                C3.l.f(f5, "$this$drawWithContent");
                f5.b();
                Float valueOf = Float.valueOf(0.0f);
                long j5 = C0743u.f9686f;
                o3.j jVar = new o3.j(valueOf, new C0743u(j5));
                Float valueOf2 = Float.valueOf(0.18f);
                long j6 = C0743u.f9682b;
                InterfaceC0811d.t0(f5, d.F.H(new o3.j[]{jVar, new o3.j(valueOf2, new C0743u(j6)), new o3.j(Float.valueOf(0.82f), new C0743u(j6)), new o3.j(Float.valueOf(1.0f), new C0743u(j5))}), 0L, 0L, 0.0f, null, 6, 62);
                return o3.z.f13166a;
            case 23:
                AppSettings appSettings = (AppSettings) obj;
                C3.l.f(appSettings, "it");
                copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : !appSettings.getDesktopLyricsLocked(), (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : null, (r61 & 8) != 0 ? appSettings.signature : null, (r61 & 16) != 0 ? appSettings.avatarPath : null, (r61 & 32) != 0 ? appSettings.bannerIndex : 0, (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                return copy;
            case 24:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(AbstractC1244d.r(300, 0, null, 6), 2), AbstractC1166E.c(AbstractC1244d.r(200, 0, null, 6), 2));
            case 25:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d, "$this$Canvas");
                float c5 = C0702f.c(interfaceC0811d.d()) / 2.0f;
                InterfaceC0811d.f0(interfaceC0811d, d.F.F(AbstractC1307o.W(new C0743u(g0.L.d(4292732404L)), new C0743u(g0.L.d(4294367724L)), new C0743u(g0.L.d(4291684854L)), new C0743u(g0.L.d(4293389560L)), new C0743u(g0.L.d(4294305491L)), new C0743u(g0.L.d(4292207863L)), new C0743u(g0.L.d(4292732404L)))), c5, 0L, 124);
                for (int i5 = 1; i5 < 7; i5++) {
                    interfaceC0811d.R(C0743u.c(0.22f, C0743u.f9683c), ((i5 * 0.075f) + 0.48f) * c5, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : new C0815h(1.2f, 0.0f, 0, 0, 30), null, 3);
                }
                interfaceC0811d.R(C0743u.c(0.14f, C0743u.f9682b), c5 - 1.0f, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : new C0815h(2.0f, 0.0f, 0, 0, 30), null, 3);
                return o3.z.f13166a;
            case 26:
                InterfaceC0811d interfaceC0811d2 = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d2, "$this$Canvas");
                long j7 = C0743u.f9683c;
                C0743u c0743u = new C0743u(C0743u.c(0.24f, j7));
                long j8 = C0743u.f9686f;
                InterfaceC0811d.t0(interfaceC0811d2, new g0.D(AbstractC1307o.W(c0743u, new C0743u(j8), new C0743u(j8), new C0743u(C0743u.c(0.1f, j7))), null, e3.d.r(0.0f, 0.0f), e3.d.r(C0702f.d(interfaceC0811d2.d()), C0702f.b(interfaceC0811d2.d())), 0), 0L, 0L, 0.0f, null, 0, 126);
                interfaceC0811d2.I(C0743u.c(0.45f, j7), e3.d.r(0.0f, 0.0f), e3.d.r(0.0f, C0702f.b(interfaceC0811d2.d())), 2.2f, (r22 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                return o3.z.f13166a;
            case 27:
                return o3.z.f13166a;
            case 28:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(AbstractC1244d.r(240, 0, null, 6), 2).a(AbstractC1166E.d(AbstractC1244d.r(240, 0, null, 6), 0.94f, 4)), AbstractC1166E.c(AbstractC1244d.r(180, 0, null, 6), 2).a(AbstractC1166E.e(AbstractC1244d.r(180, 0, null, 6), 0.96f, 4)));
            default:
                ServiceLocator.h().f10490b.f10389f.V0(((Long) obj).longValue(), 5);
                return o3.z.f13166a;
        }
    }
}
