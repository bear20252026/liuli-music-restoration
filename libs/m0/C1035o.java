package m0;

import f1.AbstractC0703a;

/* renamed from: m0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1035o extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11796c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11797d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11798e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11799f;

    public C1035o(float f5, float f6, float f7, float f8) {
        super(2, true, false);
        this.f11796c = f5;
        this.f11797d = f6;
        this.f11798e = f7;
        this.f11799f = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1035o)) {
            return false;
        }
        C1035o c1035o = (C1035o) obj;
        return Float.compare(this.f11796c, c1035o.f11796c) == 0 && Float.compare(this.f11797d, c1035o.f11797d) == 0 && Float.compare(this.f11798e, c1035o.f11798e) == 0 && Float.compare(this.f11799f, c1035o.f11799f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11799f) + AbstractC0703a.a(this.f11798e, AbstractC0703a.a(this.f11797d, Float.hashCode(this.f11796c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f11796c);
        sb.append(", y1=");
        sb.append(this.f11797d);
        sb.append(", x2=");
        sb.append(this.f11798e);
        sb.append(", y2=");
        return AbstractC0703a.i(sb, this.f11799f, ')');
    }
}
