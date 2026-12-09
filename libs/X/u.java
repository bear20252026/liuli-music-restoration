package X;

/* loaded from: classes.dex */
public final class u extends D {

    /* renamed from: c, reason: collision with root package name */
    public Q.e f7770c;

    /* renamed from: d, reason: collision with root package name */
    public int f7771d;

    public u(Q.e eVar) {
        this.f7770c = eVar;
    }

    @Override // X.D
    public final void a(D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        u uVar = (u) d5;
        synchronized (t.f7769b) {
            this.f7770c = uVar.f7770c;
            this.f7771d = uVar.f7771d;
        }
    }

    @Override // X.D
    public final D b() {
        return new u(this.f7770c);
    }
}
