package R3;

import N3.InterfaceC0417w;
import Q3.InterfaceC0444e;
import java.util.concurrent.atomic.AtomicInteger;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class r extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6994n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e[] f6995o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f6996p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f6997q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ P3.k f6998r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(InterfaceC0444e[] interfaceC0444eArr, int i5, AtomicInteger atomicInteger, P3.g gVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6995o = interfaceC0444eArr;
        this.f6996p = i5;
        this.f6997q = atomicInteger;
        this.f6998r = gVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new r(this.f6995o, this.f6996p, this.f6997q, (P3.g) this.f6998r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6994n;
        AtomicInteger atomicInteger = this.f6997q;
        P3.k kVar = this.f6998r;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                InterfaceC0444e[] interfaceC0444eArr = this.f6995o;
                int i6 = this.f6996p;
                InterfaceC0444e interfaceC0444e = interfaceC0444eArr[i6];
                q qVar = new q((P3.g) kVar, i6);
                this.f6994n = 1;
                if (interfaceC0444e.a(qVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                kVar.d(null);
            }
            return o3.z.f13166a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                kVar.d(null);
            }
        }
    }
}
