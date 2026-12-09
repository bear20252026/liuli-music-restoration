package c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: c.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0555c extends Binder implements InterfaceC0554b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f8758d = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0556d f8759c;

    public BinderC0555c(C0556d c0556d) {
        this.f8759c = c0556d;
        attachInterface(this, InterfaceC0554b.f8757b);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // c.InterfaceC0554b
    public final void j1(int i5, Bundle bundle) {
        C0556d c0556d = this.f8759c;
        c0556d.getClass();
        c0556d.a(i5, bundle);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        String str = InterfaceC0554b.f8757b;
        if (i5 >= 1 && i5 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i5 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i5 != 1) {
            return super.onTransact(i5, parcel, parcel2, i6);
        }
        j1(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }
}
