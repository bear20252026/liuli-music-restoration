package r4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: r4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1389e extends J {

    /* renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f14143h;

    /* renamed from: i, reason: collision with root package name */
    public static final Condition f14144i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f14145j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f14146k;

    /* renamed from: l, reason: collision with root package name */
    public static C1389e f14147l;

    /* renamed from: e, reason: collision with root package name */
    public int f14148e;

    /* renamed from: f, reason: collision with root package name */
    public C1389e f14149f;

    /* renamed from: g, reason: collision with root package name */
    public long f14150g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f14143h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        C3.l.e(newCondition, "newCondition(...)");
        f14144i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f14145j = millis;
        f14146k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        long j5 = this.f14131c;
        boolean z4 = this.f14129a;
        if (j5 != 0 || z4) {
            ReentrantLock reentrantLock = f14143h;
            reentrantLock.lock();
            try {
                if (this.f14148e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                this.f14148e = 1;
                d.F.m(this, j5, z4);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = f14143h;
        reentrantLock.lock();
        try {
            int i5 = this.f14148e;
            this.f14148e = 0;
            if (i5 != 1) {
                return i5 == 2;
            }
            C1389e c1389e = f14147l;
            while (c1389e != null) {
                C1389e c1389e2 = c1389e.f14149f;
                if (c1389e2 == this) {
                    c1389e.f14149f = this.f14149f;
                    this.f14149f = null;
                    return false;
                }
                c1389e = c1389e2;
            }
            throw new IllegalStateException("node was not found in the queue".toString());
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException j(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void k() {
    }
}
