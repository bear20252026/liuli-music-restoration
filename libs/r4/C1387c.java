package r4;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: r4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1387c implements F {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f14137n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f14138o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f14139p;

    public /* synthetic */ C1387c(Object obj, int i5, Object obj2) {
        this.f14137n = i5;
        this.f14138o = obj;
        this.f14139p = obj2;
    }

    @Override // r4.F
    public final J a() {
        switch (this.f14137n) {
            case 0:
                return (C1389e) this.f14138o;
            default:
                return (J) this.f14139p;
        }
    }

    @Override // r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f14137n) {
            case 0:
                F f5 = (F) this.f14139p;
                C1389e c1389e = (C1389e) this.f14138o;
                c1389e.h();
                try {
                    f5.close();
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
                ((OutputStream) this.f14138o).close();
                return;
        }
    }

    @Override // r4.F
    public final void e(C1392h c1392h, long j5) {
        switch (this.f14137n) {
            case 0:
                C3.l.f(c1392h, "source");
                e3.d.H(c1392h.f14154o, 0L, j5);
                while (true) {
                    long j6 = 0;
                    if (j5 <= 0) {
                        return;
                    }
                    C c5 = c1392h.f14153n;
                    C3.l.c(c5);
                    while (true) {
                        if (j6 < 65536) {
                            j6 += c5.f14117c - c5.f14116b;
                            if (j6 >= j5) {
                                j6 = j5;
                            } else {
                                c5 = c5.f14120f;
                                C3.l.c(c5);
                            }
                        }
                    }
                    F f5 = (F) this.f14139p;
                    C1389e c1389e = (C1389e) this.f14138o;
                    c1389e.h();
                    try {
                        f5.e(c1392h, j6);
                        if (c1389e.i()) {
                            throw c1389e.j(null);
                        }
                        j5 -= j6;
                    } catch (IOException e5) {
                        if (!c1389e.i()) {
                            throw e5;
                        }
                        throw c1389e.j(e5);
                    } finally {
                        c1389e.i();
                    }
                }
            default:
                C3.l.f(c1392h, "source");
                e3.d.H(c1392h.f14154o, 0L, j5);
                while (j5 > 0) {
                    ((J) this.f14139p).f();
                    C c6 = c1392h.f14153n;
                    C3.l.c(c6);
                    int min = (int) Math.min(j5, c6.f14117c - c6.f14116b);
                    ((OutputStream) this.f14138o).write(c6.f14115a, c6.f14116b, min);
                    int i5 = c6.f14116b + min;
                    c6.f14116b = i5;
                    long j7 = min;
                    j5 -= j7;
                    c1392h.f14154o -= j7;
                    if (i5 == c6.f14117c) {
                        c1392h.f14153n = c6.a();
                        D.a(c6);
                    }
                }
                return;
        }
    }

    @Override // r4.F, java.io.Flushable
    public final void flush() {
        switch (this.f14137n) {
            case 0:
                F f5 = (F) this.f14139p;
                C1389e c1389e = (C1389e) this.f14138o;
                c1389e.h();
                try {
                    f5.flush();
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
                ((OutputStream) this.f14138o).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f14137n) {
            case 0:
                return "AsyncTimeout.sink(" + ((F) this.f14139p) + ')';
            default:
                return "sink(" + ((OutputStream) this.f14138o) + ')';
        }
    }
}
