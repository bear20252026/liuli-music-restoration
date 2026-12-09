/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.L0
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import o.C1197k;
import v.AbstractC1557c;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class L0 implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12041n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f12042o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Song f12043p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12044q;

    public L0(InterfaceC0341a0 interfaceC0341a0, float f5, Song song, InterfaceC0341a0 interfaceC0341a02) {
        this.f12041n = interfaceC0341a0;
        this.f12042o = f5;
        this.f12043p = song;
        this.f12044q = interfaceC0341a02;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        o3.j jVar = (o3.j) obj2;
        C0372q c0372q = (C0372q) obj3;
        ((Number) obj4).intValue();
        C3.l.f((C1197k) obj, "$this$AnimatedContent");
        C3.l.f(jVar, "$destruct$");
        boolean booleanValue = ((Boolean) jVar.f13145n).booleanValue();
        PlayerStyle playerStyle = (PlayerStyle) jVar.f13146o;
        Z.g gVar = Z.b.f7912r;
        if (booleanValue) {
            c0372q.X(1925305235);
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            c0372q.X(-1461909810);
            InterfaceC0341a0 interfaceC0341a0 = this.f12041n;
            boolean g5 = c0372q.g(interfaceC0341a0);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new l3.H(7, interfaceC0341a0);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            Z.o f5 = androidx.compose.foundation.a.f(fillElement, null, null, false, null, (B3.a) N4, 28);
            InterfaceC1616J e5 = AbstractC1569o.e(gVar, false);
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
            c0372q.X(-56532015);
            float f6 = this.f12042o;
            if (Float.compare(f6, 72) >= 0) {
                T0.e eVar = (T0.e) m4.d.s(new T0.e(f6 - 18), new T0.e(54), new T0.e(128));
                int i6 = K0.f12026a[playerStyle.ordinal()];
                e3.d.y(this.f12043p, eVar.f7195n, null, (i6 == 1 || i6 == 2) ? B.e.f338a : B.e.b(16), 300, c0372q, Song.$stable | 24576, 4);
            }
            B1.s.q(c0372q, false, true, false);
        } else {
            c0372q.X(1926255261);
            FillElement fillElement2 = androidx.compose.foundation.layout.d.f8355c;
            InterfaceC1616J e6 = AbstractC1569o.e(gVar, false);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, fillElement2);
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
            C0346d.Y(C1756i.f17174e, c0372q, e6);
            C0346d.Y(C1756i.f17173d, c0372q, n6);
            C1755h c1755h2 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h2);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d6);
            int i8 = K0.f12026a[playerStyle.ordinal()];
            Song song = this.f12043p;
            N.U0 u02 = this.f12044q;
            switch (i8) {
                case 1:
                    c0372q.X(-56505744);
                    NowPlayingScreen.u(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 2:
                    c0372q.X(-56500048);
                    NowPlayingScreen.q(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 3:
                    c0372q.X(-56502897);
                    NowPlayingScreen.a(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 4:
                    c0372q.X(-56497069);
                    NowPlayingScreen.b(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    c0372q.X(-56494031);
                    NowPlayingScreen.c(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    c0372q.X(-56491021);
                    NowPlayingScreen.v(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 7:
                    c0372q.X(-56488015);
                    NowPlayingScreen.p(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                case 8:
                    c0372q.X(-56485105);
                    NowPlayingScreen.a(song, NowPlayingScreen.m(u02), c0372q, Song.$stable);
                    c0372q.q(false);
                    break;
                default:
                    c0372q.X(-56507445);
                    c0372q.q(false);
                    throw new RuntimeException();
            }
            c0372q.q(true);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
