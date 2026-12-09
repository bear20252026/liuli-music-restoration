package r;

import f1.AbstractC0703a;
import g0.C0743u;

/* renamed from: r.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1368b {

    /* renamed from: a, reason: collision with root package name */
    public final long f14006a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14007b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14008c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14009d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14010e;

    public C1368b(long j5, long j6, long j7, long j8, long j9) {
        this.f14006a = j5;
        this.f14007b = j6;
        this.f14008c = j7;
        this.f14009d = j8;
        this.f14010e = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1368b)) {
            return false;
        }
        C1368b c1368b = (C1368b) obj;
        return C0743u.d(this.f14006a, c1368b.f14006a) && C0743u.d(this.f14007b, c1368b.f14007b) && C0743u.d(this.f14008c, c1368b.f14008c) && C0743u.d(this.f14009d, c1368b.f14009d) && C0743u.d(this.f14010e, c1368b.f14010e);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f14010e) + AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(Long.hashCode(this.f14006a) * 31, 31, this.f14007b), 31, this.f14008c), 31, this.f14009d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC0703a.n(this.f14006a, ", textColor=", sb);
        AbstractC0703a.n(this.f14007b, ", iconColor=", sb);
        AbstractC0703a.n(this.f14008c, ", disabledTextColor=", sb);
        AbstractC0703a.n(this.f14009d, ", disabledIconColor=", sb);
        sb.append((Object) C0743u.j(this.f14010e));
        sb.append(')');
        return sb.toString();
    }
}
