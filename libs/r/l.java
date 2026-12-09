package r;

import f0.C0699c;

/* loaded from: classes.dex */
public final class l extends m {

    /* renamed from: a, reason: collision with root package name */
    public final long f14040a;

    public l(long j5) {
        this.f14040a = j5;
        if (!e3.d.P(j5)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return C0699c.b(this.f14040a, ((l) obj).f14040a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f14040a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) C0699c.j(this.f14040a)) + ')';
    }
}
