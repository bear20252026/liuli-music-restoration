package Z;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class g implements c {

    /* renamed from: b, reason: collision with root package name */
    public final float f7925b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7926c;

    public g(float f5, float f6) {
        this.f7925b = f5;
        this.f7926c = f6;
    }

    @Override // Z.c
    public final long a(long j5, long j6, T0.k kVar) {
        float f5 = (((int) (j6 >> 32)) - ((int) (j5 >> 32))) / 2.0f;
        float f6 = (((int) (j6 & 4294967295L)) - ((int) (j5 & 4294967295L))) / 2.0f;
        T0.k kVar2 = T0.k.f7205n;
        float f7 = this.f7925b;
        if (kVar != kVar2) {
            f7 *= -1;
        }
        float f8 = 1;
        return m4.l.a(Math.round((f7 + f8) * f5), Math.round((f8 + this.f7926c) * f6));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f7925b, gVar.f7925b) == 0 && Float.compare(this.f7926c, gVar.f7926c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7926c) + (Float.hashCode(this.f7925b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f7925b);
        sb.append(", verticalBias=");
        return AbstractC0703a.i(sb, this.f7926c, ')');
    }
}
