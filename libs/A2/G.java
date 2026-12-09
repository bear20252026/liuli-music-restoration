package A2;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;
import z2.z1;

/* loaded from: classes.dex */
public final class G extends ResultReceiver {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f152n = 0;

    /* renamed from: o, reason: collision with root package name */
    public Object f153o;

    public /* synthetic */ G(Handler handler) {
        super(handler);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [A2.e, java.lang.Object] */
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i5, Bundle bundle) {
        InterfaceC0017f interfaceC0017f;
        switch (this.f152n) {
            case 0:
                I i6 = (I) ((WeakReference) this.f153o).get();
                if (i6 == null || bundle == null) {
                    return;
                }
                synchronized (i6.f157b) {
                    d0 d0Var = i6.f160e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i7 = W.f186d;
                    J2.d dVar = null;
                    if (binder == null) {
                        interfaceC0017f = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0017f)) {
                            ?? obj = new Object();
                            obj.f213c = binder;
                            interfaceC0017f = obj;
                        } else {
                            interfaceC0017f = (InterfaceC0017f) queryLocalInterface;
                        }
                    }
                    synchronized (d0Var.f209n) {
                        d0Var.f211p = interfaceC0017f;
                    }
                    d0 d0Var2 = i6.f160e;
                    try {
                        Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                        if (bundle2 != null) {
                            bundle2.setClassLoader(J2.a.class.getClassLoader());
                            Parcelable parcelable = bundle2.getParcelable("a");
                            if (!(parcelable instanceof ParcelImpl)) {
                                throw new IllegalArgumentException("Invalid parcel");
                            }
                            dVar = ((ParcelImpl) parcelable).f8605n;
                        }
                    } catch (RuntimeException unused) {
                    }
                    synchronized (d0Var2.f209n) {
                        d0Var2.f212q = dVar;
                    }
                    i6.a();
                }
                return;
            default:
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                ((g3.C) this.f153o).l(new z1(i5, bundle));
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Handler handler, g3.C c5) {
        super(handler);
        this.f153o = c5;
    }
}
