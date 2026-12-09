package u1;

import android.net.Uri;

/* renamed from: u1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1533u {

    /* renamed from: b, reason: collision with root package name */
    public static final String f15510b;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f15511a;

    static {
        int i5 = x1.y.f16720a;
        f15510b = Integer.toString(0, 36);
    }

    public C1533u(S s5) {
        this.f15511a = (Uri) s5.f15096a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1533u) {
            return this.f15511a.equals(((C1533u) obj).f15511a) && x1.y.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15511a.hashCode() * 31;
    }
}
