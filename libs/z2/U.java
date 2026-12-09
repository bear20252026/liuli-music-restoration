package z2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class U implements ServiceConnection {

    /* renamed from: n, reason: collision with root package name */
    public final Bundle f17906n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V f17907o;

    public U(V v4, Bundle bundle) {
        this.f17907o = v4;
        this.f17906n = bundle;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C1925z c1925z = this.f17907o.f17912a;
        Objects.requireNonNull(c1925z);
        c1925z.S0(new F1.I(16, c1925z));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        V v4 = this.f17907o;
        try {
            try {
                boolean equals = v4.f17916e.f17769a.n().equals(componentName.getPackageName());
                C1925z c1925z = v4.f17912a;
                if (!equals) {
                    x1.c.n("MCImplBase", "Expected connection to " + v4.f17916e.f17769a.n() + " but is connected to " + componentName);
                    Objects.requireNonNull(c1925z);
                    c1925z.S0(new F1.I(16, c1925z));
                    return;
                }
                r n12 = N0.n1(iBinder);
                if (n12 != null) {
                    n12.R0(v4.f17914c, new C1890h(v4.f17915d.getPackageName(), Process.myPid(), this.f17906n).b());
                } else {
                    x1.c.n("MCImplBase", "Service interface is missing.");
                    Objects.requireNonNull(c1925z);
                    c1925z.S0(new F1.I(16, c1925z));
                }
            } catch (RemoteException unused) {
                x1.c.x("MCImplBase", "Service " + componentName + " has died prematurely");
                C1925z c1925z2 = v4.f17912a;
                Objects.requireNonNull(c1925z2);
                c1925z2.S0(new F1.I(16, c1925z2));
            }
        } catch (Throwable th) {
            C1925z c1925z3 = v4.f17912a;
            Objects.requireNonNull(c1925z3);
            c1925z3.S0(new F1.I(16, c1925z3));
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C1925z c1925z = this.f17907o.f17912a;
        Objects.requireNonNull(c1925z);
        c1925z.S0(new F1.I(16, c1925z));
    }
}
