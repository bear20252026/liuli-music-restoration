/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.P0
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.LyricState;
import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import java.util.List;
import o.C1197k;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class P0 implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12081n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12082o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12083p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12084q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12085r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12086s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12087t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12088u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f12089v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Song f12090w;

    public P0(UiLayout uiLayout, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, InterfaceC0341a0 interfaceC0341a06, InterfaceC0341a0 interfaceC0341a07, float f5, Song song) {
        this.f12081n = uiLayout;
        this.f12082o = interfaceC0341a0;
        this.f12083p = interfaceC0341a02;
        this.f12084q = interfaceC0341a03;
        this.f12085r = interfaceC0341a04;
        this.f12086s = interfaceC0341a05;
        this.f12087t = interfaceC0341a06;
        this.f12088u = interfaceC0341a07;
        this.f12089v = f5;
        this.f12090w = song;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        o3.p pVar = (o3.p) obj2;
        C0372q c0372q = (C0372q) obj3;
        ((Number) obj4).intValue();
        C3.l.f((C1197k) obj, "$this$AnimatedContent");
        C3.l.f(pVar, "$destruct$");
        boolean booleanValue = ((Boolean) pVar.f13154n).booleanValue();
        boolean booleanValue2 = ((Boolean) pVar.f13155o).booleanValue();
        PlayerStyle playerStyle = (PlayerStyle) pVar.f13156p;
        Object obj5 = C0364m.f5651a;
        B3.c cVar = null;
        N.U0 u02 = this.f12088u;
        N.U0 u03 = this.f12086s;
        N.U0 u04 = this.f12085r;
        InterfaceC0341a0 interfaceC0341a0 = this.f12083p;
        InterfaceC0341a0 interfaceC0341a02 = this.f12082o;
        if (booleanValue) {
            c0372q.X(143507978);
            List list = NowPlayingScreen.f12327a;
            LyricState lyricState = (LyricState) u04.getValue();
            long j5 = NowPlayingScreen.j(u03);
            int playerLyricFontSp = this.f12081n.getPlayerLyricFontSp();
            boolean showTranslation = ((AppSettings) this.f12087t.getValue()).getShowTranslation();
            c0372q.X(143512630);
            if (!NowPlayingScreen.m(u02)) {
                c0372q.X(143513343);
                Object N4 = c0372q.N();
                if (N4 == obj5) {
                    N4 = new M0(1);
                    c0372q.h0(N4);
                }
                cVar = (B3.c) N4;
                c0372q.q(false);
            }
            B3.c cVar2 = cVar;
            c0372q.q(false);
            c0372q.X(143515816);
            boolean g5 = c0372q.g(interfaceC0341a02) | c0372q.g(interfaceC0341a0);
            Object N5 = c0372q.N();
            if (g5 || N5 == obj5) {
                N5 = new N0(interfaceC0341a02, interfaceC0341a0, 0);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            NowPlayingScreen.e(lyricState, j5, playerLyricFontSp, showTranslation, cVar2, (B3.a) N5, false, androidx.compose.foundation.layout.d.f8355c, c0372q, LyricState.$stable | 12582912, 64);
            c0372q.q(false);
        } else if (booleanValue2) {
            c0372q.X(154202740);
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            c0372q.X(143525552);
            InterfaceC0341a0 interfaceC0341a03 = this.f12084q;
            boolean g6 = c0372q.g(interfaceC0341a03);
            Object N6 = c0372q.N();
            if (g6 || N6 == obj5) {
                N6 = new l3.H(8, interfaceC0341a03);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            Z.o f5 = androidx.compose.foundation.a.f(fillElement, null, null, false, null, (B3.a) N6, 28);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, f5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, e5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(1446984119);
            float f6 = this.f12089v;
            if (Float.compare(f6, 72) >= 0) {
                T0.e eVar = (T0.e) m4.d.s(new T0.e(f6 - 18), new T0.e(54), new T0.e(128));
                int i6 = O0.f12070a[playerStyle.ordinal()];
                e3.d.y(this.f12090w, eVar.f7195n, null, (i6 == 1 || i6 == 2) ? B.e.f338a : B.e.b(16), 300, c0372q, Song.$stable | 24576, 4);
            }
            B1.s.q(c0372q, false, true, false);
        } else {
            c0372q.X(155218858);
            Z.l lVar = Z.l.f7932b;
            FillElement fillElement2 = androidx.compose.foundation.layout.d.f8355c;
            c0372q.X(143556937);
            boolean g7 = c0372q.g(interfaceC0341a02) | c0372q.g(interfaceC0341a0);
            Object N7 = c0372q.N();
            if (g7 || N7 == obj5) {
                N7 = new N0(interfaceC0341a02, interfaceC0341a0, 1);
                c0372q.h0(N7);
            }
            c0372q.q(false);
            Z.o f7 = androidx.compose.foundation.a.f(fillElement2, null, null, false, null, (B3.a) N7, 28);
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15678e, Z.b.f7905A, c0372q, 54);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, f7);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar2 = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n6);
            C1755h c1755h2 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h2);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d6);
            int i8 = O0.f12070a[playerStyle.ordinal()];
            Song song = this.f12090w;
            switch (i8) {
                case 1:
                    c0372q.X(1447016754);
                    NowPlayingScreen.u(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 2:
                    c0372q.X(1447021938);
                    NowPlayingScreen.q(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 3:
                    c0372q.X(1447019345);
                    NowPlayingScreen.a(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 4:
                    c0372q.X(1447024661);
                    NowPlayingScreen.b(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    c0372q.X(1447027443);
                    NowPlayingScreen.c(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    c0372q.X(1447030197);
                    NowPlayingScreen.v(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 7:
                    c0372q.X(1447032947);
                    NowPlayingScreen.p(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 8:
                    c0372q.X(1447035601);
                    NowPlayingScreen.a(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                default:
                    c0372q.X(1447015237);
                    c0372q.q(false);
                    throw new RuntimeException();
            }
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 18));
            LyricState lyricState2 = (LyricState) u04.getValue();
            long j6 = NowPlayingScreen.j(u03);
            c0372q.X(1447041576);
            boolean g8 = c0372q.g(interfaceC0341a02) | c0372q.g(interfaceC0341a0);
            Object N8 = c0372q.N();
            if (g8 || N8 == obj5) {
                N8 = new N0(interfaceC0341a02, interfaceC0341a0, 2);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            NowPlayingScreen.d(lyricState2, j6, (B3.a) N8, c0372q, LyricState.$stable);
            c0372q.q(true);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
