package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import k3.C0926p;
import m0.C1025e;
import n3.C1159d;
import o.AbstractC1166E;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class X1 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12232n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f12233o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1025e f12234p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f12235q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f12236r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12237s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.e f12238t;

    public X1(InterfaceC0341a0 interfaceC0341a0, C1159d c1159d, C1025e c1025e, String str, String str2, N.U0 u02, V.a aVar) {
        this.f12232n = interfaceC0341a0;
        this.f12233o = c1159d;
        this.f12234p = c1025e;
        this.f12235q = str;
        this.f12236r = str2;
        this.f12237s = u02;
        this.f12238t = aVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q;
        C1159d c1159d;
        String str;
        C0372q c0372q2 = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q2.D()) {
            c0372q2.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q2, 0);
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
            Z.o d6 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            c0372q2.X(344070523);
            InterfaceC0341a0 interfaceC0341a0 = this.f12232n;
            boolean g5 = c0372q2.g(interfaceC0341a0);
            Object N4 = c0372q2.N();
            N.V v4 = C0364m.f5651a;
            if (g5 || N4 == v4) {
                N4 = new l3.H(23, interfaceC0341a0);
                c0372q2.h0(N4);
            }
            c0372q2.q(false);
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(d6, true, (B3.a) N4), 16, 14);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q2, 48);
            int i6 = c0372q2.f5679P;
            InterfaceC0365m0 n6 = c0372q2.n();
            Z.o d7 = Z.a.d(c0372q2, k5);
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
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q2, i6, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q2, d7);
            C1159d c1159d2 = this.f12233o;
            K.L.a(this.f12234p, null, androidx.compose.foundation.layout.d.k(lVar, 22), c1159d2.f12769b, c0372q2, 432, 0);
            AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar, 12));
            K.O1.b(this.f12235q, v.S.a(1.0f), c1159d2.f12771d, E3.a.V(16), null, M0.k.f5263t, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199680, 0, 131024);
            c0372q2.X(588060605);
            if (((Boolean) interfaceC0341a0.getValue()).booleanValue() || (str = this.f12236r) == null || K3.o.u0(str)) {
                c0372q = c0372q2;
                c1159d = c1159d2;
            } else {
                c1159d = c1159d2;
                K.O1.b(str, null, c1159d2.f12773f, E3.a.V(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3072, 0, 131058);
                c0372q = c0372q2;
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 6));
            }
            c0372q.q(false);
            C1025e c02 = J2.a.c0();
            c0372q.X(588069597);
            N.U0 u02 = this.f12237s;
            boolean g6 = c0372q.g(u02);
            Object N5 = c0372q.N();
            if (g6 || N5 == v4) {
                N5 = new C0926p(u02, 20);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            K.L.a(c02, null, androidx.compose.ui.graphics.a.a(lVar, (B3.c) N5), c1159d.f12773f, c0372q, 48, 0);
            c0372q.q(true);
            androidx.compose.animation.a.c(((Boolean) interfaceC0341a0.getValue()).booleanValue(), null, AbstractC1166E.a(null, null, 15).a(AbstractC1166E.b(null, 3)), AbstractC1166E.f(null, null, 15).a(AbstractC1166E.c(null, 3)), null, V.f.b(-1981810884, new k3.W(3, (V.a) this.f12238t), c0372q), c0372q, 1600518);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
