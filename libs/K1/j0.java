package K1;

/* loaded from: classes.dex */
public abstract class j0 extends AbstractC0303i {

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0295a f4570k;

    public j0(AbstractC0295a abstractC0295a) {
        this.f4570k = abstractC0295a;
    }

    public final void A() {
        x(null, this.f4570k);
    }

    public void B() {
        A();
    }

    @Override // K1.AbstractC0295a
    public final u1.g0 g() {
        return this.f4570k.g();
    }

    @Override // K1.AbstractC0295a
    public final u1.G h() {
        return this.f4570k.h();
    }

    @Override // K1.AbstractC0295a
    public final boolean i() {
        return this.f4570k.i();
    }

    @Override // K1.AbstractC0295a
    public final void l(A1.J j5) {
        this.f4567j = j5;
        this.f4566i = x1.y.l(null);
        B();
    }

    @Override // K1.AbstractC0295a
    public void s(u1.G g5) {
        this.f4570k.s(g5);
    }

    @Override // K1.AbstractC0303i
    public final A t(Object obj, A a5) {
        return y(a5);
    }

    @Override // K1.AbstractC0303i
    public final long u(long j5, Object obj) {
        return j5;
    }

    @Override // K1.AbstractC0303i
    public final int v(int i5, Object obj) {
        return i5;
    }

    @Override // K1.AbstractC0303i
    public final void w(Object obj, AbstractC0295a abstractC0295a, u1.g0 g0Var) {
        z(g0Var);
    }

    public A y(A a5) {
        return a5;
    }

    public abstract void z(u1.g0 g0Var);
}
