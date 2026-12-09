package K1;

import Q1.C0439k;
import u1.C1529p;
import u1.C1530q;

/* renamed from: K1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0308n implements Q1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4582a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4583b;

    public C0308n(int i5) {
        if ((i5 & 1) != 0) {
            this.f4583b = new Q1.E(65496, 2, "image/jpeg");
        } else {
            this.f4583b = new Y1.a();
        }
    }

    private final void c() {
    }

    private final void g(long j5, long j6) {
    }

    @Override // Q1.o
    public final void a() {
        switch (this.f4582a) {
            case 0:
                return;
            default:
                ((Q1.o) this.f4583b).a();
                return;
        }
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        switch (this.f4582a) {
            case 0:
                return;
            default:
                ((Q1.o) this.f4583b).d(j5, j6);
                return;
        }
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        switch (this.f4582a) {
            case 0:
                return true;
            default:
                return ((Q1.o) this.f4583b).e(pVar);
        }
    }

    @Override // Q1.o
    public final int i(Q1.p pVar, Q1.s sVar) {
        switch (this.f4582a) {
            case 0:
                return ((C0439k) pVar).s(Integer.MAX_VALUE) == -1 ? -1 : 0;
            default:
                return ((Q1.o) this.f4583b).i(pVar, sVar);
        }
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        switch (this.f4582a) {
            case 0:
                Q1.I z4 = qVar.z(0, 3);
                qVar.K(new Q1.t(-9223372036854775807L));
                qVar.k();
                C1530q c1530q = (C1530q) this.f4583b;
                C1529p a5 = c1530q.a();
                a5.f15406m = u1.M.i("text/x-unknown");
                a5.f15402i = c1530q.f15478n;
                z4.d(new C1530q(a5));
                return;
            default:
                ((Q1.o) this.f4583b).m(qVar);
                return;
        }
    }

    public C0308n(C1530q c1530q) {
        this.f4583b = c1530q;
    }
}
