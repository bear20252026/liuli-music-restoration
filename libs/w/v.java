package w;

import N3.InterfaceC0417w;
import p.AbstractC1244d;
import p.C1251g0;
import p.C1262m;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class v extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f15965n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ x f15966o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f15966o = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new v(this.f15966o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f15965n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1262m c1262m = this.f15966o.f15992w;
            Float f5 = new Float(0.0f);
            C1251g0 q5 = AbstractC1244d.q(0.0f, 400.0f, new Float(0.5f), 1);
            this.f15965n = 1;
            if (AbstractC1244d.i(c1262m, f5, q5, true, null, this, 8) == aVar) {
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
