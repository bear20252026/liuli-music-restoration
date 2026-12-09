package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N3.InterfaceC0417w;
import a.AbstractC0474a;
import a4.C0501v;
import f1.AbstractC0703a;
import g0.C0743u;
import k3.C0935y;
import l3.C0955A;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1561g;
import v.C1575v;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.InterfaceC1757j;
import z0.InterfaceC1811c0;

/* renamed from: m3.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1079f0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12363n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f12364o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12365p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1811c0 f12366q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f12367r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12368s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12369t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12370u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12371v;

    public /* synthetic */ C1079f0(C1159d c1159d, InterfaceC0341a0 interfaceC0341a0, InterfaceC1811c0 interfaceC1811c0, S3.c cVar, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, int i5) {
        this.f12363n = i5;
        this.f12364o = c1159d;
        this.f12365p = interfaceC0341a0;
        this.f12366q = interfaceC1811c0;
        this.f12367r = cVar;
        this.f12368s = interfaceC0341a02;
        this.f12369t = interfaceC0341a03;
        this.f12370u = interfaceC0341a04;
        this.f12371v = interfaceC0341a05;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1755h c1755h;
        C1755h c1755h2;
        C1025e c1025e;
        o3.z zVar = o3.z.f13166a;
        Object obj4 = this.f12367r;
        Z.l lVar = Z.l.f7932b;
        switch (this.f12363n) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                int intValue = ((Number) obj3).intValue();
                C3.l.f((v.r) obj, "$this$GlassBox");
                if ((intValue & 17) == 16 && c0372q.D()) {
                    c0372q.S();
                    return zVar;
                }
                float f5 = 14;
                Z.o j5 = androidx.compose.foundation.layout.a.j(lVar, f5);
                C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
                int i5 = c0372q.f5679P;
                InterfaceC0365m0 n5 = c0372q.n();
                Z.o d5 = Z.a.d(c0372q, j5);
                InterfaceC1757j.f17178l.getClass();
                B3.a aVar = C1756i.f17171b;
                boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(aVar);
                } else {
                    c0372q.k0();
                }
                C1755h c1755h3 = C1756i.f17174e;
                C0346d.Y(c1755h3, c0372q, a5);
                C1755h c1755h4 = C1756i.f17173d;
                C0346d.Y(c1755h4, c0372q, n5);
                C1755h c1755h5 = C1756i.f17175f;
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                    AbstractC0703a.l(i5, c0372q, i5, c1755h5);
                }
                C1755h c1755h6 = C1756i.f17172c;
                C0346d.Y(c1755h6, c0372q, d5);
                C1159d c1159d = this.f12364o;
                long j6 = c1159d.f12771d;
                long V4 = E3.a.V(15);
                M0.k kVar = M0.k.f5263t;
                K.O1.b("粘贴分享链接或整段分享文字", null, j6, V4, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131026);
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 8));
                InterfaceC0341a0 interfaceC0341a0 = this.f12365p;
                String str = (String) interfaceC0341a0.getValue();
                Z.o h5 = androidx.compose.foundation.layout.d.h(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 90, 0.0f, 2);
                K.K1 z5 = l3.w0.z(c0372q);
                c0372q.X(1181404970);
                boolean g5 = c0372q.g(interfaceC0341a0);
                Object N4 = c0372q.N();
                Object obj5 = C0364m.f5651a;
                if (g5 || N4 == obj5) {
                    N4 = new l3.I(3, interfaceC0341a0);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                K.I0.a(str, (B3.c) N4, h5, false, false, null, null, V.f.b(1808165433, new C0935y(c1159d, 19), c0372q), null, null, null, null, null, false, null, null, null, false, 0, 0, null, null, z5, c0372q, 12583296, 0, 0, 4194168);
                float f6 = 10;
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f6));
                C1561g g6 = AbstractC1564j.g(f6);
                Z.f fVar = Z.b.f7918x;
                v.Q a6 = v.P.a(g6, fVar, c0372q, 54);
                int i6 = c0372q.f5679P;
                InterfaceC0365m0 n6 = c0372q.n();
                Z.o d6 = Z.a.d(c0372q, lVar);
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(aVar);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h3, c0372q, a6);
                C0346d.Y(c1755h4, c0372q, n6);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                    AbstractC0703a.l(i6, c0372q, i6, c1755h5);
                }
                C0346d.Y(c1755h6, c0372q, d6);
                Z.o n7 = AbstractC0474a.n(lVar, B.e.a());
                d.F f7 = g0.L.f9599a;
                Z.o b5 = androidx.compose.foundation.a.b(n7, c1159d.f12775h, f7);
                c0372q.X(-1493672752);
                Object obj6 = this.f12366q;
                boolean i7 = c0372q.i(obj6) | c0372q.g(interfaceC0341a0);
                Object N5 = c0372q.N();
                if (i7 || N5 == obj5) {
                    N5 = new C0501v(obj6, 15, interfaceC0341a0);
                    c0372q.h0(N5);
                }
                c0372q.q(false);
                float f8 = 9;
                Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(b5, true, (B3.a) N5), f5, f8);
                v.Q a7 = v.P.a(AbstractC1564j.f15674a, fVar, c0372q, 48);
                int i8 = c0372q.f5679P;
                InterfaceC0365m0 n8 = c0372q.n();
                Z.o d7 = Z.a.d(c0372q, k5);
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(aVar);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h3, c0372q, a7);
                C0346d.Y(c1755h4, c0372q, n8);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q, i8, c1755h5);
                }
                C0346d.Y(c1755h6, c0372q, d7);
                C1025e c1025e2 = q0.c.f13949p;
                if (c1025e2 != null) {
                    c1025e = c1025e2;
                    c1755h2 = c1755h5;
                    c1755h = c1755h6;
                } else {
                    C1024d c1024d = new C1024d("Rounded.ContentPaste", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i9 = AbstractC1017F.f11676a;
                    g0.U u4 = new g0.U(C0743u.f9682b);
                    L1.c cVar = new L1.c(3);
                    cVar.r(19.0f, 2.0f);
                    cVar.o(-4.18f);
                    cVar.k(14.4f, 0.84f, 13.3f, 0.0f, 12.0f, 0.0f);
                    c1755h = c1755h6;
                    c1755h2 = c1755h5;
                    cVar.s(9.6f, 0.84f, 9.18f, 2.0f);
                    cVar.p(5.0f, 2.0f);
                    cVar.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    cVar.w(16.0f);
                    cVar.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    cVar.o(14.0f);
                    cVar.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    cVar.p(21.0f, 4.0f);
                    cVar.l(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    cVar.j();
                    cVar.r(12.0f, 2.0f);
                    cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
                    cVar.t(-1.0f, -0.45f, -1.0f, -1.0f);
                    cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
                    cVar.j();
                    cVar.r(18.0f, 20.0f);
                    cVar.p(6.0f, 20.0f);
                    cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                    cVar.p(5.0f, 5.0f);
                    cVar.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    cVar.o(1.0f);
                    cVar.w(1.0f);
                    cVar.l(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    cVar.o(6.0f);
                    cVar.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    cVar.p(17.0f, 4.0f);
                    cVar.o(1.0f);
                    cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                    cVar.w(14.0f);
                    cVar.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                    cVar.j();
                    C1024d.a(c1024d, cVar.f4874n, u4);
                    C1025e b6 = c1024d.b();
                    q0.c.f13949p = b6;
                    c1025e = b6;
                }
                float f9 = 16;
                K.L.a(c1025e, null, androidx.compose.foundation.layout.d.k(lVar, f9), c1159d.f12771d, c0372q, 432, 0);
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 4));
                K.O1.b("粘贴", null, c1159d.f12771d, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131058);
                c0372q.q(true);
                Z.o b7 = androidx.compose.foundation.a.b(AbstractC0474a.n(v.S.a(1.0f), B.e.a()), c1159d.f12769b, f7);
                c0372q.X(-1493650169);
                boolean g7 = c0372q.g(interfaceC0341a0) | c0372q.i(obj4);
                Object N6 = c0372q.N();
                InterfaceC0341a0 interfaceC0341a02 = this.f12368s;
                if (g7 || N6 == obj5) {
                    N6 = new C0955A((S3.c) obj4, interfaceC0341a0, interfaceC0341a02, this.f12369t, this.f12370u, this.f12371v);
                    c0372q.h0(N6);
                }
                c0372q.q(false);
                Z.o l5 = androidx.compose.foundation.layout.a.l(e3.d.F(b7, true, (B3.a) N6), 0.0f, f8, 1);
                v.Q a8 = v.P.a(AbstractC1564j.f15678e, fVar, c0372q, 54);
                int i10 = c0372q.f5679P;
                InterfaceC0365m0 n9 = c0372q.n();
                Z.o d8 = Z.a.d(c0372q, l5);
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(aVar);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h3, c0372q, a8);
                C0346d.Y(c1755h4, c0372q, n9);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                    AbstractC0703a.l(i10, c0372q, i10, c1755h2);
                }
                C0346d.Y(c1755h, c0372q, d8);
                if (((Boolean) interfaceC0341a02.getValue()).booleanValue()) {
                    c0372q.X(-1432792109);
                    K.V0.b(androidx.compose.foundation.layout.d.k(lVar, f9), C0743u.f9683c, 2, 0L, 0, c0372q, 438);
                    c0372q.q(false);
                } else {
                    c0372q.X(-1432788080);
                    K.O1.b("解析歌单", null, C0743u.f9683c, E3.a.V(14), null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 200070, 0, 131026);
                    c0372q.q(false);
                }
                B1.s.q(c0372q, true, true, true);
                return zVar;
            default:
                C0372q c0372q2 = (C0372q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3.l.f((C1597d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    e3.d.i(androidx.compose.foundation.layout.d.d(lVar, 1.0f), null, false, null, V.f.b(-21419638, new C1079f0(this.f12364o, this.f12365p, this.f12366q, (S3.c) obj4, this.f12368s, this.f12369t, this.f12370u, this.f12371v, 0), c0372q2), c0372q2, 24582, 14);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar, 12));
                }
                return zVar;
        }
    }
}
