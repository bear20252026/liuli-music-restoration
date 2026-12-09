package A2;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.util.Log;
import java.util.List;

/* loaded from: classes.dex */
public class X {

    /* renamed from: a, reason: collision with root package name */
    public final MediaSession f188a;

    /* renamed from: b, reason: collision with root package name */
    public final W f189b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f190c;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f192e;

    /* renamed from: g, reason: collision with root package name */
    public r0 f194g;

    /* renamed from: h, reason: collision with root package name */
    public List f195h;

    /* renamed from: i, reason: collision with root package name */
    public S f196i;

    /* renamed from: j, reason: collision with root package name */
    public int f197j;

    /* renamed from: k, reason: collision with root package name */
    public int f198k;

    /* renamed from: l, reason: collision with root package name */
    public V f199l;

    /* renamed from: m, reason: collision with root package name */
    public k0 f200m;

    /* renamed from: d, reason: collision with root package name */
    public final Object f191d = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final RemoteCallbackList f193f = new RemoteCallbackList();

    public X(Context context, String str, Bundle bundle) {
        MediaSession a5 = a(context, str, bundle);
        this.f188a = a5;
        W w4 = new W(this);
        this.f189b = w4;
        this.f190c = new d0(a5.getSessionToken(), w4);
        this.f192e = bundle;
        a5.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final V b() {
        V v4;
        synchronized (this.f191d) {
            v4 = this.f199l;
        }
        return v4;
    }

    public final String c() {
        MediaSession mediaSession = this.f188a;
        try {
            return (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
        } catch (Exception e5) {
            Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e5);
            return null;
        }
    }

    public k0 d() {
        k0 k0Var;
        synchronized (this.f191d) {
            k0Var = this.f200m;
        }
        return k0Var;
    }

    public final r0 e() {
        return this.f194g;
    }

    public final void f(V v4, Handler handler) {
        synchronized (this.f191d) {
            try {
                this.f199l = v4;
                this.f188a.setCallback(v4 == null ? null : v4.f182b, handler);
                if (v4 != null) {
                    v4.C(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(k0 k0Var) {
        synchronized (this.f191d) {
            this.f200m = k0Var;
        }
    }
}
