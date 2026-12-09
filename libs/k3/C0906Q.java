package k3;

import N.C0353g0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import i3.ServiceLocator;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0906Q extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10792n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10793o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0353g0 f10794p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0353g0 f10795q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0906Q(C0353g0 c0353g0, C0353g0 c0353g02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10794p = c0353g0;
        this.f10795q = c0353g02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0906Q c0906q = new C0906Q(this.f10794p, this.f10795q, interfaceC1488d);
        c0906q.f10793o = obj;
        return c0906q;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0906Q) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0417w interfaceC0417w;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10792n;
        if (i5 == 0) {
            e3.d.a0(obj);
            interfaceC0417w = (InterfaceC0417w) this.f10793o;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0417w = (InterfaceC0417w) this.f10793o;
            e3.d.a0(obj);
        }
        while (AbstractC0419y.p(interfaceC0417w)) {
            this.f10794p.k(System.currentTimeMillis());
            this.f10795q.k(ServiceLocator.h().f10490b.f10389f.I0());
            this.f10793o = interfaceC0417w;
            this.f10792n = 1;
            if (AbstractC0419y.g(250L, this) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}
