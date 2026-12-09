package K;

import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0283u0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4190n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4191o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f4192p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0283u0(B3.a aVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4192p = aVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0283u0 c0283u0 = new C0283u0(this.f4192p, interfaceC1488d);
        c0283u0.f4191o = obj;
        return c0283u0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0283u0) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4190n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f4191o;
            F0.r rVar = new F0.r(this.f4192p, 4);
            this.f4190n = 1;
            if (s.e1.d(c1465b, null, rVar, this, 7) == aVar) {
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
