package N;

/* loaded from: classes.dex */
public final class K0 extends X.D {

    /* renamed from: c, reason: collision with root package name */
    public Object f5538c;

    public K0(Object obj) {
        this.f5538c = obj;
    }

    @Override // X.D
    public final void a(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f5538c = ((K0) d5).f5538c;
    }

    @Override // X.D
    public final X.D b() {
        return new K0(this.f5538c);
    }
}
