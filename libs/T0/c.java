package T0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: n, reason: collision with root package name */
    public final float f7190n;

    /* renamed from: o, reason: collision with root package name */
    public final float f7191o;

    public c(float f5, float f6) {
        this.f7190n = f5;
        this.f7191o = f6;
    }

    @Override // T0.b
    public final float a() {
        return this.f7190n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f7190n, cVar.f7190n) == 0 && Float.compare(this.f7191o, cVar.f7191o) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7191o) + (Float.hashCode(this.f7190n) * 31);
    }

    @Override // T0.b
    public final float r() {
        return this.f7191o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f7190n);
        sb.append(", fontScale=");
        return AbstractC0703a.i(sb, this.f7191o, ')');
    }
}
