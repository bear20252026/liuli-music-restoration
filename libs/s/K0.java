package s;

import N3.InterfaceC0417w;
import f0.C0699c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class K0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14300n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.f f14301o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14302p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ s0.q f14303q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(B3.f fVar, C1424f0 c1424f0, s0.q qVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14301o = fVar;
        this.f14302p = c1424f0;
        this.f14303q = qVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new K0(this.f14301o, this.f14302p, this.f14303q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((K0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14300n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0699c c0699c = new C0699c(this.f14303q.f14640c);
            this.f14300n = 1;
            if (this.f14301o.c(this.f14302p, c0699c, this) == aVar) {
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
