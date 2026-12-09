package K;

import f0.C0699c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class y1 extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ long f4284n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D1 f4285o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(D1 d12, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f4285o = d12;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j5 = ((C0699c) obj2).f9515a;
        y1 y1Var = new y1(this.f4285o, (InterfaceC1488d) obj3);
        y1Var.f4284n = j5;
        o3.z zVar = o3.z.f13166a;
        y1Var.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        long j5 = this.f4284n;
        D1 d12 = this.f4285o;
        d12.f3490A.k((d12.f3500u ? d12.f3499t.j() - C0699c.d(j5) : C0699c.d(j5)) - d12.f3505z.j());
        return o3.z.f13166a;
    }
}
