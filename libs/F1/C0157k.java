package F1;

import A2.C0032v;
import D1.t0;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import u1.C1518e;

/* renamed from: F1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2434a;

    /* renamed from: b, reason: collision with root package name */
    public final D1.G f2435b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f2436c;

    /* renamed from: d, reason: collision with root package name */
    public final C0154h f2437d;

    /* renamed from: e, reason: collision with root package name */
    public final C0156j f2438e;

    /* renamed from: f, reason: collision with root package name */
    public final C0155i f2439f;

    /* renamed from: g, reason: collision with root package name */
    public C0152f f2440g;

    /* renamed from: h, reason: collision with root package name */
    public C0158l f2441h;

    /* renamed from: i, reason: collision with root package name */
    public C1518e f2442i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2443j;

    public C0157k(Context context, D1.G g5, C1518e c1518e, C0158l c0158l) {
        Context applicationContext = context.getApplicationContext();
        this.f2434a = applicationContext;
        this.f2435b = g5;
        this.f2442i = c1518e;
        this.f2441h = c0158l;
        Handler handler = new Handler(x1.y.q(), null);
        this.f2436c = handler;
        int i5 = x1.y.f16720a;
        this.f2437d = i5 >= 23 ? new C0154h(this) : null;
        this.f2438e = i5 >= 21 ? new C0156j(0, this) : null;
        C0152f c0152f = C0152f.f2423c;
        String str = x1.y.f16722c;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f2439f = uriFor != null ? new C0155i(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final void a(C0152f c0152f) {
        t0 t0Var;
        boolean z4;
        M1.u uVar;
        if (!this.f2443j || c0152f.equals(this.f2440g)) {
            return;
        }
        this.f2440g = c0152f;
        V v4 = (V) this.f2435b.f1337o;
        v4.getClass();
        Looper myLooper = Looper.myLooper();
        Looper looper = v4.f2358i0;
        if (looper != myLooper) {
            String name = looper == null ? "null" : looper.getThread().getName();
            throw new IllegalStateException("Current looper (" + (myLooper == null ? "null" : myLooper.getThread().getName()) + ") is not the playback looper (" + name + ")");
        }
        if (c0152f.equals(v4.f2376x)) {
            return;
        }
        v4.f2376x = c0152f;
        C0032v c0032v = v4.f2371s;
        if (c0032v != null) {
            Y y2 = (Y) c0032v.f311n;
            synchronized (y2.f1540n) {
                t0Var = y2.f1539D;
            }
            if (t0Var != null) {
                M1.p pVar = (M1.p) t0Var;
                synchronized (pVar.f5395c) {
                    z4 = pVar.f5399g.f5362w0;
                }
                if (!z4 || (uVar = pVar.f5410a) == null) {
                    return;
                }
                ((D1.U) uVar).f1462u.e(26);
            }
        }
    }

    public final void b(AudioDeviceInfo audioDeviceInfo) {
        C0158l c0158l = this.f2441h;
        if (x1.y.a(audioDeviceInfo, c0158l == null ? null : c0158l.f2444a)) {
            return;
        }
        C0158l c0158l2 = audioDeviceInfo != null ? new C0158l(audioDeviceInfo) : null;
        this.f2441h = c0158l2;
        a(C0152f.c(this.f2434a, this.f2442i, c0158l2));
    }
}
