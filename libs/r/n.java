package r;

import N.C0346d;
import N.C0357i0;
import N.V;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final C0357i0 f14041a = C0346d.Q(C1377k.f14039a, V.f5595s);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return C3.l.a((m) ((n) obj).f14041a.getValue(), (m) this.f14041a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((m) this.f14041a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((m) this.f14041a.getValue()) + ')';
    }
}
