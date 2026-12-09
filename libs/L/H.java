package L;

import C.AbstractC0070e;
import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class H extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4719o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f4720p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4721q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(int i5, long j5, Object obj) {
        super(2);
        this.f4719o = i5;
        this.f4720p = j5;
        this.f4721q = obj;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4719o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    N.c(this.f4720p, (B3.e) this.f4721q, c0372q, 0);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    N.c(this.f4720p, (B3.e) this.f4721q, c0372q2, 0);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    long j5 = this.f4720p;
                    if (j5 != 9205357640488583168L) {
                        c0372q3.X(1828881000);
                        Z.o j6 = androidx.compose.foundation.layout.d.j((Z.o) this.f4721q, T0.g.b(j5), T0.g.a(j5), 0.0f, 0.0f, 12);
                        InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7909o, false);
                        int i5 = c0372q3.f5679P;
                        InterfaceC0365m0 n5 = c0372q3.n();
                        Z.o d5 = Z.a.d(c0372q3, j6);
                        InterfaceC1757j.f17178l.getClass();
                        C1761n c1761n = C1756i.f17171b;
                        if (!(c0372q3.f5680a instanceof InterfaceC0348e)) {
                            C0346d.K();
                            throw null;
                        }
                        c0372q3.b0();
                        if (c0372q3.f5678O) {
                            c0372q3.m(c1761n);
                        } else {
                            c0372q3.k0();
                        }
                        C0346d.Y(C1756i.f17174e, c0372q3, e5);
                        C0346d.Y(C1756i.f17173d, c0372q3, n5);
                        C1755h c1755h = C1756i.f17175f;
                        if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i5))) {
                            AbstractC0703a.l(i5, c0372q3, i5, c1755h);
                        }
                        C0346d.Y(C1756i.f17172c, c0372q3, d5);
                        AbstractC0070e.b(null, c0372q3, 0, 1);
                        c0372q3.q(true);
                        c0372q3.q(false);
                    } else {
                        c0372q3.X(1829217412);
                        AbstractC0070e.b((Z.o) this.f4721q, c0372q3, 0, 0);
                        c0372q3.q(false);
                    }
                }
                return o3.z.f13166a;
        }
    }
}
