package x1;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public long f16716a;

    /* renamed from: b, reason: collision with root package name */
    public long f16717b;

    /* renamed from: c, reason: collision with root package name */
    public long f16718c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal f16719d = new ThreadLocal();

    public w(long j5) {
        e(j5);
    }

    public final synchronized long a(long j5) {
        long j6;
        if (j5 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            synchronized (this) {
                if (!(this.f16717b != -9223372036854775807L)) {
                    long j7 = this.f16716a;
                    if (j7 == 9223372036854775806L) {
                        Long l5 = (Long) this.f16719d.get();
                        l5.getClass();
                        j7 = l5.longValue();
                    }
                    this.f16717b = j7 - j5;
                    notifyAll();
                }
                this.f16718c = j5;
                j6 = j5 + this.f16717b;
            }
            return j6;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long b(long j5) {
        if (j5 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j6 = this.f16718c;
            if (j6 != -9223372036854775807L) {
                long j7 = (j6 * 90000) / 1000000;
                long j8 = (4294967296L + j7) / 8589934592L;
                long j9 = ((j8 - 1) * 8589934592L) + j5;
                long j10 = (j8 * 8589934592L) + j5;
                j5 = Math.abs(j9 - j7) < Math.abs(j10 - j7) ? j9 : j10;
            }
            return a((j5 * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c(long j5) {
        long j6;
        if (j5 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j7 = this.f16718c;
            if (j7 != -9223372036854775807L) {
                long j8 = (j7 * 90000) / 1000000;
                long j9 = j8 / 8589934592L;
                long j10 = (j9 * 8589934592L) + j5;
                j6 = ((j9 + 1) * 8589934592L) + j5;
                if (j10 >= j8) {
                    j6 = j10;
                }
            } else {
                j6 = j5;
            }
            return a((j6 * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long d() {
        long j5;
        j5 = this.f16716a;
        if (j5 == Long.MAX_VALUE || j5 == 9223372036854775806L) {
            j5 = -9223372036854775807L;
        }
        return j5;
    }

    public final synchronized void e(long j5) {
        this.f16716a = j5;
        this.f16717b = j5 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f16718c = -9223372036854775807L;
    }
}
