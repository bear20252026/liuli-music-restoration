package A2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class A implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0032v f131n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f132o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f133p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f134q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0032v f135r;

    public A(int i5, int i6, C0032v c0032v, C0032v c0032v2, Bundle bundle, String str) {
        this.f135r = c0032v;
        this.f131n = c0032v2;
        this.f132o = i5;
        this.f133p = str;
        this.f134q = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0026o c0026o;
        IBinder binder = ((Messenger) this.f131n.f311n).getBinder();
        C0032v c0032v = this.f135r;
        ((C) c0032v.f311n).f143r.remove(binder);
        C c5 = (C) c0032v.f311n;
        Iterator it = c5.f142q.iterator();
        while (true) {
            c0026o = null;
            if (!it.hasNext()) {
                break;
            }
            C0026o c0026o2 = (C0026o) it.next();
            if (c0026o2.f263c == this.f132o) {
                if (TextUtils.isEmpty(this.f133p) || this.f134q <= 0) {
                    c0026o = new C0026o((C) c0032v.f311n, c0026o2.f261a, c0026o2.f262b, c0026o2.f263c, this.f131n);
                }
                it.remove();
            }
        }
        if (c0026o == null) {
            c0026o = new C0026o((C) c0032v.f311n, this.f133p, this.f134q, this.f132o, this.f131n);
        }
        c5.f143r.put(binder, c0026o);
        try {
            binder.linkToDeath(c0026o, 0);
        } catch (RemoteException unused) {
            Log.w("MBServiceCompat", "IBinder is already dead.");
        }
    }
}
