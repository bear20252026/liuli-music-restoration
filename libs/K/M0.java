package K;

import f0.C0702f;
import i0.C0815h;
import i0.InterfaceC0811d;

/* loaded from: classes.dex */
public final class M0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f3713o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f3714p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f3715q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f3716r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f3717s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0815h f3718t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f3719u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(B3.a aVar, int i5, float f5, float f6, long j5, C0815h c0815h, long j6) {
        super(1);
        this.f3713o = aVar;
        this.f3714p = i5;
        this.f3715q = f5;
        this.f3716r = f6;
        this.f3717s = j5;
        this.f3718t = c0815h;
        this.f3719u = j6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
        float floatValue = ((Number) this.f3713o.a()).floatValue() * 360.0f;
        boolean s5 = g0.L.s(this.f3714p, 0);
        float f5 = this.f3715q;
        if (!s5 && C0702f.b(interfaceC0811d.d()) <= C0702f.d(interfaceC0811d.d())) {
            f5 += this.f3716r;
        }
        float z02 = (f5 / ((float) (interfaceC0811d.z0(C0702f.d(interfaceC0811d.d())) * 3.141592653589793d))) * 360.0f;
        V0.e(interfaceC0811d, Math.min(floatValue, z02) + 270.0f + floatValue, (360.0f - floatValue) - (Math.min(floatValue, z02) * 2), this.f3717s, this.f3718t);
        V0.e(interfaceC0811d, 270.0f, floatValue, this.f3719u, this.f3718t);
        return o3.z.f13166a;
    }
}
