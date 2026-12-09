package o;

import f1.AbstractC0703a;

/* renamed from: o.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1174M {

    /* renamed from: a, reason: collision with root package name */
    public final float f12846a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12847b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12848c;

    public C1174M(float f5, float f6, long j5) {
        this.f12846a = f5;
        this.f12847b = f6;
        this.f12848c = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1174M)) {
            return false;
        }
        C1174M c1174m = (C1174M) obj;
        return Float.compare(this.f12846a, c1174m.f12846a) == 0 && Float.compare(this.f12847b, c1174m.f12847b) == 0 && this.f12848c == c1174m.f12848c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12848c) + AbstractC0703a.a(this.f12847b, Float.hashCode(this.f12846a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f12846a + ", distance=" + this.f12847b + ", duration=" + this.f12848c + ')';
    }
}
