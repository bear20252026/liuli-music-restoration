package m0;

import f1.AbstractC0703a;

/* renamed from: m0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1036p extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11800c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11801d;

    public C1036p(float f5, float f6) {
        super(1, false, true);
        this.f11800c = f5;
        this.f11801d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036p)) {
            return false;
        }
        C1036p c1036p = (C1036p) obj;
        return Float.compare(this.f11800c, c1036p.f11800c) == 0 && Float.compare(this.f11801d, c1036p.f11801d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11801d) + (Float.hashCode(this.f11800c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f11800c);
        sb.append(", y=");
        return AbstractC0703a.i(sb, this.f11801d, ')');
    }
}
