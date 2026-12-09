package o3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class l implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Throwable f13147n;

    public l(Throwable th) {
        C3.l.f(th, "exception");
        this.f13147n = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            if (C3.l.a(this.f13147n, ((l) obj).f13147n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13147n.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f13147n + ')';
    }
}
