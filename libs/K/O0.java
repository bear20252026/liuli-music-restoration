package K;

import i0.C0815h;
import i0.InterfaceC0811d;

/* loaded from: classes.dex */
public final class O0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f3747o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0815h f3748p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f3749q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N.U0 f3750r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N.U0 f3751s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N.U0 f3752t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f3753u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f3754v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(long j5, C0815h c0815h, p.G g5, p.G g6, p.G g7, p.G g8, float f5, long j6) {
        super(1);
        this.f3747o = j5;
        this.f3748p = c0815h;
        this.f3749q = g5;
        this.f3750r = g6;
        this.f3751s = g7;
        this.f3752t = g8;
        this.f3753u = f5;
        this.f3754v = j6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        float f5;
        InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
        V0.e(interfaceC0811d, 0.0f, 360.0f, this.f3747o, this.f3748p);
        float floatValue = (((Number) this.f3749q.getValue()).floatValue() * 216.0f) % 360.0f;
        float floatValue2 = ((Number) this.f3750r.getValue()).floatValue();
        N.U0 u02 = this.f3751s;
        float abs = Math.abs(floatValue2 - ((Number) u02.getValue()).floatValue());
        float floatValue3 = ((Number) u02.getValue()).floatValue() + ((Number) this.f3752t.getValue()).floatValue() + (floatValue - 90.0f);
        C0815h c0815h = this.f3748p;
        if (g0.L.s(c0815h.f9981c, 0)) {
            f5 = 0.0f;
        } else {
            f5 = ((this.f3753u / (V0.f3831e / 2)) * 57.29578f) / 2.0f;
        }
        V0.e(interfaceC0811d, f5 + floatValue3, Math.max(abs, 0.1f), this.f3754v, c0815h);
        return o3.z.f13166a;
    }
}
