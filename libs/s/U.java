package s;

import K.C1;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class U extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14362n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14363o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f14364p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ X f14365q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(C1410O c1410o, X x4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14364p = c1410o;
        this.f14365q = x4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        U u4 = new U((C1410O) this.f14364p, this.f14365q, interfaceC1488d);
        u4.f14363o = obj;
        return u4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((C1) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14362n;
        if (i5 == 0) {
            e3.d.a0(obj);
            q.r rVar = new q.r((C1) this.f14363o, 6, this.f14365q);
            this.f14362n = 1;
            if (this.f14364p.invoke(rVar, this) == aVar) {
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
