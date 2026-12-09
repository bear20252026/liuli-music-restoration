package K;

import N.C0346d;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import androidx.compose.material3.MinimumInteractiveModifier;
import f1.AbstractC0703a;
import q.C1351u;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public final class G1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f3584o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g0.S f3585p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f3586q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f3587r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1351u f3588s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u.l f3589t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f3590u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.a f3591v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f3592w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ B3.e f3593x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G1(Z.o oVar, g0.S s5, long j5, float f5, C1351u c1351u, u.l lVar, boolean z4, B3.a aVar, float f6, V.a aVar2) {
        super(2);
        this.f3584o = oVar;
        this.f3585p = s5;
        this.f3586q = j5;
        this.f3587r = f5;
        this.f3588s = c1351u;
        this.f3589t = lVar;
        this.f3590u = z4;
        this.f3591v = aVar;
        this.f3592w = f6;
        this.f3593x = aVar2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            N.V0 v0 = M.f3712a;
            Z.o f5 = androidx.compose.foundation.a.f(H1.b(this.f3584o.i(MinimumInteractiveModifier.f8415b), this.f3585p, H1.c(this.f3586q, this.f3587r, c0372q), this.f3588s, ((T0.b) c0372q.l(AbstractC1819g0.f17535f)).B(this.f3592w)), this.f3589t, X0.a(0.0f, c0372q, 0, 7), this.f3590u, null, this.f3591v, 24);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, true);
            int i5 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, f5);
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
            this.f3593x.invoke(c0372q, 0);
            c0372q.q(true);
        }
        return o3.z.f13166a;
    }
}
