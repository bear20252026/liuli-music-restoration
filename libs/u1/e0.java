package u1;

import c3.AbstractC0582K;

/* loaded from: classes.dex */
public final class e0 extends g0 {

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0582K f15186e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0582K f15187f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f15188g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f15189h;

    public e0(c3.f0 f0Var, c3.f0 f0Var2, int[] iArr) {
        x1.c.d(f0Var.f8861q == iArr.length);
        this.f15186e = f0Var;
        this.f15187f = f0Var2;
        this.f15188g = iArr;
        this.f15189h = new int[iArr.length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            this.f15189h[iArr[i5]] = i5;
        }
    }

    @Override // u1.g0
    public final int a(boolean z4) {
        if (q()) {
            return -1;
        }
        if (z4) {
            return this.f15188g[0];
        }
        return 0;
    }

    @Override // u1.g0
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // u1.g0
    public final int c(boolean z4) {
        if (q()) {
            return -1;
        }
        AbstractC0582K abstractC0582K = this.f15186e;
        if (!z4) {
            return abstractC0582K.size() - 1;
        }
        return this.f15188g[abstractC0582K.size() - 1];
    }

    @Override // u1.g0
    public final int e(int i5, int i6, boolean z4) {
        if (i6 == 1) {
            return i5;
        }
        if (i5 == c(z4)) {
            if (i6 == 2) {
                return a(z4);
            }
            return -1;
        }
        if (!z4) {
            return i5 + 1;
        }
        return this.f15188g[this.f15189h[i5] + 1];
    }

    @Override // u1.g0
    public final d0 g(int i5, d0 d0Var, boolean z4) {
        d0 d0Var2 = (d0) this.f15187f.get(i5);
        d0Var.j(d0Var2.f15167a, d0Var2.f15168b, d0Var2.f15169c, d0Var2.f15170d, d0Var2.f15171e, d0Var2.f15173g, d0Var2.f15172f);
        return d0Var;
    }

    @Override // u1.g0
    public final int i() {
        return this.f15187f.size();
    }

    @Override // u1.g0
    public final int l(int i5, int i6, boolean z4) {
        if (i6 == 1) {
            return i5;
        }
        if (i5 == a(z4)) {
            if (i6 == 2) {
                return c(z4);
            }
            return -1;
        }
        if (!z4) {
            return i5 - 1;
        }
        return this.f15188g[this.f15189h[i5] - 1];
    }

    @Override // u1.g0
    public final Object m(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // u1.g0
    public final f0 n(int i5, f0 f0Var, long j5) {
        f0 f0Var2 = (f0) this.f15186e.get(i5);
        f0Var.b(f0Var2.f15206a, f0Var2.f15208c, f0Var2.f15209d, f0Var2.f15210e, f0Var2.f15211f, f0Var2.f15212g, f0Var2.f15213h, f0Var2.f15214i, f0Var2.f15215j, f0Var2.f15217l, f0Var2.f15218m, f0Var2.f15219n, f0Var2.f15220o, f0Var2.f15221p);
        f0Var.f15216k = f0Var2.f15216k;
        return f0Var;
    }

    @Override // u1.g0
    public final int p() {
        return this.f15186e.size();
    }
}
