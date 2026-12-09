package L;

import C.G0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import f1.AbstractC0703a;
import p.t0;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class J extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4726o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f4727p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f4728q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ H0.J f4729r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.e f4730s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(t0 t0Var, long j5, H0.J j6, B3.e eVar, int i5) {
        super(2);
        this.f4726o = i5;
        this.f4727p = t0Var;
        this.f4728q = j5;
        this.f4729r = j6;
        this.f4730s = eVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4726o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    Z.l lVar = Z.l.f7932b;
                    U0 u02 = this.f4727p;
                    boolean g5 = c0372q.g(u02);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new G0((t0) u02, 2);
                        c0372q.h0(N4);
                    }
                    Z.o a5 = androidx.compose.ui.graphics.a.a(lVar, (B3.c) N4);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i5 = c0372q.f5679P;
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
                    if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q, i5, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    N.b(this.f4728q, this.f4729r, this.f4730s, c0372q, 0);
                    c0372q.q(true);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    Z.l lVar2 = Z.l.f7932b;
                    U0 u03 = this.f4727p;
                    boolean g6 = c0372q2.g(u03);
                    Object N5 = c0372q2.N();
                    if (g6 || N5 == C0364m.f5651a) {
                        N5 = new G0((t0) u03, 3);
                        c0372q2.h0(N5);
                    }
                    Z.o a6 = androidx.compose.ui.graphics.a.a(lVar2, (B3.c) N5);
                    InterfaceC1616J e6 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i6 = c0372q2.f5679P;
                    InterfaceC0365m0 n6 = c0372q2.n();
                    Z.o d6 = Z.a.d(c0372q2, a6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    if (!(c0372q2.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q2.b0();
                    if (c0372q2.f5678O) {
                        c0372q2.m(c1761n2);
                    } else {
                        c0372q2.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q2, e6);
                    C0346d.Y(C1756i.f17173d, c0372q2, n6);
                    C1755h c1755h2 = C1756i.f17175f;
                    if (c0372q2.f5678O || !C3.l.a(c0372q2.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q2, i6, c1755h2);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q2, d6);
                    N.b(this.f4728q, this.f4729r, this.f4730s, c0372q2, 0);
                    c0372q2.q(true);
                }
                return o3.z.f13166a;
        }
    }
}
