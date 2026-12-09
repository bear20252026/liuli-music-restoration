package A2;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import z2.C1873a0;

/* loaded from: classes.dex */
public class I {

    /* renamed from: a, reason: collision with root package name */
    public final MediaController f156a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f157b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f158c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f159d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final d0 f160e;

    public I(Context context, d0 d0Var) {
        this.f160e = d0Var;
        Object obj = d0Var.f210o;
        obj.getClass();
        MediaController mediaController = new MediaController(context, (MediaSession.Token) obj);
        this.f156a = mediaController;
        if (d0Var.a() == null) {
            G g5 = new G(null);
            g5.f153o = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, g5);
        }
    }

    public final void a() {
        InterfaceC0017f a5 = this.f160e.a();
        if (a5 == null) {
            return;
        }
        ArrayList arrayList = this.f158c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1873a0 c1873a0 = (C1873a0) it.next();
            H h5 = new H(c1873a0);
            this.f159d.put(c1873a0, h5);
            c1873a0.f17976c = h5;
            try {
                a5.R(h5);
                c1873a0.i(13, null, null);
            } catch (RemoteException e5) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e5);
            }
        }
        arrayList.clear();
    }

    public final void b(C1873a0 c1873a0) {
        MediaController mediaController = this.f156a;
        E e5 = c1873a0.f17974a;
        e5.getClass();
        mediaController.unregisterCallback(e5);
        synchronized (this.f157b) {
            InterfaceC0017f a5 = this.f160e.a();
            if (a5 != null) {
                try {
                    H h5 = (H) this.f159d.remove(c1873a0);
                    if (h5 != null) {
                        c1873a0.f17976c = null;
                        a5.D(h5);
                    }
                } catch (RemoteException e6) {
                    Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e6);
                }
            } else {
                this.f158c.remove(c1873a0);
            }
        }
    }
}
