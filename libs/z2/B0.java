package z2;

import A2.HandlerC0018g;
import B2.C0042f;
import F1.C0156j;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import c3.AbstractC0582K;
import e4.AbstractC0691c;
import h1.C0792h;
import j3.C0853D;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import u1.C1524k;
import u1.C1527n;

/* loaded from: classes.dex */
public class B0 {

    /* renamed from: A, reason: collision with root package name */
    public final AbstractC0582K f17739A;

    /* renamed from: B, reason: collision with root package name */
    public final Bundle f17740B;

    /* renamed from: a, reason: collision with root package name */
    public final Object f17741a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final Uri f17742b;

    /* renamed from: c, reason: collision with root package name */
    public final HandlerC1924y0 f17743c;

    /* renamed from: d, reason: collision with root package name */
    public final HandlerC0018g f17744d;

    /* renamed from: e, reason: collision with root package name */
    public final d.F f17745e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f17746f;

    /* renamed from: g, reason: collision with root package name */
    public final i1 f17747g;

    /* renamed from: h, reason: collision with root package name */
    public final L0 f17748h;

    /* renamed from: i, reason: collision with root package name */
    public final String f17749i;

    /* renamed from: j, reason: collision with root package name */
    public final B1 f17750j;

    /* renamed from: k, reason: collision with root package name */
    public final C1916u0 f17751k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f17752l;

    /* renamed from: m, reason: collision with root package name */
    public final x1.b f17753m;

    /* renamed from: n, reason: collision with root package name */
    public final RunnableC1918v0 f17754n;

    /* renamed from: o, reason: collision with root package name */
    public final Handler f17755o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f17756p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f17757q;

    /* renamed from: r, reason: collision with root package name */
    public n1 f17758r;

    /* renamed from: s, reason: collision with root package name */
    public r1 f17759s;

    /* renamed from: t, reason: collision with root package name */
    public final PendingIntent f17760t;

    /* renamed from: u, reason: collision with root package name */
    public C1926z0 f17761u;

    /* renamed from: v, reason: collision with root package name */
    public C0792h f17762v;

    /* renamed from: w, reason: collision with root package name */
    public P0 f17763w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17764x;

    /* renamed from: y, reason: collision with root package name */
    public final long f17765y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f17766z;

    static {
        new z1(1);
    }

    public B0(C1916u0 c1916u0, Context context, D1.M m2, PendingIntent pendingIntent, c3.f0 f0Var, d.F f5, Bundle bundle, Bundle bundle2, C0853D c0853d) {
        x1.c.r("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + x1.y.f16724e + "]");
        this.f17751k = c1916u0;
        this.f17746f = context;
        this.f17749i = "";
        this.f17760t = pendingIntent;
        this.f17739A = f0Var;
        this.f17745e = f5;
        this.f17740B = bundle2;
        this.f17753m = c0853d;
        this.f17756p = true;
        this.f17757q = true;
        i1 i1Var = new i1(this);
        this.f17747g = i1Var;
        this.f17755o = new Handler(Looper.getMainLooper());
        Looper looper = m2.f1393r;
        Handler handler = new Handler(looper);
        this.f17752l = handler;
        this.f17758r = n1.f18137F;
        this.f17743c = new HandlerC1924y0(this, looper);
        this.f17744d = new HandlerC0018g(this, looper);
        Uri build = new Uri.Builder().scheme(B0.class.getName()).appendPath("").appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.f17742b = build;
        this.f17750j = new B1(Process.myUid(), 1004001300, 4, context.getPackageName(), i1Var, bundle);
        this.f17748h = new L0(this, build, handler);
        r1 r1Var = new r1(m2, f0Var, C1909q0.f18214d, C1909q0.f18215e, bundle2);
        this.f17759s = r1Var;
        x1.y.I(handler, new D1.A(this, 18, r1Var));
        this.f17765y = 3000L;
        this.f17754n = new RunnableC1918v0(this, 2);
        x1.y.I(handler, new RunnableC1918v0(this, 3));
    }

    public static boolean j(C1912s0 c1912s0) {
        return c1912s0 != null && c1912s0.f18231b == 0 && Objects.equals(c1912s0.f18230a.f239a.f234a, "com.android.systemui");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x002b. Please report as an issue. */
    public final boolean a(KeyEvent keyEvent, boolean z4) {
        RunnableC1878c runnableC1878c;
        C1912s0 e5 = this.f17751k.f18260a.e();
        e5.getClass();
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z4) {
            keyCode = 87;
        }
        if (keyCode == 126) {
            runnableC1878c = new RunnableC1878c(this, e5, 6);
        } else if (keyCode != 127) {
            if (keyCode != 272) {
                if (keyCode != 273) {
                    switch (keyCode) {
                        case 85:
                            if (!this.f17759s.D()) {
                                runnableC1878c = new RunnableC1878c(this, e5, 5);
                                break;
                            } else {
                                runnableC1878c = new RunnableC1878c(this, e5, 4);
                                break;
                            }
                        case 86:
                            runnableC1878c = new RunnableC1878c(this, e5, 3);
                            break;
                        case 87:
                            break;
                        case 88:
                            break;
                        case 89:
                            runnableC1878c = new RunnableC1878c(this, e5, 2);
                            break;
                        case 90:
                            runnableC1878c = new RunnableC1878c(this, e5, 1);
                            break;
                        default:
                            return false;
                    }
                }
                runnableC1878c = new RunnableC1878c(this, e5, 9);
            }
            runnableC1878c = new RunnableC1878c(this, e5, 8);
        } else {
            runnableC1878c = new RunnableC1878c(this, e5, 7);
        }
        x1.y.I(this.f17752l, new D1.b0(this, runnableC1878c, e5, 10));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(z2.C1912s0 r4, z2.A0 r5) {
        /*
            r3 = this;
            z2.i1 r0 = r3.f17747g
            D2.a r1 = r0.f18080e     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            y0.T r1 = r1.x(r4)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            if (r1 == 0) goto L11
            int r1 = r1.b()     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            goto L2c
        Lf:
            r5 = move-exception
            goto L34
        L11:
            D2.a r1 = r0.f18080e     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            boolean r1 = r1.A(r4)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            r2 = 0
            if (r1 != 0) goto L27
            z2.L0 r1 = r3.f17748h     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            D2.a r1 = r1.f17851f     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            boolean r1 = r1.A(r4)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            if (r1 == 0) goto L25
            goto L27
        L25:
            r1 = r2
            goto L28
        L27:
            r1 = 1
        L28:
            if (r1 != 0) goto L2b
            return
        L2b:
            r1 = r2
        L2c:
            z2.r0 r2 = r4.f18233d     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            if (r2 == 0) goto L51
            r5.a(r2, r1)     // Catch: android.os.RemoteException -> Lf android.os.DeadObjectException -> L4c
            goto L51
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in "
            r0.<init>(r1)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "MediaSessionImpl"
            x1.c.y(r0, r4, r5)
            goto L51
        L4c:
            D2.a r5 = r0.f18080e
            r5.K(r4)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.B0.b(z2.s0, z2.A0):void");
    }

    public final void c(A0 a02) {
        AbstractC0582K t4 = this.f17747g.f18080e.t();
        for (int i5 = 0; i5 < t4.size(); i5++) {
            b((C1912s0) t4.get(i5), a02);
        }
        try {
            a02.a(this.f17748h.f17854i, 0);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    public final Handler d() {
        return this.f17752l;
    }

    public final C1912s0 e() {
        AbstractC0582K t4 = this.f17747g.q1().t();
        for (int i5 = 0; i5 < t4.size(); i5++) {
            C1912s0 c1912s0 = (C1912s0) t4.get(i5);
            if (h(c1912s0)) {
                return c1912s0;
            }
        }
        return null;
    }

    public final void f(u1.T t4) {
        this.f17743c.a(false, false);
        c(new C1882d0(t4));
        try {
            J0 j02 = this.f17748h.f17854i;
            C1524k c1524k = this.f17758r.f18189q;
            j02.k();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [g3.n, java.lang.Object] */
    public final void g(C1912s0 c1912s0, boolean z4) {
        if (o()) {
            boolean z5 = this.f17759s.M0(16) && this.f17759s.L0() != null;
            boolean z6 = this.f17759s.M0(31) || this.f17759s.M0(20);
            C1912s0 s5 = s(c1912s0);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            x1.c.i(!false);
            sparseBooleanArray.append(1, true);
            x1.c.i(!false);
            u1.T t4 = new u1.T(new C1527n(sparseBooleanArray));
            if (z5 || !z6) {
                if (!z5) {
                    x1.c.x("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                x1.y.z(this.f17759s);
                if (z4) {
                    p(s5);
                    return;
                }
                return;
            }
            this.f17745e.getClass();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            ?? obj = new Object();
            obj.m(unsupportedOperationException);
            obj.a(new g3.r(obj, 0, new C0042f(this, s5, z4, t4)), new N0.C(2, this));
        }
    }

    public final boolean h(C1912s0 c1912s0) {
        return Objects.equals(c1912s0.f18230a.f239a.f234a, this.f17746f.getPackageName()) && c1912s0.f18231b != 0 && new Bundle(c1912s0.f18234e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z4;
        synchronized (this.f17741a) {
            z4 = this.f17764x;
        }
        return z4;
    }

    public final g3.w k(C1912s0 c1912s0, c3.f0 f0Var) {
        s(c1912s0);
        this.f17745e.getClass();
        return d.F.D(f0Var);
    }

    public final C1909q0 l(C1912s0 c1912s0) {
        int i5 = 0;
        if (this.f17766z && j(c1912s0)) {
            w1 w1Var = C1909q0.f18214d;
            w1 w1Var2 = this.f17759s.f18228d;
            w1Var2.getClass();
            u1.T t4 = this.f17759s.f18229e;
            t4.getClass();
            AbstractC0582K abstractC0582K = this.f17759s.f18227c;
            return new C1909q0(w1Var2, t4, abstractC0582K != null ? AbstractC0582K.k(abstractC0582K) : null);
        }
        this.f17745e.getClass();
        u1.T t5 = C1909q0.f18215e;
        w1 w1Var3 = C1909q0.f18214d;
        C1909q0 c1909q0 = new C1909q0(w1Var3, t5, null);
        if (h(c1912s0)) {
            this.f17766z = true;
            r1 r1Var = this.f17759s;
            r1Var.f18227c = this.f17751k.f18260a.f17739A;
            boolean z4 = r1Var.f18229e.a(17) != t5.a(17);
            r1 r1Var2 = this.f17759s;
            r1Var2.f18228d = w1Var3;
            r1Var2.f18229e = t5;
            L0 l02 = this.f17748h;
            if (z4) {
                x1.y.I(l02.f17852g.f17752l, new E0(l02, r1Var2, i5));
            } else {
                l02.M(r1Var2);
            }
        }
        return c1909q0;
    }

    public final g3.t m(C1912s0 c1912s0) {
        s(c1912s0);
        this.f17745e.getClass();
        return AbstractC0691c.v(new z1(-6));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(z2.C1912s0 r10, android.content.Intent r11) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.B0.n(z2.s0, android.content.Intent):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [g3.n, java.lang.Object] */
    public final boolean o() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ?? obj = new Object();
            this.f17755o.post(new D1.A(this, 17, (Object) obj));
            try {
                return ((Boolean) obj.get()).booleanValue();
            } catch (InterruptedException | ExecutionException e5) {
                throw new IllegalStateException(e5);
            }
        }
        C0792h c0792h = this.f17762v;
        if (c0792h == null) {
            return true;
        }
        c0792h.getClass();
        int i5 = x1.y.f16720a;
        if (i5 < 31 || i5 >= 33) {
            return true;
        }
        O0 o02 = (O0) c0792h.f9926o;
        if (o02.c().f18136j) {
            return true;
        }
        return o02.f(this.f17751k, true);
    }

    public final void p(C1912s0 c1912s0) {
        s(c1912s0);
        this.f17745e.getClass();
    }

    public final g3.C q(C1912s0 c1912s0, c3.f0 f0Var, final int i5, final long j5) {
        s(c1912s0);
        this.f17745e.getClass();
        return x1.y.P(d.F.D(f0Var), new g3.o() { // from class: z2.p0
            @Override // g3.o
            public final g3.w apply(Object obj) {
                return AbstractC0691c.v(new C1914t0((List) obj, i5, j5));
            }
        });
    }

    public final void r() {
        String str;
        int i5 = 0;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.4.1] [");
        sb.append(x1.y.f16724e);
        sb.append("] [");
        HashSet hashSet = u1.H.f14969a;
        synchronized (u1.H.class) {
            str = u1.H.f14970b;
        }
        sb.append(str);
        sb.append("]");
        x1.c.r("MediaSessionImpl", sb.toString());
        synchronized (this.f17741a) {
            try {
                if (this.f17764x) {
                    return;
                }
                this.f17764x = true;
                HandlerC0018g handlerC0018g = this.f17744d;
                D1.b0 b0Var = (D1.b0) handlerC0018g.f219b;
                if (b0Var != null) {
                    handlerC0018g.removeCallbacks(b0Var);
                    handlerC0018g.f219b = null;
                }
                this.f17752l.removeCallbacksAndMessages(null);
                try {
                    x1.y.I(this.f17752l, new RunnableC1918v0(this, i5));
                } catch (Exception e5) {
                    x1.c.y("MediaSessionImpl", "Exception thrown while closing", e5);
                }
                L0 l02 = this.f17748h;
                l02.getClass();
                int i6 = x1.y.f16720a;
                B0 b02 = l02.f17852g;
                A2.e0 e0Var = l02.f17856k;
                if (i6 < 31) {
                    ComponentName componentName = l02.f17858m;
                    if (componentName == null) {
                        e0Var.f215a.f188a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", b02.f17742b);
                        intent.setComponent(componentName);
                        e0Var.f215a.f188a.setMediaButtonReceiver(PendingIntent.getBroadcast(b02.f17746f, 0, intent, L0.f17850r));
                    }
                }
                C0156j c0156j = l02.f17857l;
                if (c0156j != null) {
                    b02.f17746f.unregisterReceiver(c0156j);
                }
                A2.X x4 = e0Var.f215a;
                x4.f193f.kill();
                int i7 = Build.VERSION.SDK_INT;
                MediaSession mediaSession = x4.f188a;
                if (i7 == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e6) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e6);
                    }
                }
                mediaSession.setCallback(null);
                x4.f189b.f187c.set(null);
                mediaSession.release();
                i1 i1Var = this.f17747g;
                Iterator it = i1Var.f18080e.t().iterator();
                while (it.hasNext()) {
                    InterfaceC1910r0 interfaceC1910r0 = ((C1912s0) it.next()).f18233d;
                    if (interfaceC1910r0 != null) {
                        try {
                            interfaceC1910r0.b();
                        } catch (RemoteException unused) {
                        }
                    }
                }
                Iterator it2 = i1Var.f18081f.iterator();
                while (it2.hasNext()) {
                    InterfaceC1910r0 interfaceC1910r02 = ((C1912s0) it2.next()).f18233d;
                    if (interfaceC1910r02 != null) {
                        try {
                            interfaceC1910r02.b();
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C1912s0 s(C1912s0 c1912s0) {
        if (!this.f17766z || !j(c1912s0)) {
            return c1912s0;
        }
        C1912s0 e5 = e();
        e5.getClass();
        return e5;
    }

    public final void t() {
        Handler handler = this.f17752l;
        RunnableC1918v0 runnableC1918v0 = this.f17754n;
        handler.removeCallbacks(runnableC1918v0);
        if (this.f17757q) {
            long j5 = this.f17765y;
            if (j5 > 0) {
                if (this.f17759s.O() || this.f17759s.c()) {
                    handler.postDelayed(runnableC1918v0, j5);
                }
            }
        }
    }

    public final void u() {
        if (Looper.myLooper() != this.f17752l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }
}
