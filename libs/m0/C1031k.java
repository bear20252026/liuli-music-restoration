package m0;

import f1.AbstractC0703a;

/* renamed from: m0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1031k extends AbstractC1012A {

    /* renamed from: c, reason: collision with root package name */
    public final float f11787c;

    public C1031k(float f5) {
        super(3, false, false);
        this.f11787c = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1031k) && Float.compare(this.f11787c, ((C1031k) obj).f11787c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11787c);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("HorizontalTo(x="), this.f11787c, ')');
    }
}
