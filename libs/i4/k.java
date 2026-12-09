package i4;

import B1.s;
import e4.C0689a;
import i0.C0809b;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import m4.n;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public long f10207a;

    /* renamed from: b, reason: collision with root package name */
    public int f10208b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10209c;

    /* renamed from: d, reason: collision with root package name */
    public Object f10210d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f10211e;

    public k(h4.d dVar, TimeUnit timeUnit) {
        C3.l.f(dVar, "taskRunner");
        this.f10208b = 5;
        this.f10207a = timeUnit.toNanos(5L);
        this.f10209c = dVar.f();
        this.f10210d = new h4.b(this, s.l(new StringBuilder(), f4.b.f9562g, " ConnectionPool"));
        this.f10211e = new ConcurrentLinkedQueue();
    }

    public boolean a(C0689a c0689a, h hVar, ArrayList arrayList, boolean z4) {
        C3.l.f(c0689a, "address");
        C3.l.f(hVar, "call");
        Iterator it = ((ConcurrentLinkedQueue) this.f10211e).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            j jVar = (j) it.next();
            C3.l.e(jVar, "connection");
            synchronized (jVar) {
                if (z4) {
                    if (!(jVar.f10196g != null)) {
                        continue;
                    }
                }
                if (jVar.h(c0689a, arrayList)) {
                    hVar.b(jVar);
                    return true;
                }
            }
        }
    }

    public int b(j jVar, long j5) {
        byte[] bArr = f4.b.f9556a;
        ArrayList arrayList = jVar.f10205p;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i5);
            if (reference.get() != null) {
                i5++;
            } else {
                String str = "A connection to " + jVar.f10191b.f9335a.f9352h + " was leaked. Did you forget to close a response body?";
                n nVar = n.f12702a;
                n.f12702a.j(((f) reference).f10170a, str);
                arrayList.remove(i5);
                jVar.f10199j = true;
                if (arrayList.isEmpty()) {
                    jVar.f10206q = j5 - this.f10207a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public k() {
        this.f10207a = 0L;
        this.f10208b = 0;
        this.f10211e = new C0809b();
    }
}
