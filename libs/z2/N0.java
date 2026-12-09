package z2;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class N0 extends Binder implements r {

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f17870c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f17871d;

    /* renamed from: e, reason: collision with root package name */
    public final A2.l0 f17872e;

    /* renamed from: f, reason: collision with root package name */
    public final Set f17873f;

    public N0(O0 o02) {
        attachInterface(this, "androidx.media3.session.IMediaSessionService");
        this.f17870c = new WeakReference(o02);
        Context applicationContext = o02.getApplicationContext();
        this.f17871d = new Handler(applicationContext.getMainLooper());
        this.f17872e = A2.l0.a(applicationContext);
        this.f17873f = Collections.synchronizedSet(new HashSet());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [z2.q, z2.r, java.lang.Object] */
    public static r n1(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSessionService");
        if (queryLocalInterface != null && (queryLocalInterface instanceof r)) {
            return (r) queryLocalInterface;
        }
        ?? obj = new Object();
        obj.f18213c = iBinder;
        return obj;
    }

    @Override // z2.r
    public final void R0(InterfaceC1902n interfaceC1902n, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            C1890h a5 = C1890h.a(bundle);
            if (this.f17870c.get() == null) {
                try {
                    interfaceC1902n.q(0);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            }
            int callingPid = Binder.getCallingPid();
            int callingUid = Binder.getCallingUid();
            long clearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = a5.f18063d;
            }
            A2.k0 k0Var = new A2.k0(callingPid, callingUid, a5.f18062c);
            boolean b5 = this.f17872e.b(k0Var);
            this.f17873f.add(interfaceC1902n);
            try {
                this.f17871d.post(new RunnableC1893i0(1, this, interfaceC1902n, k0Var, a5, b5));
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e5) {
            x1.c.y("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e5);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 >= 1 && i5 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
        }
        if (i5 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSessionService");
            return true;
        }
        if (i5 != 3001) {
            return super.onTransact(i5, parcel, parcel2, i6);
        }
        R0(BinderC1887f0.n1(parcel.readStrongBinder()), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }
}
