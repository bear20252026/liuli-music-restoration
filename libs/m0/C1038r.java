package m0;

import f1.AbstractC0703a;

/* renamed from: m0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1038r extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11809c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11810d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11811e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11812f;

    /* renamed from: g, reason: collision with root package name */
    public final float f11813g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11814h;

    public C1038r(float f5, float f6, float f7, float f8, float f9, float f10) {
        super(2, true, false);
        this.f11809c = f5;
        this.f11810d = f6;
        this.f11811e = f7;
        this.f11812f = f8;
        this.f11813g = f9;
        this.f11814h = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1038r)) {
            return false;
        }
        C1038r c1038r = (C1038r) obj;
        return Float.compare(this.f11809c, c1038r.f11809c) == 0 && Float.compare(this.f11810d, c1038r.f11810d) == 0 && Float.compare(this.f11811e, c1038r.f11811e) == 0 && Float.compare(this.f11812f, c1038r.f11812f) == 0 && Float.compare(this.f11813g, c1038r.f11813g) == 0 && Float.compare(this.f11814h, c1038r.f11814h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11814h) + AbstractC0703a.a(this.f11813g, AbstractC0703a.a(this.f11812f, AbstractC0703a.a(this.f11811e, AbstractC0703a.a(this.f11810d, Float.hashCode(this.f11809c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.f11809c);
        sb.append(", dy1=");
        sb.append(this.f11810d);
        sb.append(", dx2=");
        sb.append(this.f11811e);
        sb.append(", dy2=");
        sb.append(this.f11812f);
        sb.append(", dx3=");
        sb.append(this.f11813g);
        sb.append(", dy3=");
        return AbstractC0703a.i(sb, this.f11814h, ')');
    }
}
