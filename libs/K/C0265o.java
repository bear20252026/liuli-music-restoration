package K;

import f1.AbstractC0703a;
import g0.C0743u;

/* renamed from: K.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0265o {

    /* renamed from: a, reason: collision with root package name */
    public final long f4076a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4077b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4078c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4079d;

    public C0265o(long j5, long j6, long j7, long j8) {
        this.f4076a = j5;
        this.f4077b = j6;
        this.f4078c = j7;
        this.f4079d = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0265o)) {
            return false;
        }
        C0265o c0265o = (C0265o) obj;
        return C0743u.d(this.f4076a, c0265o.f4076a) && C0743u.d(this.f4077b, c0265o.f4077b) && C0743u.d(this.f4078c, c0265o.f4078c) && C0743u.d(this.f4079d, c0265o.f4079d);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f4079d) + AbstractC0703a.b(AbstractC0703a.b(Long.hashCode(this.f4076a) * 31, 31, this.f4077b), 31, this.f4078c);
    }
}
