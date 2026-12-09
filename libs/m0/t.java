package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class t extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11816c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11817d;

    public t(float f5, float f6) {
        super(3, false, false);
        this.f11816c = f5;
        this.f11817d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Float.compare(this.f11816c, tVar.f11816c) == 0 && Float.compare(this.f11817d, tVar.f11817d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11817d) + (Float.hashCode(this.f11816c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f11816c);
        sb.append(", dy=");
        return AbstractC0703a.i(sb, this.f11817d, ')');
    }
}
