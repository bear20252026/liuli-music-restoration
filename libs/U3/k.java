package U3;

import S3.t;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f7307a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f7308b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f7309c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f7310d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f7311e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f7312f;

    static {
        String str;
        int i5 = t.f7178a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f7307a = str;
        f7308b = S3.a.k("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i6 = t.f7178a;
        if (i6 < 2) {
            i6 = 2;
        }
        f7309c = S3.a.l("kotlinx.coroutines.scheduler.core.pool.size", i6, 1, 0, 8);
        f7310d = S3.a.l("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f7311e = TimeUnit.SECONDS.toNanos(S3.a.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f7312f = g.f7302a;
    }
}
