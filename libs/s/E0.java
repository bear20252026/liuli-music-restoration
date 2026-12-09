package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class E0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14246n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14247o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ F0 f14248p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f14249q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(F0 f02, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14248p = f02;
        this.f14249q = eVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        E0 e02 = new E0(this.f14248p, this.f14249q, interfaceC1488d);
        e02.f14247o = obj;
        return e02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((InterfaceC1426g0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14246n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC1426g0 interfaceC1426g0 = (InterfaceC1426g0) this.f14247o;
            F0 f02 = this.f14248p;
            f02.f14261h = interfaceC1426g0;
            C0 c02 = f02.f14262i;
            this.f14246n = 1;
            if (this.f14249q.invoke(c02, this) == aVar) {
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
