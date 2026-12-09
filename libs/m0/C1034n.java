package m0;

import f1.AbstractC0703a;

/* renamed from: m0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1034n extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11792c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11793d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11794e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11795f;

    public C1034n(float f5, float f6, float f7, float f8) {
        super(1, false, true);
        this.f11792c = f5;
        this.f11793d = f6;
        this.f11794e = f7;
        this.f11795f = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034n)) {
            return false;
        }
        C1034n c1034n = (C1034n) obj;
        return Float.compare(this.f11792c, c1034n.f11792c) == 0 && Float.compare(this.f11793d, c1034n.f11793d) == 0 && Float.compare(this.f11794e, c1034n.f11794e) == 0 && Float.compare(this.f11795f, c1034n.f11795f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11795f) + AbstractC0703a.a(this.f11794e, AbstractC0703a.a(this.f11793d, Float.hashCode(this.f11792c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f11792c);
        sb.append(", y1=");
        sb.append(this.f11793d);
        sb.append(", x2=");
        sb.append(this.f11794e);
        sb.append(", y2=");
        return AbstractC0703a.i(sb, this.f11795f, ')');
    }
}
