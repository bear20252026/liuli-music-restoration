package o;

/* renamed from: o.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1175N {

    /* renamed from: a, reason: collision with root package name */
    public final float f12849a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12850b;

    public C1175N(float f5, T0.b bVar) {
        this.f12849a = f5;
        float a5 = bVar.a();
        float f6 = AbstractC1176O.f12851a;
        this.f12850b = a5 * 386.0878f * 160.0f * 0.84f;
    }

    public final C1174M a(float f5) {
        double b5 = b(f5);
        double d5 = AbstractC1176O.f12851a;
        double d6 = d5 - 1.0d;
        return new C1174M(f5, (float) (Math.exp((d5 / d6) * b5) * this.f12849a * this.f12850b), (long) (Math.exp(b5 / d6) * 1000.0d));
    }

    public final double b(float f5) {
        float[] fArr = AbstractC1188b.f12888a;
        return Math.log((Math.abs(f5) * 0.35f) / (this.f12849a * this.f12850b));
    }
}
