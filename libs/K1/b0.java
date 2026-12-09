package K1;

import G.C0182k;
import java.io.IOException;

/* loaded from: classes.dex */
public final class b0 implements X {

    /* renamed from: n, reason: collision with root package name */
    public int f4499n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4500o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d0 f4501p;

    public b0(d0 d0Var) {
        this.f4501p = d0Var;
    }

    @Override // K1.X
    public final void D() {
        IOException iOException;
        d0 d0Var = this.f4501p;
        if (d0Var.f4527x) {
            return;
        }
        N1.n nVar = d0Var.f4525v;
        IOException iOException2 = nVar.f5959c;
        if (iOException2 != null) {
            throw iOException2;
        }
        N1.j jVar = nVar.f5958b;
        if (jVar != null && (iOException = jVar.f5949q) != null && jVar.f5950r > jVar.f5946n) {
            throw iOException;
        }
    }

    @Override // K1.X
    public final int E(long j5) {
        a();
        if (j5 <= 0 || this.f4499n == 2) {
            return 0;
        }
        this.f4499n = 2;
        return 1;
    }

    @Override // K1.X
    public final int G(E.v vVar, C1.g gVar, int i5) {
        a();
        d0 d0Var = this.f4501p;
        boolean z4 = d0Var.f4528y;
        if (z4 && d0Var.f4529z == null) {
            this.f4499n = 2;
        }
        int i6 = this.f4499n;
        if (i6 == 2) {
            gVar.a(4);
            return -4;
        }
        if ((i5 & 2) != 0 || i6 == 0) {
            vVar.f1835p = d0Var.f4526w;
            this.f4499n = 1;
            return -5;
        }
        if (!z4) {
            return -3;
        }
        d0Var.f4529z.getClass();
        gVar.a(1);
        gVar.f1144t = 0L;
        if ((i5 & 4) == 0) {
            gVar.g(d0Var.f4516A);
            gVar.f1142r.put(d0Var.f4529z, 0, d0Var.f4516A);
        }
        if ((i5 & 1) == 0) {
            this.f4499n = 2;
        }
        return -4;
    }

    public final void a() {
        if (this.f4500o) {
            return;
        }
        d0 d0Var = this.f4501p;
        C0182k c0182k = d0Var.f4521r;
        int e5 = u1.M.e(d0Var.f4526w.f15478n);
        c0182k.getClass();
        c0182k.i(new C0316w(e5, d0Var.f4526w, x1.y.Q(0L), -9223372036854775807L));
        this.f4500o = true;
    }

    @Override // K1.X
    public final boolean u() {
        return this.f4501p.f4528y;
    }
}
