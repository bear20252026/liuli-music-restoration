package N;

/* loaded from: classes.dex */
public final class I0 extends X.D {

    /* renamed from: c, reason: collision with root package name */
    public int f5532c;

    public I0(int i5) {
        this.f5532c = i5;
    }

    @Override // X.D
    public final void a(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f5532c = ((I0) d5).f5532c;
    }

    @Override // X.D
    public final X.D b() {
        return new I0(this.f5532c);
    }
}
