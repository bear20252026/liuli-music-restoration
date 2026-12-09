package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class v extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11820c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11821d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11822e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11823f;

    public v(float f5, float f6, float f7, float f8) {
        super(1, false, true);
        this.f11820c = f5;
        this.f11821d = f6;
        this.f11822e = f7;
        this.f11823f = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f11820c, vVar.f11820c) == 0 && Float.compare(this.f11821d, vVar.f11821d) == 0 && Float.compare(this.f11822e, vVar.f11822e) == 0 && Float.compare(this.f11823f, vVar.f11823f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11823f) + AbstractC0703a.a(this.f11822e, AbstractC0703a.a(this.f11821d, Float.hashCode(this.f11820c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f11820c);
        sb.append(", dy1=");
        sb.append(this.f11821d);
        sb.append(", dx2=");
        sb.append(this.f11822e);
        sb.append(", dy2=");
        return AbstractC0703a.i(sb, this.f11823f, ')');
    }
}
