package K1;

import A1.InterfaceC0007h;
import Q1.C0439k;
import a.AbstractC0474a;
import android.net.Uri;
import d2.C0645b;
import j2.C0849d;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class K implements N1.k {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f4366a;

    /* renamed from: b, reason: collision with root package name */
    public final A1.H f4367b;

    /* renamed from: c, reason: collision with root package name */
    public final B2.C f4368c;

    /* renamed from: d, reason: collision with root package name */
    public final Q1.q f4369d;

    /* renamed from: e, reason: collision with root package name */
    public final B2.e0 f4370e;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f4372g;

    /* renamed from: i, reason: collision with root package name */
    public long f4374i;

    /* renamed from: j, reason: collision with root package name */
    public A1.o f4375j;

    /* renamed from: k, reason: collision with root package name */
    public Q1.I f4376k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4377l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ N f4378m;

    /* renamed from: f, reason: collision with root package name */
    public final Q1.s f4371f = new Object();

    /* renamed from: h, reason: collision with root package name */
    public boolean f4373h = true;

    /* JADX WARN: Type inference failed for: r1v2, types: [Q1.s, java.lang.Object] */
    public K(N n5, Uri uri, InterfaceC0007h interfaceC0007h, B2.C c5, Q1.q qVar, B2.e0 e0Var) {
        this.f4378m = n5;
        this.f4366a = uri;
        this.f4367b = new A1.H(interfaceC0007h);
        this.f4368c = c5;
        this.f4369d = qVar;
        this.f4370e = e0Var;
        r.f4599a.getAndIncrement();
        this.f4375j = c(0L);
    }

    @Override // N1.k
    public final void a() {
        InterfaceC0007h interfaceC0007h;
        Q1.o oVar;
        int i5;
        int i6 = 0;
        while (i6 == 0 && !this.f4372g) {
            try {
                long j5 = this.f4371f.f6637a;
                A1.o c5 = c(j5);
                this.f4375j = c5;
                long g5 = this.f4367b.g(c5);
                if (this.f4372g) {
                    if (i6 != 1 && this.f4368c.L() != -1) {
                        this.f4371f.f6637a = this.f4368c.L();
                    }
                    AbstractC0474a.p(this.f4367b);
                    return;
                }
                if (g5 != -1) {
                    g5 += j5;
                    N n5 = this.f4378m;
                    n5.f4388D.post(new I(n5, 0));
                }
                long j6 = g5;
                this.f4378m.f4390F = C0645b.a(this.f4367b.f23n.d());
                A1.H h5 = this.f4367b;
                C0645b c0645b = this.f4378m.f4390F;
                if (c0645b == null || (i5 = c0645b.f9171s) == -1) {
                    interfaceC0007h = h5;
                } else {
                    interfaceC0007h = new C0311q(h5, i5, this);
                    N n6 = this.f4378m;
                    n6.getClass();
                    Q1.I y2 = n6.y(new M(0, true));
                    this.f4376k = y2;
                    y2.d(N.f4384c0);
                }
                long j7 = j5;
                this.f4368c.S(interfaceC0007h, this.f4366a, this.f4367b.f23n.d(), j5, j6, this.f4369d);
                if (this.f4378m.f4390F != null && (oVar = (Q1.o) this.f4368c.f451p) != null) {
                    Q1.o b5 = oVar.b();
                    if (b5 instanceof C0849d) {
                        ((C0849d) b5).f10369q = true;
                    }
                }
                if (this.f4373h) {
                    B2.C c6 = this.f4368c;
                    long j8 = this.f4374i;
                    Q1.o oVar2 = (Q1.o) c6.f451p;
                    oVar2.getClass();
                    oVar2.d(j7, j8);
                    this.f4373h = false;
                }
                while (true) {
                    long j9 = j7;
                    while (i6 == 0 && !this.f4372g) {
                        try {
                            this.f4370e.c();
                            B2.C c7 = this.f4368c;
                            Q1.s sVar = this.f4371f;
                            Q1.o oVar3 = (Q1.o) c7.f451p;
                            oVar3.getClass();
                            C0439k c0439k = (C0439k) c7.f452q;
                            c0439k.getClass();
                            i6 = oVar3.i(c0439k, sVar);
                            j7 = this.f4368c.L();
                            if (j7 > this.f4378m.f4419w + j9) {
                                break;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    this.f4370e.d();
                    N n7 = this.f4378m;
                    n7.f4388D.post(n7.f4387C);
                }
                if (i6 == 1) {
                    i6 = 0;
                } else if (this.f4368c.L() != -1) {
                    this.f4371f.f6637a = this.f4368c.L();
                }
                AbstractC0474a.p(this.f4367b);
            } catch (Throwable th) {
                if (i6 != 1 && this.f4368c.L() != -1) {
                    this.f4371f.f6637a = this.f4368c.L();
                }
                AbstractC0474a.p(this.f4367b);
                throw th;
            }
        }
    }

    @Override // N1.k
    public final void b() {
        this.f4372g = true;
    }

    public final A1.o c(long j5) {
        Collections.emptyMap();
        String str = this.f4378m.f4418v;
        Map map = N.f4383b0;
        Uri uri = this.f4366a;
        x1.c.k(uri, "The uri must be set.");
        return new A1.o(uri, 0L, 1, null, map, j5, -1L, str, 6, null);
    }
}
