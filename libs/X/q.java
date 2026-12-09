package X;

/* loaded from: classes.dex */
public final class q extends D {

    /* renamed from: c, reason: collision with root package name */
    public R.c f7761c;

    /* renamed from: d, reason: collision with root package name */
    public int f7762d;

    /* renamed from: e, reason: collision with root package name */
    public int f7763e;

    public q(R.c cVar) {
        this.f7761c = cVar;
    }

    @Override // X.D
    public final void a(D d5) {
        synchronized (t.f7768a) {
            C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f7761c = ((q) d5).f7761c;
            this.f7762d = ((q) d5).f7762d;
            this.f7763e = ((q) d5).f7763e;
        }
    }

    @Override // X.D
    public final D b() {
        return new q(this.f7761c);
    }
}
