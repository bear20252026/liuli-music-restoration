package D1;

import A1.C0010k;
import A2.HandlerC0018g;
import F1.C0167v;
import G.C0182k;
import K1.C0316w;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import c3.AbstractC0582K;
import c3.C0579H;
import e4.AbstractC0691c;
import g3.C0753a;
import h1.C0792h;
import j3.C0853D;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import m1.C1051l;
import m1.C1056q;
import m1.C1057r;
import u1.C1530q;
import v.AbstractC1557c;
import z2.B0;
import z2.B1;
import z2.C0;
import z2.C1859A;
import z2.C1901m0;
import z2.C1903n0;
import z2.C1912s0;
import z2.C1914t0;
import z2.C1916u0;
import z2.C1925z;
import z2.L0;
import z2.O0;
import z2.R0;
import z2.RunnableC1884e;
import z2.RunnableC1917v;

/* loaded from: classes.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1507n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1508o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1509p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1510q;

    public /* synthetic */ b0(Object obj, Object obj2, Object obj3, int i5) {
        this.f1507n = i5;
        this.f1508o = obj;
        this.f1509p = obj2;
        this.f1510q = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = 0;
        switch (this.f1507n) {
            case 0:
                c0 c0Var = (c0) this.f1508o;
                c0Var.getClass();
                c3.f0 h5 = ((C0579H) this.f1509p).h();
                E1.f fVar = c0Var.f1515c;
                u1.X x4 = fVar.f1928t;
                x4.getClass();
                B0.b bVar = fVar.f1925q;
                bVar.getClass();
                bVar.f341b = AbstractC0582K.k(h5);
                if (!h5.isEmpty()) {
                    bVar.f344e = (K1.A) h5.get(0);
                    K1.A a5 = (K1.A) this.f1510q;
                    a5.getClass();
                    bVar.f345f = a5;
                }
                if (((K1.A) bVar.f343d) == null) {
                    bVar.f343d = B0.b.g(x4, (AbstractC0582K) bVar.f341b, (K1.A) bVar.f344e, (u1.d0) bVar.f340a);
                }
                bVar.p(x4.p0());
                return;
            case 1:
                E1.f fVar2 = ((m0) ((E.v) this.f1508o).f1835p).f1648h;
                Pair pair = (Pair) this.f1509p;
                fVar2.u(((Integer) pair.first).intValue(), (K1.A) pair.second, (Exception) this.f1510q);
                return;
            case 2:
                E1.f fVar3 = ((m0) ((E.v) this.f1508o).f1835p).f1648h;
                Pair pair2 = (Pair) this.f1509p;
                fVar3.N(((Integer) pair2.first).intValue(), (K1.A) pair2.second, (C0316w) this.f1510q);
                return;
            case 3:
                C0167v c0167v = (C0167v) this.f1508o;
                c0167v.getClass();
                int i6 = x1.y.f16720a;
                M m2 = c0167v.f2476b.f1342a;
                m2.getClass();
                E1.f fVar4 = m2.f1392q;
                E1.a Z4 = fVar4.Z();
                fVar4.a0(Z4, 1009, new C0131p(Z4, (C1530q) this.f1509p, (C0122g) this.f1510q, 29));
                return;
            case 4:
                G1.l lVar = (G1.l) this.f1508o;
                ((G1.m) this.f1509p).u(lVar.f2758a, lVar.f2759b, (Exception) this.f1510q);
                return;
            case AbstractC1557c.f15657f /* 5 */:
                C0182k c0182k = (C0182k) this.f1508o;
                ((K1.E) this.f1509p).N(c0182k.f2630o, (K1.A) c0182k.f2631p, (C0316w) this.f1510q);
                return;
            case AbstractC1557c.f15655d /* 6 */:
                C0167v c0167v2 = (C0167v) this.f1508o;
                c0167v2.getClass();
                int i7 = x1.y.f16720a;
                M m5 = c0167v2.f2476b.f1342a;
                m5.getClass();
                E1.f fVar5 = m5.f1392q;
                E1.a Z5 = fVar5.Z();
                fVar5.a0(Z5, 1017, new C0131p(Z5, (C1530q) this.f1509p, (C0122g) this.f1510q, 26));
                return;
            case 7:
                I1.h hVar = (I1.h) this.f1508o;
                e4.l lVar2 = (e4.l) this.f1509p;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1510q;
                hVar.getClass();
                try {
                    C1057r s5 = AbstractC0691c.s(hVar.f3147n);
                    if (s5 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C1056q c1056q = (C1056q) s5.f11877a;
                    synchronized (c1056q.f11871q) {
                        c1056q.f11873s = threadPoolExecutor;
                    }
                    s5.f11877a.a(new C1051l(lVar2, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    lVar2.H(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 8:
                g3.w wVar = (g3.w) this.f1508o;
                g3.C c5 = (g3.C) this.f1509p;
                try {
                    try {
                        c5.n(((g3.o) this.f1510q).apply(AbstractC0691c.u(wVar)));
                        return;
                    } catch (Throwable th2) {
                        c5.m(th2);
                        return;
                    }
                } catch (Error e5) {
                    e = e5;
                    c5.m(e);
                    return;
                } catch (CancellationException unused) {
                    c5.cancel(false);
                    return;
                } catch (RuntimeException e6) {
                    e = e6;
                    c5.m(e);
                    return;
                } catch (ExecutionException e7) {
                    Throwable th3 = e7;
                    Throwable cause = th3.getCause();
                    if (cause != null) {
                        th3 = cause;
                    }
                    c5.m(th3);
                    return;
                }
            case AbstractC1557c.f15654c /* 9 */:
                g3.C c6 = (g3.C) this.f1508o;
                Runnable runnable = (Runnable) this.f1509p;
                Object obj = this.f1510q;
                try {
                    if (c6.f9772n instanceof C0753a) {
                        return;
                    }
                    runnable.run();
                    c6.l(obj);
                    return;
                } catch (Throwable th4) {
                    c6.m(th4);
                    return;
                }
            case AbstractC1557c.f15656e /* 10 */:
                B0 b02 = (B0) this.f1508o;
                b02.getClass();
                ((Runnable) this.f1509p).run();
                b02.f17747g.f18080e.r((C1912s0) this.f1510q);
                return;
            case 11:
                HandlerC0018g handlerC0018g = (HandlerC0018g) this.f1508o;
                B0 b03 = (B0) handlerC0018g.f220c;
                C1912s0 c1912s0 = (C1912s0) this.f1509p;
                if (b03.h(c1912s0)) {
                    b03.a((KeyEvent) this.f1510q, false);
                } else {
                    A2.k0 k0Var = c1912s0.f18230a;
                    k0Var.getClass();
                    L0 l02 = b03.f17748h;
                    l02.getClass();
                    l02.H(1, new C0(l02, 7), k0Var, true);
                }
                handlerC0018g.f219b = null;
                return;
            case 12:
                O0 o02 = (O0) this.f1508o;
                o02.getClass();
                C1903n0 c1903n0 = (C1903n0) this.f1509p;
                HashMap hashMap = c1903n0.f18133g;
                C1916u0 c1916u0 = (C1916u0) this.f1510q;
                if (!hashMap.containsKey(c1916u0)) {
                    O0 o03 = c1903n0.f18127a;
                    C1901m0 c1901m0 = new C1901m0(o03, c1916u0);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    B1 b12 = c1916u0.f18260a.f17750j;
                    o03.getClass();
                    b12.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                    x1.y.q();
                    Bundle bundle3 = new Bundle(bundle);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    C1859A c1859a = new C1859A(mainLooper);
                    x1.y.I(new Handler(mainLooper), new RunnableC1917v(c1859a, new C1925z(o03, b12, bundle3, c1901m0, mainLooper, c1859a, b12.f17769a.c() ? new C0853D(new C0010k(o03)) : null), i5));
                    hashMap.put(c1916u0, c1859a);
                    c1859a.a(new RunnableC1884e(c1903n0, c1859a, c1901m0, c1916u0, 1), c1903n0.f18131e);
                }
                c1916u0.f18260a.f17762v = new C0792h(16, o02);
                return;
            default:
                B0 b04 = (B0) this.f1508o;
                if (b04.i()) {
                    return;
                }
                ((R0) this.f1509p).a(b04.f17759s, (C1914t0) this.f1510q);
                return;
        }
    }
}
