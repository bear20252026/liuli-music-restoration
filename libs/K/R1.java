package K;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class R1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3778n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S1 f3779o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(S1 s12, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3779o = s12;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new R1(this.f3779o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((R1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3778n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            return o3.z.f13166a;
        }
        e3.d.a0(obj);
        Object obj2 = new Object();
        S1 s12 = this.f3779o;
        Q3.F f5 = s12.f3782A.f14887a;
        C2.u uVar = new C2.u(obj2, 4, s12);
        this.f3778n = 1;
        f5.getClass();
        Q3.F.m(f5, uVar, this);
        return aVar;
    }
}
