package K1;

import u1.C1530q;

/* loaded from: classes.dex */
public final class F implements M1.r {

    /* renamed from: a, reason: collision with root package name */
    public final M1.r f4344a;

    /* renamed from: b, reason: collision with root package name */
    public final u1.h0 f4345b;

    public F(M1.r rVar, u1.h0 h0Var) {
        this.f4344a = rVar;
        this.f4345b = h0Var;
    }

    @Override // M1.r
    public final void a(boolean z4) {
        this.f4344a.a(z4);
    }

    @Override // M1.r
    public final C1530q b(int i5) {
        return this.f4345b.f15238d[this.f4344a.d(i5)];
    }

    @Override // M1.r
    public final void c() {
        this.f4344a.c();
    }

    @Override // M1.r
    public final int d(int i5) {
        return this.f4344a.d(i5);
    }

    @Override // M1.r
    public final void e() {
        this.f4344a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f5 = (F) obj;
        return this.f4344a.equals(f5.f4344a) && this.f4345b.equals(f5.f4345b);
    }

    @Override // M1.r
    public final int f() {
        return this.f4344a.f();
    }

    @Override // M1.r
    public final u1.h0 g() {
        return this.f4345b;
    }

    @Override // M1.r
    public final C1530q h() {
        return this.f4345b.f15238d[this.f4344a.f()];
    }

    public final int hashCode() {
        return this.f4344a.hashCode() + ((this.f4345b.hashCode() + 527) * 31);
    }

    @Override // M1.r
    public final void i(float f5) {
        this.f4344a.i(f5);
    }

    @Override // M1.r
    public final void j() {
        this.f4344a.j();
    }

    @Override // M1.r
    public final void k() {
        this.f4344a.k();
    }

    @Override // M1.r
    public final int l(int i5) {
        return this.f4344a.l(i5);
    }

    @Override // M1.r
    public final int length() {
        return this.f4344a.length();
    }
}
