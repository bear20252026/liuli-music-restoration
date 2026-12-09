package K;

import e4.AbstractC0691c;
import f0.C0702f;
import i0.C0814g;
import i0.InterfaceC0811d;

/* loaded from: classes.dex */
public final class S0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f3780o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f3781p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(long j5, int i5) {
        super(1);
        this.f3780o = j5;
        this.f3781p = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
        float min = Math.min(interfaceC0811d.B(L0.f3708d), C0702f.b(interfaceC0811d.d()));
        float b5 = (C0702f.b(interfaceC0811d.d()) - min) / 2;
        boolean s5 = g0.L.s(this.f3781p, 1);
        long j5 = this.f3780o;
        if (s5) {
            float f5 = min / 2.0f;
            interfaceC0811d.R(j5, f5, (r19 & 4) != 0 ? interfaceC0811d.Y() : e3.d.r((C0702f.d(interfaceC0811d.d()) - f5) - b5, C0702f.b(interfaceC0811d.d()) / 2.0f), 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
        } else {
            InterfaceC0811d.c0(interfaceC0811d, j5, e3.d.r((C0702f.d(interfaceC0811d.d()) - min) - b5, (C0702f.b(interfaceC0811d.d()) - min) / 2.0f), AbstractC0691c.i(min, min), 0.0f, 120);
        }
        return o3.z.f13166a;
    }
}
