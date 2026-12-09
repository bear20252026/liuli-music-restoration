package z2;

import a1.AbstractC0477c;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import e4.AbstractC0691c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

/* renamed from: z2.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1903n0 {

    /* renamed from: a, reason: collision with root package name */
    public final O0 f18127a;

    /* renamed from: b, reason: collision with root package name */
    public final c4.u f18128b;

    /* renamed from: c, reason: collision with root package name */
    public final I1.A f18129c;

    /* renamed from: d, reason: collision with root package name */
    public final Z0.s f18130d;

    /* renamed from: f, reason: collision with root package name */
    public final Intent f18132f;

    /* renamed from: h, reason: collision with root package name */
    public int f18134h;

    /* renamed from: i, reason: collision with root package name */
    public I1.A f18135i;

    /* renamed from: e, reason: collision with root package name */
    public final F1.S f18131e = new F1.S(new Handler(Looper.getMainLooper()), 1);

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f18133g = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public boolean f18136j = false;

    public C1903n0(O0 o02, c4.u uVar, I1.A a5) {
        this.f18127a = o02;
        this.f18128b = uVar;
        this.f18129c = a5;
        this.f18130d = new Z0.s(o02);
        this.f18132f = new Intent(o02, o02.getClass());
    }

    public final C1925z a(C1916u0 c1916u0) {
        g3.w wVar = (g3.w) this.f18133g.get(c1916u0);
        if (wVar == null || !wVar.isDone()) {
            return null;
        }
        try {
            return (C1925z) AbstractC0691c.u(wVar);
        } catch (ExecutionException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public final void b(boolean z4) {
        ArrayList arrayList;
        I1.A a5;
        O0 o02 = this.f18127a;
        synchronized (o02.f17878n) {
            arrayList = new ArrayList(o02.f17880p.values());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (c((C1916u0) arrayList.get(i5), false)) {
                return;
            }
        }
        int i6 = x1.y.f16720a;
        O0 o03 = this.f18127a;
        if (i6 >= 24) {
            AbstractC1899l0.a(o03, z4);
        } else {
            o03.stopForeground(z4 || i6 < 21);
        }
        this.f18136j = false;
        if (!z4 || (a5 = this.f18135i) == null) {
            return;
        }
        this.f18130d.f8001b.cancel(null, a5.f3100o);
        this.f18134h++;
        this.f18135i = null;
    }

    public final boolean c(C1916u0 c1916u0, boolean z4) {
        C1925z a5 = a(c1916u0);
        return a5 != null && (a5.D() || z4) && (a5.e() == 3 || a5.e() == 2);
    }

    public final void d(C1916u0 c1916u0, I1.A a5, boolean z4) {
        int i5 = x1.y.f16720a;
        if (i5 >= 21) {
            ((Notification) a5.f3101p).extras.putParcelable("android.mediaSession", (MediaSession.Token) c1916u0.f18260a.f17748h.f17856k.f215a.f190c.f210o);
        }
        this.f18135i = a5;
        if (z4) {
            Intent intent = this.f18132f;
            O0 o02 = this.f18127a;
            AbstractC0477c.b(o02, intent);
            int i6 = a5.f3100o;
            Notification notification = (Notification) a5.f3101p;
            if (i5 >= 29) {
                x1.x.a(o02, i6, notification, 2, "mediaPlayback");
            } else {
                o02.startForeground(i6, notification);
            }
            this.f18136j = true;
            return;
        }
        int i7 = a5.f3100o;
        Z0.s sVar = this.f18130d;
        sVar.getClass();
        Notification notification2 = (Notification) a5.f3101p;
        Bundle bundle = notification2.extras;
        NotificationManager notificationManager = sVar.f8001b;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            notificationManager.notify(null, i7, notification2);
        } else {
            Z0.o oVar = new Z0.o(sVar.f8000a.getPackageName(), notification2);
            synchronized (Z0.s.f7998f) {
                try {
                    if (Z0.s.f7999g == null) {
                        Z0.s.f7999g = new Z0.r(sVar.f8000a.getApplicationContext());
                    }
                    Z0.s.f7999g.f7992o.obtainMessage(0, oVar).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            notificationManager.cancel(null, i7);
        }
        b(false);
    }
}
