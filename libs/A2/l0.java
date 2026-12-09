package A2;

import android.content.Context;
import android.os.Build;
import android.util.Log;

/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f242b = Log.isLoggable("MediaSessionManager", 3);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f243c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static volatile l0 f244d;

    /* renamed from: a, reason: collision with root package name */
    public g0 f245a;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, A2.l0] */
    public static l0 a(Context context) {
        l0 l0Var;
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        synchronized (f243c) {
            try {
                if (f244d == null) {
                    Context applicationContext = context.getApplicationContext();
                    ?? obj = new Object();
                    if (Build.VERSION.SDK_INT >= 28) {
                        g0 g0Var = new g0(applicationContext);
                        obj.f245a = g0Var;
                    } else {
                        obj.f245a = new g0(applicationContext);
                    }
                    f244d = obj;
                }
                l0Var = f244d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l0Var;
    }

    public final boolean b(k0 k0Var) {
        if (k0Var != null) {
            return this.f245a.a(k0Var.f239a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }
}
