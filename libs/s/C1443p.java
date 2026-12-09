package s;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1443p extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14521n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f14522o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ q.n0 f14523p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f14524q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1443p(r rVar, q.n0 n0Var, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14522o = rVar;
        this.f14523p = n0Var;
        this.f14524q = eVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1443p(this.f14522o, this.f14523p, this.f14524q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1443p) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14521n;
        if (i5 == 0) {
            e3.d.a0(obj);
            r rVar = this.f14522o;
            q.q0 q0Var = rVar.f14535c;
            C1441o c1441o = new C1441o(rVar, this.f14524q, null);
            this.f14521n = 1;
            q0Var.getClass();
            if (AbstractC0419y.f(new q.p0(this.f14523p, q0Var, c1441o, rVar.f14534b, null), this) == aVar) {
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
