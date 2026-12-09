package r4;

import f1.AbstractC0703a;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class l implements H {

    /* renamed from: n, reason: collision with root package name */
    public final t f14159n;

    /* renamed from: o, reason: collision with root package name */
    public long f14160o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14161p;

    public l(t tVar, long j5) {
        C3.l.f(tVar, "fileHandle");
        this.f14159n = tVar;
        this.f14160o = j5;
    }

    @Override // r4.H
    public final long G(C1392h c1392h, long j5) {
        long j6;
        long j7;
        long j8;
        int i5;
        C3.l.f(c1392h, "sink");
        int i6 = 1;
        if (!(!this.f14161p)) {
            throw new IllegalStateException("closed".toString());
        }
        t tVar = this.f14159n;
        long j9 = this.f14160o;
        tVar.getClass();
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        long j10 = j5 + j9;
        long j11 = j9;
        while (true) {
            if (j11 >= j10) {
                j6 = j9;
                break;
            }
            C C4 = c1392h.C(i6);
            byte[] bArr = C4.f14115a;
            int i7 = C4.f14117c;
            j6 = j9;
            int min = (int) Math.min(j10 - j11, 8192 - i7);
            synchronized (tVar) {
                C3.l.f(bArr, "array");
                tVar.f14186q.seek(j11);
                i5 = 0;
                while (true) {
                    if (i5 >= min) {
                        break;
                    }
                    int read = tVar.f14186q.read(bArr, i7, min - i5);
                    if (read != -1) {
                        i5 += read;
                    } else if (i5 == 0) {
                        i5 = -1;
                    }
                }
            }
            if (i5 == -1) {
                if (C4.f14116b == C4.f14117c) {
                    c1392h.f14153n = C4.a();
                    D.a(C4);
                }
                if (j6 == j11) {
                    j8 = -1;
                    j7 = -1;
                }
            } else {
                C4.f14117c += i5;
                long j12 = i5;
                j11 += j12;
                c1392h.f14154o += j12;
                j9 = j6;
                i6 = 1;
            }
        }
        j7 = j11 - j6;
        j8 = -1;
        if (j7 != j8) {
            this.f14160o += j7;
        }
        return j7;
    }

    @Override // r4.H
    public final J a() {
        return J.f14128d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f14161p) {
            return;
        }
        this.f14161p = true;
        t tVar = this.f14159n;
        ReentrantLock reentrantLock = tVar.f14185p;
        reentrantLock.lock();
        try {
            int i5 = tVar.f14184o - 1;
            tVar.f14184o = i5;
            if (i5 == 0) {
                if (tVar.f14183n) {
                    synchronized (tVar) {
                        tVar.f14186q.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
