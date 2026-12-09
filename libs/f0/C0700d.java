package f0;

import f1.AbstractC0703a;
import p3.AbstractC1291E;

/* renamed from: f0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0700d {

    /* renamed from: e, reason: collision with root package name */
    public static final C0700d f9516e = new C0700d(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f9517a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9518b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9519c;

    /* renamed from: d, reason: collision with root package name */
    public final float f9520d;

    public C0700d(float f5, float f6, float f7, float f8) {
        this.f9517a = f5;
        this.f9518b = f6;
        this.f9519c = f7;
        this.f9520d = f8;
    }

    public final boolean a(long j5) {
        return C0699c.d(j5) >= this.f9517a && C0699c.d(j5) < this.f9519c && C0699c.e(j5) >= this.f9518b && C0699c.e(j5) < this.f9520d;
    }

    public final long b() {
        return e3.d.r((d() / 2.0f) + this.f9517a, (c() / 2.0f) + this.f9518b);
    }

    public final float c() {
        return this.f9520d - this.f9518b;
    }

    public final float d() {
        return this.f9519c - this.f9517a;
    }

    public final C0700d e(C0700d c0700d) {
        return new C0700d(Math.max(this.f9517a, c0700d.f9517a), Math.max(this.f9518b, c0700d.f9518b), Math.min(this.f9519c, c0700d.f9519c), Math.min(this.f9520d, c0700d.f9520d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0700d)) {
            return false;
        }
        C0700d c0700d = (C0700d) obj;
        return Float.compare(this.f9517a, c0700d.f9517a) == 0 && Float.compare(this.f9518b, c0700d.f9518b) == 0 && Float.compare(this.f9519c, c0700d.f9519c) == 0 && Float.compare(this.f9520d, c0700d.f9520d) == 0;
    }

    public final boolean f() {
        return this.f9517a >= this.f9519c || this.f9518b >= this.f9520d;
    }

    public final boolean g(C0700d c0700d) {
        return this.f9519c > c0700d.f9517a && c0700d.f9519c > this.f9517a && this.f9520d > c0700d.f9518b && c0700d.f9520d > this.f9518b;
    }

    public final C0700d h(float f5, float f6) {
        return new C0700d(this.f9517a + f5, this.f9518b + f6, this.f9519c + f5, this.f9520d + f6);
    }

    public final int hashCode() {
        return Float.hashCode(this.f9520d) + AbstractC0703a.a(this.f9519c, AbstractC0703a.a(this.f9518b, Float.hashCode(this.f9517a) * 31, 31), 31);
    }

    public final C0700d i(long j5) {
        return new C0700d(C0699c.d(j5) + this.f9517a, C0699c.e(j5) + this.f9518b, C0699c.d(j5) + this.f9519c, C0699c.e(j5) + this.f9520d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC1291E.D(this.f9517a) + ", " + AbstractC1291E.D(this.f9518b) + ", " + AbstractC1291E.D(this.f9519c) + ", " + AbstractC1291E.D(this.f9520d) + ')';
    }
}
