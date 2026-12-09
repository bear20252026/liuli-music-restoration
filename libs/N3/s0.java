package N3;

/* loaded from: classes.dex */
public final class s0 extends S3.q implements Runnable {

    /* renamed from: r, reason: collision with root package name */
    public final long f6096r;

    public s0(long j5, t0 t0Var) {
        super(t0Var, t0Var.getContext());
        this.f6096r = j5;
    }

    @Override // N3.f0
    public final String X() {
        return super.X() + "(timeMillis=" + this.f6096r + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0419y.j(this.f6046p);
        w(new r0("Timed out waiting for " + this.f6096r + " ms", this));
    }
}
