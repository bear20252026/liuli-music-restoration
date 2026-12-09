package Z;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import N3.Y;
import java.util.concurrent.atomic.AtomicReference;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class r extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f7949n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7950o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f7951p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7952q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.e f7953r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(B3.c cVar, AtomicReference atomicReference, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f7951p = cVar;
        this.f7952q = atomicReference;
        this.f7953r = eVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        r rVar = new r(this.f7951p, this.f7952q, this.f7953r, interfaceC1488d);
        rVar.f7950o = obj;
        return rVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        q qVar;
        Y y2;
        q qVar2;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f7949n;
        AtomicReference atomicReference = this.f7952q;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f7950o;
                qVar = new q(AbstractC0419y.l(interfaceC0417w.o()), this.f7951p.invoke(interfaceC0417w));
                q qVar3 = (q) atomicReference.getAndSet(qVar);
                if (qVar3 != null && (y2 = qVar3.f7947a) != null) {
                    this.f7950o = qVar;
                    this.f7949n = 1;
                    if (AbstractC0419y.e(y2, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qVar2 = (q) this.f7950o;
                    try {
                        e3.d.a0(obj);
                        while (!atomicReference.compareAndSet(qVar2, null) && atomicReference.get() == qVar2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(qVar2, null) && atomicReference.get() == qVar2) {
                        }
                        throw th;
                    }
                }
                qVar = (q) this.f7950o;
                e3.d.a0(obj);
            }
            B3.e eVar = this.f7953r;
            Object obj2 = qVar.f7948b;
            this.f7950o = qVar;
            this.f7949n = 2;
            obj = eVar.invoke(obj2, this);
            if (obj == aVar) {
                return aVar;
            }
            qVar2 = qVar;
            while (!atomicReference.compareAndSet(qVar2, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            qVar2 = qVar;
            while (!atomicReference.compareAndSet(qVar2, null)) {
            }
            throw th;
        }
    }
}
