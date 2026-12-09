package r4;

import f1.AbstractC0703a;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: r4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1388d implements H {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f14140n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final Object f14141o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f14142p;

    public C1388d(InputStream inputStream, J j5) {
        C3.l.f(inputStream, "input");
        this.f14141o = inputStream;
        this.f14142p = j5;
    }

    @Override // r4.H
    public final long G(C1392h c1392h, long j5) {
        switch (this.f14140n) {
            case 0:
                C3.l.f(c1392h, "sink");
                H h5 = (H) this.f14142p;
                C1389e c1389e = (C1389e) this.f14141o;
                c1389e.h();
                try {
                    long G4 = h5.G(c1392h, j5);
                    if (c1389e.i()) {
                        throw c1389e.j(null);
                    }
                    return G4;
                } catch (IOException e5) {
                    if (c1389e.i()) {
                        throw c1389e.j(e5);
                    }
                    throw e5;
                } finally {
                    c1389e.i();
                }
            default:
                C3.l.f(c1392h, "sink");
                if (j5 == 0) {
                    return 0L;
                }
                if (j5 < 0) {
                    throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
                }
                try {
                    ((J) this.f14142p).f();
                    C C4 = c1392h.C(1);
                    int read = ((InputStream) this.f14141o).read(C4.f14115a, C4.f14117c, (int) Math.min(j5, 8192 - C4.f14117c));
                    if (read == -1) {
                        if (C4.f14116b == C4.f14117c) {
                            c1392h.f14153n = C4.a();
                            D.a(C4);
                        }
                        return -1L;
                    }
                    C4.f14117c += read;
                    long j6 = read;
                    c1392h.f14154o += j6;
                    return j6;
                } catch (AssertionError e6) {
                    if (e3.f.v(e6)) {
                        throw new IOException(e6);
                    }
                    throw e6;
                }
        }
    }

    @Override // r4.H
    public final J a() {
        switch (this.f14140n) {
            case 0:
                return (C1389e) this.f14141o;
            default:
                return (J) this.f14142p;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f14140n) {
            case 0:
                H h5 = (H) this.f14142p;
                C1389e c1389e = (C1389e) this.f14141o;
                c1389e.h();
                try {
                    h5.close();
                    if (c1389e.i()) {
                        throw c1389e.j(null);
                    }
                    return;
                } catch (IOException e5) {
                    if (!c1389e.i()) {
                        throw e5;
                    }
                    throw c1389e.j(e5);
                } finally {
                    c1389e.i();
                }
            default:
                ((InputStream) this.f14141o).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f14140n) {
            case 0:
                return "AsyncTimeout.source(" + ((H) this.f14142p) + ')';
            default:
                return "source(" + ((InputStream) this.f14141o) + ')';
        }
    }

    public C1388d(G g5, C1388d c1388d) {
        this.f14141o = g5;
        this.f14142p = c1388d;
    }
}
