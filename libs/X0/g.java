package X0;

import B1.s;
import g3.w;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class g implements w {

    /* renamed from: q, reason: collision with root package name */
    public static final boolean f7821q = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: r, reason: collision with root package name */
    public static final Logger f7822r = Logger.getLogger(g.class.getName());

    /* renamed from: s, reason: collision with root package name */
    public static final J2.a f7823s;

    /* renamed from: t, reason: collision with root package name */
    public static final Object f7824t;

    /* renamed from: n, reason: collision with root package name */
    public volatile Object f7825n;

    /* renamed from: o, reason: collision with root package name */
    public volatile c f7826o;

    /* renamed from: p, reason: collision with root package name */
    public volatile f f7827p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [J2.a] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    static {
        ?? r22;
        try {
            th = null;
            r22 = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "p"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "o"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "n"));
        } catch (Throwable th) {
            th = th;
            r22 = new Object();
        }
        f7823s = r22;
        if (th != null) {
            f7822r.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f7824t = new Object();
    }

    public static void c(g gVar) {
        f fVar;
        c cVar;
        c cVar2;
        c cVar3;
        do {
            fVar = gVar.f7827p;
        } while (!f7823s.H(gVar, fVar, f.f7818c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f7819a;
            if (thread != null) {
                fVar.f7819a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f7820b;
        }
        do {
            cVar2 = gVar.f7826o;
        } while (!f7823s.F(gVar, cVar2, c.f7809d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.f7812c;
            cVar.f7812c = cVar3;
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.f7812c;
            d(cVar3.f7810a, cVar3.f7811b);
            cVar3 = cVar4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            f7822r.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    public static Object e(Object obj) {
        if (obj instanceof a) {
            Throwable th = ((a) obj).f7808a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof b) {
            ((b) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f7824t) {
            return null;
        }
        return obj;
    }

    @Override // g3.w
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        c cVar = this.f7826o;
        c cVar2 = c.f7809d;
        if (cVar != cVar2) {
            c cVar3 = new c(runnable, executor);
            do {
                cVar3.f7812c = cVar;
                if (f7823s.F(this, cVar, cVar3)) {
                    return;
                } else {
                    cVar = this.f7826o;
                }
            } while (cVar != cVar2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z4 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z4 = true;
                } catch (Throwable th) {
                    if (z4) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e5) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e5.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e6) {
                sb.append("FAILURE, cause=[");
                sb.append(e6.getCause());
                sb.append("]");
                return;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z4) {
        Object obj = this.f7825n;
        if (obj != null) {
            return false;
        }
        if (!f7823s.G(this, obj, f7821q ? new a(z4, new CancellationException("Future.cancel() was called.")) : z4 ? a.f7806b : a.f7807c)) {
            return false;
        }
        c(this);
        return true;
    }

    public final void f(f fVar) {
        fVar.f7819a = null;
        while (true) {
            f fVar2 = this.f7827p;
            if (fVar2 == f.f7818c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f7820b;
                if (fVar2.f7819a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f7820b = fVar4;
                    if (fVar3.f7819a == null) {
                        break;
                    }
                } else if (!f7823s.H(this, fVar2, fVar4)) {
                    break;
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j5, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j5);
        if (!Thread.interrupted()) {
            Object obj = this.f7825n;
            if (obj != null) {
                return e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                f fVar = this.f7827p;
                f fVar2 = f.f7818c;
                if (fVar != fVar2) {
                    f fVar3 = new f();
                    do {
                        J2.a aVar = f7823s;
                        aVar.q0(fVar3, fVar);
                        if (aVar.H(this, fVar, fVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f7825n;
                                    if (obj2 != null) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    f(fVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            f(fVar3);
                        } else {
                            fVar = this.f7827p;
                        }
                    } while (fVar != fVar2);
                }
                return e(this.f7825n);
            }
            while (nanos > 0) {
                Object obj3 = this.f7825n;
                if (obj3 != null) {
                    return e(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String gVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j5 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String h5 = s.h(str, " (plus ");
                long j6 = -nanos;
                long convert = timeUnit.convert(j6, TimeUnit.NANOSECONDS);
                long nanos2 = j6 - timeUnit.toNanos(convert);
                boolean z4 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = h5 + convert + " " + lowerCase;
                    if (z4) {
                        str2 = s.h(str2, ",");
                    }
                    h5 = s.h(str2, " ");
                }
                if (z4) {
                    h5 = h5 + nanos2 + " nanoseconds ";
                }
                str = s.h(h5, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(s.h(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(s.t(str, " for ", gVar));
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7825n instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7825n != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f7825n instanceof a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e5) {
                str = "Exception thrown from implementation: " + e5.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7825n;
            if (obj2 != null) {
                return e(obj2);
            }
            f fVar = this.f7827p;
            f fVar2 = f.f7818c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    J2.a aVar = f7823s;
                    aVar.q0(fVar3, fVar);
                    if (aVar.H(this, fVar, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7825n;
                            } else {
                                f(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    fVar = this.f7827p;
                } while (fVar != fVar2);
            }
            return e(this.f7825n);
        }
        throw new InterruptedException();
    }
}
