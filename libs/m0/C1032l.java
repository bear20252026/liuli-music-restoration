package m0;

import f1.AbstractC0703a;

/* renamed from: m0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1032l extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11788c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11789d;

    public C1032l(float f5, float f6) {
        super(3, false, false);
        this.f11788c = f5;
        this.f11789d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032l)) {
            return false;
        }
        C1032l c1032l = (C1032l) obj;
        return Float.compare(this.f11788c, c1032l.f11788c) == 0 && Float.compare(this.f11789d, c1032l.f11789d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11789d) + (Float.hashCode(this.f11788c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f11788c);
        sb.append(", y=");
        return AbstractC0703a.i(sb, this.f11789d, ')');
    }
}
