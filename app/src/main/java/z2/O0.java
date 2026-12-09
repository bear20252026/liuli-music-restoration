/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】z2.O0
 */
package z2;

import A2.AbstractC0030t;
import B2.C0042f;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.liuli.music.player.PlaybackService;
import java.util.Iterator;
import m.C0993G;
import m.C1000e;

/* loaded from: classes.dex */
public abstract class O0 extends Service {

    /* renamed from: n, reason: collision with root package name */
    public final Object f17878n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public final Handler f17879o = new Handler(Looper.getMainLooper());

    /* renamed from: p, reason: collision with root package name */
    public final C1000e f17880p = new C0993G(0);

    /* renamed from: q, reason: collision with root package name */
    public N0 f17881q;

    /* renamed from: r, reason: collision with root package name */
    public C1903n0 f17882r;

    /* renamed from: s, reason: collision with root package name */
    public c4.u f17883s;

    /* renamed from: t, reason: collision with root package name */
    public I1.A f17884t;

    public final void a(C1916u0 c1916u0) {
        C1916u0 c1916u02;
        x1.c.g(c1916u0, "session must not be null");
        boolean z4 = true;
        x1.c.c("session is already released", !c1916u0.f18260a.i());
        synchronized (this.f17878n) {
            c1916u02 = (C1916u0) this.f17880p.get(c1916u0.f18260a.f17749i);
            if (c1916u02 != null && c1916u02 != c1916u0) {
                z4 = false;
            }
            x1.c.c("Session ID should be unique", z4);
            this.f17880p.put(c1916u0.f18260a.f17749i, c1916u0);
        }
        if (c1916u02 == null) {
            x1.y.I(this.f17879o, new D1.b0(this, c(), c1916u0, 12));
        }
    }

    public final I1.A b() {
        I1.A a5;
        synchronized (this.f17878n) {
            try {
                if (this.f17884t == null) {
                    this.f17884t = new I1.A(this);
                }
                a5 = this.f17884t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a5;
    }

    public final C1903n0 c() {
        C1903n0 c1903n0;
        synchronized (this.f17878n) {
            try {
                if (this.f17882r == null) {
                    if (this.f17883s == null) {
                        C0042f c0042f = new C0042f(getApplicationContext());
                        x1.c.i(!c0042f.f581o);
                        c4.u uVar = new c4.u(c0042f);
                        c0042f.f581o = true;
                        this.f17883s = uVar;
                    }
                    this.f17882r = new C1903n0(this, this.f17883s, b());
                }
                c1903n0 = this.f17882r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1903n0;
    }

    public final boolean d(C1916u0 c1916u0) {
        boolean containsKey;
        synchronized (this.f17878n) {
            containsKey = this.f17880p.containsKey(c1916u0.f18260a.f17749i);
        }
        return containsKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(z2.C1916u0 r10, boolean r11) {
        /*
            r9 = this;
            z2.n0 r2 = r9.c()
            z2.O0 r0 = r2.f18127a
            boolean r0 = r0.d(r10)
            r1 = 1
            if (r0 == 0) goto L7d
            z2.z r0 = r2.a(r10)
            if (r0 == 0) goto L7d
            u1.g0 r3 = r0.p0()
            boolean r3 = r3.q()
            if (r3 != 0) goto L7d
            int r0 = r0.e()
            if (r0 == r1) goto L7d
            int r0 = r2.f18134h
            int r0 = r0 + r1
            r2.f18134h = r0
            java.util.HashMap r1 = r2.f18133g
            java.lang.Object r1 = r1.get(r10)
            g3.w r1 = (g3.w) r1
            if (r1 == 0) goto L3f
            boolean r3 = r1.isDone()
            if (r3 == 0) goto L3f
            java.lang.Object r1 = e4.AbstractC0691c.u(r1)     // Catch: java.util.concurrent.ExecutionException -> L3f
            z2.z r1 = (z2.C1925z) r1     // Catch: java.util.concurrent.ExecutionException -> L3f
            goto L40
        L3f:
            r1 = 0
        L40:
            if (r1 == 0) goto L58
            r1.T0()
            z2.y r1 = r1.f18316c
            boolean r3 = r1.K0()
            if (r3 == 0) goto L52
            c3.K r1 = r1.O0()
            goto L56
        L52:
            c3.I r1 = c3.AbstractC0582K.f8806o
            c3.f0 r1 = c3.f0.f8859r
        L56:
            r4 = r1
            goto L5d
        L58:
            c3.I r1 = c3.AbstractC0582K.f8806o
            c3.f0 r1 = c3.f0.f8859r
            goto L56
        L5d:
            D1.D r5 = new D1.D
            r1 = 3
            r5.<init>(r2, r0, r10, r1)
            android.os.Handler r7 = new android.os.Handler
            u1.X r0 = r10.c()
            android.os.Looper r0 = r0.O0()
            r7.<init>(r0)
            z2.i0 r8 = new z2.i0
            r1 = 0
            r0 = r8
            r3 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            x1.y.I(r7, r8)
            goto L80
        L7d:
            r2.b(r1)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.O0.e(z2.u0, boolean):void");
    }

    public final boolean f(C1916u0 c1916u0, boolean z4) {
        try {
            e(c1916u0, c().c(c1916u0, z4));
            return true;
        } catch (IllegalStateException e5) {
            if (x1.y.f16720a < 31 || !M0.a(e5)) {
                throw e5;
            }
            x1.c.o("MSessionService", "Failed to start foreground", e5);
            this.f17879o.post(new F1.I(18, this));
            return false;
        }
    }

    public final void g(C1916u0 c1916u0) {
        x1.c.g(c1916u0, "session must not be null");
        synchronized (this.f17878n) {
            x1.c.c("session not found", this.f17880p.containsKey(c1916u0.f18260a.f17749i));
            this.f17880p.remove(c1916u0.f18260a.f17749i);
        }
        x1.y.I(this.f17879o, new D1.A(c(), 21, c1916u0));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        String action;
        N0 n02;
        P0 p02;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            synchronized (this.f17878n) {
                n02 = this.f17881q;
                x1.c.j(n02);
            }
            return n02;
        }
        if (!action.equals("android.media.browse.MediaBrowserService")) {
            return null;
        }
        if (TextUtils.isEmpty("android.media.session.MediaController")) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0030t.m(-1, -1, "android.media.session.MediaController");
        }
        Bundle bundle = Bundle.EMPTY;
        C1916u0 c1916u0 = ((PlaybackService) this).f9043u;
        if (c1916u0 == null) {
            return null;
        }
        a(c1916u0);
        B0 b02 = c1916u0.f18260a;
        synchronized (b02.f17741a) {
            try {
                if (b02.f17763w == null) {
                    A2.d0 d0Var = b02.f17751k.f18260a.f17748h.f17856k.f215a.f190c;
                    P0 p03 = new P0(b02);
                    p03.b(d0Var);
                    b02.f17763w = p03;
                }
                p02 = b02.f17763w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p02.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        synchronized (this.f17878n) {
            this.f17881q = new N0(this);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.f17878n) {
            try {
                N0 n02 = this.f17881q;
                if (n02 != null) {
                    n02.f17870c.clear();
                    n02.f17871d.removeCallbacksAndMessages(null);
                    Iterator it = n02.f17873f.iterator();
                    while (it.hasNext()) {
                        try {
                            ((InterfaceC1902n) it.next()).q(0);
                        } catch (RemoteException unused) {
                        }
                    }
                    this.f17881q = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        C1916u0 c1916u0;
        C1916u0 c1916u02;
        if (intent == null) {
            return 1;
        }
        I1.A b5 = b();
        Uri data = intent.getData();
        if (data != null) {
            synchronized (C1916u0.f18258b) {
                try {
                    Iterator it = C1916u0.f18259c.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c1916u02 = null;
                            break;
                        }
                        c1916u02 = (C1916u0) it.next();
                        if (x1.y.a(c1916u02.f18260a.f17742b, data)) {
                        }
                    }
                } finally {
                }
            }
            c1916u0 = c1916u02;
        } else {
            c1916u0 = null;
        }
        b5.getClass();
        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
            if (c1916u0 == null) {
                if (TextUtils.isEmpty("android.media.session.MediaController")) {
                    throw new IllegalArgumentException("packageName should be nonempty");
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    AbstractC0030t.m(-1, -1, "android.media.session.MediaController");
                }
                Bundle bundle = Bundle.EMPTY;
                c1916u0 = ((PlaybackService) this).f9043u;
                if (c1916u0 == null) {
                    return 1;
                }
                a(c1916u0);
            }
            B0 b02 = c1916u0.f18260a;
            b02.f17752l.post(new D1.A(b02, 20, intent));
        } else if (c1916u0 != null && "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            Object obj = extras != null ? extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION") : null;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                return 1;
            }
            Bundle extras2 = intent.getExtras();
            Object obj2 = extras2 != null ? extras2.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
            Bundle bundle2 = obj2 instanceof Bundle ? (Bundle) obj2 : Bundle.EMPTY;
            C1903n0 c5 = c();
            C1925z a5 = c5.a(c1916u0);
            if (a5 != null) {
                x1.y.I(new Handler(c1916u0.c().O0()), new RunnableC1891h0(c5, c1916u0, str, bundle2, a5));
            }
        }
        return 1;
    }
}
