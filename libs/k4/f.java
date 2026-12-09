package k4;

import C3.l;
import f1.AbstractC0703a;
import r4.C1392h;

/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: q, reason: collision with root package name */
    public boolean f10991q;

    @Override // k4.a, r4.H
    public final long G(C1392h c1392h, long j5) {
        l.f(c1392h, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        if (!(!this.f10977o)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f10991q) {
            return -1L;
        }
        long G4 = super.G(c1392h, j5);
        if (G4 != -1) {
            return G4;
        }
        this.f10991q = true;
        b();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f10977o) {
            return;
        }
        if (!this.f10991q) {
            b();
        }
        this.f10977o = true;
    }
}
