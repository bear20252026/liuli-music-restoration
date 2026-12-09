package N3;

/* loaded from: classes.dex */
public final class L extends M {

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f6026p;

    public L(long j5, Runnable runnable) {
        super(j5);
        this.f6026p = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6026p.run();
    }

    @Override // N3.M
    public final String toString() {
        return super.toString() + this.f6026p;
    }
}
