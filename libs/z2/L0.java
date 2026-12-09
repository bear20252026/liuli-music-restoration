package z2;

import F1.C0156j;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import c3.AbstractC0582K;
import c3.C0580I;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import u1.C1513A;
import u1.C1534v;
import u1.C1535w;
import u1.C1538z;

/* loaded from: classes.dex */
public final class L0 extends A2.V {

    /* renamed from: r, reason: collision with root package name */
    public static final int f17850r;

    /* renamed from: f, reason: collision with root package name */
    public final D2.a f17851f;

    /* renamed from: g, reason: collision with root package name */
    public final B0 f17852g;

    /* renamed from: h, reason: collision with root package name */
    public final A2.l0 f17853h;

    /* renamed from: i, reason: collision with root package name */
    public final J0 f17854i;

    /* renamed from: j, reason: collision with root package name */
    public final A2.B f17855j;

    /* renamed from: k, reason: collision with root package name */
    public final A2.e0 f17856k;

    /* renamed from: l, reason: collision with root package name */
    public final C0156j f17857l;

    /* renamed from: m, reason: collision with root package name */
    public final ComponentName f17858m;

    /* renamed from: n, reason: collision with root package name */
    public p1 f17859n;

    /* renamed from: o, reason: collision with root package name */
    public volatile long f17860o;

    /* renamed from: p, reason: collision with root package name */
    public g3.q f17861p;

    /* renamed from: q, reason: collision with root package name */
    public int f17862q;

    static {
        f17850r = x1.y.f16720a >= 31 ? 33554432 : 0;
    }

    public L0(B0 b02, Uri uri, Handler handler) {
        ComponentName componentName;
        ComponentName J4;
        PendingIntent foregroundService;
        this.f17852g = b02;
        Context context = b02.f17746f;
        this.f17853h = A2.l0.a(context);
        this.f17854i = new J0(this);
        D2.a aVar = new D2.a(b02);
        this.f17851f = aVar;
        this.f17860o = 300000L;
        this.f17855j = new A2.B(b02.f17752l.getLooper(), aVar);
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        boolean z4 = true;
        if (queryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!queryBroadcastReceivers.isEmpty()) {
                throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size());
            }
            componentName = null;
        }
        this.f17858m = componentName;
        if (componentName == null || x1.y.f16720a < 31) {
            J4 = J(context, "androidx.media3.session.MediaLibraryService");
            J4 = J4 == null ? J(context, "androidx.media3.session.MediaSessionService") : J4;
            if (J4 == null || J4.equals(componentName)) {
                z4 = false;
            }
        } else {
            z4 = false;
            J4 = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (J4 == null) {
            C0156j c0156j = new C0156j(4, this);
            this.f17857l = c0156j;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme(uri.getScheme());
            if (x1.y.f16720a < 33) {
                context.registerReceiver(c0156j, intentFilter);
            } else {
                context.registerReceiver(c0156j, intentFilter, 4);
            }
            intent2.setPackage(context.getPackageName());
            foregroundService = PendingIntent.getBroadcast(context, 0, intent2, f17850r);
            J4 = new ComponentName(context, context.getClass());
        } else {
            intent2.setComponent(J4);
            foregroundService = z4 ? x1.y.f16720a >= 26 ? PendingIntent.getForegroundService(context, 0, intent2, f17850r) : PendingIntent.getService(context, 0, intent2, f17850r) : PendingIntent.getBroadcast(context, 0, intent2, f17850r);
            this.f17857l = null;
        }
        String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", b02.f17749i});
        int i5 = x1.y.f16720a;
        A2.e0 e0Var = new A2.e0(context, join, i5 < 31 ? J4 : null, i5 < 31 ? foregroundService : null, b02.f17750j.f17769a.m());
        this.f17856k = e0Var;
        if (i5 >= 31 && componentName != null) {
            H0.a(e0Var, componentName);
        }
        PendingIntent pendingIntent = b02.f17760t;
        if (pendingIntent != null) {
            e0Var.f215a.f188a.setSessionActivity(pendingIntent);
        }
        e0Var.f215a.f(this, handler);
    }

    public static void D(A2.e0 e0Var, A2.S s5) {
        A2.X x4 = e0Var.f215a;
        x4.f196i = s5;
        MediaMetadata mediaMetadata = s5.f179o;
        if (mediaMetadata == null) {
            Parcel obtain = Parcel.obtain();
            try {
                s5.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                MediaMetadata mediaMetadata2 = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                s5.f179o = mediaMetadata2;
                obtain.recycle();
                mediaMetadata = mediaMetadata2;
            } catch (Throwable th) {
                obtain.recycle();
                throw th;
            }
        }
        x4.f188a.setMetadata(mediaMetadata);
    }

    public static void E(L0 l02, r1 r1Var) {
        l02.getClass();
        int i5 = r1Var.M0(20) ? 4 : 0;
        if (l02.f17862q != i5) {
            l02.f17862q = i5;
            l02.f17856k.f215a.f188a.setFlags(i5 | 3);
        }
    }

    public static void F(A2.e0 e0Var, ArrayList arrayList) {
        if (arrayList != null) {
            e0Var.getClass();
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                A2.b0 b0Var = (A2.b0) it.next();
                if (b0Var == null) {
                    throw new IllegalArgumentException("queue shouldn't have null items");
                }
                long j5 = b0Var.f205o;
                if (hashSet.contains(Long.valueOf(j5))) {
                    Log.e("MediaSessionCompat", AbstractC0703a.f(j5, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j5));
            }
        }
        A2.X x4 = e0Var.f215a;
        x4.f195h = arrayList;
        MediaSession mediaSession = x4.f188a;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            A2.b0 b0Var2 = (A2.b0) it2.next();
            MediaSession.QueueItem queueItem = b0Var2.f206p;
            if (queueItem == null) {
                queueItem = A2.a0.a(b0Var2.f204n.d(), b0Var2.f205o);
                b0Var2.f206p = queueItem;
            }
            queueItem.getClass();
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [u1.w, u1.x] */
    public static u1.G G(String str, Uri uri, String str2, Bundle bundle) {
        C1534v c1534v = new C1534v();
        C0580I c0580i = AbstractC0582K.f8806o;
        c3.f0 f0Var = c3.f0.f8859r;
        Collections.emptyList();
        c3.f0 f0Var2 = c3.f0.f8859r;
        C1538z c1538z = new C1538z();
        u1.C c5 = u1.C.f14928d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        B2.C c6 = new B2.C(20);
        c6.f450o = uri;
        c6.f451p = str2;
        c6.f452q = bundle;
        return new u1.G(str3, new C1535w(c1534v), null, new C1513A(c1538z), u1.J.f15004J, new u1.C(c6));
    }

    public static ComponentName J(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // A2.V
    public final void A(long j5) {
        if (j5 < 0) {
            return;
        }
        H(10, new D0(this, j5, 0), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void B() {
        H(3, new C0(this, 6), this.f17856k.f215a.d(), true);
    }

    public final void H(final int i5, final K0 k02, final A2.k0 k0Var, final boolean z4) {
        B0 b02 = this.f17852g;
        if (b02.i()) {
            return;
        }
        if (k0Var != null) {
            x1.y.I(b02.f17752l, new Runnable() { // from class: z2.G0
                @Override // java.lang.Runnable
                public final void run() {
                    L0 l02 = L0.this;
                    B0 b03 = l02.f17852g;
                    if (b03.i()) {
                        return;
                    }
                    boolean isActive = l02.f17856k.f215a.f188a.isActive();
                    int i6 = i5;
                    A2.k0 k0Var2 = k0Var;
                    if (!isActive) {
                        StringBuilder j5 = AbstractC0703a.j("Ignore incoming player command before initialization. command=", i6, ", pid=");
                        j5.append(k0Var2.f239a.f235b);
                        x1.c.x("MediaSessionLegacyStub", j5.toString());
                        return;
                    }
                    C1912s0 L4 = l02.L(k0Var2);
                    if (!l02.f17851f.B(L4, i6)) {
                        if (i6 != 1 || b03.f17759s.D()) {
                            return;
                        }
                        x1.c.x("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    b03.s(L4);
                    b03.f17745e.getClass();
                    try {
                        k02.a(L4);
                    } catch (RemoteException e5) {
                        x1.c.y("MediaSessionLegacyStub", "Exception in " + L4, e5);
                    }
                    if (z4) {
                        new SparseBooleanArray().append(i6, true);
                        b03.p(L4);
                    }
                }
            });
            return;
        }
        x1.c.l("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i5);
    }

    public final void I(v1 v1Var, int i5, K0 k02, A2.k0 k0Var) {
        if (k0Var != null) {
            x1.y.I(this.f17852g.f17752l, new Z(this, v1Var, i5, k0Var, k02));
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = v1Var;
        if (v1Var == null) {
            obj = Integer.valueOf(i5);
        }
        sb.append(obj);
        x1.c.l("MediaSessionLegacyStub", sb.toString());
    }

    public final void K(u1.G g5, boolean z4) {
        H(31, new C1871M(3, this, g5, z4), this.f17856k.f215a.d(), false);
    }

    public final C1912s0 L(A2.k0 k0Var) {
        C1912s0 v4 = this.f17851f.v(k0Var);
        if (v4 == null) {
            v4 = new C1912s0(k0Var, 0, 0, this.f17853h.b(k0Var), new I0(k0Var), Bundle.EMPTY);
            C1909q0 l5 = this.f17852g.l(v4);
            this.f17851f.d(k0Var, v4, l5.f18216a, l5.f18217b);
        }
        A2.B b5 = this.f17855j;
        long j5 = this.f17860o;
        b5.removeMessages(1001, v4);
        b5.sendMessageDelayed(b5.obtainMessage(1001, v4), j5);
        return v4;
    }

    public final void M(r1 r1Var) {
        x1.y.I(this.f17852g.f17752l, new E0(this, r1Var, 1));
    }

    @Override // A2.V
    public final void b(A2.Q q5) {
        if (q5 != null) {
            H(20, new D1.D(this, q5, -1), this.f17856k.f215a.d(), false);
        }
    }

    @Override // A2.V
    public final void c(A2.Q q5, int i5) {
        if (q5 != null) {
            if (i5 == -1 || i5 >= 0) {
                H(20, new D1.D(this, q5, i5), this.f17856k.f215a.d(), false);
            }
        }
    }

    @Override // A2.V
    public final void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
        x1.c.j(str);
        if (TextUtils.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN", str) && resultReceiver != null) {
            resultReceiver.send(0, this.f17852g.f17750j.b());
        } else {
            v1 v1Var = new v1(str, Bundle.EMPTY);
            I(v1Var, 0, new C1863E(this, v1Var, bundle, resultReceiver), this.f17856k.f215a.d());
        }
    }

    @Override // A2.V
    public final void e(String str, Bundle bundle) {
        v1 v1Var = new v1(str, Bundle.EMPTY);
        I(v1Var, 0, new E1.b(this, v1Var, bundle), this.f17856k.f215a.d());
    }

    @Override // A2.V
    public final void f() {
        H(12, new C0(this, 0), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final boolean g(Intent intent) {
        A2.k0 d5 = this.f17856k.f215a.d();
        d5.getClass();
        return this.f17852g.n(new C1912s0(d5, 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // A2.V
    public final void h() {
        H(1, new C0(this, 11), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void i() {
        H(1, new C0(this, 10), this.f17856k.f215a.d(), false);
    }

    @Override // A2.V
    public final void j(String str, Bundle bundle) {
        K(G(str, null, null, bundle), true);
    }

    @Override // A2.V
    public final void k(String str, Bundle bundle) {
        K(G(null, null, str, bundle), true);
    }

    @Override // A2.V
    public final void l(Uri uri, Bundle bundle) {
        K(G(null, uri, null, bundle), true);
    }

    @Override // A2.V
    public final void m() {
        H(2, new C0(this, 5), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void n(String str, Bundle bundle) {
        K(G(str, null, null, bundle), false);
    }

    @Override // A2.V
    public final void o(String str, Bundle bundle) {
        K(G(null, null, str, bundle), false);
    }

    @Override // A2.V
    public final void p(Uri uri, Bundle bundle) {
        K(G(null, uri, null, bundle), false);
    }

    @Override // A2.V
    public final void q(A2.Q q5) {
        if (q5 == null) {
            return;
        }
        H(20, new E1.b(this, 15, q5), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void r() {
        H(11, new C0(this, 4), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void s(long j5) {
        H(5, new D0(this, j5, 1), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void t(float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        H(13, new C1866H(this, f5, 2), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void u(A2.s0 s0Var) {
        v(s0Var);
    }

    @Override // A2.V
    public final void v(A2.s0 s0Var) {
        u1.Y q5 = AbstractC1913t.q(s0Var);
        if (q5 != null) {
            I(null, 40010, new C0(this, q5), this.f17856k.f215a.d());
            return;
        }
        x1.c.x("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + s0Var);
    }

    @Override // A2.V
    public final void w(int i5) {
        H(15, new F0(this, i5, 0), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void x(int i5) {
        H(14, new F0(this, i5, 1), this.f17856k.f215a.d(), true);
    }

    @Override // A2.V
    public final void y() {
        boolean M02 = this.f17852g.f17759s.M0(9);
        A2.e0 e0Var = this.f17856k;
        if (M02) {
            H(9, new C0(this, 8), e0Var.f215a.d(), true);
        } else {
            H(8, new C0(this, 9), e0Var.f215a.d(), true);
        }
    }

    @Override // A2.V
    public final void z() {
        boolean M02 = this.f17852g.f17759s.M0(7);
        A2.e0 e0Var = this.f17856k;
        if (M02) {
            H(7, new C0(this, 2), e0Var.f215a.d(), true);
        } else {
            H(6, new C0(this, 3), e0Var.f215a.d(), true);
        }
    }
}
