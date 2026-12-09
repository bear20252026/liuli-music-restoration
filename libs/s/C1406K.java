package s;

import N3.AbstractC0419y;
import s0.C1465B;
import s3.InterfaceC1488d;
import t0.C1500c;
import u3.AbstractC1548i;

/* renamed from: s.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1406K extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14297n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14298o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14299p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1406K(AbstractC1412Q abstractC1412Q, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14299p = abstractC1412Q;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1406K c1406k = new C1406K(this.f14299p, interfaceC1488d);
        c1406k.f14298o = obj;
        return c1406k;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1406K) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14297n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f14298o;
            C1500c c1500c = new C1500c();
            AbstractC1412Q abstractC1412Q = this.f14299p;
            C1404I c1404i = new C1404I(abstractC1412Q, c1465b, new C.I0(abstractC1412Q, 7, c1500c), new q.r(c1500c, 5, abstractC1412Q), new C1405J(abstractC1412Q, 0), new C1405J(abstractC1412Q, 1), new C2.l(c1500c, 8, abstractC1412Q), null);
            this.f14297n = 1;
            if (AbstractC0419y.f(c1404i, this) == aVar) {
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
