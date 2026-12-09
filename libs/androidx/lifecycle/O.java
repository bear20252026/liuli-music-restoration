package androidx.lifecycle;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class O {

    /* renamed from: a, reason: collision with root package name */
    public final t1.c f8554a = new t1.c();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        t1.c cVar = this.f8554a;
        if (cVar != null) {
            if (cVar.f14800d) {
                t1.c.a(autoCloseable);
                return;
            }
            synchronized (cVar.f14797a) {
                autoCloseable2 = (AutoCloseable) cVar.f14798b.put(str, autoCloseable);
            }
            t1.c.a(autoCloseable2);
        }
    }

    public final void b() {
        t1.c cVar = this.f8554a;
        if (cVar != null && !cVar.f14800d) {
            cVar.f14800d = true;
            synchronized (cVar.f14797a) {
                try {
                    Iterator it = cVar.f14798b.values().iterator();
                    while (it.hasNext()) {
                        t1.c.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = cVar.f14799c.iterator();
                    while (it2.hasNext()) {
                        t1.c.a((AutoCloseable) it2.next());
                    }
                    cVar.f14799c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        t1.c cVar = this.f8554a;
        if (cVar == null) {
            return null;
        }
        synchronized (cVar.f14797a) {
            autoCloseable = (AutoCloseable) cVar.f14798b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
