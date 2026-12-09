package Z;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final float f7924a;

    public f(float f5) {
        this.f7924a = f5;
    }

    public final int a(int i5, int i6) {
        return Math.round((1 + this.f7924a) * ((i6 - i5) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f7924a, ((f) obj).f7924a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7924a);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("Vertical(bias="), this.f7924a, ')');
    }
}
