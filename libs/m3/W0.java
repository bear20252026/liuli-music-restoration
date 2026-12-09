package m3;

import N.InterfaceC0341a0;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class W0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12220n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12221o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12222p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12222p = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        W0 w02 = new W0((InterfaceC0341a0) this.f12222p, interfaceC1488d);
        w02.f12221o = obj;
        return w02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((W0) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12220n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f12221o;
            O3.d dVar = new O3.d(c1465b, 13, (InterfaceC0341a0) this.f12222p);
            this.f12220n = 1;
            if (s.e1.d(c1465b, null, dVar, this, 7) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
