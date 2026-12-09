/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.b0
 */
package k3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import a.AbstractC0474a;
import com.liuli.music.data.LyricLine;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import g0.C0743u;
import n3.C1159d;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class b0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10848n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f10849o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f10850p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f10851q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f10852r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f10853s;

    public b0(LyricLine lyricLine, LyricLine lyricLine2, LyricLine lyricLine3, String str, boolean z4) {
        this.f10850p = lyricLine;
        this.f10851q = lyricLine2;
        this.f10852r = lyricLine3;
        this.f10853s = str;
        this.f10849o = z4;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f10848n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                } else {
                    e4.l.c((LyricLine) this.f10850p, (LyricLine) this.f10851q, (LyricLine) this.f10852r, (String) this.f10853s, this.f10849o, androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), 18, 16), c0372q, 196608);
                }
                return o3.z.f13166a;
            default:
                androidx.compose.foundation.layout.c cVar = (androidx.compose.foundation.layout.c) obj;
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f(cVar, "$this$BoxWithConstraints");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c0372q2.g(cVar) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    float f5 = !T0.e.a(cVar.c(), Float.POSITIVE_INFINITY) ? ((T0.e) m4.d.m(new T0.e(cVar.c() - 86), new T0.e(120))).f7195n : 212;
                    T0.e eVar = new T0.e(cVar.d() * 0.58f);
                    T0.e eVar2 = new T0.e(f5);
                    if (eVar.compareTo(eVar2) > 0) {
                        eVar = eVar2;
                    }
                    T0.e eVar3 = new T0.e(212);
                    if (eVar.compareTo(eVar3) > 0) {
                        eVar = eVar3;
                    }
                    T0.e eVar4 = new T0.e(cVar.d() * 0.8f);
                    T0.e eVar5 = new T0.e(290);
                    T0.e eVar6 = eVar4.compareTo(eVar5) > 0 ? eVar5 : eVar4;
                    Z.e eVar7 = Z.b.f7905A;
                    Z.l lVar = Z.l.f7932b;
                    C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar7, c0372q2, 48);
                    int i5 = c0372q2.f5679P;
                    InterfaceC0365m0 n5 = c0372q2.n();
                    Z.o d5 = Z.a.d(c0372q2, lVar);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    boolean z4 = c0372q2.f5680a instanceof InterfaceC0348e;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q2.k0();
                    }
                    C1755h c1755h = C1756i.f17174e;
                    C0346d.Y(c1755h, c0372q2, a5);
                    C1755h c1755h2 = C1756i.f17173d;
                    C0346d.Y(c1755h2, c0372q2, n5);
                    C1755h c1755h3 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q2, i5, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q2, d5);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
                    int i6 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q2.n();
                    Z.o d6 = Z.a.d(c0372q2, lVar);
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(c1755h, c0372q2, e5);
                    C0346d.Y(c1755h2, c0372q2, n6);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q2, i6, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d6);
                    float f6 = 18;
                    float f7 = eVar.f7195n;
                    Z.o n7 = AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, f7 + f6), B.e.b(28));
                    C1159d c1159d = (C1159d) this.f10850p;
                    AbstractC1569o.a(androidx.compose.foundation.a.a(n7, d.F.E(AbstractC1307o.W(new C0743u(C0743u.c(this.f10849o ? 0.3f : 0.1f, c1159d.f12769b)), new C0743u(C0743u.f9686f)), 0L, 0.0f, 14), null, 6), c0372q2, 0);
                    float f8 = 22;
                    Z.o C4 = android.support.v4.media.session.b.C(lVar, f8, B.e.b(f8), 0L, 0L, 28);
                    InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i7 = c0372q2.f5679P;
                    InterfaceC0365m0 n8 = c0372q2.n();
                    Z.o d7 = Z.a.d(c0372q2, C4);
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(c1755h, c0372q2, e6);
                    C0346d.Y(c1755h2, c0372q2, n8);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q2, i7, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d7);
                    e3.d.y((Song) this.f10853s, f7, null, B.e.b(f8), 600, c0372q2, Song.$stable | 24576, 4);
                    c0372q2.q(true);
                    c0372q2.q(true);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar, f6));
                    Z.o f9 = androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(lVar, eVar6.f7195n), 48);
                    c0372q2.X(-132453120);
                    boolean g5 = c0372q2.g(c1159d);
                    U0 u02 = (U0) this.f10851q;
                    boolean g6 = g5 | c0372q2.g(u02);
                    U0 u03 = (U0) this.f10852r;
                    boolean g7 = g6 | c0372q2.g(u03);
                    Object N4 = c0372q2.N();
                    if (g7 || N4 == C0364m.f5651a) {
                        N4 = new L2.C(c1159d, (p.G) u02, u03, 5);
                        c0372q2.h0(N4);
                    }
                    c0372q2.q(false);
                    e3.f.a(f9, (B3.c) N4, c0372q2, 0);
                    c0372q2.q(true);
                }
                return o3.z.f13166a;
        }
    }

    public b0(C1159d c1159d, p.G g5, U0 u02, boolean z4, Song song) {
        this.f10850p = c1159d;
        this.f10851q = g5;
        this.f10852r = u02;
        this.f10849o = z4;
        this.f10853s = song;
    }
}
