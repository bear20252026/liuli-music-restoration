package N3;

/* renamed from: N3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0407l extends b0 implements InterfaceC0406k {

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC0408m f6079r;

    public C0407l(f0 f0Var) {
        this.f6079r = f0Var;
    }

    @Override // N3.InterfaceC0406k
    public final boolean c(Throwable th) {
        return j().F(th);
    }

    @Override // N3.b0
    public final boolean k() {
        return true;
    }

    @Override // N3.b0
    public final void l(Throwable th) {
        ((f0) this.f6079r).w(j());
    }
}
