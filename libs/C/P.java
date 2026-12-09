package C;

import N3.AbstractC0419y;
import N3.EnumC0418x;
import N3.InterfaceC0417w;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class P extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f788n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f789o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f790p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ G.P f791q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(C1465B c1465b, InterfaceC0100t0 interfaceC0100t0, G.P p4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f789o = c1465b;
        this.f790p = interfaceC0100t0;
        this.f791q = p4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        P p4 = new P(this.f789o, this.f790p, this.f791q, interfaceC1488d);
        p4.f788n = obj;
        return p4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        P p4 = (P) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        p4.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f788n;
        EnumC0418x enumC0418x = EnumC0418x.f6109q;
        C1465B c1465b = this.f789o;
        AbstractC0419y.s(interfaceC0417w, null, enumC0418x, new N(c1465b, this.f790p, null), 1);
        AbstractC0419y.s(interfaceC0417w, null, enumC0418x, new O(c1465b, this.f791q, null), 1);
        return o3.z.f13166a;
    }
}
