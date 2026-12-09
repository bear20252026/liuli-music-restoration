package r4;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class t implements Closeable {

    /* renamed from: n, reason: collision with root package name */
    public boolean f14183n;

    /* renamed from: o, reason: collision with root package name */
    public int f14184o;

    /* renamed from: p, reason: collision with root package name */
    public final ReentrantLock f14185p = new ReentrantLock();

    /* renamed from: q, reason: collision with root package name */
    public final RandomAccessFile f14186q;

    public t(RandomAccessFile randomAccessFile) {
        this.f14186q = randomAccessFile;
    }

    public final long b() {
        long length;
        ReentrantLock reentrantLock = this.f14185p;
        reentrantLock.lock();
        try {
            if (!(!this.f14183n)) {
                throw new IllegalStateException("closed".toString());
            }
            synchronized (this) {
                length = this.f14186q.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final l c(long j5) {
        ReentrantLock reentrantLock = this.f14185p;
        reentrantLock.lock();
        try {
            if (!(!this.f14183n)) {
                throw new IllegalStateException("closed".toString());
            }
            this.f14184o++;
            reentrantLock.unlock();
            return new l(this, j5);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f14185p;
        reentrantLock.lock();
        try {
            if (this.f14183n) {
                return;
            }
            this.f14183n = true;
            if (this.f14184o != 0) {
                return;
            }
            synchronized (this) {
                this.f14186q.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
