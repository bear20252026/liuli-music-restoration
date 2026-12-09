package K;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import f1.AbstractC0703a;
import q.C1351u;
import u3.AbstractC1548i;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public final class F1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f3557o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g0.S f3558p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f3559q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f3560r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1351u f3561s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f3562t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.e f3563u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F1(Z.o oVar, g0.S s5, long j5, float f5, C1351u c1351u, float f6, V.a aVar) {
        super(2);
        this.f3557o = oVar;
        this.f3558p = s5;
        this.f3559q = j5;
        this.f3560r = f5;
        this.f3561s = c1351u;
        this.f3562t = f6;
        this.f3563u = aVar;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [B3.e, u3.i] */
    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        int intValue = ((Number) obj2).intValue() & 3;
        o3.z zVar = o3.z.f13166a;
        if (intValue == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            long c5 = H1.c(this.f3559q, this.f3560r, c0372q);
            float B4 = ((T0.b) c0372q.l(AbstractC1819g0.f17535f)).B(this.f3562t);
            Z.o a5 = s0.v.a(F0.j.a(H1.b(this.f3557o, this.f3558p, c5, this.f3561s, B4), false, C0282u.f4188v), zVar, new AbstractC1548i(2, null));
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, true);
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
            this.f3563u.invoke(c0372q, 0);
            c0372q.q(true);
        }
        return zVar;
    }
}
