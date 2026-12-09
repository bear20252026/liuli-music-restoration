package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class y extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11830c;

    public y(float f5) {
        super(3, false, false);
        this.f11830c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && Float.compare(this.f11830c, ((y) obj).f11830c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11830c);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("RelativeVerticalTo(dy="), this.f11830c, ')');
    }
}
