package L2;

import N.C0346d;
import N3.InterfaceC0417w;
import Q3.AbstractC0455p;
import Q3.C0446g;
import Q3.C0454o;
import s3.C1494j;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class m extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4939n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f4940o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4940o = rVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new m(this.f4940o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        int i5 = 0;
        t3.a aVar = t3.a.f14864n;
        int i6 = this.f4939n;
        if (i6 == 0) {
            e3.d.a0(obj);
            r rVar = this.f4940o;
            C0446g Z4 = C0346d.Z(new j(i5, rVar));
            k kVar = new k(rVar, null);
            int i7 = AbstractC0455p.f6860a;
            R3.n nVar = new R3.n(new C0454o(kVar, null, i5), Z4, C1494j.f14697n, -2, P3.a.f6448n);
            l lVar = new l(rVar);
            this.f4939n = 1;
            if (nVar.a(lVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
