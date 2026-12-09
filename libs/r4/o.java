package r4;

/* loaded from: classes.dex */
public abstract class o implements F {

    /* renamed from: n, reason: collision with root package name */
    public final F f14171n;

    public o(F f5) {
        C3.l.f(f5, "delegate");
        this.f14171n = f5;
    }

    @Override // r4.F
    public final J a() {
        return this.f14171n.a();
    }

    @Override // r4.F, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14171n.close();
    }

    @Override // r4.F
    public void e(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "source");
        this.f14171n.e(c1392h, j5);
    }

    @Override // r4.F, java.io.Flushable
    public void flush() {
        this.f14171n.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f14171n + ')';
    }
}
