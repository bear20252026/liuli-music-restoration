package c;

import A2.C0021j;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* renamed from: c.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0556d implements Parcelable {
    public static final Parcelable.Creator<C0556d> CREATOR = new C0021j(19);

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC0554b f8760n;

    public void a(int i5, Bundle bundle) {
    }

    public final void d(int i5, Bundle bundle) {
        InterfaceC0554b interfaceC0554b = this.f8760n;
        if (interfaceC0554b != null) {
            try {
                interfaceC0554b.j1(i5, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        synchronized (this) {
            try {
                if (this.f8760n == null) {
                    this.f8760n = new BinderC0555c(this);
                }
                parcel.writeStrongBinder(this.f8760n.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
