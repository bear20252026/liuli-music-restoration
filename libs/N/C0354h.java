package N;

import B2.C0055t;
import N3.C0403h;
import e1.AbstractC0672c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import s3.InterfaceC1488d;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;

/* renamed from: N.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0354h implements W {

    /* renamed from: n, reason: collision with root package name */
    public final B3.a f5624n;

    /* renamed from: p, reason: collision with root package name */
    public Throwable f5626p;

    /* renamed from: o, reason: collision with root package name */
    public final Object f5625o = new Object();

    /* renamed from: q, reason: collision with root package name */
    public List f5627q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public List f5628r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final C0350f f5629s = new AtomicInteger(0);

    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.concurrent.atomic.AtomicInteger, N.f] */
    public C0354h(A.b bVar) {
        this.f5624n = bVar;
    }

    @Override // N.W
    public final Object A(B3.c cVar, InterfaceC1488d interfaceC1488d) {
        B3.a aVar;
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        C0352g c0352g = new C0352g(cVar, c0403h);
        synchronized (this.f5625o) {
            Throwable th = this.f5626p;
            if (th != null) {
                c0403h.resumeWith(e3.d.J(th));
            } else {
                boolean isEmpty = this.f5627q.isEmpty();
                boolean z4 = !isEmpty;
                this.f5627q.add(c0352g);
                if (!z4) {
                    this.f5629s.set(1);
                }
                c0403h.w(new C0055t(this, 14, c0352g));
                if (isEmpty && (aVar = this.f5624n) != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th2) {
                        synchronized (this.f5625o) {
                            try {
                                if (this.f5626p == null) {
                                    this.f5626p = th2;
                                    List list = this.f5627q;
                                    int size = list.size();
                                    for (int i5 = 0; i5 < size; i5++) {
                                        ((C0352g) list.get(i5)).f5622b.resumeWith(e3.d.J(th2));
                                    }
                                    this.f5627q.clear();
                                    this.f5629s.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object s5 = c0403h.s();
        t3.a aVar2 = t3.a.f14864n;
        return s5;
    }

    public final void a(long j5) {
        Object J4;
        synchronized (this.f5625o) {
            try {
                List list = this.f5627q;
                this.f5627q = this.f5628r;
                this.f5628r = list;
                this.f5629s.set(0);
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    C0352g c0352g = (C0352g) list.get(i5);
                    c0352g.getClass();
                    try {
                        J4 = c0352g.f5621a.invoke(Long.valueOf(j5));
                    } catch (Throwable th) {
                        J4 = e3.d.J(th);
                    }
                    c0352g.f5622b.resumeWith(J4);
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // s3.InterfaceC1493i
    public final Object f(Object obj, B3.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i g(InterfaceC1493i interfaceC1493i) {
        return AbstractC0672c.x(this, interfaceC1493i);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.q(this, interfaceC1492h);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        return AbstractC0672c.w(this, interfaceC1492h);
    }
}
