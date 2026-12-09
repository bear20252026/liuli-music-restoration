package o;

import f1.AbstractC0703a;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1187a {

    /* renamed from: a, reason: collision with root package name */
    public final float f12880a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12881b;

    public C1187a(float f5, float f6) {
        this.f12880a = f5;
        this.f12881b = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1187a)) {
            return false;
        }
        C1187a c1187a = (C1187a) obj;
        return Float.compare(this.f12880a, c1187a.f12880a) == 0 && Float.compare(this.f12881b, c1187a.f12881b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12881b) + (Float.hashCode(this.f12880a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f12880a);
        sb.append(", velocityCoefficient=");
        return AbstractC0703a.i(sb, this.f12881b, ')');
    }
}
