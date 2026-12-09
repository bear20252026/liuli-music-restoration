package m0;

import f1.AbstractC0703a;

/* renamed from: m0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1030j extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11781c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11782d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11783e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11784f;

    /* renamed from: g, reason: collision with root package name */
    public final float f11785g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11786h;

    public C1030j(float f5, float f6, float f7, float f8, float f9, float f10) {
        super(2, true, false);
        this.f11781c = f5;
        this.f11782d = f6;
        this.f11783e = f7;
        this.f11784f = f8;
        this.f11785g = f9;
        this.f11786h = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030j)) {
            return false;
        }
        C1030j c1030j = (C1030j) obj;
        return Float.compare(this.f11781c, c1030j.f11781c) == 0 && Float.compare(this.f11782d, c1030j.f11782d) == 0 && Float.compare(this.f11783e, c1030j.f11783e) == 0 && Float.compare(this.f11784f, c1030j.f11784f) == 0 && Float.compare(this.f11785g, c1030j.f11785g) == 0 && Float.compare(this.f11786h, c1030j.f11786h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11786h) + AbstractC0703a.a(this.f11785g, AbstractC0703a.a(this.f11784f, AbstractC0703a.a(this.f11783e, AbstractC0703a.a(this.f11782d, Float.hashCode(this.f11781c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f11781c);
        sb.append(", y1=");
        sb.append(this.f11782d);
        sb.append(", x2=");
        sb.append(this.f11783e);
        sb.append(", y2=");
        sb.append(this.f11784f);
        sb.append(", x3=");
        sb.append(this.f11785g);
        sb.append(", y3=");
        return AbstractC0703a.i(sb, this.f11786h, ')');
    }
}
