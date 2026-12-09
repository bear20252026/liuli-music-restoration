package P3;

import N3.AbstractC0419y;
import N3.C0403h;
import N3.x0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class c implements x0 {

    /* renamed from: n, reason: collision with root package name */
    public Object f6455n = i.f6492p;

    /* renamed from: o, reason: collision with root package name */
    public C0403h f6456o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f6457p;

    public c(g gVar) {
        this.f6457p = gVar;
    }

    @Override // N3.x0
    public final void a(S3.r rVar, int i5) {
        C0403h c0403h = this.f6456o;
        if (c0403h != null) {
            c0403h.a(rVar, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(InterfaceC1488d interfaceC1488d) {
        o oVar;
        Object obj;
        o oVar2;
        boolean z4 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.f6455n;
        if (obj2 == i.f6492p || obj2 == i.f6488l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f6470u;
            g gVar = this.f6457p;
            o oVar3 = (o) atomicReferenceFieldUpdater.get(gVar);
            while (!gVar.z()) {
                long andIncrement = g.f6466q.getAndIncrement(gVar);
                long j5 = i.f6478b;
                long j6 = andIncrement / j5;
                int i5 = (int) (andIncrement % j5);
                if (oVar3.f7176c != j6) {
                    o s5 = gVar.s(j6, oVar3);
                    if (s5 == null) {
                        continue;
                    } else {
                        oVar = s5;
                    }
                } else {
                    oVar = oVar3;
                }
                Object J4 = gVar.J(oVar, i5, andIncrement, null);
                Q1.n nVar = i.f6489m;
                if (J4 == nVar) {
                    throw new IllegalStateException("unreachable".toString());
                }
                Q1.n nVar2 = i.f6491o;
                if (J4 == nVar2) {
                    if (andIncrement < gVar.w()) {
                        oVar.a();
                    }
                    oVar3 = oVar;
                } else {
                    if (J4 == i.f6490n) {
                        g gVar2 = this.f6457p;
                        C0403h m2 = AbstractC0419y.m(e4.l.F(interfaceC1488d));
                        try {
                            this.f6456o = m2;
                            o oVar4 = oVar;
                            Object J5 = gVar2.J(oVar, i5, andIncrement, this);
                            if (J5 == nVar) {
                                a(oVar4, i5);
                            } else {
                                B3.f fVar = null;
                                B3.c cVar = gVar2.f6475o;
                                if (J5 == nVar2) {
                                    if (andIncrement < gVar2.w()) {
                                        oVar4.a();
                                    }
                                    o oVar5 = (o) g.f6470u.get(gVar2);
                                    while (true) {
                                        if (gVar2.z()) {
                                            C0403h c0403h = this.f6456o;
                                            C3.l.c(c0403h);
                                            this.f6456o = null;
                                            this.f6455n = i.f6488l;
                                            Throwable t4 = gVar.t();
                                            if (t4 == null) {
                                                c0403h.resumeWith(Boolean.FALSE);
                                            } else {
                                                c0403h.resumeWith(e3.d.J(t4));
                                            }
                                        } else {
                                            long andIncrement2 = g.f6466q.getAndIncrement(gVar2);
                                            long j7 = i.f6478b;
                                            long j8 = andIncrement2 / j7;
                                            int i6 = (int) (andIncrement2 % j7);
                                            if (oVar5.f7176c != j8) {
                                                o s6 = gVar2.s(j8, oVar5);
                                                if (s6 != null) {
                                                    oVar2 = s6;
                                                }
                                            } else {
                                                oVar2 = oVar5;
                                            }
                                            Object J6 = gVar2.J(oVar2, i6, andIncrement2, this);
                                            if (J6 == i.f6489m) {
                                                a(oVar2, i6);
                                                break;
                                            }
                                            if (J6 == i.f6491o) {
                                                if (andIncrement2 < gVar2.w()) {
                                                    oVar2.a();
                                                }
                                                oVar5 = oVar2;
                                            } else {
                                                if (J6 == i.f6490n) {
                                                    throw new IllegalStateException("unexpected".toString());
                                                }
                                                oVar2.a();
                                                this.f6455n = J6;
                                                this.f6456o = null;
                                                obj = Boolean.TRUE;
                                                if (cVar != null) {
                                                    fVar = new b(cVar, objArr2 == true ? 1 : 0, J6);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    oVar4.a();
                                    this.f6455n = J5;
                                    this.f6456o = null;
                                    obj = Boolean.TRUE;
                                    if (cVar != null) {
                                        fVar = new b(cVar, objArr == true ? 1 : 0, J5);
                                    }
                                }
                                m2.k(obj, fVar);
                            }
                            Object s7 = m2.s();
                            t3.a aVar = t3.a.f14864n;
                            return s7;
                        } catch (Throwable th) {
                            m2.B();
                            throw th;
                        }
                    }
                    oVar.a();
                    this.f6455n = J4;
                }
            }
            this.f6455n = i.f6488l;
            Throwable t5 = gVar.t();
            if (t5 != null) {
                int i7 = S3.s.f7177a;
                throw t5;
            }
            return Boolean.valueOf(z4);
        }
        z4 = true;
        return Boolean.valueOf(z4);
    }

    public final Object c() {
        Object obj = this.f6455n;
        Q1.n nVar = i.f6492p;
        if (obj == nVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.f6455n = nVar;
        if (obj != i.f6488l) {
            return obj;
        }
        Throwable u4 = this.f6457p.u();
        int i5 = S3.s.f7177a;
        throw u4;
    }
}
