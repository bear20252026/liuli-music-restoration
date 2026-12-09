package A2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import c.C0556d;
import g1.C0749b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: A2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0035y implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f321n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0032v f322o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f323p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Bundle f324q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0032v f325r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f326s;

    public RunnableC0035y(C0032v c0032v, C0032v c0032v2, String str, IBinder iBinder, Bundle bundle) {
        this.f325r = c0032v;
        this.f322o = c0032v2;
        this.f323p = str;
        this.f326s = iBinder;
        this.f324q = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f321n) {
            case 0:
                IBinder binder = ((Messenger) this.f322o.f311n).getBinder();
                C0032v c0032v = this.f325r;
                C0026o c0026o = (C0026o) ((C) c0032v.f311n).f143r.get(binder);
                if (c0026o == null) {
                    Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f323p);
                    return;
                }
                C c5 = (C) c0032v.f311n;
                c5.getClass();
                HashMap hashMap = c0026o.f266f;
                String str = this.f323p;
                List list = (List) hashMap.get(str);
                if (list == null) {
                    list = new ArrayList();
                }
                Iterator it = list.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    IBinder iBinder = (IBinder) this.f326s;
                    Bundle bundle = this.f324q;
                    if (!hasNext) {
                        list.add(new C0749b(iBinder, bundle));
                        hashMap.put(str, list);
                        C0024m c0024m = new C0024m(c5, str, c0026o, str, bundle);
                        c5.f144s = c0026o;
                        if (bundle == null) {
                            c0024m.b();
                        } else {
                            c0024m.f248c = 1;
                            c0024m.b();
                        }
                        c5.f144s = null;
                        if (c0024m.f247b) {
                            c5.f144s = null;
                            return;
                        }
                        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + c0026o.f261a + " id=" + str);
                    }
                    C0749b c0749b = (C0749b) it.next();
                    if (iBinder == c0749b.f9695a) {
                        Bundle bundle2 = (Bundle) c0749b.f9696b;
                        if (bundle == bundle2) {
                            return;
                        }
                        if (bundle == null) {
                            x1.c.j(bundle2);
                            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle2 == null) {
                            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                return;
                            }
                        } else if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                            return;
                        }
                    }
                }
                break;
            default:
                IBinder binder2 = ((Messenger) this.f322o.f311n).getBinder();
                C0032v c0032v2 = this.f325r;
                C0026o c0026o2 = (C0026o) ((C) c0032v2.f311n).f143r.get(binder2);
                Bundle bundle3 = this.f324q;
                if (c0026o2 == null) {
                    Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f323p + ", extras=" + bundle3);
                    return;
                }
                C c6 = (C) c0032v2.f311n;
                c6.f144s = c0026o2;
                if (bundle3 == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                ((C0556d) this.f326s).d(-1, null);
                c6.f144s = null;
                return;
        }
    }

    public RunnableC0035y(C0032v c0032v, C0032v c0032v2, String str, Bundle bundle, C0556d c0556d) {
        this.f325r = c0032v;
        this.f322o = c0032v2;
        this.f323p = str;
        this.f324q = bundle;
        this.f326s = c0556d;
    }
}
