package K1;

/* loaded from: classes.dex */
public final class f0 implements X {

    /* renamed from: n, reason: collision with root package name */
    public final X f4550n;

    /* renamed from: o, reason: collision with root package name */
    public final long f4551o;

    public f0(X x4, long j5) {
        this.f4550n = x4;
        this.f4551o = j5;
    }

    @Override // K1.X
    public final void D() {
        this.f4550n.D();
    }

    @Override // K1.X
    public final int E(long j5) {
        return this.f4550n.E(j5 - this.f4551o);
    }

    @Override // K1.X
    public final int G(E.v vVar, C1.g gVar, int i5) {
        int G4 = this.f4550n.G(vVar, gVar, i5);
        if (G4 == -4) {
            gVar.f1144t += this.f4551o;
        }
        return G4;
    }

    @Override // K1.X
    public final boolean u() {
        return this.f4550n.u();
    }
}
