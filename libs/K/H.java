package K;

import f1.AbstractC0703a;
import g0.C0743u;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final long f3594a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3595b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3596c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3597d;

    public H(long j5, long j6, long j7, long j8) {
        this.f3594a = j5;
        this.f3595b = j6;
        this.f3596c = j7;
        this.f3597d = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h5 = (H) obj;
        return C0743u.d(this.f3594a, h5.f3594a) && C0743u.d(this.f3595b, h5.f3595b) && C0743u.d(this.f3596c, h5.f3596c) && C0743u.d(this.f3597d, h5.f3597d);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f3597d) + AbstractC0703a.b(AbstractC0703a.b(Long.hashCode(this.f3594a) * 31, 31, this.f3595b), 31, this.f3596c);
    }
}
