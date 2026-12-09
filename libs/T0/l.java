package T0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class l implements U0.a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7208a;

    public l(float f5) {
        this.f7208a = f5;
    }

    @Override // U0.a
    public final float a(float f5) {
        return f5 / this.f7208a;
    }

    @Override // U0.a
    public final float b(float f5) {
        return f5 * this.f7208a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f7208a, ((l) obj).f7208a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7208a);
    }

    public final String toString() {
        return AbstractC0703a.i(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f7208a, ')');
    }
}
