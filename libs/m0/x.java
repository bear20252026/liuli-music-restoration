package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class x extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11828c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11829d;

    public x(float f5, float f6) {
        super(1, false, true);
        this.f11828c = f5;
        this.f11829d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f11828c, xVar.f11828c) == 0 && Float.compare(this.f11829d, xVar.f11829d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11829d) + (Float.hashCode(this.f11828c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f11828c);
        sb.append(", dy=");
        return AbstractC0703a.i(sb, this.f11829d, ')');
    }
}
