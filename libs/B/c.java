package B;

import f0.C0702f;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float f333a;

    public c(float f5) {
        this.f333a = f5;
        if (f5 < 0.0f || f5 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // B.a
    public final float a(long j5, T0.b bVar) {
        return (this.f333a / 100.0f) * C0702f.c(j5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f333a, ((c) obj).f333a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f333a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f333a + "%)";
    }
}
