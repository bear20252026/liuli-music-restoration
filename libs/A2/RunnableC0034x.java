package A2;

import android.os.IBinder;
import android.os.Messenger;

/* renamed from: A2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0034x implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f318n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0032v f319o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0032v f320p;

    public /* synthetic */ RunnableC0034x(C0032v c0032v, C0032v c0032v2, int i5) {
        this.f318n = i5;
        this.f320p = c0032v;
        this.f319o = c0032v2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f318n) {
            case 0:
                C0026o c0026o = (C0026o) ((C) this.f320p.f311n).f143r.remove(((Messenger) this.f319o.f311n).getBinder());
                if (c0026o != null) {
                    C0032v c0032v = c0026o.f265e;
                    c0032v.getClass();
                    ((Messenger) c0032v.f311n).getBinder().unlinkToDeath(c0026o, 0);
                    return;
                }
                return;
            default:
                IBinder binder = ((Messenger) this.f319o.f311n).getBinder();
                C0026o c0026o2 = (C0026o) ((C) this.f320p.f311n).f143r.remove(binder);
                if (c0026o2 != null) {
                    binder.unlinkToDeath(c0026o2, 0);
                    return;
                }
                return;
        }
    }
}
