package K;

import f0.C0702f;
import i0.InterfaceC0811d;

/* loaded from: classes.dex */
public final class T0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3791o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f3792p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f3793q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f3794r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f3795s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.c f3796t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(int i5, float f5, B3.a aVar, long j5, long j6, B3.c cVar) {
        super(1);
        this.f3791o = i5;
        this.f3792p = f5;
        this.f3793q = aVar;
        this.f3794r = j5;
        this.f3795s = j6;
        this.f3796t = cVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
        float b5 = C0702f.b(interfaceC0811d.d());
        boolean s5 = g0.L.s(this.f3791o, 0);
        float f5 = this.f3792p;
        if (!s5 && C0702f.b(interfaceC0811d.d()) <= C0702f.d(interfaceC0811d.d())) {
            f5 += interfaceC0811d.z0(b5);
        }
        float z02 = f5 / interfaceC0811d.z0(C0702f.d(interfaceC0811d.d()));
        float floatValue = ((Number) this.f3793q.a()).floatValue();
        float min = Math.min(floatValue, z02) + floatValue;
        if (min <= 1.0f) {
            V0.d(interfaceC0811d, min, 1.0f, this.f3794r, b5, this.f3791o);
        }
        V0.d(interfaceC0811d, 0.0f, floatValue, this.f3795s, b5, this.f3791o);
        this.f3796t.invoke(interfaceC0811d);
        return o3.z.f13166a;
    }
}
