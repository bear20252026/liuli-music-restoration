package m0;

import f1.AbstractC0703a;

/* renamed from: m0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1039s extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11815c;

    public C1039s(float f5) {
        super(3, false, false);
        this.f11815c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1039s) && Float.compare(this.f11815c, ((C1039s) obj).f11815c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11815c);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("RelativeHorizontalTo(dx="), this.f11815c, ')');
    }
}
