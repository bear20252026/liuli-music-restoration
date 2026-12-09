package g3;

import f.C0696a;
import h3.AbstractC0807a;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class n extends AbstractC0807a implements w {

    /* renamed from: q, reason: collision with root package name */
    public static final boolean f9768q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0696a f9769r;

    /* renamed from: s, reason: collision with root package name */
    public static final e3.g f9770s;

    /* renamed from: t, reason: collision with root package name */
    public static final Object f9771t;

    /* renamed from: n, reason: collision with root package name */
    public volatile Object f9772n;

    /* renamed from: o, reason: collision with root package name */
    public volatile C0756d f9773o;

    /* renamed from: p, reason: collision with root package name */
    public volatile m f9774p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [e3.g] */
    static {
        boolean z4;
        ?? c0757e;
        try {
            z4 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z4 = false;
        }
        f9768q = z4;
        f9769r = new C0696a(n.class);
        Throwable th = null;
        try {
            c0757e = new Object();
            e = null;
        } catch (Error | Exception e5) {
            e = e5;
            try {
                c0757e = new C0757e(AtomicReferenceFieldUpdater.newUpdater(m.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(m.class, m.class, "b"), AtomicReferenceFieldUpdater.newUpdater(n.class, m.class, "p"), AtomicReferenceFieldUpdater.newUpdater(n.class, C0756d.class, "o"), AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "n"));
            } catch (Error | Exception e6) {
                th = e6;
                c0757e = new Object();
            }
        }
        f9770s = c0757e;
        if (th != null) {
            C0696a c0696a = f9769r;
            Logger a5 = c0696a.a();
            Level level = Level.SEVERE;
            a5.log(level, "UnsafeAtomicHelper is broken!", e);
            c0696a.a().log(level, "SafeAtomicHelper is broken!", th);
        }
        f9771t = new Object();
    }

    public static void e(n nVar, boolean z4) {
        C0756d c0756d = null;
        while (true) {
            nVar.getClass();
            for (m B4 = f9770s.B(nVar); B4 != null; B4 = B4.f9767b) {
                Thread thread = B4.f9766a;
                if (thread != null) {
                    B4.f9766a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z4) {
                z4 = false;
            }
            nVar.c();
            C0756d c0756d2 = c0756d;
            C0756d A4 = f9770s.A(nVar);
            C0756d c0756d3 = c0756d2;
            while (A4 != null) {
                C0756d c0756d4 = A4.f9751c;
                A4.f9751c = c0756d3;
                c0756d3 = A4;
                A4 = c0756d4;
            }
            while (c0756d3 != null) {
                c0756d = c0756d3.f9751c;
                Runnable runnable = c0756d3.f9749a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    nVar = fVar.f9757n;
                    if (nVar.f9772n == fVar) {
                        if (f9770s.r(nVar, fVar, h(fVar.f9758o))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0756d3.f9750b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                c0756d3 = c0756d;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e5) {
            f9769r.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    public static Object g(Object obj) {
        if (obj instanceof C0753a) {
            Throwable th = ((C0753a) obj).f9745b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0755c) {
            throw new ExecutionException(((C0755c) obj).f9747a);
        }
        if (obj == f9771t) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object h(g3.w r6) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.n.h(g3.w):java.lang.Object");
    }

    public static Object i(Future future) {
        Object obj;
        boolean z4 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // g3.w
    public void a(Runnable runnable, Executor executor) {
        C0756d c0756d;
        C0756d c0756d2;
        m4.l.m(executor, "Executor was null.");
        if (!isDone() && (c0756d = this.f9773o) != (c0756d2 = C0756d.f9748d)) {
            C0756d c0756d3 = new C0756d(runnable, executor);
            do {
                c0756d3.f9751c = c0756d;
                if (f9770s.q(this, c0756d, c0756d3)) {
                    return;
                } else {
                    c0756d = this.f9773o;
                }
            } while (c0756d != c0756d2);
        }
        f(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object i5 = i(this);
            sb.append("SUCCESS, result=[");
            d(sb, i5);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e5) {
            sb.append("FAILURE, cause=[");
            sb.append(e5.getCause());
            sb.append("]");
        } catch (Exception e6) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e6.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z4) {
        C0753a c0753a;
        Object obj = this.f9772n;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (f9768q) {
            c0753a = new C0753a(z4, new CancellationException("Future.cancel() was called."));
        } else {
            c0753a = z4 ? C0753a.f9742c : C0753a.f9743d;
            Objects.requireNonNull(c0753a);
        }
        n nVar = this;
        boolean z5 = false;
        while (true) {
            if (f9770s.r(nVar, obj, c0753a)) {
                e(nVar, z4);
                if (!(obj instanceof f)) {
                    return true;
                }
                w wVar = ((f) obj).f9758o;
                if (!(wVar instanceof h)) {
                    wVar.cancel(z4);
                    return true;
                }
                nVar = (n) wVar;
                obj = nVar.f9772n;
                if (!(obj == null) && !(obj instanceof f)) {
                    return true;
                }
                z5 = true;
            } else {
                obj = nVar.f9772n;
                if (!(obj instanceof f)) {
                    return z5;
                }
            }
        }
    }

    public final void d(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b4 -> B:33:0x007d). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.n.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public boolean isCancelled() {
        return this.f9772n instanceof C0753a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof f)) & (this.f9772n != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void k(m mVar) {
        mVar.f9766a = null;
        while (true) {
            m mVar2 = this.f9774p;
            if (mVar2 == m.f9765c) {
                return;
            }
            m mVar3 = null;
            while (mVar2 != null) {
                m mVar4 = mVar2.f9767b;
                if (mVar2.f9766a != null) {
                    mVar3 = mVar2;
                } else if (mVar3 != null) {
                    mVar3.f9767b = mVar4;
                    if (mVar3.f9766a == null) {
                        break;
                    }
                } else if (!f9770s.s(this, mVar2, mVar4)) {
                    break;
                }
                mVar2 = mVar4;
            }
            return;
        }
    }

    public boolean l(Object obj) {
        if (obj == null) {
            obj = f9771t;
        }
        if (!f9770s.r(this, null, obj)) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean m(Throwable th) {
        if (!f9770s.r(this, null, new C0755c(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x009d, code lost:
    
        if (r3.isEmpty() != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto Ld1
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.b(r0)
            goto Ld1
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.f9772n
            boolean r4 = r3 instanceof g3.f
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L93
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            g3.f r3 = (g3.f) r3
            g3.w r3 = r3.f9758o
            if (r3 != r6) goto L81
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L7d:
            r3 = move-exception
            goto L85
        L7f:
            r3 = move-exception
            goto L85
        L81:
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L85:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L8f:
            r0.append(r2)
            goto Lc1
        L93:
            java.lang.String r3 = r6.j()     // Catch: java.lang.StackOverflowError -> La1 java.lang.Exception -> La3
            if (r3 == 0) goto L9f
            boolean r4 = r3.isEmpty()     // Catch: java.lang.StackOverflowError -> La1 java.lang.Exception -> La3
            if (r4 == 0) goto Lb4
        L9f:
            r3 = 0
            goto Lb4
        La1:
            r3 = move-exception
            goto La4
        La3:
            r3 = move-exception
        La4:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
        Lb4:
            if (r3 == 0) goto Lc1
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        Lc1:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Ld1
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.b(r0)
        Ld1:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.n.toString():java.lang.String");
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f9772n;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return g(obj2);
            }
            m mVar = this.f9774p;
            m mVar2 = m.f9765c;
            if (mVar != mVar2) {
                m mVar3 = new m();
                do {
                    e3.g gVar = f9770s;
                    gVar.G(mVar3, mVar);
                    if (gVar.s(this, mVar, mVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f9772n;
                            } else {
                                k(mVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return g(obj);
                    }
                    mVar = this.f9774p;
                } while (mVar != mVar2);
            }
            Object obj3 = this.f9772n;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
