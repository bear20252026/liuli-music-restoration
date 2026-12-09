package N3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class M implements Runnable, Comparable, H {
    private volatile Object _heap;

    /* renamed from: n, reason: collision with root package name */
    public long f6027n;

    /* renamed from: o, reason: collision with root package name */
    public int f6028o = -1;

    public M(long j5) {
        this.f6027n = j5;
    }

    @Override // N3.H
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                Q1.n nVar = AbstractC0419y.f6112b;
                if (obj == nVar) {
                    return;
                }
                N n5 = obj instanceof N ? (N) obj : null;
                if (n5 != null) {
                    synchronized (n5) {
                        if (b() != null) {
                            n5.b(this.f6028o);
                        }
                    }
                }
                this._heap = nVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final S3.u b() {
        Object obj = this._heap;
        if (obj instanceof S3.u) {
            return (S3.u) obj;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j5 = this.f6027n - ((M) obj).f6027n;
        if (j5 > 0) {
            return 1;
        }
        return j5 < 0 ? -1 : 0;
    }

    public final int d(long j5, N n5, O o5) {
        synchronized (this) {
            if (this._heap == AbstractC0419y.f6112b) {
                return 2;
            }
            synchronized (n5) {
                try {
                    M[] mArr = n5.f7180a;
                    M m2 = mArr != null ? mArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O.f6030t;
                    o5.getClass();
                    if (O.f6032v.get(o5) != 0) {
                        return 1;
                    }
                    if (m2 == null) {
                        n5.f6029c = j5;
                    } else {
                        long j6 = m2.f6027n;
                        if (j6 - j5 < 0) {
                            j5 = j6;
                        }
                        if (j5 - n5.f6029c > 0) {
                            n5.f6029c = j5;
                        }
                    }
                    long j7 = this.f6027n;
                    long j8 = n5.f6029c;
                    if (j7 - j8 < 0) {
                        this.f6027n = j8;
                    }
                    n5.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e(N n5) {
        if (this._heap == AbstractC0419y.f6112b) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = n5;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f6027n + ']';
    }
}
