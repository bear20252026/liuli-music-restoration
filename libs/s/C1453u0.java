package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1453u0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14549n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1459x0 f14550o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f14551p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1453u0(C1459x0 c1459x0, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14550o = c1459x0;
        this.f14551p = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1453u0(this.f14550o, this.f14551p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1453u0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14549n;
        if (i5 == 0) {
            e3.d.a0(obj);
            F0 f02 = this.f14550o.f14569P;
            q.n0 n0Var = q.n0.f13844o;
            C1451t0 c1451t0 = new C1451t0(this.f14551p, null);
            this.f14549n = 1;
            if (f02.e(n0Var, c1451t0, this) == aVar) {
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
