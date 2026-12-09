package N2;

import K3.m;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class d implements Closeable {

    /* renamed from: n, reason: collision with root package name */
    public final c f5990n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5991o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f5992p;

    public d(g gVar, c cVar) {
        this.f5992p = gVar;
        this.f5990n = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f5991o) {
            return;
        }
        this.f5991o = true;
        g gVar = this.f5992p;
        synchronized (gVar) {
            c cVar = this.f5990n;
            int i5 = cVar.f5988h - 1;
            cVar.f5988h = i5;
            if (i5 == 0 && cVar.f5986f) {
                m mVar = g.f5995D;
                gVar.A(cVar);
            }
        }
    }
}
