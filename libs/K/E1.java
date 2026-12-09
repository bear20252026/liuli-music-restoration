package K;

import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class E1 extends AbstractC1548i implements B3.e {
    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new AbstractC1548i(2, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        E1 e12 = (E1) create((C1465B) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        e12.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        return o3.z.f13166a;
    }
}
