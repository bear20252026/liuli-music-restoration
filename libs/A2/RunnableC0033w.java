package A2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;

/* renamed from: A2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0033w implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0032v f312n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f313o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f314p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f315q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Bundle f316r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C0032v f317s;

    public RunnableC0033w(int i5, int i6, C0032v c0032v, C0032v c0032v2, Bundle bundle, String str) {
        this.f317s = c0032v;
        this.f312n = c0032v2;
        this.f313o = str;
        this.f314p = i5;
        this.f315q = i6;
        this.f316r = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0032v c0032v = this.f312n;
        IBinder binder = ((Messenger) c0032v.f311n).getBinder();
        C0032v c0032v2 = this.f317s;
        ((C) c0032v2.f311n).f143r.remove(binder);
        C0026o c0026o = new C0026o((C) c0032v2.f311n, this.f313o, this.f314p, this.f315q, this.f312n);
        C c5 = (C) c0032v2.f311n;
        c5.f144s = c0026o;
        E.v a5 = c5.a(this.f316r);
        c5.f144s = null;
        String str = this.f313o;
        if (a5 == null) {
            Log.i("MBServiceCompat", "No root for client " + str + " from service " + RunnableC0033w.class.getName());
            try {
                c0032v.D(2, null);
                return;
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                return;
            }
        }
        try {
            c5.f143r.put(binder, c0026o);
            binder.linkToDeath(c0026o, 0);
            d0 d0Var = c5.f146u;
            if (d0Var != null) {
                Bundle bundle = (Bundle) a5.f1835p;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putInt("extra_service_version", 2);
                Bundle bundle2 = new Bundle();
                bundle2.putString("data_media_item_id", "androidx.media3.session.MediaLibraryService");
                bundle2.putParcelable("data_media_session_token", android.support.v4.media.session.b.j(d0Var, MediaSessionCompat$Token.CREATOR));
                bundle2.putBundle("data_root_hints", bundle);
                c0032v.D(1, bundle2);
            }
        } catch (RemoteException unused2) {
            Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + str);
            c5.f143r.remove(binder);
        }
    }
}
