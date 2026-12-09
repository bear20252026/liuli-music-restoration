package m0;

import f1.AbstractC0703a;

/* renamed from: m0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1037q extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11802c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11803d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11804e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11805f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f11806g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11807h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11808i;

    public C1037q(float f5, float f6, float f7, boolean z4, boolean z5, float f8, float f9) {
        super(3, false, false);
        this.f11802c = f5;
        this.f11803d = f6;
        this.f11804e = f7;
        this.f11805f = z4;
        this.f11806g = z5;
        this.f11807h = f8;
        this.f11808i = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1037q)) {
            return false;
        }
        C1037q c1037q = (C1037q) obj;
        return Float.compare(this.f11802c, c1037q.f11802c) == 0 && Float.compare(this.f11803d, c1037q.f11803d) == 0 && Float.compare(this.f11804e, c1037q.f11804e) == 0 && this.f11805f == c1037q.f11805f && this.f11806g == c1037q.f11806g && Float.compare(this.f11807h, c1037q.f11807h) == 0 && Float.compare(this.f11808i, c1037q.f11808i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11808i) + AbstractC0703a.a(this.f11807h, AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.a(this.f11804e, AbstractC0703a.a(this.f11803d, Float.hashCode(this.f11802c) * 31, 31), 31), 31, this.f11805f), 31, this.f11806g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.f11802c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.f11803d);
        sb.append(", theta=");
        sb.append(this.f11804e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f11805f);
        sb.append(", isPositiveArc=");
        sb.append(this.f11806g);
        sb.append(", arcStartDx=");
        sb.append(this.f11807h);
        sb.append(", arcStartDy=");
        return AbstractC0703a.i(sb, this.f11808i, ')');
    }
}
