package u;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import Q3.F;
import java.util.ArrayList;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class q extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14891n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f14892o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f14893p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(l lVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14892o = lVar;
        this.f14893p = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new q(this.f14892o, this.f14893p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14891n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            return z.f13166a;
        }
        e3.d.a0(obj);
        ArrayList arrayList = new ArrayList();
        F f5 = this.f14892o.f14887a;
        d dVar = new d(arrayList, this.f14893p, 2);
        this.f14891n = 1;
        f5.getClass();
        F.m(f5, dVar, this);
        return aVar;
    }
}
