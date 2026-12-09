package P3;

/* loaded from: classes.dex */
public final class l extends m {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f6499a;

    public l(Throwable th) {
        this.f6499a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            if (C3.l.a(this.f6499a, ((l) obj).f6499a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f6499a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // P3.m
    public final String toString() {
        return "Closed(" + this.f6499a + ')';
    }
}
