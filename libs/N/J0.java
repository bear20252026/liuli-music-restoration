package N;

/* loaded from: classes.dex */
public final class J0 extends X.D {

    /* renamed from: c, reason: collision with root package name */
    public long f5534c;

    public J0(long j5) {
        this.f5534c = j5;
    }

    @Override // X.D
    public final void a(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f5534c = ((J0) d5).f5534c;
    }

    @Override // X.D
    public final X.D b() {
        return new J0(this.f5534c);
    }
}
