package N1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class j extends Handler implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final int f5946n;

    /* renamed from: o, reason: collision with root package name */
    public final k f5947o;

    /* renamed from: p, reason: collision with root package name */
    public h f5948p;

    /* renamed from: q, reason: collision with root package name */
    public IOException f5949q;

    /* renamed from: r, reason: collision with root package name */
    public int f5950r;

    /* renamed from: s, reason: collision with root package name */
    public Thread f5951s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5952t;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f5953u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ n f5954v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, Looper looper, k kVar, h hVar, int i5, long j5) {
        super(looper);
        this.f5954v = nVar;
        this.f5947o = kVar;
        this.f5948p = hVar;
        this.f5946n = i5;
    }

    public final void a(boolean z4) {
        this.f5953u = z4;
        this.f5949q = null;
        if (hasMessages(1)) {
            this.f5952t = true;
            removeMessages(1);
            if (!z4) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f5952t = true;
                    this.f5947o.b();
                    Thread thread = this.f5951s;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z4) {
            this.f5954v.f5958b = null;
            SystemClock.elapsedRealtime();
            h hVar = this.f5948p;
            hVar.getClass();
            hVar.b(this.f5947o, true);
            this.f5948p = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f5953u) {
            return;
        }
        int i5 = message.what;
        if (i5 == 1) {
            this.f5949q = null;
            n nVar = this.f5954v;
            ExecutorService executorService = nVar.f5957a;
            j jVar = nVar.f5958b;
            jVar.getClass();
            executorService.execute(jVar);
            return;
        }
        if (i5 == 4) {
            throw ((Error) message.obj);
        }
        this.f5954v.f5958b = null;
        SystemClock.elapsedRealtime();
        h hVar = this.f5948p;
        hVar.getClass();
        if (this.f5952t) {
            hVar.b(this.f5947o, false);
            return;
        }
        int i6 = message.what;
        if (i6 == 2) {
            try {
                hVar.q(this.f5947o);
                return;
            } catch (RuntimeException e5) {
                x1.c.o("LoadTask", "Unexpected exception handling load completed", e5);
                this.f5954v.f5959c = new m(e5);
                return;
            }
        }
        if (i6 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f5949q = iOException;
        int i7 = this.f5950r + 1;
        this.f5950r = i7;
        i a5 = hVar.a(this.f5947o, iOException, i7);
        int i8 = a5.f5944a;
        if (i8 == 3) {
            this.f5954v.f5959c = this.f5949q;
            return;
        }
        if (i8 != 2) {
            if (i8 == 1) {
                this.f5950r = 1;
            }
            long j5 = a5.f5945b;
            if (j5 == -9223372036854775807L) {
                j5 = Math.min((this.f5950r - 1) * 1000, 5000);
            }
            n nVar2 = this.f5954v;
            x1.c.i(nVar2.f5958b == null);
            nVar2.f5958b = this;
            if (j5 > 0) {
                sendEmptyMessageDelayed(1, j5);
            } else {
                this.f5949q = null;
                nVar2.f5957a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4;
        try {
            synchronized (this) {
                z4 = !this.f5952t;
                this.f5951s = Thread.currentThread();
            }
            if (z4) {
                Trace.beginSection("load:".concat(this.f5947o.getClass().getSimpleName()));
                try {
                    this.f5947o.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f5951s = null;
                Thread.interrupted();
            }
            if (this.f5953u) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e5) {
            if (this.f5953u) {
                return;
            }
            obtainMessage(3, e5).sendToTarget();
        } catch (OutOfMemoryError e6) {
            if (this.f5953u) {
                return;
            }
            x1.c.o("LoadTask", "OutOfMemory error loading stream", e6);
            obtainMessage(3, new m(e6)).sendToTarget();
        } catch (Error e7) {
            if (!this.f5953u) {
                x1.c.o("LoadTask", "Unexpected error loading stream", e7);
                obtainMessage(4, e7).sendToTarget();
            }
            throw e7;
        } catch (Exception e8) {
            if (this.f5953u) {
                return;
            }
            x1.c.o("LoadTask", "Unexpected exception loading stream", e8);
            obtainMessage(3, new m(e8)).sendToTarget();
        }
    }
}
