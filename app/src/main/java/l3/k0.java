/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】均衡器面板：10 段参量 + 前级
 * 【判断依据】界面文案 "10 段参量均衡（dB）" "重置归零" "前级"
 * 【原始类名】l3.k0
 */
package l3;

import K.A1;
import K.C0246h1;
import K.O1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.LibraryData;
import f1.AbstractC0703a;
import g0.C0743u;
import j3.AbstractC0865l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k3.C0926p;
import k3.C0934x;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import n3.C1159d;
import o.InterfaceC1207u;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class k0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11283n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f11284o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f11285p;

    public /* synthetic */ k0(int i5, InterfaceC0341a0 interfaceC0341a0, C1159d c1159d) {
        this.f11283n = i5;
        this.f11284o = c1159d;
        this.f11285p = interfaceC0341a0;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1761n c1761n;
        C1025e c1025e;
        int i5 = 4;
        o3.z zVar = o3.z.f13166a;
        C1159d c1159d = this.f11284o;
        U0 u02 = this.f11285p;
        switch (this.f11283n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                C3.l.f((InterfaceC1207u) obj, "$this$AnimatedVisibility");
                Z.l lVar = Z.l.f7932b;
                Z.o n5 = androidx.compose.foundation.layout.a.n(lVar, 0.0f, 0.0f, 0.0f, 10, 7);
                C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
                int i6 = c0372q.f5679P;
                InterfaceC0365m0 n6 = c0372q.n();
                Z.o d5 = Z.a.d(c0372q, n5);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n2 = C1756i.f17171b;
                boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C1755h c1755h = C1756i.f17174e;
                C0346d.Y(c1755h, c0372q, a5);
                C1755h c1755h2 = C1756i.f17173d;
                C0346d.Y(c1755h2, c0372q, n6);
                C1755h c1755h3 = C1756i.f17175f;
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                    AbstractC0703a.l(i6, c0372q, i6, c1755h3);
                }
                C1755h c1755h4 = C1756i.f17172c;
                C0346d.Y(c1755h4, c0372q, d5);
                float f5 = 14;
                Z.o k5 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f5, 2);
                Z.f fVar = Z.b.f7918x;
                v.Q a6 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
                int i7 = c0372q.f5679P;
                InterfaceC0365m0 n7 = c0372q.n();
                Z.o d6 = Z.a.d(c0372q, k5);
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n2);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, a6);
                C0346d.Y(c1755h2, c0372q, n7);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                    AbstractC0703a.l(i7, c0372q, i7, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d6);
                O1.b("10 段参量均衡（dB）", v.S.a(1.0f), c1159d.f12773f, E3.a.U(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131056);
                c0372q.X(-733882527);
                boolean g5 = c0372q.g(u02);
                Object N4 = c0372q.N();
                N.V v4 = C0364m.f5651a;
                if (g5 || N4 == v4) {
                    N4 = new K2.e((InterfaceC0341a0) u02);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                int i8 = 2;
                w0.f("重置归零", false, null, (B3.a) N4, c0372q, 54);
                c0372q.q(true);
                c0372q.X(1952422436);
                Iterator it = AbstractC0865l.f10450b.iterator();
                final int i9 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        AbstractC1307o.b0();
                        throw null;
                    }
                    String str = (String) next;
                    List<Float> eqGains = ((AppSettings) u02.getValue()).getEqGains();
                    float floatValue = ((i9 < 0 || i9 >= eqGains.size()) ? Float.valueOf(0.0f) : eqGains.get(i9)).floatValue();
                    Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f5, 0.0f, i8);
                    v.Q a7 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
                    int i11 = c0372q.f5679P;
                    InterfaceC0365m0 n8 = c0372q.n();
                    Z.o d7 = Z.a.d(c0372q, l5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    Iterator it2 = it;
                    if (c0372q.f5678O) {
                        c0372q.m(c1761n3);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q, a7);
                    C0346d.Y(C1756i.f17173d, c0372q, n8);
                    C1755h c1755h5 = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i11))) {
                        AbstractC0703a.l(i11, c0372q, i11, c1755h5);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d7);
                    O1.b(str, androidx.compose.foundation.layout.d.n(lVar, 36), c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
                    H3.a aVar = new H3.a(-12.0f, 12.0f);
                    C0246h1 y2 = w0.y(c0372q);
                    Z.o f6 = androidx.compose.foundation.layout.d.f(v.S.a(1.0f), 30);
                    c0372q.X(-731004447);
                    boolean g6 = c0372q.g(u02) | c0372q.e(i9);
                    Object N5 = c0372q.N();
                    if (g6 || N5 == v4) {
                        final InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) u02;
                        N5 = new B3.c() { // from class: l3.j0
                            @Override // B3.c
                            public final Object invoke(Object obj4) {
                                float floatValue2 = ((Float) obj4).floatValue();
                                U0 u03 = interfaceC0341a0;
                                ArrayList G02 = AbstractC1306n.G0(((AppSettings) u03.getValue()).getEqGains());
                                while (G02.size() < 10) {
                                    G02.add(Float.valueOf(0.0f));
                                }
                                G02.set(i9, Float.valueOf(E3.a.g0(floatValue2 * 2) / 2.0f));
                                w0.k((InterfaceC0341a0) u03, true, "custom", G02, 0.0f, 16);
                                return o3.z.f13166a;
                            }
                        };
                        c0372q.h0(N5);
                    }
                    c0372q.q(false);
                    A1.b(floatValue, (B3.c) N5, f6, false, aVar, 0, null, y2, null, c0372q, 0, 360);
                    O1.b(String.format("%+.1f", Arrays.copyOf(new Object[]{Float.valueOf(floatValue)}, 1)), androidx.compose.foundation.layout.d.n(lVar, 40), c1159d.f12772e, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
                    c0372q.q(true);
                    i9 = i10;
                    it = it2;
                    i8 = 2;
                }
                c0372q.q(false);
                Z.o l6 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f5, 0.0f, 2);
                v.Q a8 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
                int i12 = c0372q.f5679P;
                InterfaceC0365m0 n9 = c0372q.n();
                Z.o d8 = Z.a.d(c0372q, l6);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n4 = C1756i.f17171b;
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n4);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.f17174e, c0372q, a8);
                C0346d.Y(C1756i.f17173d, c0372q, n9);
                C1755h c1755h6 = C1756i.f17175f;
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i12))) {
                    AbstractC0703a.l(i12, c0372q, i12, c1755h6);
                }
                C0346d.Y(C1756i.f17172c, c0372q, d8);
                O1.b("前级", androidx.compose.foundation.layout.d.n(lVar, 36), c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
                float eqPreamp = ((AppSettings) u02.getValue()).getEqPreamp();
                H3.a aVar2 = new H3.a(-12.0f, 6.0f);
                C0246h1 y4 = w0.y(c0372q);
                Z.o a9 = v.S.a(1.0f);
                c0372q.X(-733826684);
                boolean g7 = c0372q.g(u02);
                Object N6 = c0372q.N();
                if (g7 || N6 == v4) {
                    N6 = new C0926p((InterfaceC0341a0) u02, 9);
                    c0372q.h0(N6);
                }
                c0372q.q(false);
                A1.b(eqPreamp, (B3.c) N6, a9, false, aVar2, 0, null, y4, null, c0372q, 0, 360);
                O1.b(String.format("%+.1f", Arrays.copyOf(new Object[]{Float.valueOf(((AppSettings) u02.getValue()).getEqPreamp())}, 1)), androidx.compose.foundation.layout.d.n(lVar, 40), c1159d.f12772e, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3120, 0, 131056);
                c0372q.q(true);
                O1.b("自研 10 段双二阶滤波，不依赖手机系统音效，所有机型听感一致。", androidx.compose.foundation.layout.a.k(lVar, f5, 4), c1159d.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3126, 0, 131056);
                c0372q.q(true);
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    Z.o j5 = androidx.compose.foundation.layout.a.j(lVar2, 16);
                    v.Q a10 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q2, 48);
                    int i13 = c0372q2.f5679P;
                    InterfaceC0365m0 n10 = c0372q2.n();
                    Z.o d9 = Z.a.d(c0372q2, j5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n5 = C1756i.f17171b;
                    boolean z5 = c0372q2.f5680a instanceof InterfaceC0348e;
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n5);
                    } else {
                        c0372q2.k0();
                    }
                    C1755h c1755h7 = C1756i.f17174e;
                    C0346d.Y(c1755h7, c0372q2, a10);
                    C1755h c1755h8 = C1756i.f17173d;
                    C0346d.Y(c1755h8, c0372q2, n10);
                    C1755h c1755h9 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i13))) {
                        AbstractC0703a.l(i13, c0372q2, i13, c1755h9);
                    }
                    C1755h c1755h10 = C1756i.f17172c;
                    C0346d.Y(c1755h10, c0372q2, d9);
                    C1025e c1025e2 = m4.l.f12693g;
                    if (c1025e2 != null) {
                        c1025e = c1025e2;
                        c1761n = c1761n5;
                    } else {
                        C1024d c1024d = new C1024d("Rounded.FolderOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i14 = AbstractC1017F.f11676a;
                        c1761n = c1761n5;
                        g0.U u4 = new g0.U(C0743u.f9682b);
                        L1.c cVar = new L1.c(3);
                        cVar.r(20.0f, 6.0f);
                        cVar.o(-8.0f);
                        cVar.q(-1.41f, -1.41f);
                        cVar.k(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
                        cVar.p(4.0f, 4.0f);
                        cVar.l(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        cVar.p(2.0f, 18.0f);
                        cVar.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        cVar.o(16.0f);
                        cVar.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        cVar.p(22.0f, 8.0f);
                        cVar.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        cVar.j();
                        cVar.r(19.0f, 18.0f);
                        cVar.p(5.0f, 18.0f);
                        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        cVar.p(4.0f, 9.0f);
                        cVar.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        cVar.o(14.0f);
                        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        cVar.w(8.0f);
                        cVar.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        cVar.j();
                        C1024d.a(c1024d, cVar.f4874n, u4);
                        C1025e b5 = c1024d.b();
                        m4.l.f12693g = b5;
                        c1025e = b5;
                    }
                    K.L.a(c1025e, null, null, c1159d.f12769b, c0372q2, 48, 4);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar2, 12));
                    Z.o a11 = v.S.a(1.0f);
                    C1575v a12 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
                    int i15 = c0372q2.f5679P;
                    InterfaceC0365m0 n11 = c0372q2.n();
                    Z.o d10 = Z.a.d(c0372q2, a11);
                    if (!z5) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(c1755h7, c0372q2, a12);
                    C0346d.Y(c1755h8, c0372q2, n11);
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i15))) {
                        AbstractC0703a.l(i15, c0372q2, i15, c1755h9);
                    }
                    C0346d.Y(c1755h10, c0372q2, d10);
                    O1.b("本地下载收藏夹", null, c1159d.f12771d, E3.a.V(15), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199686, 0, 131026);
                    O1.b(B1.s.g("已下载 ", ((LibraryData) u02.getValue()).getDownloads().size(), " 首 · 音乐/琉璃音乐"), null, c1159d.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3072, 0, 131058);
                    c0372q2.q(true);
                    O1.b("查看 ›", null, c1159d.f12772e, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3078, 0, 131058);
                    c0372q2.q(true);
                }
                return zVar;
            default:
                C0372q c0372q3 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    e3.d.m(m4.d.D(), "下载", ((AppSettings) u02.getValue()).getDownloadQuality().getLabel(), false, V.f.b(-211897918, new C0934x(i5, (InterfaceC0341a0) u02, c1159d), c0372q3), c0372q3, 27696);
                }
                return zVar;
        }
    }

    public k0(InterfaceC0341a0 interfaceC0341a0, C1159d c1159d) {
        this.f11283n = 2;
        this.f11285p = interfaceC0341a0;
        this.f11284o = c1159d;
    }
}
