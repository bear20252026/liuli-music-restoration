package G;

import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class A extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f2505n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2506o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f2507p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f2507p = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        A a5 = new A(this.f2507p, interfaceC1488d);
        a5.f2506o = obj;
        return a5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f2505n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f2506o;
            z zVar = new z(this.f2507p, null);
            this.f2505n = 1;
            if (c1465b.P0(zVar, this) == aVar) {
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
