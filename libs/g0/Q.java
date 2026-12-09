package g0;

import f0.C0699c;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: d, reason: collision with root package name */
    public static final Q f9627d = new Q();

    /* renamed from: a, reason: collision with root package name */
    public final long f9628a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9629b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9630c;

    public Q(long j5, long j6, float f5) {
        this.f9628a = j5;
        this.f9629b = j6;
        this.f9630c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q5 = (Q) obj;
        return C0743u.d(this.f9628a, q5.f9628a) && C0699c.b(this.f9629b, q5.f9629b) && this.f9630c == q5.f9630c;
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Float.hashCode(this.f9630c) + AbstractC0703a.b(Long.hashCode(this.f9628a) * 31, 31, this.f9629b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        AbstractC0703a.n(this.f9628a, ", offset=", sb);
        sb.append((Object) C0699c.j(this.f9629b));
        sb.append(", blurRadius=");
        return AbstractC0703a.i(sb, this.f9630c, ')');
    }

    public /* synthetic */ Q() {
        this(L.d(4278190080L), 0L, 0.0f);
    }
}
