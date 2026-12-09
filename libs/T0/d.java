package T0;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class d implements b {

    /* renamed from: n, reason: collision with root package name */
    public final float f7192n;

    /* renamed from: o, reason: collision with root package name */
    public final float f7193o;

    /* renamed from: p, reason: collision with root package name */
    public final U0.a f7194p;

    public d(float f5, float f6, U0.a aVar) {
        this.f7192n = f5;
        this.f7193o = f6;
        this.f7194p = aVar;
    }

    @Override // T0.b
    public final float L(long j5) {
        if (n.a(m.b(j5), 4294967296L)) {
            return this.f7194p.b(m.c(j5));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    @Override // T0.b
    public final float a() {
        return this.f7192n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f7192n, dVar.f7192n) == 0 && Float.compare(this.f7193o, dVar.f7193o) == 0 && C3.l.a(this.f7194p, dVar.f7194p);
    }

    public final int hashCode() {
        return this.f7194p.hashCode() + AbstractC0703a.a(this.f7193o, Float.hashCode(this.f7192n) * 31, 31);
    }

    @Override // T0.b
    public final float r() {
        return this.f7193o;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f7192n + ", fontScale=" + this.f7193o + ", converter=" + this.f7194p + ')';
    }

    @Override // T0.b
    public final long z(float f5) {
        return E3.a.d0(this.f7194p.a(f5), 4294967296L);
    }
}
