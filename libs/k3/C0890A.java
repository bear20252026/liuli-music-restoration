package k3;

import K.O1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import g0.C0743u;
import java.util.Iterator;
import l0.AbstractC0944b;
import n3.C1159d;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1573t;
import v.C1575v;
import w0.C1619M;
import w0.C1641k;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: k3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0890A implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10693n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f10694o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f10695p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f10696q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.a f10697r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.a f10698s;

    public C0890A(int i5, C1159d c1159d, String str, B3.c cVar, B3.a aVar, B3.a aVar2) {
        this.f10693n = i5;
        this.f10694o = c1159d;
        this.f10695p = str;
        this.f10696q = cVar;
        this.f10697r = aVar;
        this.f10698s = aVar2;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean, int] */
    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            Z.o l5 = androidx.compose.foundation.layout.a.l(AbstractC1557c.f(Z.a.b(androidx.compose.foundation.layout.d.f8355c, new v.b0(3, 2))), 0.0f, 14, 1);
            Z.e eVar = Z.b.f7905A;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15680g, eVar, c0372q, 54);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q, i5, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar, c0372q, 48);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a6);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            AbstractC0944b N4 = m4.d.N(this.f10693n, c0372q);
            C1619M c1619m = C1641k.f16074a;
            float f5 = 42;
            Z.o k5 = androidx.compose.foundation.layout.d.k(lVar, f5);
            B.d dVar = B.e.f338a;
            C1159d c1159d = this.f10694o;
            AbstractC0691c.e(N4, "琉璃音乐", e3.d.D(AbstractC0474a.n(k5, dVar), (float) 1.2d, C0743u.c(0.5f, c1159d.f12769b), dVar), null, c1619m, 0.0f, null, c0372q, 24624, 104);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, 4));
            C1159d c1159d2 = c1159d;
            O1.b("琉璃", null, c1159d.f12769b, E3.a.V(11), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131026);
            C0372q c0372q2 = c0372q;
            boolean z5 = 1;
            c0372q2.q(true);
            float f6 = 10;
            Z.e eVar2 = eVar;
            C1575v a7 = AbstractC1573t.a(AbstractC1564j.g(f6), eVar2, c0372q2, 54);
            int i7 = c0372q2.f5679P;
            InterfaceC0365m0 n7 = c0372q2.n();
            Z.o d7 = Z.a.d(c0372q2, lVar);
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
            C0346d.Y(c1755h, c0372q2, a7);
            C0346d.Y(c1755h2, c0372q2, n7);
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q2, i7, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q2, d7);
            c0372q2.X(885699639);
            Iterator it = MainScreen.f10703b.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                d.F f7 = g0.L.f9599a;
                if (hasNext) {
                    u0 u0Var = (u0) it.next();
                    boolean a8 = C3.l.a(this.f10695p, u0Var.f10938a);
                    Z.o n8 = AbstractC0474a.n(androidx.compose.foundation.layout.d.n(lVar, 60), B.e.b(16));
                    C1159d c1159d3 = c1159d2;
                    long j5 = c1159d3.f12769b;
                    float f8 = f6;
                    Z.o b5 = androidx.compose.foundation.a.b(n8, a8 ? C0743u.c(0.18f, j5) : C0743u.f9686f, f7);
                    c0372q2.X(-1670219708);
                    B3.c cVar = this.f10696q;
                    boolean g5 = c0372q2.g(cVar) | c0372q2.g(u0Var);
                    Object N5 = c0372q2.N();
                    if (g5 || N5 == C0364m.f5651a) {
                        N5 = new C0925o(cVar, u0Var, 1);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    Z.o l6 = androidx.compose.foundation.layout.a.l(e3.d.F(b5, z5, (B3.a) N5), 0.0f, f8, z5);
                    C1575v a9 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar2, c0372q2, 48);
                    int i8 = c0372q2.f5679P;
                    InterfaceC0365m0 n9 = c0372q2.n();
                    Z.o d8 = Z.a.d(c0372q2, l6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q2, a9);
                    C0346d.Y(C1756i.f17173d, c0372q2, n9);
                    C1755h c1755h5 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q2, i8, c1755h5);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q2, d8);
                    long j6 = c1159d3.f12772e;
                    K.L.a(u0Var.f10940c, u0Var.f10939b, androidx.compose.foundation.layout.d.k(lVar, 22), a8 ? j5 : j6, c0372q2, 384, 0);
                    AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.f(lVar, 3));
                    C0372q c0372q3 = c0372q2;
                    O1.b(u0Var.f10939b, null, a8 ? j5 : j6, E3.a.V(11), null, a8 ? M0.k.f5263t : M0.k.f5261r, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3072, 0, 131026);
                    c0372q3.q(true);
                    c0372q2 = c0372q3;
                    z5 = 1;
                    f6 = f8;
                    eVar2 = eVar2;
                    c1159d2 = c1159d3;
                } else {
                    Z.e eVar3 = eVar2;
                    C0372q c0372q4 = c0372q2;
                    C1159d c1159d4 = c1159d2;
                    c0372q4.q(false);
                    c0372q4.q(z5);
                    C1575v a10 = AbstractC1573t.a(AbstractC1564j.g(8), eVar3, c0372q4, 54);
                    int i9 = c0372q4.f5679P;
                    InterfaceC0365m0 n10 = c0372q4.n();
                    Z.o d9 = Z.a.d(c0372q4, lVar);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    if (!z4) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q4.b0();
                    if (c0372q4.f5678O) {
                        c0372q4.m(c1761n3);
                    } else {
                        c0372q4.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q4, a10);
                    C0346d.Y(C1756i.f17173d, c0372q4, n10);
                    C1755h c1755h6 = C1756i.f17175f;
                    if (c0372q4.f5678O || !C3.l.a(c0372q4.N(), Integer.valueOf(i9))) {
                        AbstractC0703a.l(i9, c0372q4, i9, c1755h6);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q4, d9);
                    Z.o k6 = androidx.compose.foundation.layout.d.k(lVar, f5);
                    B.d dVar2 = B.e.f338a;
                    Z.o n11 = AbstractC0474a.n(k6, dVar2);
                    long j7 = c1159d4.f12774g;
                    K.P.c(this.f10697r, androidx.compose.foundation.a.b(n11, j7, f7), false, null, null, V.f.b(521943156, new C0935y(c1159d4, 1), c0372q4), c0372q4, 196608, 28);
                    K.P.c(this.f10698s, androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, f5), dVar2), j7, f7), false, null, null, V.f.b(1353598571, new C0935y(c1159d4, 2), c0372q4), c0372q4, 196608, 28);
                    c0372q4.q(true);
                    c0372q4.q(true);
                }
            }
        }
        return o3.z.f13166a;
    }
}
