package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1444p0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14525n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14526o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f14527p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ F0 f14528q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1444p0(C1410O c1410o, F0 f02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14527p = c1410o;
        this.f14528q = f02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1444p0 c1444p0 = new C1444p0((C1410O) this.f14527p, this.f14528q, interfaceC1488d);
        c1444p0.f14526o = obj;
        return c1444p0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1444p0) create((C0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14525n;
        if (i5 == 0) {
            e3.d.a0(obj);
            q.r rVar = new q.r((C0) this.f14526o, 7, this.f14528q);
            this.f14525n = 1;
            if (this.f14527p.invoke(rVar, this) == aVar) {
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
