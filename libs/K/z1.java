package K;

import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class z1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4299n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4300o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D1 f4301p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(D1 d12, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4301p = d12;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        z1 z1Var = new z1(this.f4301p, interfaceC1488d);
        z1Var.f4300o = obj;
        return z1Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z1) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4299n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f4300o;
            D1 d12 = this.f4301p;
            y1 y1Var = new y1(d12, null);
            C0278s1 c0278s1 = new C0278s1(d12, 2);
            this.f4299n = 1;
            if (s.e1.d(c1465b, y1Var, c0278s1, this, 3) == aVar) {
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
