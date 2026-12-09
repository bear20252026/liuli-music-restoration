package j3;

import D1.M;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import Q3.T;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class u extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10470n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10471o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f10472p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ x f10473q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f10474r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(long j5, x xVar, boolean z4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10472p = j5;
        this.f10473q = xVar;
        this.f10474r = z4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        u uVar = new u(this.f10472p, this.f10473q, this.f10474r, interfaceC1488d);
        uVar.f10471o = obj;
        return uVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0417w interfaceC0417w;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10470n;
        if (i5 == 0) {
            e3.d.a0(obj);
            interfaceC0417w = (InterfaceC0417w) this.f10471o;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0417w = (InterfaceC0417w) this.f10471o;
            e3.d.a0(obj);
        }
        do {
            boolean p4 = AbstractC0419y.p(interfaceC0417w);
            x xVar = this.f10473q;
            if (p4) {
                long currentTimeMillis = this.f10472p - System.currentTimeMillis();
                if (currentTimeMillis > 0) {
                    T t4 = xVar.f10512x;
                    Long l5 = new Long(currentTimeMillis);
                    t4.getClass();
                    t4.m(null, l5);
                    this.f10471o = interfaceC0417w;
                    this.f10470n = 1;
                }
            }
            T t5 = xVar.f10512x;
            Long l6 = new Long(0L);
            t5.getClass();
            t5.m(null, l6);
            if (this.f10474r) {
                C0850A c0850a = xVar.f10490b;
                if (c0850a.f10389f.O()) {
                    Boolean bool = Boolean.TRUE;
                    T t6 = xVar.f10514z;
                    t6.getClass();
                    t6.m(null, bool);
                    M m2 = c0850a.f10389f;
                    m2.y1();
                    if (!m2.I) {
                        m2.I = true;
                        x1.v vVar = m2.f1385j.f1462u;
                        vVar.getClass();
                        x1.u b5 = x1.v.b();
                        b5.f16713a = vVar.f16715a.obtainMessage(23, 1, 0);
                        b5.b();
                    }
                    return o3.z.f13166a;
                }
            }
            xVar.g();
            xVar.e();
            return o3.z.f13166a;
        } while (AbstractC0419y.g(1000L, this) != aVar);
        return aVar;
    }
}
