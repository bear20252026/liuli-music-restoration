package p;

/* renamed from: p.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1264o extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f13459a;

    /* renamed from: b, reason: collision with root package name */
    public float f13460b;

    public C1264o(float f5, float f6) {
        this.f13459a = f5;
        this.f13460b = f6;
    }

    @Override // p.r
    public final float a(int i5) {
        if (i5 == 0) {
            return this.f13459a;
        }
        if (i5 != 1) {
            return 0.0f;
        }
        return this.f13460b;
    }

    @Override // p.r
    public final int b() {
        return 2;
    }

    @Override // p.r
    public final r c() {
        return new C1264o(0.0f, 0.0f);
    }

    @Override // p.r
    public final void d() {
        this.f13459a = 0.0f;
        this.f13460b = 0.0f;
    }

    @Override // p.r
    public final void e(float f5, int i5) {
        if (i5 == 0) {
            this.f13459a = f5;
        } else {
            if (i5 != 1) {
                return;
            }
            this.f13460b = f5;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1264o) {
            C1264o c1264o = (C1264o) obj;
            if (c1264o.f13459a == this.f13459a && c1264o.f13460b == this.f13460b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13460b) + (Float.hashCode(this.f13459a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f13459a + ", v2 = " + this.f13460b;
    }
}
