package s;

import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class c1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14421n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14422o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1465B f14423p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.f f14424q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.c f14425r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f14426s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.c f14427t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(C1465B c1465b, B3.f fVar, B3.c cVar, B3.c cVar2, B3.c cVar3, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14423p = c1465b;
        this.f14424q = fVar;
        this.f14425r = cVar;
        this.f14426s = cVar2;
        this.f14427t = cVar3;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        c1 c1Var = new c1(this.f14423p, this.f14424q, this.f14425r, this.f14426s, this.f14427t, interfaceC1488d);
        c1Var.f14422o = obj;
        return c1Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14421n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f14422o;
            C1465B c1465b = this.f14423p;
            C1424f0 c1424f0 = new C1424f0(c1465b);
            b1 b1Var = new b1(interfaceC0417w, this.f14424q, this.f14425r, this.f14426s, this.f14427t, c1424f0, null);
            this.f14421n = 1;
            if (AbstractC0691c.n(c1465b, b1Var, this) == aVar) {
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
