package N3;

/* loaded from: classes.dex */
public final class J implements U {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6023n;

    public J(boolean z4) {
        this.f6023n = z4;
    }

    @Override // N3.U
    public final boolean b() {
        return this.f6023n;
    }

    @Override // N3.U
    public final h0 d() {
        return null;
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("Empty{"), this.f6023n ? "Active" : "New", '}');
    }
}
