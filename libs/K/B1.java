package K;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class B1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3462n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D1 f3463o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ q.n0 f3464p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f3465q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(D1 d12, s.U u4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        q.n0 n0Var = q.n0.f13844o;
        this.f3463o = d12;
        this.f3464p = n0Var;
        this.f3465q = u4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new B1(this.f3463o, (s.U) this.f3465q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3462n;
        D1 d12 = this.f3463o;
        if (i5 == 0) {
            e3.d.a0(obj);
            d12.f3503x.setValue(Boolean.TRUE);
            this.f3462n = 1;
            q.q0 q0Var = d12.f3492C;
            q0Var.getClass();
            if (AbstractC0419y.f(new q.p0(this.f3464p, q0Var, this.f3465q, d12.f3491B, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        d12.f3503x.setValue(Boolean.FALSE);
        return o3.z.f13166a;
    }
}
