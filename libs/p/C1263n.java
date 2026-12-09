package p;

/* renamed from: p.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1263n extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f13438a;

    public C1263n(float f5) {
        this.f13438a = f5;
    }

    @Override // p.r
    public final float a(int i5) {
        if (i5 == 0) {
            return this.f13438a;
        }
        return 0.0f;
    }

    @Override // p.r
    public final int b() {
        return 1;
    }

    @Override // p.r
    public final r c() {
        return new C1263n(0.0f);
    }

    @Override // p.r
    public final void d() {
        this.f13438a = 0.0f;
    }

    @Override // p.r
    public final void e(float f5, int i5) {
        if (i5 == 0) {
            this.f13438a = f5;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1263n) && ((C1263n) obj).f13438a == this.f13438a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13438a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f13438a;
    }
}
