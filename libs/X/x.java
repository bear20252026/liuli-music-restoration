package X;

import B2.b0;
import C.C0093p0;
import N.C0346d;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f7788a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7790c;

    /* renamed from: g, reason: collision with root package name */
    public D1.G f7794g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7795h;

    /* renamed from: i, reason: collision with root package name */
    public w f7796i;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f7789b = new AtomicReference(null);

    /* renamed from: d, reason: collision with root package name */
    public final C0093p0 f7791d = new C0093p0(6, this);

    /* renamed from: e, reason: collision with root package name */
    public final b0 f7792e = new b0(17, this);

    /* renamed from: f, reason: collision with root package name */
    public final P.d f7793f = new P.d(new w[16]);

    /* renamed from: j, reason: collision with root package name */
    public long f7797j = -1;

    public x(B3.c cVar) {
        this.f7788a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(x xVar) {
        boolean z4;
        Set set;
        synchronized (xVar.f7793f) {
            z4 = xVar.f7790c;
        }
        if (z4) {
            return false;
        }
        boolean z5 = false;
        while (true) {
            AtomicReference atomicReference = xVar.f7789b;
            Object obj = atomicReference.get();
            Set set2 = null;
            r4 = null;
            List list = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C0346d.z("Unexpected notification");
                        throw null;
                    }
                    List list2 = (List) obj;
                    set = (Set) list2.get(0);
                    if (list2.size() == 2) {
                        list = list2.get(1);
                    } else if (list2.size() > 2) {
                        list = list2.subList(1, list2.size());
                    }
                }
                List list3 = list;
                while (!atomicReference.compareAndSet(obj, list3)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set2 = set;
            }
            if (set2 == null) {
                return z5;
            }
            synchronized (xVar.f7793f) {
                P.d dVar = xVar.f7793f;
                int i5 = dVar.f6367p;
                if (i5 > 0) {
                    Object[] objArr = dVar.f6365n;
                    int i6 = 0;
                    do {
                        z5 = ((w) objArr[i6]).b(set2) || z5;
                        i6++;
                    } while (i6 < i5);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f7793f) {
            P.d dVar = this.f7793f;
            int i5 = dVar.f6367p;
            if (i5 > 0) {
                Object[] objArr = dVar.f6365n;
                int i6 = 0;
                do {
                    w wVar = (w) objArr[i6];
                    ((m.x) wVar.f7780e.f311n).a();
                    wVar.f7781f.a();
                    ((m.x) wVar.f7786k.f311n).a();
                    wVar.f7787l.clear();
                    i6++;
                } while (i6 < i5);
            }
        }
    }

    public final void c(Object obj, B3.c cVar, B3.a aVar) {
        Object obj2;
        w wVar;
        synchronized (this.f7793f) {
            P.d dVar = this.f7793f;
            int i5 = dVar.f6367p;
            if (i5 > 0) {
                Object[] objArr = dVar.f6365n;
                int i6 = 0;
                do {
                    obj2 = objArr[i6];
                    if (((w) obj2).f7776a == cVar) {
                        break;
                    } else {
                        i6++;
                    }
                } while (i6 < i5);
            }
            obj2 = null;
            wVar = (w) obj2;
            if (wVar == null) {
                C3.l.d(cVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                C3.z.d(1, cVar);
                wVar = new w(cVar);
                dVar.b(wVar);
            }
        }
        boolean z4 = this.f7795h;
        w wVar2 = this.f7796i;
        long j5 = this.f7797j;
        if (j5 == -1 || j5 == C0346d.C()) {
            try {
                this.f7795h = false;
                this.f7796i = wVar;
                this.f7797j = C0346d.C();
                wVar.a(obj, this.f7792e, aVar);
                return;
            } finally {
                this.f7796i = wVar2;
                this.f7795h = z4;
                this.f7797j = j5;
            }
        }
        C0346d.a0("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j5 + "), currentThread={id=" + C0346d.C() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }

    public final void d() {
        C0093p0 c0093p0 = this.f7791d;
        B2.C c5 = n.f7748a;
        n.f(m.f7746q);
        synchronized (n.f7749b) {
            n.f7754g = AbstractC1306n.y0(n.f7754g, c0093p0);
        }
        this.f7794g = new D1.G(12, c0093p0);
    }
}
