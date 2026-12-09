package K1;

import D1.r0;

/* renamed from: K1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0315v extends j0 {

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4611l;

    /* renamed from: m, reason: collision with root package name */
    public final u1.f0 f4612m;

    /* renamed from: n, reason: collision with root package name */
    public final u1.d0 f4613n;

    /* renamed from: o, reason: collision with root package name */
    public C0313t f4614o;

    /* renamed from: p, reason: collision with root package name */
    public C0312s f4615p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4616q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4617r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f4618s;

    public C0315v(AbstractC0295a abstractC0295a, boolean z4) {
        super(abstractC0295a);
        this.f4611l = z4 && abstractC0295a.i();
        this.f4612m = new u1.f0();
        this.f4613n = new u1.d0();
        u1.g0 g5 = abstractC0295a.g();
        if (g5 == null) {
            this.f4614o = new C0313t(new C0314u(abstractC0295a.h()), u1.f0.f15196q, C0313t.f4607h);
        } else {
            this.f4614o = new C0313t(g5, null, null);
            this.f4618s = true;
        }
    }

    @Override // K1.j0
    public final void B() {
        if (this.f4611l) {
            return;
        }
        this.f4616q = true;
        A();
    }

    @Override // K1.AbstractC0295a
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final C0312s b(A a5, N1.e eVar, long j5) {
        C0312s c0312s = new C0312s(a5, eVar, j5);
        x1.c.i(c0312s.f4603q == null);
        c0312s.f4603q = this.f4570k;
        if (this.f4617r) {
            Object obj = this.f4614o.f4609g;
            Object obj2 = a5.f4332a;
            if (obj != null && obj2.equals(C0313t.f4607h)) {
                obj2 = this.f4614o.f4609g;
            }
            c0312s.k(a5.a(obj2));
        } else {
            this.f4615p = c0312s;
            if (!this.f4616q) {
                this.f4616q = true;
                A();
            }
        }
        return c0312s;
    }

    public final boolean D(long j5) {
        C0312s c0312s = this.f4615p;
        int b5 = this.f4614o.b(c0312s.f4600n.f4332a);
        if (b5 == -1) {
            return false;
        }
        C0313t c0313t = this.f4614o;
        u1.d0 d0Var = this.f4613n;
        c0313t.g(b5, d0Var, false);
        long j6 = d0Var.f15170d;
        if (j6 != -9223372036854775807L && j5 >= j6) {
            j5 = Math.max(0L, j6 - 1);
        }
        c0312s.f4606t = j5;
        return true;
    }

    @Override // K1.AbstractC0295a
    public final boolean a(u1.G g5) {
        return this.f4570k.a(g5);
    }

    @Override // K1.AbstractC0303i, K1.AbstractC0295a
    public final void j() {
    }

    @Override // K1.AbstractC0295a
    public final void n(InterfaceC0318y interfaceC0318y) {
        ((C0312s) interfaceC0318y).q();
        if (interfaceC0318y == this.f4615p) {
            this.f4615p = null;
        }
    }

    @Override // K1.AbstractC0303i, K1.AbstractC0295a
    public final void p() {
        this.f4617r = false;
        this.f4616q = false;
        super.p();
    }

    @Override // K1.j0, K1.AbstractC0295a
    public final void s(u1.G g5) {
        if (this.f4618s) {
            C0313t c0313t = this.f4614o;
            this.f4614o = new C0313t(new r0(this.f4614o.f4593e, g5), c0313t.f4608f, c0313t.f4609g);
        } else {
            this.f4614o = new C0313t(new C0314u(g5), u1.f0.f15196q, C0313t.f4607h);
        }
        this.f4570k.s(g5);
    }

    @Override // K1.j0
    public final A y(A a5) {
        Object obj = a5.f4332a;
        Object obj2 = this.f4614o.f4609g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C0313t.f4607h;
        }
        return a5.a(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00cc  */
    @Override // K1.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(u1.g0 r15) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0315v.z(u1.g0):void");
    }
}
