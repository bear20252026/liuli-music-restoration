package m1;

import F1.I;
import I1.A;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import d.F;
import f1.AbstractC0704b;
import f1.C0705c;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: m1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1056q implements InterfaceC1048i {

    /* renamed from: n, reason: collision with root package name */
    public final Context f11868n;

    /* renamed from: o, reason: collision with root package name */
    public final D2.a f11869o;

    /* renamed from: p, reason: collision with root package name */
    public final F f11870p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f11871q;

    /* renamed from: r, reason: collision with root package name */
    public Handler f11872r;

    /* renamed from: s, reason: collision with root package name */
    public Executor f11873s;

    /* renamed from: t, reason: collision with root package name */
    public ThreadPoolExecutor f11874t;

    /* renamed from: u, reason: collision with root package name */
    public e4.l f11875u;

    public C1056q(Context context, D2.a aVar) {
        F f5 = C1057r.f11876d;
        this.f11871q = new Object();
        e3.f.o(context, "Context cannot be null");
        this.f11868n = context.getApplicationContext();
        this.f11869o = aVar;
        this.f11870p = f5;
    }

    @Override // m1.InterfaceC1048i
    public final void a(e4.l lVar) {
        synchronized (this.f11871q) {
            this.f11875u = lVar;
        }
        c();
    }

    public final void b() {
        synchronized (this.f11871q) {
            try {
                this.f11875u = null;
                Handler handler = this.f11872r;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f11872r = null;
                ThreadPoolExecutor threadPoolExecutor = this.f11874t;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f11873s = null;
                this.f11874t = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f11871q) {
            try {
                if (this.f11875u == null) {
                    return;
                }
                if (this.f11873s == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1040a("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f11874t = threadPoolExecutor;
                    this.f11873s = threadPoolExecutor;
                }
                this.f11873s.execute(new I(13, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0705c d() {
        try {
            F f5 = this.f11870p;
            Context context = this.f11868n;
            D2.a aVar = this.f11869o;
            f5.getClass();
            A a5 = AbstractC0704b.a(context, aVar);
            int i5 = a5.f3100o;
            if (i5 != 0) {
                throw new RuntimeException(B1.s.g("fetchFonts failed (", i5, ")"));
            }
            C0705c[] c0705cArr = (C0705c[]) a5.f3101p;
            if (c0705cArr == null || c0705cArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c0705cArr[0];
        } catch (PackageManager.NameNotFoundException e5) {
            throw new RuntimeException("provider not found", e5);
        }
    }
}
