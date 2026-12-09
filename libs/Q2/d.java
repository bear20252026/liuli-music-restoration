package Q2;

import C3.w;
import N3.InterfaceC0417w;
import P2.m;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class d extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6698n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f6699o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ w f6700p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ w f6701q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ V2.i f6702r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f6703s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ w f6704t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ K2.c f6705u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, w wVar, w wVar2, V2.i iVar2, Object obj, w wVar3, K2.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6699o = iVar;
        this.f6700p = wVar;
        this.f6701q = wVar2;
        this.f6702r = iVar2;
        this.f6703s = obj;
        this.f6704t = wVar3;
        this.f6705u = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new d(this.f6699o, this.f6700p, this.f6701q, this.f6702r, this.f6703s, this.f6704t, this.f6705u, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6698n;
        if (i5 == 0) {
            e3.d.a0(obj);
            m mVar = (m) this.f6700p.f1301n;
            K2.b bVar = (K2.b) this.f6701q.f1301n;
            V2.m mVar2 = (V2.m) this.f6704t.f1301n;
            this.f6698n = 1;
            obj = i.a(this.f6699o, mVar, bVar, this.f6702r, this.f6703s, mVar2, this.f6705u, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return obj;
    }
}
