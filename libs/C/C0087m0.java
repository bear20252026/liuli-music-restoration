package C;

import N3.AbstractC0419y;
import N3.EnumC0418x;
import N3.InterfaceC0417w;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: C.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0087m0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f962n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f963o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f964p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0087m0(C1465B c1465b, InterfaceC0100t0 interfaceC0100t0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f963o = c1465b;
        this.f964p = interfaceC0100t0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0087m0 c0087m0 = new C0087m0(this.f963o, this.f964p, interfaceC1488d);
        c0087m0.f962n = obj;
        return c0087m0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0087m0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f962n;
        EnumC0418x enumC0418x = EnumC0418x.f6109q;
        C1465B c1465b = this.f963o;
        InterfaceC0100t0 interfaceC0100t0 = this.f964p;
        AbstractC0419y.s(interfaceC0417w, null, enumC0418x, new C0083k0(c1465b, interfaceC0100t0, null), 1);
        return AbstractC0419y.s(interfaceC0417w, null, enumC0418x, new C0085l0(c1465b, interfaceC0100t0, null), 1);
    }
}
