/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "已创建并收藏" "琉璃听众"
 * 【原始类名】com.liuli.music.data.source.b
 */
package com.liuli.music.data.source;

import B3.c;
import C.C0075g0;
import C2.D;
import C3.l;
import C3.w;
import G.J;
import K3.i;
import K3.o;
import N.InterfaceC0341a0;
import N.U0;
import N3.LyricLineRenderer;
import b4.x;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.LibraryRepo;
import com.liuli.music.data.UiLayout;
import i3.ServiceLocator;
import java.util.LinkedHashMap;
import java.util.List;
import k3.PlaylistDetailScreen;
import k3.w0;
import l3.d0;
import l3.o0;
import m3.B;
import m3.ThemePickerScreen;
import m3.C1084h;
import m3.C1093k;
import m3.C1102n;
import m3.I;
import n3.C1158c;
import n3.C1159d;
import o3.z;
import p3.AbstractC1306n;
import w.C1602i;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9037n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f9038o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f9039p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f9040q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f9041r;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        this.f9037n = i5;
        this.f9038o = obj;
        this.f9039p = obj2;
        this.f9040q = obj3;
        this.f9041r = obj4;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        z parseSharePage$lambda$1;
        AppSettings copy;
        switch (this.f9037n) {
            case 0:
                parseSharePage$lambda$1 = QishuiSource.parseSharePage$lambda$1((QishuiSource) this.f9038o, (LinkedHashMap) this.f9039p, (w) this.f9040q, (w) this.f9041r, (x) obj);
                return parseSharePage$lambda$1;
            case 1:
                l.f((C0075g0) obj, "$this$KeyboardActions");
                LibraryRepo.createPlaylist$default(ServiceLocator.f(), (String) ((InterfaceC0341a0) this.f9041r).getValue(), null, (List) this.f9038o, null, null, 26, null);
                ((w0) this.f9039p).e("已创建并收藏");
                ((B3.a) this.f9040q).a();
                return z.f13166a;
            case 2:
                C1602i c1602i = (C1602i) obj;
                l.f(c1602i, "$this$LazyColumn");
                C1602i.T(c1602i, "local", new V.a(2133653302, new ThemePickerScreen((w0) this.f9038o, (C1159d) this.f9039p, (InterfaceC0341a0) ((U0) this.f9040q)), true), 2);
                U0 u02 = (U0) this.f9041r;
                if (((List) u02.getValue()).isEmpty()) {
                    C1602i.T(c1602i, "empty", B.f11908a, 2);
                }
                List list = (List) u02.getValue();
                l.f(list, "<this>");
                i iVar = new i(list);
                c1602i.U(iVar.a(), new d0(new C1093k(13), iVar, 3), new J(10, iVar), new V.a(-632812321, new P0.c(1, iVar), true));
                return z.f13166a;
            case 3:
                C1602i c1602i2 = (C1602i) obj;
                l.f(c1602i2, "$this$LazyRow");
                List list2 = (List) this.f9038o;
                c1602i2.U(list2.size(), null, new J(16, list2), new V.a(-632812321, new C1102n(list2, (UiLayout) this.f9039p, (C1158c) this.f9040q, (C1159d) this.f9041r, 2), true));
                return z.f13166a;
            case 4:
                AppSettings appSettings = (AppSettings) obj;
                l.f(appSettings, "it");
                String str = (String) ((InterfaceC0341a0) this.f9038o).getValue();
                if (o.u0(str)) {
                    str = "琉璃听众";
                }
                copy = appSettings.copy((r60 & 1) != 0 ? appSettings.playQuality : null, (r60 & 2) != 0 ? appSettings.playQualityCustomized : false, (r60 & 4) != 0 ? appSettings.lowDataMode : false, (r60 & 8) != 0 ? appSettings.fadeInOut : false, (r60 & 16) != 0 ? appSettings.pauseOnUnplug : false, (r60 & 32) != 0 ? appSettings.skipIntroSec : 0, (r60 & 64) != 0 ? appSettings.autoNextOnError : false, (r60 & 128) != 0 ? appSettings.keepAliveEnabled : false, (r60 & 256) != 0 ? appSettings.rememberSpeed : false, (r60 & 512) != 0 ? appSettings.speed : 0.0f, (r60 & 1024) != 0 ? appSettings.repeatMode : null, (r60 & 2048) != 0 ? appSettings.downloadQuality : null, (r60 & 4096) != 0 ? appSettings.askQualityOnDownload : false, (r60 & 8192) != 0 ? appSettings.downloadLyric : false, (r60 & 16384) != 0 ? appSettings.showTranslation : false, (r60 & 32768) != 0 ? appSettings.lyricFontSp : 0, (r60 & 65536) != 0 ? appSettings.desktopLyrics : false, (r60 & 131072) != 0 ? appSettings.desktopLyricsLocked : false, (r60 & 262144) != 0 ? appSettings.desktopLyricsY : 0, (r60 & 524288) != 0 ? appSettings.desktopLyricsColor : 0, (r60 & 1048576) != 0 ? appSettings.lockScreenLyrics : false, (r60 & 2097152) != 0 ? appSettings.lockScreenStyle : 0, (r60 & 4194304) != 0 ? appSettings.playerStyle : null, (r60 & 8388608) != 0 ? appSettings.themeMode : null, (r60 & 16777216) != 0 ? appSettings.accentIndex : 0, (r60 & 33554432) != 0 ? appSettings.uiPreset : null, (r60 & 67108864) != 0 ? appSettings.uiCustomized : false, (r60 & 134217728) != 0 ? appSettings.ui : null, (r60 & 268435456) != 0 ? appSettings.appIcon : null, (r60 & 536870912) != 0 ? appSettings.eqEnabled : false, (r60 & 1073741824) != 0 ? appSettings.eqPreset : null, (r60 & Integer.MIN_VALUE) != 0 ? appSettings.eqGains : null, (r61 & 1) != 0 ? appSettings.eqPreamp : 0.0f, (r61 & 2) != 0 ? appSettings.cacheLimitMb : 0, (r61 & 4) != 0 ? appSettings.nickname : str, (r61 & 8) != 0 ? appSettings.signature : (String) ((InterfaceC0341a0) this.f9039p).getValue(), (r61 & 16) != 0 ? appSettings.avatarPath : (String) ((InterfaceC0341a0) this.f9041r).getValue(), (r61 & 32) != 0 ? appSettings.bannerIndex : ((Number) ((InterfaceC0341a0) this.f9040q).getValue()).intValue(), (r61 & 64) != 0 ? appSettings.searchSource : null, (r61 & 128) != 0 ? appSettings.searchHistory : null, (r61 & 256) != 0 ? appSettings.disabledSources : null, (r61 & 512) != 0 ? appSettings.playerShortcuts : null);
                return copy;
            default:
                C1602i c1602i3 = (C1602i) obj;
                l.f(c1602i3, "$this$LazyColumn");
                List list3 = (List) this.f9038o;
                boolean z4 = !list3.isEmpty();
                C1159d c1159d = (C1159d) this.f9040q;
                c cVar = (c) this.f9041r;
                if (z4) {
                    C1602i.T(c1602i3, "histTitle", new V.a(-638259210, new C1084h(c1159d, 13), true), 2);
                    C1602i.T(c1602i3, "hist", new V.a(-1915191507, new PlaylistDetailScreen(list3, 13, cVar), true), 2);
                }
                C1602i.T(c1602i3, "hotTitle", new V.a(1578639579, new C1084h(c1159d, 14), true), 2);
                List list4 = (List) this.f9039p;
                if (list4.isEmpty()) {
                    C1602i.T(c1602i3, "hotEmpty", I.f12013c, 2);
                }
                List B02 = AbstractC1306n.B0(list4, 20);
                c1602i3.U(B02.size(), new o0(new LyricLineRenderer(13), B02, 4), new J(21, B02), new V.a(-1091073711, new D(B02, cVar, c1159d, 2), true));
                return z.f13166a;
        }
    }
}
