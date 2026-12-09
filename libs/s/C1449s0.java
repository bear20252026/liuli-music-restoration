package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1449s0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14542n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1459x0 f14543o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f14544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1449s0(C1459x0 c1459x0, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14543o = c1459x0;
        this.f14544p = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1449s0(this.f14543o, this.f14544p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1449s0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14542n;
        if (i5 == 0) {
            e3.d.a0(obj);
            F0 f02 = this.f14543o.f14569P;
            q.n0 n0Var = q.n0.f13844o;
            C1447r0 c1447r0 = new C1447r0(this.f14544p, null);
            this.f14542n = 1;
            if (f02.e(n0Var, c1447r0, this) == aVar) {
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
