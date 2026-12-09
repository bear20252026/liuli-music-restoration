package H0;

import p.AbstractC1254i;

/* renamed from: H0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0203d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2869a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2870b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2871c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2872d;

    public C0203d(Object obj, int i5, int i6, String str) {
        this.f2869a = obj;
        this.f2870b = i5;
        this.f2871c = i6;
        this.f2872d = str;
        if (i5 > i6) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0203d)) {
            return false;
        }
        C0203d c0203d = (C0203d) obj;
        return C3.l.a(this.f2869a, c0203d.f2869a) && this.f2870b == c0203d.f2870b && this.f2871c == c0203d.f2871c && C3.l.a(this.f2872d, c0203d.f2872d);
    }

    public final int hashCode() {
        Object obj = this.f2869a;
        return this.f2872d.hashCode() + AbstractC1254i.a(this.f2871c, AbstractC1254i.a(this.f2870b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.f2869a);
        sb.append(", start=");
        sb.append(this.f2870b);
        sb.append(", end=");
        sb.append(this.f2871c);
        sb.append(", tag=");
        return B1.s.k(sb, this.f2872d, ')');
    }

    public C0203d(int i5, int i6, Object obj) {
        this(obj, i5, i6, "");
    }
}
