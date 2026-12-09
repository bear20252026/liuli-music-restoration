package C;

import N3.AbstractC0419y;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Q extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f794n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f795o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f796p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ G.P f797q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(InterfaceC0100t0 interfaceC0100t0, G.P p4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f796p = interfaceC0100t0;
        this.f797q = p4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        Q q5 = new Q(this.f796p, this.f797q, interfaceC1488d);
        q5.f795o = obj;
        return q5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f794n;
        if (i5 == 0) {
            e3.d.a0(obj);
            P p4 = new P((C1465B) this.f795o, this.f796p, this.f797q, null);
            this.f794n = 1;
            if (AbstractC0419y.f(p4, this) == aVar) {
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
