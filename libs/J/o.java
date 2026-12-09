package J;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class o extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f3306n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f3307o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3307o = pVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        o oVar = new o(this.f3307o, interfaceC1488d);
        oVar.f3306n = obj;
        return oVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        return AbstractC0419y.s((InterfaceC0417w) this.f3306n, null, null, new n(this.f3307o, null), 3);
    }
}
