package s;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import f0.C0699c;
import s0.EnumC1474i;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class a1 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f14394o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14395p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f14396q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.c f14397r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f14398s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C3.w f14399t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14400u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(InterfaceC0417w interfaceC0417w, B3.c cVar, B3.c cVar2, C3.w wVar, C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14396q = interfaceC0417w;
        this.f14397r = cVar;
        this.f14398s = cVar2;
        this.f14399t = wVar;
        this.f14400u = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        a1 a1Var = new a1(this.f14396q, this.f14397r, this.f14398s, this.f14399t, this.f14400u, interfaceC1488d);
        a1Var.f14395p = obj;
        return a1Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a1) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14394o;
        if (i5 == 0) {
            e3.d.a0(obj);
            s0.z zVar = (s0.z) this.f14395p;
            this.f14394o = 1;
            obj = e1.e(zVar, EnumC1474i.f14627o, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        s0.q qVar = (s0.q) obj;
        o3.z zVar2 = o3.z.f13166a;
        InterfaceC0417w interfaceC0417w = this.f14396q;
        C1424f0 c1424f0 = this.f14400u;
        if (qVar != null) {
            qVar.a();
            AbstractC0419y.s(interfaceC0417w, null, null, new Y0(c1424f0, null), 3);
            this.f14397r.invoke(new C0699c(qVar.f14640c));
            return zVar2;
        }
        AbstractC0419y.s(interfaceC0417w, null, null, new Z0(c1424f0, null), 3);
        B3.c cVar = this.f14398s;
        if (cVar == null) {
            return null;
        }
        cVar.invoke(new C0699c(((s0.q) this.f14399t.f1301n).f14640c));
        return zVar2;
    }
}
