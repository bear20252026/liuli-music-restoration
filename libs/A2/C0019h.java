package A2;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import z2.C1879c0;
import z2.C1925z;

/* renamed from: A2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0019h extends MediaBrowser.ConnectionCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B2.C f224a;

    public C0019h(B2.C c5) {
        this.f224a = c5;
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [A2.e, java.lang.Object] */
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        InterfaceC0017f interfaceC0017f;
        B2.C c5 = this.f224a;
        C0020i c0020i = (C0020i) c5.f451p;
        int i5 = 0;
        if (c0020i != null) {
            MediaBrowser mediaBrowser = c0020i.f226b;
            try {
                Bundle extras = mediaBrowser.getExtras();
                if (extras != null) {
                    extras.getInt("extra_service_version", 0);
                    IBinder binder = extras.getBinder("extra_messenger");
                    if (binder != null) {
                        E.v vVar = new E.v(binder, c0020i.f227c);
                        c0020i.f230f = vVar;
                        HandlerC0018g handlerC0018g = c0020i.f228d;
                        Messenger messenger = new Messenger(handlerC0018g);
                        c0020i.f231g = messenger;
                        handlerC0018g.getClass();
                        handlerC0018g.f220c = new WeakReference(messenger);
                        try {
                            Context context = c0020i.f225a;
                            Bundle bundle = new Bundle();
                            bundle.putString("data_package_name", context.getPackageName());
                            bundle.putInt("data_calling_pid", Process.myPid());
                            bundle.putBundle("data_root_hints", (Bundle) vVar.f1835p);
                            vVar.K(6, bundle, messenger);
                        } catch (RemoteException unused) {
                            Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                        }
                    }
                    IBinder binder2 = extras.getBinder("extra_session_binder");
                    int i6 = W.f186d;
                    if (binder2 == null) {
                        interfaceC0017f = null;
                    } else {
                        IInterface queryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0017f)) {
                            ?? obj = new Object();
                            obj.f213c = binder2;
                            interfaceC0017f = obj;
                        } else {
                            interfaceC0017f = (InterfaceC0017f) queryLocalInterface;
                        }
                    }
                    if (interfaceC0017f != null) {
                        MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                        x1.c.i(sessionToken != null);
                        if (!(sessionToken instanceof MediaSession.Token)) {
                            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
                        }
                        c0020i.f232h = new d0(sessionToken, interfaceC0017f);
                    }
                }
            } catch (IllegalStateException e5) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e5);
            }
        }
        C1879c0 c1879c0 = (C1879c0) c5.f452q;
        C0023l c0023l = c1879c0.f18018h;
        if (c0023l != null) {
            C0020i c0020i2 = c0023l.f241a;
            if (c0020i2.f232h == null) {
                MediaSession.Token sessionToken2 = c0020i2.f226b.getSessionToken();
                x1.c.i(sessionToken2 != null);
                if (!(sessionToken2 instanceof MediaSession.Token)) {
                    throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
                }
                c0020i2.f232h = new d0(sessionToken2, null);
            }
            D1.A a5 = new D1.A(c1879c0, 14, c0020i2.f232h);
            C1925z c1925z = c1879c0.f18012b;
            c1925z.S0(a5);
            c1925z.f18318e.post(new z2.Y(c1879c0, i5));
        }
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        B2.C c5 = this.f224a;
        Object obj = c5.f451p;
        ((C1879c0) c5.f452q).f18012b.R0();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        B2.C c5 = this.f224a;
        C0020i c0020i = (C0020i) c5.f451p;
        if (c0020i != null) {
            c0020i.f230f = null;
            c0020i.f231g = null;
            c0020i.f232h = null;
            HandlerC0018g handlerC0018g = c0020i.f228d;
            handlerC0018g.getClass();
            handlerC0018g.f220c = new WeakReference(null);
        }
        ((C1879c0) c5.f452q).f18012b.R0();
    }
}
