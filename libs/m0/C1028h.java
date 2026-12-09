package m0;

import f1.AbstractC0703a;

/* renamed from: m0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1028h extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11773c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11774d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11775e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11776f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f11777g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11778h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11779i;

    public C1028h(float f5, float f6, float f7, boolean z4, boolean z5, float f8, float f9) {
        super(3, false, false);
        this.f11773c = f5;
        this.f11774d = f6;
        this.f11775e = f7;
        this.f11776f = z4;
        this.f11777g = z5;
        this.f11778h = f8;
        this.f11779i = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1028h)) {
            return false;
        }
        C1028h c1028h = (C1028h) obj;
        return Float.compare(this.f11773c, c1028h.f11773c) == 0 && Float.compare(this.f11774d, c1028h.f11774d) == 0 && Float.compare(this.f11775e, c1028h.f11775e) == 0 && this.f11776f == c1028h.f11776f && this.f11777g == c1028h.f11777g && Float.compare(this.f11778h, c1028h.f11778h) == 0 && Float.compare(this.f11779i, c1028h.f11779i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11779i) + AbstractC0703a.a(this.f11778h, AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.a(this.f11775e, AbstractC0703a.a(this.f11774d, Float.hashCode(this.f11773c) * 31, 31), 31), 31, this.f11776f), 31, this.f11777g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.f11773c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f11774d);
        sb.append(", theta=");
        sb.append(this.f11775e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f11776f);
        sb.append(", isPositiveArc=");
        sb.append(this.f11777g);
        sb.append(", arcStartX=");
        sb.append(this.f11778h);
        sb.append(", arcStartY=");
        return AbstractC0703a.i(sb, this.f11779i, ')');
    }
}
