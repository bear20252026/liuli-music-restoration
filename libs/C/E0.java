package C;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class E0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC0341a0 f699n;

    /* renamed from: o, reason: collision with root package name */
    public int f700o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f701p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f702q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ u.l f703r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(InterfaceC0341a0 interfaceC0341a0, boolean z4, u.l lVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f701p = interfaceC0341a0;
        this.f702q = z4;
        this.f703r = lVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new E0(this.f701p, this.f702q, this.f703r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0341a0 interfaceC0341a0;
        InterfaceC0341a0 interfaceC0341a02;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f700o;
        if (i5 == 0) {
            e3.d.a0(obj);
            interfaceC0341a0 = this.f701p;
            u.n nVar = (u.n) interfaceC0341a0.getValue();
            if (nVar != null) {
                u.k oVar = this.f702q ? new u.o(nVar) : new u.m(nVar);
                u.l lVar = this.f703r;
                if (lVar != null) {
                    this.f699n = interfaceC0341a0;
                    this.f700o = 1;
                    if (lVar.a(oVar, this) == aVar) {
                        return aVar;
                    }
                    interfaceC0341a02 = interfaceC0341a0;
                }
                interfaceC0341a0.setValue(null);
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC0341a02 = this.f699n;
        e3.d.a0(obj);
        interfaceC0341a0 = interfaceC0341a02;
        interfaceC0341a0.setValue(null);
        return o3.z.f13166a;
    }
}
