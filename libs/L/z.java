package L;

import N3.C0414t;
import N3.InterfaceC0417w;
import N3.Y;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import q.n0;
import s3.InterfaceC1488d;
import s3.InterfaceC1491g;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class z extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public V3.a f4853n;

    /* renamed from: o, reason: collision with root package name */
    public Object f4854o;

    /* renamed from: p, reason: collision with root package name */
    public A f4855p;

    /* renamed from: q, reason: collision with root package name */
    public int f4856q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f4857r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ n0 f4858s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ A f4859t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f4860u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(n0 n0Var, A a5, B3.c cVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4858s = n0Var;
        this.f4859t = a5;
        this.f4860u = cVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        z zVar = new z(this.f4858s, this.f4859t, this.f4860u, interfaceC1488d);
        zVar.f4857r = obj;
        return zVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [V3.a] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        A a5;
        B3.c cVar;
        y yVar;
        V3.c cVar2;
        V3.a aVar;
        y yVar2;
        A a6;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        t3.a aVar2 = t3.a.f14864n;
        ?? r12 = this.f4856q;
        try {
            try {
                if (r12 == 0) {
                    e3.d.a0(obj);
                    InterfaceC1491g i5 = ((InterfaceC0417w) this.f4857r).o().i(C0414t.f6098o);
                    C3.l.c(i5);
                    y yVar3 = new y(this.f4858s, (Y) i5);
                    while (true) {
                        a5 = this.f4859t;
                        AtomicReference atomicReference3 = a5.f4699a;
                        y yVar4 = (y) atomicReference3.get();
                        if (yVar4 != null && yVar3.f4851a.compareTo(yVar4.f4851a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        while (!atomicReference3.compareAndSet(yVar4, yVar3)) {
                            if (atomicReference3.get() != yVar4) {
                                break;
                            }
                        }
                        if (yVar4 != null) {
                            yVar4.f4852b.c(null);
                        }
                        this.f4857r = yVar3;
                        V3.c cVar3 = a5.f4700b;
                        this.f4853n = cVar3;
                        B3.c cVar4 = this.f4860u;
                        this.f4854o = cVar4;
                        this.f4855p = a5;
                        this.f4856q = 1;
                        if (cVar3.d(null, this) == aVar2) {
                            return aVar2;
                        }
                        cVar = cVar4;
                        yVar = yVar3;
                        cVar2 = cVar3;
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a6 = (A) this.f4854o;
                        aVar = this.f4853n;
                        yVar2 = (y) this.f4857r;
                        try {
                            e3.d.a0(obj);
                            atomicReference2 = a6.f4699a;
                            while (!atomicReference2.compareAndSet(yVar2, null) && atomicReference2.get() == yVar2) {
                            }
                            ((V3.c) aVar).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = a6.f4699a;
                            while (!atomicReference.compareAndSet(yVar2, null)) {
                            }
                            throw th;
                        }
                    }
                    A a7 = this.f4855p;
                    cVar = (B3.c) this.f4854o;
                    ?? r5 = this.f4853n;
                    yVar = (y) this.f4857r;
                    e3.d.a0(obj);
                    a5 = a7;
                    cVar2 = r5;
                }
                this.f4857r = yVar;
                this.f4853n = aVar;
                this.f4854o = a5;
                this.f4855p = null;
                this.f4856q = 2;
                Object invoke = cVar.invoke(this);
                if (invoke == aVar2) {
                    return aVar2;
                }
                a6 = a5;
                obj = invoke;
                yVar2 = yVar;
                atomicReference2 = a6.f4699a;
                while (!atomicReference2.compareAndSet(yVar2, null)) {
                }
                ((V3.c) aVar).f(null);
                return obj;
            } catch (Throwable th3) {
                yVar2 = yVar;
                a6 = a5;
                th = th3;
                atomicReference = a6.f4699a;
                while (!atomicReference.compareAndSet(yVar2, null) && atomicReference.get() == yVar2) {
                }
                throw th;
            }
            aVar = cVar2;
        } catch (Throwable th4) {
            ((V3.c) r12).f(null);
            throw th4;
        }
    }
}
