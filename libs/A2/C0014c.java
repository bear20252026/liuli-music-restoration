package A2;

import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: A2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0014c implements InterfaceC0015d {

    /* renamed from: c, reason: collision with root package name */
    public IBinder f207c;

    @Override // A2.InterfaceC0015d
    public final void C(S s5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (s5 != null) {
                obtain.writeInt(1);
                obtain.writeBundle(s5.f178n);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f207c.transact(4, obtain, null, 1)) {
                int i5 = H.f154d;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // A2.InterfaceC0015d
    public final void N(r0 r0Var) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (r0Var != null) {
                obtain.writeInt(1);
                r0Var.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f207c.transact(3, obtain, null, 1)) {
                int i5 = H.f154d;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // A2.InterfaceC0015d
    public final void a(int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(i5);
            if (!this.f207c.transact(9, obtain, null, 1)) {
                int i6 = H.f154d;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f207c;
    }

    @Override // A2.InterfaceC0015d
    public final void e0(int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(i5);
            if (!this.f207c.transact(12, obtain, null, 1)) {
                int i6 = H.f154d;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // A2.InterfaceC0015d
    public final void k0(ArrayList arrayList) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeTypedList(arrayList);
            if (!this.f207c.transact(5, obtain, null, 1)) {
                int i5 = H.f154d;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // A2.InterfaceC0015d
    public final void m0(m0 m0Var) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (m0Var != null) {
                obtain.writeInt(1);
                m0Var.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f207c.transact(8, obtain, null, 1)) {
                int i5 = H.f154d;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // A2.InterfaceC0015d
    public final void p(CharSequence charSequence) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (charSequence != null) {
                obtain.writeInt(1);
                TextUtils.writeToParcel(charSequence, obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f207c.transact(6, obtain, null, 1)) {
                int i5 = H.f154d;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // A2.InterfaceC0015d
    public final void z() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (!this.f207c.transact(2, obtain, null, 1)) {
                int i5 = H.f154d;
            }
        } finally {
            obtain.recycle();
        }
    }
}
