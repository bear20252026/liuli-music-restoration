package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Y0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14388n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14388n = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new Y0(this.f14388n, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        Y0 y02 = (Y0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        y02.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        C1424f0 c1424f0 = this.f14388n;
        c1424f0.f14452o = true;
        c1424f0.f14454q.f(null);
        return o3.z.f13166a;
    }
}
