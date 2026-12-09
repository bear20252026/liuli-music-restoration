package Z;

/* loaded from: classes.dex */
public final class d implements c {

    /* renamed from: b, reason: collision with root package name */
    public final float f7922b;

    public d(float f5) {
        this.f7922b = f5;
    }

    @Override // Z.c
    public final long a(long j5, long j6, T0.k kVar) {
        long d5 = q0.c.d(((int) (j6 >> 32)) - ((int) (j5 >> 32)), ((int) (j6 & 4294967295L)) - ((int) (j5 & 4294967295L)));
        float f5 = 1;
        return m4.l.a(Math.round((this.f7922b + f5) * (((int) (d5 >> 32)) / 2.0f)), Math.round((f5 - 1.0f) * (((int) (d5 & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Float.compare(this.f7922b, ((d) obj).f7922b) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f7922b) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f7922b + ", verticalBias=-1.0)";
    }
}
