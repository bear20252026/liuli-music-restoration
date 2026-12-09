package m0;

import f1.AbstractC0703a;

/* renamed from: m0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1033m extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11790c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11791d;

    public C1033m(float f5, float f6) {
        super(3, false, false);
        this.f11790c = f5;
        this.f11791d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1033m)) {
            return false;
        }
        C1033m c1033m = (C1033m) obj;
        return Float.compare(this.f11790c, c1033m.f11790c) == 0 && Float.compare(this.f11791d, c1033m.f11791d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11791d) + (Float.hashCode(this.f11790c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f11790c);
        sb.append(", y=");
        return AbstractC0703a.i(sb, this.f11791d, ')');
    }
}
