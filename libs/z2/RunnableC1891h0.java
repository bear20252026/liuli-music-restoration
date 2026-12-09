package z2;

import android.os.Bundle;
import e4.AbstractC0691c;

/* renamed from: z2.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1891h0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18065n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1903n0 f18066o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1925z f18067p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f18068q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Bundle f18069r;

    public /* synthetic */ RunnableC1891h0(C1903n0 c1903n0, C1925z c1925z, String str, Bundle bundle) {
        this.f18066o = c1903n0;
        this.f18067p = c1925z;
        this.f18068q = str;
        this.f18069r = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        v1 v1Var;
        switch (this.f18065n) {
            case 0:
                C1903n0 c1903n0 = this.f18066o;
                c1903n0.f18128b.getClass();
                c1903n0.f18131e.execute(new RunnableC1891h0(c1903n0, this.f18067p, this.f18068q, this.f18069r));
                return;
            default:
                this.f18066o.getClass();
                C1925z c1925z = this.f18067p;
                c1925z.T0();
                InterfaceC1923y interfaceC1923y = c1925z.f18316c;
                c3.u0 it = (!interfaceC1923y.K0() ? w1.f18280b : interfaceC1923y.L0()).f18282a.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    str = this.f18068q;
                    if (hasNext) {
                        v1Var = (v1) it.next();
                        if (v1Var.f18273a != 0 || !v1Var.f18274b.equals(str)) {
                        }
                    } else {
                        v1Var = null;
                    }
                }
                if (v1Var != null) {
                    c1925z.T0();
                    w1 L02 = !interfaceC1923y.K0() ? w1.f18280b : interfaceC1923y.L0();
                    L02.getClass();
                    if (L02.f18282a.contains(v1Var)) {
                        v1 v1Var2 = new v1(str, this.f18069r);
                        Bundle bundle = Bundle.EMPTY;
                        c1925z.T0();
                        g3.w M02 = interfaceC1923y.K0() ? interfaceC1923y.M0(v1Var2, bundle) : AbstractC0691c.v(new z1(-100));
                        M02.a(new g3.r(M02, 0, new Q1.n(str, 5)), g3.p.f9775n);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC1891h0(C1903n0 c1903n0, C1916u0 c1916u0, String str, Bundle bundle, C1925z c1925z) {
        this.f18066o = c1903n0;
        this.f18068q = str;
        this.f18069r = bundle;
        this.f18067p = c1925z;
    }
}
