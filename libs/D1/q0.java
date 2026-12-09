package D1;

import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f1704a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f1705b;

    /* renamed from: c, reason: collision with root package name */
    public final x1.t f1706c;

    /* renamed from: d, reason: collision with root package name */
    public int f1707d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1708e;

    /* renamed from: f, reason: collision with root package name */
    public final Looper f1709f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1710g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1711h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1712i;

    public q0(o0 o0Var, AbstractC0120e abstractC0120e, u1.g0 g0Var, int i5, x1.t tVar, Looper looper) {
        this.f1705b = o0Var;
        this.f1704a = abstractC0120e;
        this.f1709f = looper;
        this.f1706c = tVar;
    }

    public final synchronized void a(long j5) {
        boolean z4;
        x1.c.i(this.f1710g);
        x1.c.i(this.f1709f.getThread() != Thread.currentThread());
        this.f1706c.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() + j5;
        while (true) {
            z4 = this.f1712i;
            if (z4 || j5 <= 0) {
                break;
            }
            this.f1706c.getClass();
            wait(j5);
            this.f1706c.getClass();
            j5 = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z4) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z4) {
        this.f1711h = z4 | this.f1711h;
        this.f1712i = true;
        notifyAll();
    }

    public final void c() {
        x1.c.i(!this.f1710g);
        this.f1710g = true;
        U u4 = (U) this.f1705b;
        synchronized (u4) {
            if (!u4.f1435L && u4.f1464w.getThread().isAlive()) {
                u4.f1462u.a(14, this).b();
                return;
            }
            x1.c.x("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }
}
