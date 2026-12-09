package J;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class w extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3335n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f3336o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ x f3337p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3337p = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        w wVar = new w(this.f3337p, interfaceC1488d);
        wVar.f3336o = obj;
        return wVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3335n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            return o3.z.f13166a;
        }
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f3336o;
        x xVar = this.f3337p;
        Q3.F f5 = xVar.f3338A.f14887a;
        C2.u uVar = new C2.u(xVar, 3, interfaceC0417w);
        this.f3335n = 1;
        f5.getClass();
        Q3.F.m(f5, uVar, this);
        return aVar;
    }
}
