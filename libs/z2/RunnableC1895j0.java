package z2;

import B2.C0042f;
import android.util.SparseBooleanArray;

/* renamed from: z2.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1895j0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18107n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f18108o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f18109p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f18110q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f18111r;

    public /* synthetic */ RunnableC1895j0(C0042f c0042f, C1914t0 c1914t0, boolean z4, C1912s0 c1912s0) {
        this.f18109p = c0042f;
        this.f18110q = c1914t0;
        this.f18108o = z4;
        this.f18111r = c1912s0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18107n) {
            case 0:
                ((C1903n0) this.f18109p).d((C1916u0) this.f18110q, (I1.A) this.f18111r, this.f18108o);
                return;
            default:
                L0 l02 = (L0) ((C0042f) this.f18109p).f583q;
                r1 r1Var = l02.f17852g.f17759s;
                k1.j(r1Var, (C1914t0) this.f18110q);
                int e5 = r1Var.e();
                if (e5 == 1) {
                    if (r1Var.M0(2)) {
                        r1Var.b();
                    }
                } else if (e5 == 4 && r1Var.M0(4)) {
                    r1Var.V();
                }
                boolean z4 = this.f18108o;
                if (z4 && r1Var.M0(1)) {
                    r1Var.f();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i5 : new int[]{31, 2}) {
                    x1.c.i(!false);
                    sparseBooleanArray.append(i5, true);
                }
                if (z4) {
                    x1.c.i(!false);
                    sparseBooleanArray.append(1, true);
                }
                x1.c.i(!false);
                l02.f17852g.p((C1912s0) this.f18111r);
                return;
        }
    }

    public /* synthetic */ RunnableC1895j0(C1903n0 c1903n0, C1916u0 c1916u0, I1.A a5, boolean z4) {
        this.f18109p = c1903n0;
        this.f18110q = c1916u0;
        this.f18111r = a5;
        this.f18108o = z4;
    }
}
