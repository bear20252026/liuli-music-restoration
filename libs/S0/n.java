package S0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: c, reason: collision with root package name */
    public static final n f7081c = new n(1.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f7082a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7083b;

    public n(float f5, float f6) {
        this.f7082a = f5;
        this.f7083b = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f7082a == nVar.f7082a && this.f7083b == nVar.f7083b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7083b) + (Float.hashCode(this.f7082a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f7082a);
        sb.append(", skewX=");
        return AbstractC0703a.i(sb, this.f7083b, ')');
    }
}
