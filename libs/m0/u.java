package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class u extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11818c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11819d;

    public u(float f5, float f6) {
        super(3, false, false);
        this.f11818c = f5;
        this.f11819d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f11818c, uVar.f11818c) == 0 && Float.compare(this.f11819d, uVar.f11819d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11819d) + (Float.hashCode(this.f11818c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f11818c);
        sb.append(", dy=");
        return AbstractC0703a.i(sb, this.f11819d, ')');
    }
}
