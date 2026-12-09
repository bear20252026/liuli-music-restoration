package K1;

import java.util.ArrayList;

/* renamed from: K1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0300f extends j0 {

    /* renamed from: l, reason: collision with root package name */
    public final long f4539l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4540m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f4541n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f4542o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f4543p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f4544q;

    /* renamed from: r, reason: collision with root package name */
    public final u1.f0 f4545r;

    /* renamed from: s, reason: collision with root package name */
    public C0298d f4546s;

    /* renamed from: t, reason: collision with root package name */
    public C0299e f4547t;

    /* renamed from: u, reason: collision with root package name */
    public long f4548u;

    /* renamed from: v, reason: collision with root package name */
    public long f4549v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0300f(AbstractC0295a abstractC0295a, long j5, long j6, boolean z4, boolean z5, boolean z6) {
        super(abstractC0295a);
        abstractC0295a.getClass();
        x1.c.d(j5 >= 0);
        this.f4539l = j5;
        this.f4540m = j6;
        this.f4541n = z4;
        this.f4542o = z5;
        this.f4543p = z6;
        this.f4544q = new ArrayList();
        this.f4545r = new u1.f0();
    }

    public final void C(u1.g0 g0Var) {
        long j5;
        long j6;
        long j7;
        u1.f0 f0Var = this.f4545r;
        g0Var.o(0, f0Var);
        long j8 = f0Var.f15221p;
        C0298d c0298d = this.f4546s;
        ArrayList arrayList = this.f4544q;
        long j9 = this.f4540m;
        if (c0298d == null || arrayList.isEmpty() || this.f4542o) {
            boolean z4 = this.f4543p;
            long j10 = this.f4539l;
            if (z4) {
                long j11 = f0Var.f15217l;
                j10 += j11;
                j5 = j11 + j9;
            } else {
                j5 = j9;
            }
            this.f4548u = j8 + j10;
            this.f4549v = j9 != Long.MIN_VALUE ? j8 + j5 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                C0297c c0297c = (C0297c) arrayList.get(i5);
                long j12 = this.f4548u;
                long j13 = this.f4549v;
                c0297c.f4506r = j12;
                c0297c.f4507s = j13;
            }
            j6 = j10;
            j7 = j5;
        } else {
            long j14 = this.f4548u - j8;
            j7 = j9 != Long.MIN_VALUE ? this.f4549v - j8 : Long.MIN_VALUE;
            j6 = j14;
        }
        try {
            C0298d c0298d2 = new C0298d(g0Var, j6, j7);
            this.f4546s = c0298d2;
            m(c0298d2);
        } catch (C0299e e5) {
            this.f4547t = e5;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((C0297c) arrayList.get(i6)).f4508t = this.f4547t;
            }
        }
    }

    @Override // K1.AbstractC0295a
    public final boolean a(u1.G g5) {
        AbstractC0295a abstractC0295a = this.f4570k;
        return abstractC0295a.h().f14967e.equals(g5.f14967e) && abstractC0295a.a(g5);
    }

    @Override // K1.AbstractC0295a
    public final InterfaceC0318y b(A a5, N1.e eVar, long j5) {
        C0297c c0297c = new C0297c(this.f4570k.b(a5, eVar, j5), this.f4541n, this.f4548u, this.f4549v);
        this.f4544q.add(c0297c);
        return c0297c;
    }

    @Override // K1.AbstractC0303i, K1.AbstractC0295a
    public final void j() {
        C0299e c0299e = this.f4547t;
        if (c0299e != null) {
            throw c0299e;
        }
        super.j();
    }

    @Override // K1.AbstractC0295a
    public final void n(InterfaceC0318y interfaceC0318y) {
        ArrayList arrayList = this.f4544q;
        x1.c.i(arrayList.remove(interfaceC0318y));
        this.f4570k.n(((C0297c) interfaceC0318y).f4502n);
        if (!arrayList.isEmpty() || this.f4542o) {
            return;
        }
        C0298d c0298d = this.f4546s;
        c0298d.getClass();
        C(c0298d.f4593e);
    }

    @Override // K1.AbstractC0303i, K1.AbstractC0295a
    public final void p() {
        super.p();
        this.f4547t = null;
        this.f4546s = null;
    }

    @Override // K1.j0
    public final void z(u1.g0 g0Var) {
        if (this.f4547t != null) {
            return;
        }
        C(g0Var);
    }
}
