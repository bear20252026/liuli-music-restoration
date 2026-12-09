package z2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.Surface;

/* renamed from: z2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1904o implements InterfaceC1906p {

    /* renamed from: c, reason: collision with root package name */
    public IBinder f18199c;

    @Override // z2.InterfaceC1906p
    public final void B(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3043, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void E0(InterfaceC1902n interfaceC1902n, int i5, int i6, long j5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeLong(j5);
            this.f18199c.transact(3039, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void F(InterfaceC1902n interfaceC1902n, int i5, int i6, IBinder iBinder) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeStrongBinder(iBinder);
            this.f18199c.transact(3032, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void G(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            this.f18199c.transact(3048, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void J(InterfaceC1902n interfaceC1902n, int i5, Surface surface) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, surface);
            this.f18199c.transact(3044, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void J0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, Bundle bundle2) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            k1.d(obtain, bundle2);
            this.f18199c.transact(3016, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void K(InterfaceC1902n interfaceC1902n, int i5, int i6, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            k1.d(obtain, bundle);
            this.f18199c.transact(3055, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void L(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3035, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void M(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7, int i8) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeInt(i7);
            obtain.writeInt(i8);
            this.f18199c.transact(3023, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void M0(InterfaceC1902n interfaceC1902n, int i5, boolean z4) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(z4 ? 1 : 0);
            this.f18199c.transact(3006, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void O(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3025, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void O0(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f18199c.transact(3037, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Q(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f18199c.transact(3053, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Q0(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f18199c.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void S0(InterfaceC1902n interfaceC1902n, int i5, float f5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeFloat(f5);
            this.f18199c.transact(3028, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void U0(InterfaceC1902n interfaceC1902n, int i5, IBinder iBinder, boolean z4) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeStrongBinder(iBinder);
            obtain.writeInt(z4 ? 1 : 0);
            this.f18199c.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void X(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f18199c.transact(3019, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void X0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, boolean z4) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            obtain.writeInt(z4 ? 1 : 0);
            this.f18199c.transact(3057, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Y0(InterfaceC1902n interfaceC1902n, int i5, long j5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeLong(j5);
            this.f18199c.transact(3038, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Z(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            this.f18199c.transact(3027, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Z0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3047, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void a0(InterfaceC1902n interfaceC1902n, int i5, boolean z4) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(z4 ? 1 : 0);
            this.f18199c.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void a1(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeInt(i7);
            this.f18199c.transact(3051, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18199c;
    }

    @Override // z2.InterfaceC1906p
    public final void b0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3036, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void b1(InterfaceC1902n interfaceC1902n, int i5, IBinder iBinder) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeStrongBinder(iBinder);
            this.f18199c.transact(3031, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void c0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void c1(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3040, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void d(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            this.f18199c.transact(3033, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void d0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3024, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void e1(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3004, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void f0(InterfaceC1902n interfaceC1902n, int i5, IBinder iBinder, int i6, long j5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeStrongBinder(iBinder);
            obtain.writeInt(i6);
            obtain.writeLong(j5);
            this.f18199c.transact(3012, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void g1(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3046, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void h0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3026, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void i1(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            this.f18199c.transact(3014, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void j(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3021, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void j0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3042, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void k1(InterfaceC1902n interfaceC1902n, int i5, int i6, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            k1.d(obtain, bundle);
            this.f18199c.transact(3030, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void l1(InterfaceC1902n interfaceC1902n, int i5, boolean z4, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(z4 ? 1 : 0);
            obtain.writeInt(i6);
            this.f18199c.transact(3054, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void n0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, boolean z4) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            obtain.writeInt(z4 ? 1 : 0);
            this.f18199c.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void o(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7, IBinder iBinder) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeInt(i7);
            obtain.writeStrongBinder(iBinder);
            this.f18199c.transact(3056, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void o0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            this.f18199c.transact(3015, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void q0(InterfaceC1902n interfaceC1902n) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            this.f18199c.transact(3045, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void t(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f18199c.transact(3052, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void t0(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeInt(i7);
            this.f18199c.transact(3020, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void v(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, long j5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            k1.d(obtain, bundle);
            obtain.writeLong(j5);
            this.f18199c.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void v0(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3041, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void w(InterfaceC1902n interfaceC1902n, int i5, boolean z4) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(z4 ? 1 : 0);
            this.f18199c.transact(3013, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void w0(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            this.f18199c.transact(3017, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void x(InterfaceC1902n interfaceC1902n, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            this.f18199c.transact(3034, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void y(InterfaceC1902n interfaceC1902n, int i5, float f5) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeFloat(f5);
            this.f18199c.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // z2.InterfaceC1906p
    public final void y0(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            obtain.writeStrongInterface(interfaceC1902n);
            obtain.writeInt(i5);
            obtain.writeInt(i6);
            obtain.writeInt(i7);
            this.f18199c.transact(3022, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
