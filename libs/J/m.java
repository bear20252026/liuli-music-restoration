package J;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class m extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f3302n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f3303o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3303o = pVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        m mVar = new m(this.f3303o, interfaceC1488d);
        mVar.f3302n = obj;
        return mVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f3302n;
        p pVar = this.f3303o;
        AbstractC0419y.s(interfaceC0417w, null, null, new j(pVar, null), 3);
        AbstractC0419y.s(interfaceC0417w, null, null, new k(pVar, null), 3);
        return AbstractC0419y.s(interfaceC0417w, null, null, new l(pVar, null), 3);
    }
}
