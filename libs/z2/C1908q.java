package z2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: z2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1908q implements r {

    /* renamed from: c, reason: collision with root package name */
    public IBinder f18213c;

    @Override // z2.r
    public final void R0(InterfaceC1902n interfaceC1902n, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSessionService");
            obtain.writeStrongInterface(interfaceC1902n);
            if (bundle != null) {
                obtain.writeInt(1);
                bundle.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f18213c.transact(3001, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18213c;
    }
}
