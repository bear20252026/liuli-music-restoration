package v;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final float f15599a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15600b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15601c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15602d;

    public L(float f5, float f6, float f7, float f8) {
        this.f15599a = f5;
        this.f15600b = f6;
        this.f15601c = f7;
        this.f15602d = f8;
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative".toString());
        }
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative".toString());
        }
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative".toString());
        }
        if (f8 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative".toString());
        }
    }

    public final float a() {
        return this.f15602d;
    }

    public final float b(T0.k kVar) {
        return kVar == T0.k.f7205n ? this.f15599a : this.f15601c;
    }

    public final float c(T0.k kVar) {
        return kVar == T0.k.f7205n ? this.f15601c : this.f15599a;
    }

    public final float d() {
        return this.f15600b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof L)) {
            return false;
        }
        L l5 = (L) obj;
        return T0.e.a(this.f15599a, l5.f15599a) && T0.e.a(this.f15600b, l5.f15600b) && T0.e.a(this.f15601c, l5.f15601c) && T0.e.a(this.f15602d, l5.f15602d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f15602d) + AbstractC0703a.a(this.f15601c, AbstractC0703a.a(this.f15600b, Float.hashCode(this.f15599a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) T0.e.b(this.f15599a)) + ", top=" + ((Object) T0.e.b(this.f15600b)) + ", end=" + ((Object) T0.e.b(this.f15601c)) + ", bottom=" + ((Object) T0.e.b(this.f15602d)) + ')';
    }
}
