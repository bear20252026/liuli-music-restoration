/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】每日推荐分区（首页）
 * 【判断依据】界面文案 "每日推荐" "根据你的收藏慢慢挑选中…" "播放 "
 * 【原始类名】m3.T
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import androidx.compose.foundation.layout.FillElement;
import com.liuli.music.data.Song;
import com.liuli.music.data.UiLayout;
import f1.AbstractC0703a;
import g0.C0743u;
import java.util.List;
import k3.UiActionDispatcher;
import m0.C1025e;
import n3.C1159d;
import p.C1242c;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1558d;
import v.C1561g;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class T implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12160n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f12161o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f12162p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f12163q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f12164r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f12165s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12166t;

    public T(C1159d c1159d, List list, UiLayout uiLayout, k3.w0 w0Var, String str, boolean z4) {
        this.f12162p = c1159d;
        this.f12163q = list;
        this.f12164r = uiLayout;
        this.f12165s = w0Var;
        this.f12166t = str;
        this.f12161o = z4;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        List list;
        C0372q c0372q;
        N.V v4;
        Z.l lVar;
        Z.o oVar;
        int i5;
        float f5;
        switch (this.f12160n) {
            case 0:
                v.r rVar = (v.r) obj;
                C0372q c0372q2 = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f(rVar, "$this$GlassBox");
                if ((intValue & 6) == 0) {
                    intValue |= c0372q2.g(rVar) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    Z.o b5 = rVar.b();
                    C1159d c1159d = this.f12162p;
                    C0743u c0743u = new C0743u(C0743u.c(c1159d.f12768a ? 0.14f : 0.1f, c1159d.f12769b));
                    long j5 = C0743u.f9686f;
                    AbstractC1569o.a(androidx.compose.foundation.a.a(b5, new g0.D(AbstractC1307o.W(c0743u, new C0743u(j5), new C0743u(j5)), null, 0L, 9187343241974906880L, 0), null, 6), c0372q2, 0);
                    float f6 = 14;
                    Z.o l5 = androidx.compose.foundation.layout.a.l(lVar2, 0.0f, f6, 1);
                    C1558d c1558d = AbstractC1564j.f15676c;
                    Z.e eVar = Z.b.f7920z;
                    C1575v a5 = AbstractC1573t.a(c1558d, eVar, c0372q2, 0);
                    int i6 = c0372q2.f5679P;
                    InterfaceC0365m0 n5 = c0372q2.n();
                    Z.o d5 = Z.a.d(c0372q2, l5);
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
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q2, i6, c1755h3);
                    }
                    C1755h c1755h4 = C1756i.f17172c;
                    C0346d.Y(c1755h4, c0372q2, d5);
                    Z.o l6 = androidx.compose.foundation.layout.a.l(lVar2, f6, 0.0f, 2);
                    Z.f fVar = Z.b.f7918x;
                    C1556b c1556b = AbstractC1564j.f15674a;
                    v.Q a6 = v.P.a(c1556b, fVar, c0372q2, 48);
                    int i7 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q2.n();
                    Z.o d6 = Z.a.d(c0372q2, l6);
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
                    C0346d.Y(c1755h, c0372q2, a6);
                    C0346d.Y(c1755h2, c0372q2, n6);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q2, i7, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d6);
                    Z.o a7 = v.S.a(1.0f);
                    c0372q2.X(-452372538);
                    k3.w0 w0Var = (k3.w0) this.f12165s;
                    boolean i8 = c0372q2.i(w0Var);
                    Object N4 = c0372q2.N();
                    N.V v5 = C0364m.f5651a;
                    if (i8 || N4 == v5) {
                        N4 = new UiActionDispatcher(17, w0Var);
                        c0372q2.h0(N4);
                    }
                    c0372q2.q(false);
                    Z.o F4 = e3.d.F(a7, true, (B3.a) N4);
                    C1575v a8 = AbstractC1573t.a(c1558d, eVar, c0372q2, 0);
                    int i9 = c0372q2.f5679P;
                    InterfaceC0365m0 n7 = c0372q2.n();
                    Z.o d7 = Z.a.d(c0372q2, F4);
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
                    C0346d.Y(c1755h, c0372q2, a8);
                    C0346d.Y(c1755h2, c0372q2, n7);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q2, i9, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d7);
                    v.Q a9 = v.P.a(c1556b, fVar, c0372q2, 48);
                    int i10 = c0372q2.f5679P;
                    InterfaceC0365m0 n8 = c0372q2.n();
                    Z.o d8 = Z.a.d(c0372q2, lVar2);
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
                    C0346d.Y(c1755h, c0372q2, a9);
                    C0346d.Y(c1755h2, c0372q2, n8);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i10))) {
                        AbstractC0703a.l(i10, c0372q2, i10, c1755h3);
                    }
                    C0346d.Y(c1755h4, c0372q2, d8);
                    K.O1.b("每日推荐", null, c1159d.f12771d, E3.a.V(18), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199686, 0, 131026);
                    float f7 = 6;
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar2, f7));
                    c0372q2.X(703119209);
                    if (this.f12161o) {
                        e3.d.u(0, c0372q2);
                    }
                    c0372q2.q(false);
                    c0372q2.q(true);
                    String str = (String) this.f12166t;
                    if (str == null) {
                        str = "根据你的收藏慢慢挑选中…";
                    }
                    K.O1.b(str, null, c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q2, 3072, 3120, 120818);
                    boolean z5 = true;
                    c0372q2.q(true);
                    c0372q2.X(-452355221);
                    List list2 = (List) this.f12163q;
                    if (list2 == null || list2.isEmpty()) {
                        list = list2;
                        c0372q = c0372q2;
                        v4 = v5;
                        lVar = lVar2;
                        oVar = null;
                        i5 = 12;
                    } else {
                        Z.o b6 = androidx.compose.foundation.a.b(AbstractC0474a.n(lVar2, B.e.a()), c1159d.f12769b, g0.L.f9599a);
                        c0372q2.X(-452350985);
                        boolean i11 = c0372q2.i(list2);
                        Object N5 = c0372q2.N();
                        if (i11 || N5 == v5) {
                            N5 = new S(0, list2);
                            c0372q2.h0(N5);
                        }
                        c0372q2.q(false);
                        Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(b6, true, (B3.a) N5), 12, f7);
                        v.Q a10 = v.P.a(c1556b, fVar, c0372q2, 48);
                        int i12 = c0372q2.f5679P;
                        InterfaceC0365m0 n9 = c0372q2.n();
                        Z.o d9 = Z.a.d(c0372q2, k5);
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
                        C0346d.Y(c1755h, c0372q2, a10);
                        C0346d.Y(c1755h2, c0372q2, n9);
                        if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i12))) {
                            AbstractC0703a.l(i12, c0372q2, i12, c1755h3);
                        }
                        C0346d.Y(c1755h4, c0372q2, d9);
                        C1025e I = q0.c.I();
                        long j6 = C0743u.f9683c;
                        i5 = 12;
                        K.L.a(I, null, androidx.compose.foundation.layout.d.k(lVar2, 16), j6, c0372q2, 3504, 0);
                        v4 = v5;
                        list = list2;
                        lVar = lVar2;
                        K.O1.b(B1.s.g("播放 ", list2.size(), " 首"), null, j6, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3456, 0, 131058);
                        c0372q = c0372q2;
                        z5 = true;
                        c0372q.q(true);
                        oVar = null;
                    }
                    c0372q.q(false);
                    c0372q.q(z5);
                    AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, i5));
                    List list3 = list;
                    if (list3 == null || list3.isEmpty()) {
                        c0372q.X(-618547864);
                        e3.d.h("每日推荐优先级最低，会在其它内容加载完之后再生成", oVar, c0372q, 6);
                        c0372q.q(false);
                    } else {
                        c0372q.X(-618450431);
                        v.L a11 = androidx.compose.foundation.layout.a.a(f6, 2);
                        C1561g g5 = AbstractC1564j.g(10);
                        c0372q.X(-1128324624);
                        boolean i13 = c0372q.i(list3);
                        UiLayout uiLayout = (UiLayout) this.f12164r;
                        boolean i14 = i13 | c0372q.i(uiLayout) | c0372q.g(c1159d);
                        Object N6 = c0372q.N();
                        if (i14 || N6 == v4) {
                            N6 = new L2.C(list3, uiLayout, c1159d, 3);
                            c0372q.h0(N6);
                        }
                        c0372q.q(false);
                        e3.g.h(null, null, a11, false, g5, null, null, false, (B3.c) N6, c0372q, 24960);
                        c0372q.q(false);
                    }
                    c0372q.q(z5);
                }
                return o3.z.f13166a;
            default:
                androidx.compose.foundation.layout.c cVar = (androidx.compose.foundation.layout.c) obj;
                C0372q c0372q3 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f(cVar, "$this$BoxWithConstraints");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c0372q3.g(cVar) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    if (T0.e.a(cVar.c(), Float.POSITIVE_INFINITY)) {
                        T0.e eVar2 = new T0.e(cVar.d());
                        T0.e eVar3 = new T0.e(360);
                        if (eVar2.compareTo(eVar3) > 0) {
                            eVar2 = eVar3;
                        }
                        f5 = eVar2.f7195n;
                    } else {
                        T0.e eVar4 = new T0.e(cVar.d());
                        T0.e eVar5 = new T0.e(cVar.c());
                        if (eVar4.compareTo(eVar5) > 0) {
                            eVar4 = eVar5;
                        }
                        T0.e eVar6 = new T0.e(360);
                        if (eVar4.compareTo(eVar6) > 0) {
                            eVar4 = eVar6;
                        }
                        f5 = eVar4.f7195n;
                    }
                    float f8 = f5 * 0.6f;
                    Z.l lVar3 = Z.l.f7932b;
                    Z.o k6 = androidx.compose.foundation.layout.d.k(lVar3, f5);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
                    int i15 = c0372q3.f5679P;
                    InterfaceC0365m0 n10 = c0372q3.n();
                    Z.o d10 = Z.a.d(c0372q3, k6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    boolean z6 = c0372q3.f5680a instanceof InterfaceC0348e;
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n2);
                    } else {
                        c0372q3.k0();
                    }
                    C1755h c1755h5 = C1756i.f17174e;
                    C0346d.Y(c1755h5, c0372q3, e5);
                    C1755h c1755h6 = C1756i.f17173d;
                    C0346d.Y(c1755h6, c0372q3, n10);
                    C1755h c1755h7 = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i15))) {
                        AbstractC0703a.l(i15, c0372q3, i15, c1755h7);
                    }
                    C1755h c1755h8 = C1756i.f17172c;
                    C0346d.Y(c1755h8, c0372q3, d10);
                    FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
                    c0372q3.X(1137379664);
                    boolean d11 = c0372q3.d(f8);
                    N.U0 u02 = (N.U0) this.f12163q;
                    boolean g6 = d11 | c0372q3.g(u02);
                    final boolean z7 = this.f12161o;
                    boolean h5 = g6 | c0372q3.h(z7);
                    C1159d c1159d2 = this.f12162p;
                    boolean g7 = h5 | c0372q3.g(c1159d2);
                    Object N7 = c0372q3.N();
                    N.V v6 = C0364m.f5651a;
                    if (g7 || N7 == v6) {
                        N7 = new l3.V(f8, z7, c1159d2, (p.G) u02);
                        c0372q3.h0(N7);
                    }
                    c0372q3.q(false);
                    e3.f.a(fillElement, (B3.c) N7, c0372q3, 6);
                    c0372q3.X(1137391079);
                    boolean h6 = c0372q3.h(z7);
                    N.U0 u03 = (N.U0) this.f12164r;
                    boolean g8 = h6 | c0372q3.g(u03);
                    final C1242c c1242c = (C1242c) this.f12165s;
                    boolean i16 = g8 | c0372q3.i(c1242c);
                    Object N8 = c0372q3.N();
                    if (i16 || N8 == v6) {
                        final p.G g9 = (p.G) u03;
                        N8 = new B3.c() { // from class: m3.U0
                            @Override // B3.c
                            public final Object invoke(Object obj4) {
                                float f9;
                                g0.O o5 = (g0.O) obj4;
                                C3.l.f(o5, "$this$graphicsLayer");
                                boolean z8 = z7;
                                N.U0 u04 = g9;
                                float f10 = 1.0f;
                                if (z8) {
                                    List list4 = NowPlayingScreen.f12327a;
                                    f9 = ((Number) ((p.G) u04).f13204q.getValue()).floatValue();
                                } else {
                                    f9 = 1.0f;
                                }
                                o5.i(f9);
                                if (z8) {
                                    List list5 = NowPlayingScreen.f12327a;
                                    f10 = ((Number) ((p.G) u04).f13204q.getValue()).floatValue();
                                }
                                o5.k(f10);
                                o5.h(((Number) c1242c.d()).floatValue() % 360.0f);
                                return o3.z.f13166a;
                            }
                        };
                        c0372q3.h0(N8);
                    }
                    c0372q3.q(false);
                    Z.o a12 = androidx.compose.ui.graphics.a.a(lVar3, (B3.c) N8);
                    InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i17 = c0372q3.f5679P;
                    InterfaceC0365m0 n11 = c0372q3.n();
                    Z.o d12 = Z.a.d(c0372q3, a12);
                    if (!z6) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n2);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(c1755h5, c0372q3, e6);
                    C0346d.Y(c1755h6, c0372q3, n11);
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i17))) {
                        AbstractC0703a.l(i17, c0372q3, i17, c1755h7);
                    }
                    C0346d.Y(c1755h8, c0372q3, d12);
                    e3.d.y((Song) this.f12166t, f8, null, B.e.f338a, 500, c0372q3, Song.$stable | 24576, 4);
                    c0372q3.q(true);
                    c0372q3.q(true);
                }
                return o3.z.f13166a;
        }
    }

    public T(p.G g5, boolean z4, C1159d c1159d, p.G g6, C1242c c1242c, Song song) {
        this.f12163q = g5;
        this.f12161o = z4;
        this.f12162p = c1159d;
        this.f12164r = g6;
        this.f12165s = c1242c;
        this.f12166t = song;
    }
}
