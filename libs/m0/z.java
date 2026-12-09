package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class z extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11831c;

    public z(float f5) {
        super(3, false, false);
        this.f11831c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Float.compare(this.f11831c, ((z) obj).f11831c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11831c);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("VerticalTo(y="), this.f11831c, ')');
    }
}
