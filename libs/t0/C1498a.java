package t0;

import f1.AbstractC0703a;

/* renamed from: t0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1498a {

    /* renamed from: a, reason: collision with root package name */
    public long f14788a;

    /* renamed from: b, reason: collision with root package name */
    public float f14789b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1498a)) {
            return false;
        }
        C1498a c1498a = (C1498a) obj;
        return this.f14788a == c1498a.f14788a && Float.compare(this.f14789b, c1498a.f14789b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14789b) + (Long.hashCode(this.f14788a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f14788a);
        sb.append(", dataPoint=");
        return AbstractC0703a.i(sb, this.f14789b, ')');
    }
}
