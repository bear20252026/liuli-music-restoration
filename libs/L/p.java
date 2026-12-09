package L;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class p extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4813n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4814o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.g f4815p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ t f4816q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C0324e c0324e, t tVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4815p = c0324e;
        this.f4816q = tVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        p pVar = new p((C0324e) this.f4815p, this.f4816q, interfaceC1488d);
        pVar.f4814o = obj;
        return pVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((o3.j) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4813n;
        if (i5 == 0) {
            e3.d.a0(obj);
            o3.j jVar = (o3.j) this.f4814o;
            B b5 = (B) jVar.f13145n;
            r rVar = this.f4816q.f4838n;
            this.f4813n = 1;
            if (this.f4815p.i(rVar, b5, jVar.f13146o, this) == aVar) {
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
