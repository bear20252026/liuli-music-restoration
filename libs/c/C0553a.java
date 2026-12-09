package c;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: c.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0553a implements InterfaceC0554b {

    /* renamed from: c, reason: collision with root package name */
    public IBinder f8756c;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8756c;
    }

    @Override // c.InterfaceC0554b
    public final void j1(int i5, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0554b.f8757b);
            obtain.writeInt(i5);
            if (bundle != null) {
                obtain.writeInt(1);
                bundle.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f8756c.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
