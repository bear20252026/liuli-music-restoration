package l3;

import K.O1;
import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import f1.AbstractC0703a;
import g0.C0743u;
import j3.C0863j;
import java.util.ArrayList;
import java.util.List;
import m0.C1025e;
import n3.C1159d;
import o.AbstractC1166E;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1558d;
import v.C1575v;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class g0 implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B3.a f11241n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f11242o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f11243p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f11244q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f11245r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1025e f11246s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f11247t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f11248u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ String f11249v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ C0863j f11250w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ List f11251x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ String f11252y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ B3.c f11253z;

    public g0(B3.a aVar, boolean z4, C1159d c1159d, boolean z5, String str, C1025e c1025e, String str2, String str3, String str4, C0863j c0863j, ArrayList arrayList, String str5, B3.c cVar) {
        this.f11241n = aVar;
        this.f11242o = z4;
        this.f11243p = c1159d;
        this.f11244q = z5;
        this.f11245r = str;
        this.f11246s = c1025e;
        this.f11247t = str2;
        this.f11248u = str3;
        this.f11249v = str4;
        this.f11250w = c0863j;
        this.f11251x = arrayList;
        this.f11252y = str5;
        this.f11253z = cVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C1761n c1761n;
        C1755h c1755h;
        C1159d c1159d;
        long j5;
        boolean z4;
        C0372q c0372q;
        boolean z5;
        C1159d c1159d2;
        long j6;
        C0372q c0372q2 = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        C3.l.f((v.r) obj, "$this$GlassBox");
        if ((intValue & 17) == 16 && c0372q2.D()) {
            c0372q2.S();
        } else {
            Z.l lVar = Z.l.f7932b;
            C1558d c1558d = AbstractC1564j.f15676c;
            Z.e eVar = Z.b.f7920z;
            C1575v a5 = AbstractC1573t.a(c1558d, eVar, c0372q2, 0);
            int i5 = c0372q2.f5679P;
            InterfaceC0365m0 n5 = c0372q2.n();
            Z.o d5 = Z.a.d(c0372q2, lVar);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            boolean z6 = c0372q2.f5680a instanceof InterfaceC0348e;
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n2);
            } else {
                c0372q2.k0();
            }
            C1755h c1755h2 = C1756i.f17174e;
            C0346d.Y(c1755h2, c0372q2, a5);
            C1755h c1755h3 = C1756i.f17173d;
            C0346d.Y(c1755h3, c0372q2, n5);
            C1755h c1755h4 = C1756i.f17175f;
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i5))) {
                AbstractC0703a.l(i5, c0372q2, i5, c1755h4);
            }
            C1755h c1755h5 = C1756i.f17172c;
            C0346d.Y(c1755h5, c0372q2, d5);
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(androidx.compose.foundation.layout.d.d(lVar, 1.0f), true, this.f11241n), 14, 13);
            Z.f fVar = Z.b.f7918x;
            C1556b c1556b = AbstractC1564j.f15674a;
            v.Q a6 = v.P.a(c1556b, fVar, c0372q2, 48);
            int i6 = c0372q2.f5679P;
            InterfaceC0365m0 n6 = c0372q2.n();
            Z.o d6 = Z.a.d(c0372q2, k5);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n2);
            } else {
                c0372q2.k0();
            }
            C0346d.Y(c1755h2, c0372q2, a6);
            C0346d.Y(c1755h3, c0372q2, n6);
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q2, i6, c1755h4);
            }
            C0346d.Y(c1755h5, c0372q2, d6);
            float f5 = 10;
            Z.o n7 = AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, 34), B.e.b(f5));
            C1159d c1159d3 = this.f11243p;
            long j7 = c1159d3.f12769b;
            boolean z7 = this.f11244q;
            long c5 = C0743u.c(z7 ? 0.22f : 0.12f, j7);
            d.F f6 = g0.L.f9599a;
            Z.o b5 = androidx.compose.foundation.a.b(n7, c5, f6);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i7 = c0372q2.f5679P;
            InterfaceC0365m0 n8 = c0372q2.n();
            Z.o d7 = Z.a.d(c0372q2, b5);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n2);
            } else {
                c0372q2.k0();
            }
            C0346d.Y(c1755h2, c0372q2, e5);
            C0346d.Y(c1755h3, c0372q2, n8);
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q2, i7, c1755h4);
            }
            C0346d.Y(c1755h5, c0372q2, d7);
            K.L.a(this.f11246s, null, androidx.compose.foundation.layout.d.k(lVar, 19), c1159d3.f12769b, c0372q2, 432, 0);
            c0372q2.q(true);
            AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar, f5));
            Z.o a7 = v.S.a(1.0f);
            C1575v a8 = AbstractC1573t.a(c1558d, eVar, c0372q2, 0);
            int i8 = c0372q2.f5679P;
            InterfaceC0365m0 n9 = c0372q2.n();
            Z.o d8 = Z.a.d(c0372q2, a7);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c1761n = c1761n2;
                c0372q2.m(c1761n);
            } else {
                c1761n = c1761n2;
                c0372q2.k0();
            }
            C0346d.Y(c1755h2, c0372q2, a8);
            C0346d.Y(c1755h3, c0372q2, n9);
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i8))) {
                c1755h = c1755h4;
                AbstractC0703a.l(i8, c0372q2, i8, c1755h);
            } else {
                c1755h = c1755h4;
            }
            C0346d.Y(c1755h5, c0372q2, d8);
            v.Q a9 = v.P.a(c1556b, fVar, c0372q2, 48);
            int i9 = c0372q2.f5679P;
            InterfaceC0365m0 n10 = c0372q2.n();
            Z.o d9 = Z.a.d(c0372q2, lVar);
            if (!z6) {
                C0346d.K();
                throw null;
            }
            c0372q2.b0();
            if (c0372q2.f5678O) {
                c0372q2.m(c1761n);
            } else {
                c0372q2.k0();
            }
            C0346d.Y(c1755h2, c0372q2, a9);
            C0346d.Y(c1755h3, c0372q2, n10);
            if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q2, i9, c1755h);
            }
            C0346d.Y(c1755h5, c0372q2, d9);
            long U4 = E3.a.U(14.5d);
            M0.k kVar = M0.k.f5263t;
            C1755h c1755h6 = c1755h;
            C1761n c1761n3 = c1761n;
            O1.b(this.f11248u, null, c1159d3.f12771d, U4, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199680, 0, 131026);
            c0372q2.X(1162923618);
            long j8 = c1159d3.f12769b;
            String str = this.f11249v;
            if (str != null) {
                AbstractC1557c.b(c0372q2, androidx.compose.foundation.layout.d.n(lVar, 6));
                Z.o k6 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.b(AbstractC0474a.n(lVar, B.e.a()), C0743u.c(0.16f, j8), f6), 7, (float) 1.5d);
                InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7908n, false);
                int i10 = c0372q2.f5679P;
                InterfaceC0365m0 n11 = c0372q2.n();
                Z.o d10 = Z.a.d(c0372q2, k6);
                if (!z6) {
                    C0346d.K();
                    throw null;
                }
                c0372q2.b0();
                if (c0372q2.f5678O) {
                    c0372q2.m(c1761n3);
                } else {
                    c0372q2.k0();
                }
                C0346d.Y(c1755h2, c0372q2, e6);
                C0346d.Y(c1755h3, c0372q2, n11);
                if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i10))) {
                    AbstractC0703a.l(i10, c0372q2, i10, c1755h6);
                }
                C0346d.Y(c1755h5, c0372q2, d10);
                j5 = j8;
                c1159d = c1159d3;
                O1.b(str, null, c1159d3.f12769b, E3.a.V(10), null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 199680, 0, 131026);
                c0372q = c0372q2;
                z4 = true;
                c0372q.q(true);
                z5 = false;
            } else {
                c1159d = c1159d3;
                j5 = j8;
                z4 = true;
                c0372q = c0372q2;
                z5 = false;
            }
            c0372q.q(z5);
            c0372q.q(z4);
            C1159d c1159d4 = c1159d;
            C0372q c0372q3 = c0372q;
            O1.b(this.f11247t, null, c1159d4.f12773f, E3.a.U(11.5d), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q3, 3072, 3120, 120818);
            c0372q3.q(true);
            AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.n(lVar, 6));
            if (z7) {
                j6 = j5;
                c1159d2 = c1159d4;
            } else {
                c1159d2 = c1159d4;
                j6 = c1159d2.f12773f;
            }
            long U5 = E3.a.U(11.5d);
            if (!z7) {
                kVar = M0.k.f5261r;
            }
            C1159d c1159d5 = c1159d2;
            O1.b(this.f11245r, null, j6, U5, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3072, 0, 131026);
            AbstractC1557c.b(c0372q3, androidx.compose.foundation.layout.d.n(lVar, 4));
            boolean z8 = this.f11242o;
            K.L.a(z8 ? E3.a.R() : J2.a.c0(), null, null, c1159d5.f12773f, c0372q3, 48, 4);
            c0372q3.q(true);
            androidx.compose.animation.a.c(z8, null, AbstractC1166E.a(null, null, 15).a(AbstractC1166E.b(null, 3)), AbstractC1166E.f(null, null, 15).a(AbstractC1166E.c(null, 3)), null, V.f.b(672816700, new k3.X(this.f11250w, c1159d5, (ArrayList) this.f11251x, this.f11252y, this.f11253z, 1), c0372q3), c0372q3, 1600518);
            c0372q3.q(true);
        }
        return o3.z.f13166a;
    }
}
