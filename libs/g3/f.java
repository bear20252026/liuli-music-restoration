package g3;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final n f9757n;

    /* renamed from: o, reason: collision with root package name */
    public final w f9758o;

    public f(n nVar, w wVar) {
        this.f9757n = nVar;
        this.f9758o = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f9757n.f9772n != this) {
            return;
        }
        if (n.f9770s.r(this.f9757n, this, n.h(this.f9758o))) {
            n.e(this.f9757n, false);
        }
    }
}
