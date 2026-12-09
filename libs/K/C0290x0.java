package K;

import N.C0346d;
import N.C0372q;
import N.C0389z;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: K.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0290x0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4264o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f4265p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0290x0(int i5, InterfaceC0341a0 interfaceC0341a0) {
        super(2);
        this.f4264o = i5;
        this.f4265p = interfaceC0341a0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = 1;
        Z.l lVar = Z.l.f7932b;
        o3.z zVar = o3.z.f13166a;
        N.U0 u02 = this.f4265p;
        switch (this.f4264o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.o a5 = F0.j.a(lVar, false, C0282u.f4185s);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i6 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    Z.o d5 = Z.a.d(c0372q, a5);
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
                    C0346d.Y(C1756i.f17174e, c0372q, e5);
                    C0346d.Y(C1756i.f17173d, c0372q, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q, i6, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    ((B3.e) u02.getValue()).invoke(c0372q, 0);
                    c0372q.q(true);
                }
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    ((B3.e) u02.getValue()).invoke(c0372q2, 0);
                }
                return zVar;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    m4.d.c(F0.j.a(lVar, false, W0.b.f7552p), V.f.b(-533674951, new C0290x0(i5, (InterfaceC0341a0) u02), c0372q3), c0372q3, 48);
                }
                return zVar;
            default:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    C0389z c0389z = W0.k.f7584a;
                    ((B3.e) u02.getValue()).invoke(c0372q4, 0);
                }
                return zVar;
        }
    }
}
