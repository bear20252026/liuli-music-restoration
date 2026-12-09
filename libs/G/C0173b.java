package G;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import f1.AbstractC0703a;
import v.AbstractC1557c;
import v.C1556b;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: G.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0173b extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f2595o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2596p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f2597q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0184m f2598r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0173b(long j5, boolean z4, Z.o oVar, InterfaceC0184m interfaceC0184m) {
        super(2);
        this.f2595o = j5;
        this.f2596p = z4;
        this.f2597q = oVar;
        this.f2598r = interfaceC0184m;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            long j5 = this.f2595o;
            N.V v4 = C0364m.f5651a;
            InterfaceC0184m interfaceC0184m = this.f2598r;
            boolean z4 = this.f2596p;
            if (j5 != 9205357640488583168L) {
                c0372q.X(-837727128);
                C1556b c1556b = z4 ? AbstractC1557c.f15653b : AbstractC1557c.f15652a;
                Z.o j6 = androidx.compose.foundation.layout.d.j(this.f2597q, T0.g.b(j5), T0.g.a(j5), 0.0f, 0.0f, 12);
                v.Q a5 = v.P.a(c1556b, Z.b.f7917w, c0372q, 0);
                int i5 = c0372q.f5679P;
                InterfaceC0365m0 n5 = c0372q.n();
                Z.o d5 = Z.a.d(c0372q, j6);
                InterfaceC1757j.f17178l.getClass();
                C1761n c1761n = C1756i.f17171b;
                if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(C1756i.f17174e, c0372q, a5);
                C0346d.Y(C1756i.f17173d, c0372q, n5);
                C1755h c1755h = C1756i.f17175f;
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                    AbstractC0703a.l(i5, c0372q, i5, c1755h);
                }
                C0346d.Y(C1756i.f17172c, c0372q, d5);
                Z.l lVar = Z.l.f7932b;
                boolean i6 = c0372q.i(interfaceC0184m);
                Object N4 = c0372q.N();
                if (i6 || N4 == v4) {
                    N4 = new C0172a(interfaceC0184m, 0);
                    c0372q.h0(N4);
                }
                AbstractC0474a.e(lVar, (B3.a) N4, z4, c0372q, 6);
                c0372q.q(true);
                c0372q.q(false);
            } else {
                c0372q.X(-836867312);
                boolean i7 = c0372q.i(interfaceC0184m);
                Object N5 = c0372q.N();
                if (i7 || N5 == v4) {
                    N5 = new C0172a(interfaceC0184m, 1);
                    c0372q.h0(N5);
                }
                AbstractC0474a.e(this.f2597q, (B3.a) N5, z4, c0372q, 0);
                c0372q.q(false);
            }
        }
        return o3.z.f13166a;
    }
}
