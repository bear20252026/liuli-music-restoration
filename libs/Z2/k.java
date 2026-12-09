package Z2;

import B2.C;
import B2.C0045i;
import a.AbstractC0474a;
import a1.AbstractC0476b;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class k implements ComponentCallbacks2 {

    /* renamed from: n, reason: collision with root package name */
    public final WeakReference f8028n;

    /* renamed from: o, reason: collision with root package name */
    public Context f8029o;

    /* renamed from: p, reason: collision with root package name */
    public U2.e f8030p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f8031q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f8032r = true;

    public k(K2.l lVar) {
        this.f8028n = new WeakReference(lVar);
    }

    public final synchronized void a() {
        U2.e c0045i;
        try {
            K2.l lVar = (K2.l) this.f8028n.get();
            if (lVar == null) {
                b();
            } else if (this.f8030p == null) {
                if (lVar.f4661e.f8022b) {
                    Context context = lVar.f4657a;
                    ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC0476b.b(context, ConnectivityManager.class);
                    if (connectivityManager == null || AbstractC0474a.m(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        c0045i = new C0045i(23);
                    } else {
                        try {
                            c0045i = new C(connectivityManager, this);
                        } catch (Exception unused) {
                            c0045i = new C0045i(23);
                        }
                    }
                } else {
                    c0045i = new C0045i(23);
                }
                this.f8030p = c0045i;
                this.f8032r = c0045i.n();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f8031q) {
                return;
            }
            this.f8031q = true;
            Context context = this.f8029o;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            U2.e eVar = this.f8030p;
            if (eVar != null) {
                eVar.shutdown();
            }
            this.f8028n.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        if (((K2.l) this.f8028n.get()) == null) {
            b();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i5) {
        T2.d dVar;
        K2.l lVar = (K2.l) this.f8028n.get();
        if (lVar != null) {
            o3.g gVar = lVar.f4659c;
            if (gVar != null && (dVar = (T2.d) gVar.getValue()) != null) {
                dVar.f7225a.c(i5);
                dVar.f7226b.c(i5);
            }
        } else {
            b();
        }
    }
}
