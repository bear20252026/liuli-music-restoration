/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】A2.W
 */
package A2;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.liuli.music.data.RecommendEngine;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class W extends Binder implements InterfaceC0017f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f186d = 0;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f187c;

    public W(X x4) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.f187c = new AtomicReference(x4);
    }

    @Override // A2.InterfaceC0017f
    public final String A() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final Bundle A0() {
        Bundle bundle;
        X x4 = (X) this.f187c.get();
        if (x4 == null || (bundle = x4.f192e) == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    @Override // A2.InterfaceC0017f
    public final void B0(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final long C0() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void D(InterfaceC0015d interfaceC0015d) {
        X x4 = (X) this.f187c.get();
        if (x4 == null || interfaceC0015d == null) {
            return;
        }
        x4.f193f.unregister(interfaceC0015d);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (x4.f191d) {
        }
    }

    @Override // A2.InterfaceC0017f
    public final void D0(Q q5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void E(boolean z4) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void F0(String str, Bundle bundle, c0 c0Var) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void G0(long j5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void H(int i5, int i6, String str) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void H0(Q q5, int i5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void I(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void I0(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final m0 K0() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void L0() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void N0(Uri uri, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final boolean P() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void R(InterfaceC0015d interfaceC0015d) {
        X x4 = (X) this.f187c.get();
        if (x4 == null || interfaceC0015d == null) {
            return;
        }
        x4.f193f.register(interfaceC0015d, new k0(Binder.getCallingPid(), Binder.getCallingUid(), "android.media.session.MediaController"));
        synchronized (x4.f191d) {
        }
    }

    @Override // A2.InterfaceC0017f
    public final PendingIntent S() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final int T() {
        X x4 = (X) this.f187c.get();
        if (x4 != null) {
            return x4.f198k;
        }
        return -1;
    }

    @Override // A2.InterfaceC0017f
    public final void T0(int i5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void U(int i5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final int V() {
        return 0;
    }

    @Override // A2.InterfaceC0017f
    public final void W(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final boolean Y() {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // A2.InterfaceC0017f
    public final void b() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final r0 e() {
        X x4 = (X) this.f187c.get();
        if (x4 == null) {
            return null;
        }
        r0 r0Var = x4.f194g;
        S s5 = x4.f196i;
        if (r0Var == null) {
            return r0Var;
        }
        long j5 = r0Var.f293o;
        long j6 = -1;
        if (j5 == -1) {
            return r0Var;
        }
        int i5 = r0Var.f292n;
        if (i5 != 3 && i5 != 4 && i5 != 5) {
            return r0Var;
        }
        if (r0Var.f299u <= 0) {
            return r0Var;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j7 = (r0Var.f295q * ((float) (elapsedRealtime - r7))) + j5;
        if (s5 != null && s5.f178n.containsKey("android.media.metadata.DURATION")) {
            j6 = s5.a("android.media.metadata.DURATION");
        }
        long j8 = (j6 < 0 || j7 <= j6) ? j7 < 0 ? 0L : j7 : j6;
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = r0Var.f300v;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new r0(r0Var.f292n, j8, r0Var.f294p, r0Var.f295q, r0Var.f296r, r0Var.f297s, r0Var.f298t, elapsedRealtime, arrayList, r0Var.f301w, r0Var.f302x);
    }

    @Override // A2.InterfaceC0017f
    public final void f() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void f1(s0 s0Var, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void g(int i5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void h() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final int i() {
        X x4 = (X) this.f187c.get();
        if (x4 != null) {
            return x4.f197j;
        }
        return -1;
    }

    @Override // A2.InterfaceC0017f
    public final void i0(s0 s0Var) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void k(long j5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void l(float f5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final List l0() {
        return null;
    }

    @Override // A2.InterfaceC0017f
    public final Bundle m() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final boolean m1(KeyEvent keyEvent) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final String n() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void next() {
        throw new AssertionError();
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [A2.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [A2.c, java.lang.Object] */
    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        InterfaceC0015d interfaceC0015d = null;
        InterfaceC0015d interfaceC0015d2 = null;
        switch (i5) {
            case 1:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                F0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? c0.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                boolean m12 = m1(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(m12 ? 1 : 0);
                return true;
            case 3:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0015d)) {
                        ?? obj = new Object();
                        obj.f207c = readStrongBinder;
                        interfaceC0015d2 = obj;
                    } else {
                        interfaceC0015d2 = (InterfaceC0015d) queryLocalInterface;
                    }
                }
                R(interfaceC0015d2);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof InterfaceC0015d)) {
                        ?? obj2 = new Object();
                        obj2.f207c = readStrongBinder2;
                        interfaceC0015d = obj2;
                    } else {
                        interfaceC0015d = (InterfaceC0015d) queryLocalInterface2;
                    }
                }
                D(interfaceC0015d);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case AbstractC1557c.f15657f /* 5 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                boolean P4 = P();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(P4 ? 1 : 0);
                return true;
            case AbstractC1557c.f15655d /* 6 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                String n5 = n();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeString(n5);
                return true;
            case 7:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                String A4 = A();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeString(A4);
                return true;
            case 8:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                PendingIntent S4 = S();
                parcel2.getClass();
                parcel2.writeNoException();
                if (S4 != null) {
                    parcel2.writeInt(1);
                    S4.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case AbstractC1557c.f15654c /* 9 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                long C02 = C0();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeLong(C02);
                return true;
            case AbstractC1557c.f15656e /* 10 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                m0 K02 = K0();
                parcel2.getClass();
                parcel2.writeNoException();
                if (K02 != null) {
                    parcel2.writeInt(1);
                    K02.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                s(parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 12:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                H(parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 13:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                f();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 14:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                B0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 15:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                I0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 16:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                N0(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                G0(parcel.readLong());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 18:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                h();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 19:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                stop();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 20:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                next();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 21:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                previous();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 22:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                L0();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 23:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                p0();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 24:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                k(parcel.readLong());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                i0(parcel.readInt() != 0 ? s0.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 26:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                r(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 27:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                S x02 = x0();
                parcel2.getClass();
                parcel2.writeNoException();
                if (x02 != null) {
                    parcel2.writeInt(1);
                    parcel2.writeBundle(x02.f178n);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 28:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                r0 e5 = e();
                parcel2.getClass();
                parcel2.writeNoException();
                if (e5 != null) {
                    parcel2.writeInt(1);
                    e5.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 29:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                List l02 = l0();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeTypedList(l02);
                return true;
            case RecommendEngine.TARGET /* 30 */:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                CharSequence r02 = r0();
                parcel2.getClass();
                parcel2.writeNoException();
                if (r02 != null) {
                    parcel2.writeInt(1);
                    TextUtils.writeToParcel(r02, parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 31:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                Bundle m2 = m();
                parcel2.getClass();
                parcel2.writeNoException();
                if (m2 != null) {
                    parcel2.writeInt(1);
                    m2.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 32:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int V4 = V();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(V4);
                return true;
            case 33:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                b();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 34:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                z0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 35:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                W(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 36:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                I(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 37:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int i7 = i();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(i7);
                return true;
            case 38:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                g(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 40:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel.readInt();
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 41:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                D0(parcel.readInt() != 0 ? Q.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 42:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                H0(parcel.readInt() != 0 ? Q.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 43:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                u0(parcel.readInt() != 0 ? Q.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 44:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                U(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 45:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                boolean Y4 = Y();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(Y4 ? 1 : 0);
                return true;
            case 46:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                E(parcel.readInt() != 0);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 47:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int T3 = T();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(T3);
                return true;
            case 48:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                T0(parcel.readInt());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 49:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                l(parcel.readFloat());
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            case 50:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                Bundle A0 = A0();
                parcel2.getClass();
                parcel2.writeNoException();
                if (A0 != null) {
                    parcel2.writeInt(1);
                    A0.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 51:
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                f1(parcel.readInt() != 0 ? s0.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i5, parcel, parcel2, i6);
        }
    }

    @Override // A2.InterfaceC0017f
    public final void p0() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void previous() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void r(String str, Bundle bundle) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final CharSequence r0() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void s(int i5, int i6, String str) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void stop() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void u0(Q q5) {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final S x0() {
        throw new AssertionError();
    }

    @Override // A2.InterfaceC0017f
    public final void z0(String str, Bundle bundle) {
        throw new AssertionError();
    }
}
