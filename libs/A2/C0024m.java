package A2;

import android.os.Bundle;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import m.C1000e;

/* renamed from: A2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0024m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f246a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f247b;

    /* renamed from: c, reason: collision with root package name */
    public int f248c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0026o f249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f251f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f252g = null;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C f253h;

    public C0024m(C c5, Object obj, C0026o c0026o, String str, Bundle bundle) {
        this.f253h = c5;
        this.f249d = c0026o;
        this.f250e = str;
        this.f251f = bundle;
        this.f246a = obj;
    }

    public final void a() {
        C1000e c1000e = this.f253h.f143r;
        C0026o c0026o = this.f249d;
        C0032v c0032v = c0026o.f265e;
        c0032v.getClass();
        Object obj = c1000e.get(((Messenger) c0032v.f311n).getBinder());
        String str = c0026o.f261a;
        String str2 = this.f250e;
        if (obj != c0026o) {
            if (C.f138v) {
                Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str + " id=" + str2);
                return;
            }
            return;
        }
        int i5 = this.f248c & 1;
        Bundle bundle = this.f251f;
        if (i5 != 0) {
            boolean z4 = C.f138v;
        }
        try {
            C0032v c0032v2 = c0026o.f265e;
            Bundle bundle2 = this.f252g;
            c0032v2.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str2);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            c0032v2.D(3, bundle3);
        } catch (RemoteException unused) {
            Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str2 + " package=" + str);
        }
    }

    public final void b() {
        if (this.f247b) {
            throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f246a);
        }
        this.f247b = true;
        a();
    }
}
