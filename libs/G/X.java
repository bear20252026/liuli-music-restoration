package G;

import f1.AbstractC0703a;
import g0.C0743u;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final long f2589a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2590b;

    public X(long j5, long j6) {
        this.f2589a = j5;
        this.f2590b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x4 = (X) obj;
        return C0743u.d(this.f2589a, x4.f2589a) && C0743u.d(this.f2590b, x4.f2590b);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f2590b) + (Long.hashCode(this.f2589a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC0703a.n(this.f2589a, ", selectionBackgroundColor=", sb);
        sb.append((Object) C0743u.j(this.f2590b));
        sb.append(')');
        return sb.toString();
    }
}
