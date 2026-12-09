package x;

import android.os.Trace;
import java.util.List;
import p3.C1314v;
import w0.InterfaceC1630Y;
import w0.a0;

/* renamed from: x.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1696Q implements InterfaceC1686G {

    /* renamed from: n, reason: collision with root package name */
    public final int f16563n;

    /* renamed from: o, reason: collision with root package name */
    public final long f16564o;

    /* renamed from: p, reason: collision with root package name */
    public final K1.S f16565p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1630Y f16566q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16567r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16568s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16569t;

    /* renamed from: u, reason: collision with root package name */
    public X.j f16570u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f16571v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ B2.C f16572w;

    public C1696Q(B2.C c5, int i5, long j5, K1.S s5) {
        this.f16572w = c5;
        this.f16563n = i5;
        this.f16564o = j5;
        this.f16565p = s5;
    }

    @Override // x.InterfaceC1686G
    public final void a() {
        this.f16571v = true;
    }

    public final boolean b(Q1.s sVar) {
        List list;
        if (!c()) {
            return false;
        }
        Object d5 = ((InterfaceC1725z) ((C1723x) this.f16572w.f450o).f16645b.a()).d(this.f16563n);
        boolean z4 = this.f16566q != null;
        K1.S s5 = this.f16565p;
        if (!z4) {
            long c5 = (d5 == null || ((m.w) s5.f4441p).b(d5) < 0) ? s5.f4439n : ((m.w) s5.f4441p).c(d5);
            long a5 = sVar.a();
            if ((!this.f16571v || a5 <= 0) && c5 >= a5) {
                return true;
            }
            long nanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                d();
                Trace.endSection();
                long nanoTime2 = System.nanoTime() - nanoTime;
                if (d5 != null) {
                    m.w wVar = (m.w) s5.f4441p;
                    int b5 = wVar.b(d5);
                    ((m.w) s5.f4441p).e(K1.S.a(s5, nanoTime2, b5 >= 0 ? wVar.f11626c[b5] : 0L), d5);
                }
                s5.f4439n = K1.S.a(s5, nanoTime2, s5.f4439n);
            } finally {
            }
        }
        if (!this.f16571v) {
            if (!this.f16569t) {
                if (sVar.a() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    this.f16570u = f();
                    this.f16569t = true;
                } finally {
                }
            }
            X.j jVar = this.f16570u;
            if (jVar != null) {
                List[] listArr = (List[]) jVar.f7732d;
                int i5 = jVar.f7729a;
                List list2 = (List) jVar.f7731c;
                if (i5 < list2.size()) {
                    if (!(!((C1696Q) jVar.f7733e).f16568s)) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request".toString());
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (jVar.f7729a < list2.size()) {
                        try {
                            if (listArr[jVar.f7729a] == null) {
                                if (sVar.a() <= 0) {
                                    return true;
                                }
                                int i6 = jVar.f7729a;
                                C1687H c1687h = (C1687H) list2.get(i6);
                                B3.c cVar = c1687h.f16538b;
                                if (cVar == null) {
                                    list = C1314v.f13647n;
                                } else {
                                    C1685F c1685f = new C1685F(c1687h);
                                    cVar.invoke(c1685f);
                                    list = c1685f.f16535a;
                                }
                                listArr[i6] = list;
                            }
                            List list3 = listArr[jVar.f7729a];
                            C3.l.c(list3);
                            while (jVar.f7730b < list3.size()) {
                                if (((C1696Q) list3.get(jVar.f7730b)).b(sVar)) {
                                    return true;
                                }
                                jVar.f7730b++;
                            }
                            jVar.f7730b = 0;
                            jVar.f7729a++;
                        } finally {
                        }
                    }
                }
            }
        }
        if (!this.f16567r) {
            long j5 = this.f16564o;
            if (!T0.a.k(j5)) {
                long c6 = (d5 == null || ((m.w) s5.f4442q).b(d5) < 0) ? s5.f4440o : ((m.w) s5.f4442q).c(d5);
                long a6 = sVar.a();
                if ((!this.f16571v || a6 <= 0) && c6 >= a6) {
                    return true;
                }
                long nanoTime3 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:measure");
                try {
                    e(j5);
                    Trace.endSection();
                    long nanoTime4 = System.nanoTime() - nanoTime3;
                    if (d5 != null) {
                        m.w wVar2 = (m.w) s5.f4442q;
                        int b6 = wVar2.b(d5);
                        ((m.w) s5.f4442q).e(K1.S.a(s5, nanoTime4, b6 >= 0 ? wVar2.f11626c[b6] : 0L), d5);
                    }
                    s5.f4440o = K1.S.a(s5, nanoTime4, s5.f4440o);
                } finally {
                }
            }
        }
        return false;
    }

    public final boolean c() {
        if (!this.f16568s) {
            int a5 = ((InterfaceC1725z) ((C1723x) this.f16572w.f450o).f16645b.a()).a();
            int i5 = this.f16563n;
            if (i5 >= 0 && i5 < a5) {
                return true;
            }
        }
        return false;
    }

    @Override // x.InterfaceC1686G
    public final void cancel() {
        if (this.f16568s) {
            return;
        }
        this.f16568s = true;
        InterfaceC1630Y interfaceC1630Y = this.f16566q;
        if (interfaceC1630Y != null) {
            interfaceC1630Y.a();
        }
        this.f16566q = null;
    }

    public final void d() {
        if (!c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()".toString());
        }
        if (this.f16566q != null) {
            throw new IllegalArgumentException("Request was already composed!".toString());
        }
        B2.C c5 = this.f16572w;
        InterfaceC1725z interfaceC1725z = (InterfaceC1725z) ((C1723x) c5.f450o).f16645b.a();
        int i5 = this.f16563n;
        Object b5 = interfaceC1725z.b(i5);
        this.f16566q = ((a0) c5.f451p).a().g(b5, ((C1723x) c5.f450o).a(b5, i5, interfaceC1725z.d(i5)));
    }

    public final void e(long j5) {
        if (!(!this.f16568s)) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()".toString());
        }
        if (!(!this.f16567r)) {
            throw new IllegalArgumentException("Request was already measured!".toString());
        }
        this.f16567r = true;
        InterfaceC1630Y interfaceC1630Y = this.f16566q;
        if (interfaceC1630Y == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()".toString());
        }
        int b5 = interfaceC1630Y.b();
        for (int i5 = 0; i5 < b5; i5++) {
            interfaceC1630Y.c(j5, i5);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.j, java.lang.Object] */
    public final X.j f() {
        InterfaceC1630Y interfaceC1630Y = this.f16566q;
        if (interfaceC1630Y == null) {
            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states".toString());
        }
        ?? obj = new Object();
        interfaceC1630Y.d(new B2.K(obj, 4));
        List list = (List) obj.f1301n;
        if (list == null) {
            return null;
        }
        ?? obj2 = new Object();
        obj2.f7733e = this;
        obj2.f7731c = list;
        obj2.f7732d = new List[list.size()];
        if (!list.isEmpty()) {
            return obj2;
        }
        throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f16563n);
        sb.append(", constraints = ");
        sb.append((Object) T0.a.l(this.f16564o));
        sb.append(", isComposed = ");
        sb.append(this.f16566q != null);
        sb.append(", isMeasured = ");
        sb.append(this.f16567r);
        sb.append(", isCanceled = ");
        sb.append(this.f16568s);
        sb.append(" }");
        return sb.toString();
    }
}
