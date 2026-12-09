package q;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class H extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13688n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u.l f13689o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.k f13690p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N3.H f13691q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(u.l lVar, u.k kVar, N3.H h5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13689o = lVar;
        this.f13690p = kVar;
        this.f13691q = h5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new H(this.f13689o, this.f13690p, this.f13691q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13688n;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f13688n = 1;
            if (this.f13689o.a(this.f13690p, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        N3.H h5 = this.f13691q;
        if (h5 != null) {
            h5.a();
        }
        return o3.z.f13166a;
    }
}
