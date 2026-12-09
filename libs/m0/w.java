package m0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class w extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11824c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11825d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11826e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11827f;

    public w(float f5, float f6, float f7, float f8) {
        super(2, true, false);
        this.f11824c = f5;
        this.f11825d = f6;
        this.f11826e = f7;
        this.f11827f = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f11824c, wVar.f11824c) == 0 && Float.compare(this.f11825d, wVar.f11825d) == 0 && Float.compare(this.f11826e, wVar.f11826e) == 0 && Float.compare(this.f11827f, wVar.f11827f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11827f) + AbstractC0703a.a(this.f11826e, AbstractC0703a.a(this.f11825d, Float.hashCode(this.f11824c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f11824c);
        sb.append(", dy1=");
        sb.append(this.f11825d);
        sb.append(", dx2=");
        sb.append(this.f11826e);
        sb.append(", dy2=");
        return AbstractC0703a.i(sb, this.f11827f, ')');
    }
}
