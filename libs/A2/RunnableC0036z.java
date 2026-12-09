package A2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import c.C0556d;
import g1.C0749b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: A2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0036z implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f327n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0032v f328o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f329p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f330q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0032v f331r;

    public /* synthetic */ RunnableC0036z(C0032v c0032v, C0032v c0032v2, String str, Object obj, int i5) {
        this.f327n = i5;
        this.f331r = c0032v;
        this.f328o = c0032v2;
        this.f329p = str;
        this.f330q = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f327n) {
            case 0:
                IBinder binder = ((Messenger) this.f328o.f311n).getBinder();
                C0032v c0032v = this.f331r;
                C0026o c0026o = (C0026o) ((C) c0032v.f311n).f143r.get(binder);
                if (c0026o == null) {
                    Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f329p);
                    return;
                }
                C c5 = (C) c0032v.f311n;
                c5.getClass();
                c5.f144s = c0026o;
                int i5 = 2 & 2;
                C0556d c0556d = (C0556d) this.f330q;
                if (i5 != 0) {
                    c0556d.d(-1, null);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("media_item", null);
                    c0556d.d(0, bundle);
                }
                c5.f144s = null;
                return;
            case 1:
                IBinder binder2 = ((Messenger) this.f328o.f311n).getBinder();
                C0032v c0032v2 = this.f331r;
                C0026o c0026o2 = (C0026o) ((C) c0032v2.f311n).f143r.get(binder2);
                if (c0026o2 == null) {
                    Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f329p);
                    return;
                } else {
                    C c6 = (C) c0032v2.f311n;
                    c6.getClass();
                    c6.f144s = c0026o2;
                    ((C0556d) this.f330q).d(-1, null);
                    c6.f144s = null;
                    return;
                }
            default:
                IBinder binder3 = ((Messenger) this.f328o.f311n).getBinder();
                C0032v c0032v3 = this.f331r;
                C0026o c0026o3 = (C0026o) ((C) c0032v3.f311n).f143r.get(binder3);
                String str = this.f329p;
                if (c0026o3 == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                    return;
                }
                C c7 = (C) c0032v3.f311n;
                c7.getClass();
                HashMap hashMap = c0026o3.f266f;
                IBinder iBinder = (IBinder) this.f330q;
                boolean z4 = false;
                try {
                    if (iBinder != null) {
                        List list = (List) hashMap.get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (iBinder == ((C0749b) it.next()).f9695a) {
                                    it.remove();
                                    z4 = true;
                                }
                            }
                            if (list.size() == 0) {
                                hashMap.remove(str);
                            }
                        }
                    } else if (hashMap.remove(str) != null) {
                        z4 = true;
                    }
                    if (z4) {
                        return;
                    }
                    Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                    return;
                } finally {
                    c7.f144s = null;
                }
        }
    }

    public RunnableC0036z(C0032v c0032v, C0032v c0032v2, String str, Bundle bundle, C0556d c0556d) {
        this.f327n = 1;
        this.f331r = c0032v;
        this.f328o = c0032v2;
        this.f329p = str;
        this.f330q = c0556d;
    }
}
