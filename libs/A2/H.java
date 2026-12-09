package A2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import v.AbstractC1557c;
import z2.C1873a0;

/* loaded from: classes.dex */
public final class H extends Binder implements InterfaceC0015d {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f154d = 0;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f155c;

    public H(C1873a0 c1873a0) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.f155c = new WeakReference(c1873a0);
    }

    @Override // A2.InterfaceC0015d
    public final void C(S s5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0015d
    public final void N(r0 r0Var) {
        C1873a0 c1873a0 = (C1873a0) this.f155c.get();
        if (c1873a0 != null) {
            c1873a0.i(2, r0Var, null);
        }
    }

    @Override // A2.InterfaceC0015d
    public final void a(int i5) {
        C1873a0 c1873a0 = (C1873a0) this.f155c.get();
        if (c1873a0 != null) {
            c1873a0.i(9, Integer.valueOf(i5), null);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // A2.InterfaceC0015d
    public final void e0(int i5) {
        C1873a0 c1873a0 = (C1873a0) this.f155c.get();
        if (c1873a0 != null) {
            c1873a0.i(12, Integer.valueOf(i5), null);
        }
    }

    @Override // A2.InterfaceC0015d
    public final void g0(Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0015d
    public final void k0(ArrayList arrayList) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0015d
    public final void m0(m0 m0Var) {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        WeakReference weakReference = this.f155c;
        switch (i5) {
            case 1:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                String readString = parcel.readString();
                Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
                C1873a0 c1873a0 = (C1873a0) weakReference.get();
                if (c1873a0 != null) {
                    c1873a0.i(1, readString, bundle);
                }
                return true;
            case 2:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                z();
                return true;
            case 3:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                N(parcel.readInt() != 0 ? r0.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 4:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                C(parcel.readInt() != 0 ? S.CREATOR.createFromParcel(parcel) : null);
                return true;
            case AbstractC1557c.f15657f /* 5 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                k0(parcel.createTypedArrayList(b0.CREATOR));
                return true;
            case AbstractC1557c.f15655d /* 6 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                p(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                return true;
            case 7:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                g0(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 8:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                m0(parcel.readInt() != 0 ? m0.CREATOR.createFromParcel(parcel) : null);
                return true;
            case AbstractC1557c.f15654c /* 9 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                a(parcel.readInt());
                return true;
            case AbstractC1557c.f15656e /* 10 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                parcel.readInt();
                return true;
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                boolean z4 = parcel.readInt() != 0;
                C1873a0 c1873a02 = (C1873a0) weakReference.get();
                if (c1873a02 != null) {
                    c1873a02.i(11, Boolean.valueOf(z4), null);
                }
                return true;
            case 12:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                e0(parcel.readInt());
                return true;
            case 13:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                C1873a0 c1873a03 = (C1873a0) weakReference.get();
                if (c1873a03 != null) {
                    c1873a03.i(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i5, parcel, parcel2, i6);
        }
    }

    @Override // A2.InterfaceC0015d
    public final void p(CharSequence charSequence) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0015d
    public final void z() {
        throw new AssertionError();
    }
}
