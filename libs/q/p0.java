package q;

import N3.C0414t;
import N3.InterfaceC0417w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import s3.InterfaceC1488d;
import s3.InterfaceC1491g;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class p0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public V3.a f13859n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13860o;

    /* renamed from: p, reason: collision with root package name */
    public Object f13861p;

    /* renamed from: q, reason: collision with root package name */
    public q0 f13862q;

    /* renamed from: r, reason: collision with root package name */
    public int f13863r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f13864s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n0 f13865t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ q0 f13866u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.e f13867v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f13868w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(n0 n0Var, q0 q0Var, B3.e eVar, Object obj, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13865t = n0Var;
        this.f13866u = q0Var;
        this.f13867v = eVar;
        this.f13868w = obj;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        p0 p0Var = new p0(this.f13865t, this.f13866u, this.f13867v, this.f13868w, interfaceC1488d);
        p0Var.f13864s = obj;
        return p0Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        q0 q0Var;
        Object obj2;
        o0 o0Var;
        V3.a aVar;
        B3.e eVar;
        o0 o0Var2;
        q0 q0Var2;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        t3.a aVar2 = t3.a.f14864n;
        ?? r12 = this.f13863r;
        try {
            try {
                if (r12 == 0) {
                    e3.d.a0(obj);
                    InterfaceC1491g i5 = ((InterfaceC0417w) this.f13864s).o().i(C0414t.f6098o);
                    C3.l.c(i5);
                    o0 o0Var3 = new o0(this.f13865t, (N3.Y) i5);
                    while (true) {
                        q0Var = this.f13866u;
                        AtomicReference atomicReference3 = q0Var.f13875a;
                        o0 o0Var4 = (o0) atomicReference3.get();
                        if (o0Var4 != null && o0Var3.f13853a.compareTo(o0Var4.f13853a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        while (!atomicReference3.compareAndSet(o0Var4, o0Var3)) {
                            if (atomicReference3.get() != o0Var4) {
                                break;
                            }
                        }
                        if (o0Var4 != null) {
                            o0Var4.f13854b.c(new N.U("Mutation interrupted", 3));
                        }
                        this.f13864s = o0Var3;
                        V3.c cVar = q0Var.f13876b;
                        this.f13859n = cVar;
                        B3.e eVar2 = this.f13867v;
                        this.f13860o = eVar2;
                        Object obj3 = this.f13868w;
                        this.f13861p = obj3;
                        this.f13862q = q0Var;
                        this.f13863r = 1;
                        if (cVar.d(null, this) == aVar2) {
                            return aVar2;
                        }
                        obj2 = obj3;
                        o0Var = o0Var3;
                        aVar = cVar;
                        eVar = eVar2;
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q0Var2 = (q0) this.f13860o;
                        aVar = this.f13859n;
                        o0Var2 = (o0) this.f13864s;
                        try {
                            e3.d.a0(obj);
                            atomicReference2 = q0Var2.f13875a;
                            while (!atomicReference2.compareAndSet(o0Var2, null) && atomicReference2.get() == o0Var2) {
                            }
                            ((V3.c) aVar).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = q0Var2.f13875a;
                            while (!atomicReference.compareAndSet(o0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    q0 q0Var3 = this.f13862q;
                    obj2 = this.f13861p;
                    eVar = (B3.e) this.f13860o;
                    V3.a aVar3 = this.f13859n;
                    o0Var = (o0) this.f13864s;
                    e3.d.a0(obj);
                    q0Var = q0Var3;
                    aVar = aVar3;
                }
                this.f13864s = o0Var;
                this.f13859n = aVar;
                this.f13860o = q0Var;
                this.f13861p = null;
                this.f13862q = null;
                this.f13863r = 2;
                Object invoke = eVar.invoke(obj2, this);
                if (invoke == aVar2) {
                    return aVar2;
                }
                q0Var2 = q0Var;
                obj = invoke;
                o0Var2 = o0Var;
                atomicReference2 = q0Var2.f13875a;
                while (!atomicReference2.compareAndSet(o0Var2, null)) {
                }
                ((V3.c) aVar).f(null);
                return obj;
            } catch (Throwable th3) {
                o0Var2 = o0Var;
                q0Var2 = q0Var;
                th = th3;
                atomicReference = q0Var2.f13875a;
                while (!atomicReference.compareAndSet(o0Var2, null) && atomicReference.get() == o0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((V3.c) r12).f(null);
            throw th4;
        }
    }
}
