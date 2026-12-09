package A2;

import android.os.Messenger;
import android.view.MotionEvent;
import h1.C0792h;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import m.C1000e;
import z0.C1842s;

/* renamed from: A2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0025n implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f259n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f260o;

    public /* synthetic */ RunnableC0025n(int i5, Object obj) {
        this.f259n = i5;
        this.f260o = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h4.a c5;
        long j5;
        switch (this.f259n) {
            case 0:
                C0026o c0026o = (C0026o) this.f260o;
                C1000e c1000e = c0026o.f267g.f143r;
                C0032v c0032v = c0026o.f265e;
                c0032v.getClass();
                c1000e.remove(((Messenger) c0032v.f311n).getBinder());
                return;
            case 1:
                K1.N n5 = (K1.N) ((N1.l) this.f260o);
                for (K1.W w4 : n5.f4391G) {
                    w4.m(true);
                    G1.i iVar = w4.f4461h;
                    if (iVar != null) {
                        iVar.c(w4.f4458e);
                        w4.f4461h = null;
                        w4.f4460g = null;
                    }
                }
                B2.C c6 = n5.f4422z;
                Q1.o oVar = (Q1.o) c6.f451p;
                if (oVar != null) {
                    oVar.a();
                    c6.f451p = null;
                }
                c6.f452q = null;
                return;
            case 2:
                break;
            default:
                C1842s c1842s = (C1842s) this.f260o;
                c1842s.removeCallbacks(this);
                MotionEvent motionEvent = c1842s.f17697z0;
                if (motionEvent != null) {
                    boolean z4 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z4) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i5 = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i5 = 2;
                    }
                    C1842s c1842s2 = (C1842s) this.f260o;
                    c1842s2.I(motionEvent, i5, c1842s2.A0, false);
                    return;
                }
                return;
        }
        while (true) {
            h4.d dVar = (h4.d) this.f260o;
            synchronized (dVar) {
                c5 = dVar.c();
            }
            if (c5 == null) {
                return;
            }
            h4.c cVar = c5.f9949c;
            C3.l.c(cVar);
            h4.d dVar2 = (h4.d) this.f260o;
            boolean isLoggable = h4.d.f9961j.isLoggable(Level.FINE);
            if (isLoggable) {
                cVar.f9953a.f9962a.getClass();
                j5 = System.nanoTime();
                e3.g.o(c5, cVar, "starting");
            } else {
                j5 = -1;
            }
            try {
                h4.d.a(dVar2, c5);
                if (isLoggable) {
                    cVar.f9953a.f9962a.getClass();
                    e3.g.o(c5, cVar, "finished run in ".concat(e3.g.z(System.nanoTime() - j5)));
                }
            } catch (Throwable th) {
                try {
                    C0792h c0792h = dVar2.f9962a;
                    c0792h.getClass();
                    ((ThreadPoolExecutor) c0792h.f9926o).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (isLoggable) {
                        cVar.f9953a.f9962a.getClass();
                        e3.g.o(c5, cVar, "failed a run in ".concat(e3.g.z(System.nanoTime() - j5)));
                    }
                    throw th2;
                }
            }
        }
    }
}
