package K;

import f1.AbstractC0703a;
import g0.C0743u;

/* loaded from: classes.dex */
public final class W0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f3836a = C0743u.f9687g;

    /* renamed from: b, reason: collision with root package name */
    public final J.h f3837b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W0)) {
            return false;
        }
        W0 w02 = (W0) obj;
        return C0743u.d(this.f3836a, w02.f3836a) && C3.l.a(this.f3837b, w02.f3837b);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        int hashCode = Long.hashCode(this.f3836a) * 31;
        J.h hVar = this.f3837b;
        return hashCode + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        AbstractC0703a.n(this.f3836a, ", rippleAlpha=", sb);
        sb.append(this.f3837b);
        sb.append(')');
        return sb.toString();
    }
}
