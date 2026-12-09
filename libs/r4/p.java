package r4;

/* loaded from: classes.dex */
public abstract class p implements H {

    /* renamed from: n, reason: collision with root package name */
    public final H f14172n;

    public p(H h5) {
        C3.l.f(h5, "delegate");
        this.f14172n = h5;
    }

    @Override // r4.H
    public long G(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "sink");
        return this.f14172n.G(c1392h, j5);
    }

    @Override // r4.H
    public final J a() {
        return this.f14172n.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14172n.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f14172n + ')';
    }
}
