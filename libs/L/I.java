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
public final class I extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ U0 f4722o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f4723p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ H0.J f4724q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.e f4725r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(t0 t0Var, long j5, H0.J j6, B3.e eVar) {
        super(3);
        this.f4722o = t0Var;
        this.f4723p = j5;
        this.f4724q = j6;
        this.f4725r = eVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        Z.o oVar = (Z.o) obj;
        C0372q c0372q = (C0372q) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= c0372q.g(oVar) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            U0 u02 = this.f4722o;
            boolean g5 = c0372q.g(u02);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new G0((t0) u02, 1);
                c0372q.h0(N4);
            }
            Z.o a5 = androidx.compose.ui.graphics.a.a(oVar, (B3.c) N4);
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
            N.b(this.f4723p, this.f4724q, this.f4725r, c0372q, 0);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
