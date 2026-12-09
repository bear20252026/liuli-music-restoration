package z2;

import D1.RunnableC0117b;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.ref.WeakReference;
import u1.C1528o;

/* renamed from: z2.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1887f0 extends Binder implements InterfaceC1902n {

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f18039c;

    public BinderC1887f0(V v4) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.f18039c = new WeakReference(v4);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [z2.n, java.lang.Object, z2.m] */
    public static InterfaceC1902n n1(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1902n)) {
            return (InterfaceC1902n) queryLocalInterface;
        }
        ?? obj = new Object();
        obj.f18123c = iBinder;
        return obj;
    }

    @Override // z2.InterfaceC1902n
    public final void P0(int i5, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            o1(new C1882d0(u1.T.c(bundle)));
        } catch (RuntimeException e5) {
            x1.c.y("MediaControllerStub", "Ignoring malformed Bundle for Commands", e5);
        }
    }

    @Override // z2.InterfaceC1902n
    public final void V0(int i5, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            o1(new D1.G(21, y1.b(bundle)));
        } catch (RuntimeException e5) {
            x1.c.y("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e5);
        }
    }

    @Override // z2.InterfaceC1902n
    public final void W0(int i5, Bundle bundle, boolean z4) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(l1.f18119d, z4);
        bundle2.putBoolean(l1.f18120e, true);
        d1(i5, bundle, bundle2);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // z2.InterfaceC1902n
    public final void c(int i5) {
        o1(new C1528o(21));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[Catch: RuntimeException -> 0x004a, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x004a, blocks: (B:5:0x0007, B:11:0x0022, B:21:0x0014, B:24:0x0019), top: B:4:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[RETURN] */
    @Override // z2.InterfaceC1902n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d1(int r5, android.os.Bundle r6, android.os.Bundle r7) {
        /*
            r4 = this;
            java.lang.String r5 = "MediaControllerStub"
            if (r6 == 0) goto L50
            if (r7 != 0) goto L7
            goto L50
        L7:
            java.lang.ref.WeakReference r0 = r4.f18039c     // Catch: java.lang.RuntimeException -> L4a
            java.lang.Object r0 = r0.get()     // Catch: java.lang.RuntimeException -> L4a
            z2.V r0 = (z2.V) r0     // Catch: java.lang.RuntimeException -> L4a
            r1 = -1
            if (r0 != 0) goto L14
        L12:
            r0 = r1
            goto L1f
        L14:
            z2.B1 r0 = r0.f17922k     // Catch: java.lang.RuntimeException -> L4a
            if (r0 != 0) goto L19
            goto L12
        L19:
            z2.A1 r0 = r0.f17769a     // Catch: java.lang.RuntimeException -> L4a
            int r0 = r0.g()     // Catch: java.lang.RuntimeException -> L4a
        L1f:
            if (r0 != r1) goto L22
            return
        L22:
            z2.n1 r6 = z2.n1.r(r0, r6)     // Catch: java.lang.RuntimeException -> L4a
            z2.l1 r0 = new z2.l1     // Catch: java.lang.RuntimeException -> L43
            java.lang.String r1 = z2.l1.f18119d     // Catch: java.lang.RuntimeException -> L43
            r2 = 0
            boolean r1 = r7.getBoolean(r1, r2)     // Catch: java.lang.RuntimeException -> L43
            java.lang.String r3 = z2.l1.f18120e     // Catch: java.lang.RuntimeException -> L43
            boolean r7 = r7.getBoolean(r3, r2)     // Catch: java.lang.RuntimeException -> L43
            r0.<init>(r1, r7)     // Catch: java.lang.RuntimeException -> L43
            E1.b r5 = new E1.b
            r7 = 12
            r5.<init>(r6, r7, r0)
            r4.o1(r5)
            return
        L43:
            r6 = move-exception
            java.lang.String r7 = "Ignoring malformed Bundle for BundlingExclusions"
            x1.c.y(r5, r7, r6)
            return
        L4a:
            r6 = move-exception
            java.lang.String r7 = "Ignoring malformed Bundle for PlayerInfo"
            x1.c.y(r5, r7, r6)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.BinderC1887f0.d1(int, android.os.Bundle, android.os.Bundle):void");
    }

    @Override // z2.InterfaceC1902n
    public final void h1(int i5, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            p1(i5, z1.a(bundle));
        } catch (RuntimeException e5) {
            x1.c.y("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e5);
        }
    }

    public final void o1(InterfaceC1885e0 interfaceC1885e0) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            V v4 = (V) this.f18039c.get();
            if (v4 == null) {
                return;
            }
            x1.y.I(v4.f17912a.f18318e, new D1.A(v4, 15, interfaceC1885e0));
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0185 A[Catch: RuntimeException -> 0x01a2, TryCatch #0 {RuntimeException -> 0x01a2, blocks: (B:69:0x0169, B:74:0x0185, B:75:0x0189, B:77:0x018f, B:79:0x01a4, B:82:0x0176, B:85:0x017b), top: B:68:0x0169 }] */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTransact(int r5, android.os.Parcel r6, android.os.Parcel r7, int r8) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.BinderC1887f0.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }

    public final void p1(int i5, Object obj) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            V v4 = (V) this.f18039c.get();
            if (v4 == null) {
                return;
            }
            v4.f17913b.d(i5, obj);
            v4.f17912a.S0(new RunnableC0117b(i5, 2, v4));
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // z2.InterfaceC1902n
    public final void q(int i5) {
        o1(new C1528o(22));
    }

    @Override // z2.InterfaceC1902n
    public final void s0(int i5, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            o1(new D1.G(20, C1894j.a(bundle)));
        } catch (RuntimeException e5) {
            x1.c.y("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e5);
            q(i5);
        }
    }

    @Override // z2.InterfaceC1902n
    public final void u(int i5, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            p1(i5, C1915u.a(bundle));
        } catch (RuntimeException e5) {
            x1.c.y("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e5);
        }
    }
}
