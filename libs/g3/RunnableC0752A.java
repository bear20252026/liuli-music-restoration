package g3;

/* renamed from: g3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0752A extends i implements Runnable {

    /* renamed from: u, reason: collision with root package name */
    public final Runnable f9735u;

    public RunnableC0752A(Runnable runnable) {
        runnable.getClass();
        this.f9735u = runnable;
    }

    @Override // g3.n
    public final String j() {
        return "task=[" + this.f9735u + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f9735u.run();
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }
}
