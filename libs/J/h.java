package J;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final float f3288a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3289b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3290c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3291d;

    public h(float f5, float f6, float f7, float f8) {
        this.f3288a = f5;
        this.f3289b = f6;
        this.f3290c = f7;
        this.f3291d = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3288a == hVar.f3288a && this.f3289b == hVar.f3289b && this.f3290c == hVar.f3290c && this.f3291d == hVar.f3291d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3291d) + AbstractC0703a.a(this.f3290c, AbstractC0703a.a(this.f3289b, Float.hashCode(this.f3288a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f3288a);
        sb.append(", focusedAlpha=");
        sb.append(this.f3289b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f3290c);
        sb.append(", pressedAlpha=");
        return AbstractC0703a.i(sb, this.f3291d, ')');
    }
}
