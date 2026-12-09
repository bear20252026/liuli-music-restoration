package h0;

import f1.AbstractC0703a;

/* renamed from: h0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0776s {

    /* renamed from: a, reason: collision with root package name */
    public final float f9869a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9870b;

    public C0776s(float f5, float f6) {
        this.f9869a = f5;
        this.f9870b = f6;
    }

    public final float[] a() {
        float f5 = this.f9869a;
        float f6 = this.f9870b;
        return new float[]{f5 / f6, 1.0f, ((1.0f - f5) - f6) / f6};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0776s)) {
            return false;
        }
        C0776s c0776s = (C0776s) obj;
        return Float.compare(this.f9869a, c0776s.f9869a) == 0 && Float.compare(this.f9870b, c0776s.f9870b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9870b) + (Float.hashCode(this.f9869a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f9869a);
        sb.append(", y=");
        return AbstractC0703a.i(sb, this.f9870b, ')');
    }
}
