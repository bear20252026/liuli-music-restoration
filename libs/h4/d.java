package h4;

import A2.RunnableC0025n;
import C3.l;
import d.F;
import f1.AbstractC0703a;
import h1.C0792h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: h, reason: collision with root package name */
    public static final F f9959h = new F(5);

    /* renamed from: i, reason: collision with root package name */
    public static final d f9960i;

    /* renamed from: j, reason: collision with root package name */
    public static final Logger f9961j;

    /* renamed from: a, reason: collision with root package name */
    public final C0792h f9962a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9964c;

    /* renamed from: d, reason: collision with root package name */
    public long f9965d;

    /* renamed from: b, reason: collision with root package name */
    public int f9963b = 10000;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f9966e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f9967f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final RunnableC0025n f9968g = new RunnableC0025n(2, this);

    static {
        String str = f4.b.f9562g + " TaskRunner";
        l.f(str, "name");
        f9960i = new d(new C0792h(new f4.a(str, true)));
        Logger logger = Logger.getLogger(d.class.getName());
        l.e(logger, "getLogger(TaskRunner::class.java.name)");
        f9961j = logger;
    }

    public d(C0792h c0792h) {
        this.f9962a = c0792h;
    }

    public static final void a(d dVar, a aVar) {
        dVar.getClass();
        byte[] bArr = f4.b.f9556a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(aVar.f9947a);
        try {
            long a5 = aVar.a();
            synchronized (dVar) {
                dVar.b(aVar, a5);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (dVar) {
                dVar.b(aVar, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(a aVar, long j5) {
        byte[] bArr = f4.b.f9556a;
        c cVar = aVar.f9949c;
        l.c(cVar);
        if (cVar.f9956d != aVar) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z4 = cVar.f9958f;
        cVar.f9958f = false;
        cVar.f9956d = null;
        this.f9966e.remove(cVar);
        if (j5 != -1 && !z4 && !cVar.f9955c) {
            cVar.d(aVar, j5, true);
        }
        if (!cVar.f9957e.isEmpty()) {
            this.f9967f.add(cVar);
        }
    }

    public final a c() {
        boolean z4;
        boolean z5;
        long j5;
        long j6;
        byte[] bArr = f4.b.f9556a;
        while (true) {
            ArrayList arrayList = this.f9967f;
            if (arrayList.isEmpty()) {
                return null;
            }
            C0792h c0792h = this.f9962a;
            c0792h.getClass();
            long nanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long j7 = Long.MAX_VALUE;
            a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                }
                a aVar2 = (a) ((c) it.next()).f9957e.get(0);
                long max = Math.max(0L, aVar2.f9950d - nanoTime);
                if (max > 0) {
                    j7 = Math.min(max, j7);
                } else {
                    if (aVar != null) {
                        z4 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                byte[] bArr2 = f4.b.f9556a;
                aVar.f9950d = -1L;
                c cVar = aVar.f9949c;
                l.c(cVar);
                cVar.f9957e.remove(aVar);
                arrayList.remove(cVar);
                cVar.f9956d = aVar;
                this.f9966e.add(cVar);
                if (z4 || (!this.f9964c && (!arrayList.isEmpty()))) {
                    RunnableC0025n runnableC0025n = this.f9968g;
                    l.f(runnableC0025n, "runnable");
                    ((ThreadPoolExecutor) c0792h.f9926o).execute(runnableC0025n);
                }
                return aVar;
            }
            if (this.f9964c) {
                if (j7 < this.f9965d - nanoTime) {
                    notify();
                }
                return null;
            }
            this.f9964c = true;
            this.f9965d = nanoTime + j7;
            try {
                try {
                    j5 = j7 / 1000000;
                    j6 = j7 - (1000000 * j5);
                } catch (InterruptedException unused) {
                    d();
                    z5 = false;
                }
                if (j5 <= 0) {
                    if (j7 > 0) {
                    }
                    z5 = false;
                    this.f9964c = z5;
                }
                wait(j5, (int) j6);
                z5 = false;
                this.f9964c = z5;
            } catch (Throwable th) {
                this.f9964c = false;
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.f9966e;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((c) arrayList.get(size)).b();
            }
        }
        ArrayList arrayList2 = this.f9967f;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            c cVar = (c) arrayList2.get(size2);
            cVar.b();
            if (cVar.f9957e.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
    }

    public final void e(c cVar) {
        l.f(cVar, "taskQueue");
        byte[] bArr = f4.b.f9556a;
        if (cVar.f9956d == null) {
            boolean z4 = !cVar.f9957e.isEmpty();
            ArrayList arrayList = this.f9967f;
            if (z4) {
                l.f(arrayList, "<this>");
                if (!arrayList.contains(cVar)) {
                    arrayList.add(cVar);
                }
            } else {
                arrayList.remove(cVar);
            }
        }
        boolean z5 = this.f9964c;
        C0792h c0792h = this.f9962a;
        if (z5) {
            c0792h.getClass();
            notify();
        } else {
            c0792h.getClass();
            RunnableC0025n runnableC0025n = this.f9968g;
            l.f(runnableC0025n, "runnable");
            ((ThreadPoolExecutor) c0792h.f9926o).execute(runnableC0025n);
        }
    }

    public final c f() {
        int i5;
        synchronized (this) {
            i5 = this.f9963b;
            this.f9963b = i5 + 1;
        }
        return new c(this, AbstractC0703a.g("Q", i5));
    }
}
