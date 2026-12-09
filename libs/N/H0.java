package N;

/* loaded from: classes.dex */
public final class H0 extends X.D {

    /* renamed from: c, reason: collision with root package name */
    public float f5531c;

    public H0(float f5) {
        this.f5531c = f5;
    }

    @Override // X.D
    public final void a(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f5531c = ((H0) d5).f5531c;
    }

    @Override // X.D
    public final X.D b() {
        return new H0(this.f5531c);
    }
}
