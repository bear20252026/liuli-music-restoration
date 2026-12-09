package p;

import f1.AbstractC0703a;

/* renamed from: p.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1265p extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f13470a;

    /* renamed from: b, reason: collision with root package name */
    public float f13471b;

    /* renamed from: c, reason: collision with root package name */
    public float f13472c;

    public C1265p(float f5, float f6, float f7) {
        this.f13470a = f5;
        this.f13471b = f6;
        this.f13472c = f7;
    }

    @Override // p.r
    public final float a(int i5) {
        if (i5 == 0) {
            return this.f13470a;
        }
        if (i5 == 1) {
            return this.f13471b;
        }
        if (i5 != 2) {
            return 0.0f;
        }
        return this.f13472c;
    }

    @Override // p.r
    public final int b() {
        return 3;
    }

    @Override // p.r
    public final r c() {
        return new C1265p(0.0f, 0.0f, 0.0f);
    }

    @Override // p.r
    public final void d() {
        this.f13470a = 0.0f;
        this.f13471b = 0.0f;
        this.f13472c = 0.0f;
    }

    @Override // p.r
    public final void e(float f5, int i5) {
        if (i5 == 0) {
            this.f13470a = f5;
        } else if (i5 == 1) {
            this.f13471b = f5;
        } else {
            if (i5 != 2) {
                return;
            }
            this.f13472c = f5;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1265p) {
            C1265p c1265p = (C1265p) obj;
            if (c1265p.f13470a == this.f13470a && c1265p.f13471b == this.f13471b && c1265p.f13472c == this.f13472c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13472c) + AbstractC0703a.a(this.f13471b, Float.hashCode(this.f13470a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f13470a + ", v2 = " + this.f13471b + ", v3 = " + this.f13472c;
    }
}
