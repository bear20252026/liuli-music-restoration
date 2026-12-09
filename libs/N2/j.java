package N2;

import N3.AbstractC0413s;
import r4.n;
import r4.y;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final n f6015a;

    /* renamed from: b, reason: collision with root package name */
    public final g f6016b;

    public j(long j5, AbstractC0413s abstractC0413s, n nVar, y yVar) {
        this.f6015a = nVar;
        this.f6016b = new g(j5, abstractC0413s, nVar, yVar);
    }

    public final void a() {
        g gVar = this.f6016b;
        synchronized (gVar) {
            try {
                gVar.i();
                for (c cVar : (c[]) gVar.f6004s.values().toArray(new c[0])) {
                    gVar.A(cVar);
                }
                gVar.f5996A = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
