package Z;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final float f7923a;

    public e(float f5) {
        this.f7923a = f5;
    }

    public final int a(int i5, int i6, T0.k kVar) {
        float f5 = (i6 - i5) / 2.0f;
        T0.k kVar2 = T0.k.f7205n;
        float f6 = this.f7923a;
        if (kVar != kVar2) {
            f6 *= -1;
        }
        return Math.round((1 + f6) * f5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f7923a, ((e) obj).f7923a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7923a);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("Horizontal(bias="), this.f7923a, ')');
    }
}
