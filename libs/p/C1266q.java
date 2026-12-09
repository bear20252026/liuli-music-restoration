package p;

import f1.AbstractC0703a;

/* renamed from: p.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1266q extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f13477a;

    /* renamed from: b, reason: collision with root package name */
    public float f13478b;

    /* renamed from: c, reason: collision with root package name */
    public float f13479c;

    /* renamed from: d, reason: collision with root package name */
    public float f13480d;

    public C1266q(float f5, float f6, float f7, float f8) {
        this.f13477a = f5;
        this.f13478b = f6;
        this.f13479c = f7;
        this.f13480d = f8;
    }

    @Override // p.r
    public final float a(int i5) {
        if (i5 == 0) {
            return this.f13477a;
        }
        if (i5 == 1) {
            return this.f13478b;
        }
        if (i5 == 2) {
            return this.f13479c;
        }
        if (i5 != 3) {
            return 0.0f;
        }
        return this.f13480d;
    }

    @Override // p.r
    public final int b() {
        return 4;
    }

    @Override // p.r
    public final r c() {
        return new C1266q(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p.r
    public final void d() {
        this.f13477a = 0.0f;
        this.f13478b = 0.0f;
        this.f13479c = 0.0f;
        this.f13480d = 0.0f;
    }

    @Override // p.r
    public final void e(float f5, int i5) {
        if (i5 == 0) {
            this.f13477a = f5;
            return;
        }
        if (i5 == 1) {
            this.f13478b = f5;
        } else if (i5 == 2) {
            this.f13479c = f5;
        } else {
            if (i5 != 3) {
                return;
            }
            this.f13480d = f5;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1266q) {
            C1266q c1266q = (C1266q) obj;
            if (c1266q.f13477a == this.f13477a && c1266q.f13478b == this.f13478b && c1266q.f13479c == this.f13479c && c1266q.f13480d == this.f13480d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13480d) + AbstractC0703a.a(this.f13479c, AbstractC0703a.a(this.f13478b, Float.hashCode(this.f13477a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f13477a + ", v2 = " + this.f13478b + ", v3 = " + this.f13479c + ", v4 = " + this.f13480d;
    }
}
