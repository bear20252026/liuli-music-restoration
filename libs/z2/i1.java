package z2;

import D1.C0134t;
import D1.C0136v;
import D1.C0137w;
import D1.C0139y;
import D1.C0140z;
import G.C0182k;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import c3.AbstractC0582K;
import c3.C0579H;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import m.C1000e;
import u1.BinderC1520g;
import u1.C1518e;
import u1.C1528o;

/* loaded from: classes.dex */
public final class i1 extends Binder implements InterfaceC1906p {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f18077i = 0;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f18078c;

    /* renamed from: d, reason: collision with root package name */
    public final A2.l0 f18079d;

    /* renamed from: e, reason: collision with root package name */
    public final D2.a f18080e;

    /* renamed from: f, reason: collision with root package name */
    public final Set f18081f;

    /* renamed from: g, reason: collision with root package name */
    public c3.e0 f18082g;

    /* renamed from: h, reason: collision with root package name */
    public int f18083h;

    public i1(B0 b02) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.f18078c = new WeakReference(b02);
        this.f18079d = A2.l0.a(b02.f17746f);
        this.f18080e = new D2.a(b02);
        this.f18081f = Collections.synchronizedSet(new HashSet());
        this.f18082g = c3.e0.f8852v;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, g3.w] */
    public static g3.w r1(B0 b02, C1912s0 c1912s0, int i5, h1 h1Var, x1.e eVar) {
        if (b02.i()) {
            return g3.t.f9780o;
        }
        g3.w wVar = (g3.w) h1Var.f(b02, c1912s0, i5);
        ?? obj = new Object();
        wVar.a(new RunnableC1884e(b02, obj, eVar, wVar, 4), g3.p.f9775n);
        return obj;
    }

    public static void v1(C1912s0 c1912s0, int i5, z1 z1Var) {
        try {
            InterfaceC1910r0 interfaceC1910r0 = c1912s0.f18233d;
            x1.c.j(interfaceC1910r0);
            interfaceC1910r0.a(i5, z1Var);
        } catch (RemoteException e5) {
            x1.c.y("MediaSessionStub", "Failed to send result to controller " + c1912s0, e5);
        }
    }

    public static D1.G w1(x1.e eVar) {
        return new D1.G(24, new D1.G(25, eVar));
    }

    @Override // z2.InterfaceC1906p
    public final void B(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 8, w1(new R0(2)));
    }

    @Override // z2.InterfaceC1906p
    public final void E0(InterfaceC1902n interfaceC1902n, int i5, int i6, long j5) {
        if (interfaceC1902n == null || i6 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 10, new D1.G(24, new E1.e(i6, j5, this)));
    }

    @Override // z2.InterfaceC1906p
    public final void F(InterfaceC1902n interfaceC1902n, int i5, int i6, IBinder iBinder) {
        if (interfaceC1902n == null || iBinder == null || i6 < 0) {
            return;
        }
        try {
            AbstractC0582K a5 = BinderC1520g.a(iBinder);
            C0579H j5 = AbstractC0582K.j();
            for (int i7 = 0; i7 < a5.size(); i7++) {
                Bundle bundle = (Bundle) a5.get(i7);
                bundle.getClass();
                j5.a(u1.G.a(bundle));
            }
            t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new D1.H(1, j5.h()), 19, new S0(this, i6, 3)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void G(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 29, w1(new E1.b(this, 16, u1.m0.b(bundle))));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void J(InterfaceC1902n interfaceC1902n, int i5, Surface surface) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 27, w1(new D1.G(23, surface)));
    }

    @Override // z2.InterfaceC1906p
    public final void J0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, Bundle bundle2) {
        if (interfaceC1902n == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            v1 a5 = v1.a(bundle);
            o1(interfaceC1902n, i5, a5, 0, new C1874a1(new R0(a5, 5, bundle2), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void K(InterfaceC1902n interfaceC1902n, int i5, int i6, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null || i6 < 0) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new T0(1, u1.G.a(bundle)), 19, new S0(this, i6, 2)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void L(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            B0 b02 = (B0) this.f18078c.get();
            if (b02 != null && !b02.i()) {
                x1.y.I(b02.f17752l, new D1.A(this, 22, interfaceC1902n));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void M(InterfaceC1902n interfaceC1902n, int i5, final int i6, final int i7, final int i8) {
        if (interfaceC1902n == null || i6 < 0 || i7 < i6 || i8 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 20, w1(new x1.e() { // from class: z2.V0
            @Override // x1.e
            public final void b(Object obj) {
                ((r1) obj).k0(i6, i7, i8);
            }
        }));
    }

    @Override // z2.InterfaceC1906p
    public final void M0(InterfaceC1902n interfaceC1902n, int i5, boolean z4) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 26, w1(new C0137w(4, z4)));
    }

    @Override // z2.InterfaceC1906p
    public final void O(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 1, w1(new R0(1)));
    }

    @Override // z2.InterfaceC1906p
    public final void O0(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        if (interfaceC1902n == null || i6 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 10, new D1.G(24, new S0(this, i6, 0)));
    }

    @Override // z2.InterfaceC1906p
    public final void Q(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 34, w1(new C0136v(i6, 4)));
    }

    @Override // z2.InterfaceC1906p
    public final void Q0(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        if (interfaceC1902n == null || i6 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 25, w1(new C0136v(i6, 7)));
    }

    @Override // z2.InterfaceC1906p
    public final void S0(InterfaceC1902n interfaceC1902n, int i5, float f5) {
        if (interfaceC1902n == null || f5 <= 0.0f) {
            return;
        }
        t1(interfaceC1902n, i5, 13, w1(new C0139y(f5, 3)));
    }

    @Override // z2.InterfaceC1906p
    public final void U0(InterfaceC1902n interfaceC1902n, int i5, IBinder iBinder, boolean z4) {
        if (interfaceC1902n == null || iBinder == null) {
            return;
        }
        try {
            AbstractC0582K a5 = BinderC1520g.a(iBinder);
            C0579H j5 = AbstractC0582K.j();
            for (int i6 = 0; i6 < a5.size(); i6++) {
                Bundle bundle = (Bundle) a5.get(i6);
                bundle.getClass();
                j5.a(u1.G.a(bundle));
            }
            t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new U0(2, j5.h(), z4), 18, new R0(23)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void X(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        if (interfaceC1902n == null || i6 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 20, new D1.G(24, new S0(this, i6, 4)));
    }

    @Override // z2.InterfaceC1906p
    public final void X0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, boolean z4) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 35, w1(new U0(1, C1518e.a(bundle), z4)));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Y0(InterfaceC1902n interfaceC1902n, int i5, final long j5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 5, w1(new x1.e() { // from class: z2.X0
            @Override // x1.e
            public final void b(Object obj) {
                ((r1) obj).k(j5);
            }
        }));
    }

    @Override // z2.InterfaceC1906p
    public final void Z(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 13, w1(new C1860B(new u1.Q(bundle.getFloat(u1.Q.f15090e, 1.0f), bundle.getFloat(u1.Q.f15091f, 1.0f)), 2)));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void Z0(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 9, w1(new R0(10)));
    }

    @Override // z2.InterfaceC1906p
    public final void a0(InterfaceC1902n interfaceC1902n, int i5, boolean z4) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 14, w1(new C0137w(5, z4)));
    }

    @Override // z2.InterfaceC1906p
    public final void a1(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7) {
        if (interfaceC1902n == null || i6 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 33, w1(new C0140z(i6, i7, 2)));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // z2.InterfaceC1906p
    public final void b0(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 4, w1(new R0(19)));
    }

    @Override // z2.InterfaceC1906p
    public final void b1(InterfaceC1902n interfaceC1902n, int i5, IBinder iBinder) {
        if (interfaceC1902n == null || iBinder == null) {
            return;
        }
        try {
            AbstractC0582K a5 = BinderC1520g.a(iBinder);
            C0579H j5 = AbstractC0582K.j();
            for (int i6 = 0; i6 < a5.size(); i6++) {
                Bundle bundle = (Bundle) a5.get(i6);
                bundle.getClass();
                j5.a(u1.G.a(bundle));
            }
            t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new D1.H(2, j5.h()), 19, new R0(12)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void c0(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 26, w1(new R0(13)));
    }

    @Override // z2.InterfaceC1906p
    public final void c1(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 11, w1(new R0(4)));
    }

    @Override // z2.InterfaceC1906p
    public final void d(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 19, w1(new C0134t(u1.J.b(bundle), 2)));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void d0(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 1, w1(new E1.b(this, 17, v4)));
    }

    @Override // z2.InterfaceC1906p
    public final void e1(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 26, w1(new R0(3)));
    }

    @Override // z2.InterfaceC1906p
    public final void f0(InterfaceC1902n interfaceC1902n, int i5, IBinder iBinder, int i6, long j5) {
        if (interfaceC1902n == null || iBinder == null) {
            return;
        }
        if (i6 == -1 || i6 >= 0) {
            try {
                AbstractC0582K a5 = BinderC1520g.a(iBinder);
                C0579H j6 = AbstractC0582K.j();
                for (int i7 = 0; i7 < a5.size(); i7++) {
                    Bundle bundle = (Bundle) a5.get(i7);
                    bundle.getClass();
                    j6.a(u1.G.a(bundle));
                }
                t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new E1.e(i6, j5, j6.h()), 18, new R0(23)), 1));
            } catch (RuntimeException e5) {
                x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
            }
        }
    }

    @Override // z2.InterfaceC1906p
    public final void g1(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 7, w1(new R0(6)));
    }

    @Override // z2.InterfaceC1906p
    public final void h0(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 2, w1(new R0(18)));
    }

    @Override // z2.InterfaceC1906p
    public final void i1(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        C1888g c1888g;
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            z1 a5 = z1.a(bundle);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                D2.a aVar = this.f18080e;
                IBinder asBinder = interfaceC1902n.asBinder();
                synchronized (aVar.f1760o) {
                    try {
                        C1912s0 v4 = aVar.v(asBinder);
                        c1888g = v4 != null ? (C1888g) ((C1000e) aVar.f1762q).get(v4) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                y0.T t4 = c1888g != null ? c1888g.f18041b : null;
                if (t4 == null) {
                    return;
                }
                t4.d(i5, a5);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void j(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 20, w1(new R0(21)));
    }

    @Override // z2.InterfaceC1906p
    public final void j0(InterfaceC1902n interfaceC1902n, int i5) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 6, w1(new R0(7)));
    }

    @Override // z2.InterfaceC1906p
    public final void k1(InterfaceC1902n interfaceC1902n, int i5, int i6, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null || i6 < 0) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new T0(0, u1.G.a(bundle)), 19, new S0(this, i6, 1)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void l1(InterfaceC1902n interfaceC1902n, int i5, final boolean z4, final int i6) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 34, w1(new x1.e() { // from class: z2.W0
            @Override // x1.e
            public final void b(Object obj) {
                ((r1) obj).Z(i6, z4);
            }
        }));
    }

    @Override // z2.InterfaceC1906p
    public final void n0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, boolean z4) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 31, new C1874a1(new E1.b(new U0(0, u1.G.a(bundle), z4), 18, new R0(23)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    public final void n1(InterfaceC1902n interfaceC1902n, C1912s0 c1912s0) {
        if (interfaceC1902n != null) {
            B0 b02 = (B0) this.f18078c.get();
            if (b02 == null || b02.i()) {
                try {
                    interfaceC1902n.q(0);
                } catch (RemoteException unused) {
                }
            } else {
                this.f18081f.add(c1912s0);
                x1.y.I(b02.f17752l, new RunnableC1884e(this, c1912s0, b02, interfaceC1902n, 3));
            }
        }
    }

    @Override // z2.InterfaceC1906p
    public final void o(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7, IBinder iBinder) {
        if (interfaceC1902n == null || iBinder == null || i6 < 0 || i7 < i6) {
            return;
        }
        try {
            AbstractC0582K a5 = BinderC1520g.a(iBinder);
            C0579H j5 = AbstractC0582K.j();
            for (int i8 = 0; i8 < a5.size(); i8++) {
                Bundle bundle = (Bundle) a5.get(i8);
                bundle.getClass();
                j5.a(u1.G.a(bundle));
            }
            t1(interfaceC1902n, i5, 20, new C1874a1(new E1.b(new D1.G(22, j5.h()), 19, new Q0(this, i6, i7)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void o0(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            C1890h a5 = C1890h.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long clearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = a5.f18063d;
            }
            try {
                A2.k0 k0Var = new A2.k0(callingPid, callingUid, a5.f18062c);
                n1(interfaceC1902n, new C1912s0(k0Var, a5.f18060a, a5.f18061b, this.f18079d.b(k0Var), new e1(interfaceC1902n), a5.f18064e));
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e5);
        }
    }

    public final void o1(InterfaceC1902n interfaceC1902n, final int i5, final v1 v1Var, final int i6, final h1 h1Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final B0 b02 = (B0) this.f18078c.get();
            if (b02 != null && !b02.i()) {
                final C1912s0 v4 = this.f18080e.v(interfaceC1902n.asBinder());
                if (v4 == null) {
                    return;
                }
                x1.y.I(b02.f17752l, new Runnable() { // from class: z2.Y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        D2.a aVar = i1.this.f18080e;
                        C1912s0 c1912s0 = v4;
                        if (aVar.A(c1912s0)) {
                            v1 v1Var2 = v1Var;
                            int i7 = i5;
                            if (v1Var2 != null) {
                                if (!aVar.E(c1912s0, v1Var2)) {
                                    i1.v1(c1912s0, i7, new z1(-4));
                                    return;
                                }
                            } else if (!aVar.C(c1912s0, i6)) {
                                i1.v1(c1912s0, i7, new z1(-4));
                                return;
                            }
                            h1Var.f(b02, c1912s0, i7);
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 >= 1 && i5 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i5 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i5) {
            case 3002:
                y(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                Q0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                e1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                c0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                M0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                n0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                v(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                n0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                U0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                U0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                f0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                w(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                i1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                o0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                InterfaceC1902n n12 = BinderC1887f0.n1(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                J0(n12, readInt, (Bundle) k1.b(parcel, creator), (Bundle) k1.b(parcel, creator));
                return true;
            case 3017:
                w0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                a0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                X(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                t0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                j(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3022:
                y0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                M(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                d0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                O(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                h0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                Z(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                S0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                InterfaceC1902n n13 = BinderC1887f0.n1(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                Bundle bundle = (Bundle) k1.b(parcel, Bundle.CREATOR);
                if (n13 != null && bundle != null) {
                    try {
                        t1(n13, readInt2, 20, new C1874a1(new E1.b(new T0(2, u1.G.a(bundle)), 19, new R0(14)), 1));
                    } catch (RuntimeException e5) {
                        x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                    }
                }
                return true;
            case 3030:
                k1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                b1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3032:
                F(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                d(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                x(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                L(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                b0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                O0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                Y0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                E0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                c1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                v0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                j0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                B(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                J(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Surface) k1.b(parcel, Surface.CREATOR));
                return true;
            case 3045:
                q0(BinderC1887f0.n1(parcel.readStrongBinder()));
                return true;
            case 3046:
                g1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                Z0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                G(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                InterfaceC1902n n14 = BinderC1887f0.n1(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                if (n14 != null && readString != null && bundle2 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        x1.c.x("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            o1(n14, readInt3, null, 40010, new C1874a1(new R0(readString, 11, u1.Y.a(bundle2)), 1));
                        } catch (RuntimeException e6) {
                            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        }
                    }
                }
                return true;
            case 3050:
                InterfaceC1902n n15 = BinderC1887f0.n1(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                Bundle bundle3 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                if (n15 != null && bundle3 != null) {
                    try {
                        o1(n15, readInt4, null, 40010, new C1874a1(new R0(24, u1.Y.a(bundle3)), 1));
                    } catch (RuntimeException e7) {
                        x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for Rating", e7);
                    }
                }
                return true;
            case 3051:
                a1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                t(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                Q(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                l1(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                K(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                o(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                X0(BinderC1887f0.n1(parcel.readStrongBinder()), parcel.readInt(), (Bundle) k1.b(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            default:
                C1889g0 c1889g0 = null;
                switch (i5) {
                    case 4001:
                        InterfaceC1902n n16 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt5 = parcel.readInt();
                        Bundle bundle4 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                        if (n16 != null) {
                            if (bundle4 != null) {
                                try {
                                    c1889g0 = C1889g0.a(bundle4);
                                } catch (RuntimeException e8) {
                                    x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                            o1(n16, readInt5, null, 50000, new C1874a1(new R0(17, c1889g0), 0));
                        }
                        return true;
                    case 4002:
                        InterfaceC1902n n17 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt6 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (n17 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                x1.c.x("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                            } else {
                                o1(n17, readInt6, null, 50004, new C1874a1(new R0(8, readString2), 0));
                            }
                        }
                        return true;
                    case 4003:
                        InterfaceC1902n n18 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt7 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt8 = parcel.readInt();
                        int readInt9 = parcel.readInt();
                        Bundle bundle5 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                        if (n18 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                x1.c.x("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt8 < 0) {
                                x1.c.x("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt9 < 1) {
                                x1.c.x("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle5 != null) {
                                    try {
                                        c1889g0 = C1889g0.a(bundle5);
                                    } catch (RuntimeException e9) {
                                        x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                    }
                                }
                                o1(n18, readInt7, null, 50003, new C1874a1(new R0(readString3, readInt8, readInt9, c1889g0, 0), 0));
                            }
                        }
                        return true;
                    case 4004:
                        InterfaceC1902n n19 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt10 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle6 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                        if (n19 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                x1.c.x("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle6 != null) {
                                    try {
                                        c1889g0 = C1889g0.a(bundle6);
                                    } catch (RuntimeException e10) {
                                        x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                    }
                                }
                                o1(n19, readInt10, null, 50005, new C1874a1(new R0(readString4, 22, c1889g0), 0));
                            }
                        }
                        return true;
                    case 4005:
                        InterfaceC1902n n110 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt11 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt12 = parcel.readInt();
                        int readInt13 = parcel.readInt();
                        Bundle bundle7 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                        if (n110 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                x1.c.x("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt12 < 0) {
                                x1.c.x("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt13 < 1) {
                                x1.c.x("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle7 != null) {
                                    try {
                                        c1889g0 = C1889g0.a(bundle7);
                                    } catch (RuntimeException e11) {
                                        x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                o1(n110, readInt11, null, 50006, new C1874a1(new R0(readString5, readInt12, readInt13, c1889g0, 15), 0));
                            }
                        }
                        return true;
                    case 4006:
                        InterfaceC1902n n111 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt14 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle8 = (Bundle) k1.b(parcel, Bundle.CREATOR);
                        if (n111 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                x1.c.x("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle8 != null) {
                                    try {
                                        c1889g0 = C1889g0.a(bundle8);
                                    } catch (RuntimeException e12) {
                                        x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                o1(n111, readInt14, null, 50001, new C1874a1(new R0(readString6, 20, c1889g0), 0));
                            }
                        }
                        return true;
                    case 4007:
                        InterfaceC1902n n112 = BinderC1887f0.n1(parcel.readStrongBinder());
                        int readInt15 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (n112 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                x1.c.x("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                            } else {
                                o1(n112, readInt15, null, 50002, new C1874a1(new C1528o(readString7), 0));
                            }
                        }
                        return true;
                    default:
                        return super.onTransact(i5, parcel, parcel2, i6);
                }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [G.k, c3.C] */
    public final n1 p1(n1 n1Var) {
        AbstractC0582K a5 = n1Var.f18171D.a();
        C0579H j5 = AbstractC0582K.j();
        ?? c0182k = new C0182k(4);
        for (int i5 = 0; i5 < a5.size(); i5++) {
            u1.n0 n0Var = (u1.n0) a5.get(i5);
            u1.h0 b5 = n0Var.b();
            String str = (String) this.f18082g.get(b5);
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                int i6 = this.f18083h;
                this.f18083h = i6 + 1;
                int i7 = x1.y.f16720a;
                sb.append(Integer.toString(i6, 36));
                sb.append("-");
                sb.append(b5.f15236b);
                str = sb.toString();
            }
            c0182k.y(b5, str);
            j5.c(n0Var.a(str));
        }
        this.f18082g = c0182k.d();
        n1 b6 = n1Var.b(new u1.o0(j5.h()));
        u1.m0 m0Var = b6.f18172E;
        if (m0Var.f15344A.isEmpty()) {
            return b6;
        }
        u1.l0 c5 = m0Var.a().c();
        c3.u0 it = m0Var.f15344A.values().iterator();
        while (it.hasNext()) {
            u1.i0 i0Var = (u1.i0) it.next();
            u1.h0 h0Var = i0Var.f15256a;
            String str2 = (String) this.f18082g.get(h0Var);
            if (str2 != null) {
                c5.a(new u1.i0(h0Var.a(str2), i0Var.f15257b));
            } else {
                c5.a(i0Var);
            }
        }
        return b6.o(c5.b());
    }

    @Override // z2.InterfaceC1906p
    public final void q0(InterfaceC1902n interfaceC1902n) {
        if (interfaceC1902n == null) {
            return;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            B0 b02 = (B0) this.f18078c.get();
            if (b02 != null && !b02.i()) {
                C1912s0 v4 = this.f18080e.v(interfaceC1902n.asBinder());
                if (v4 != null) {
                    x1.y.I(b02.f17752l, new D1.A(this, 23, v4));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final D2.a q1() {
        return this.f18080e;
    }

    public final int s1(C1912s0 c1912s0, r1 r1Var, int i5) {
        if (r1Var.M0(17)) {
            D2.a aVar = this.f18080e;
            if (!aVar.B(c1912s0, 17) && aVar.B(c1912s0, 16)) {
                return r1Var.Y() + i5;
            }
        }
        return i5;
    }

    @Override // z2.InterfaceC1906p
    public final void t(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 34, w1(new C0136v(i6, 5)));
    }

    @Override // z2.InterfaceC1906p
    public final void t0(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7) {
        if (interfaceC1902n == null || i6 < 0 || i7 < i6) {
            return;
        }
        t1(interfaceC1902n, i5, 20, new D1.G(24, new Q0(this, i6, i7)));
    }

    public final void t1(InterfaceC1902n interfaceC1902n, int i5, int i6, h1 h1Var) {
        C1912s0 v4 = this.f18080e.v(interfaceC1902n.asBinder());
        if (v4 != null) {
            u1(v4, i5, i6, h1Var);
        }
    }

    public final void u1(final C1912s0 c1912s0, final int i5, final int i6, final h1 h1Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final B0 b02 = (B0) this.f18078c.get();
            if (b02 != null && !b02.i()) {
                x1.y.I(b02.f17752l, new Runnable() { // from class: z2.Z0
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v2, types: [z2.f, java.lang.Object] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        D2.a aVar = i1.this.f18080e;
                        final C1912s0 c1912s02 = c1912s0;
                        int i7 = i6;
                        boolean B4 = aVar.B(c1912s02, i7);
                        final int i8 = i5;
                        if (!B4) {
                            i1.v1(c1912s02, i8, new z1(-4));
                            return;
                        }
                        final B0 b03 = b02;
                        b03.s(c1912s02);
                        b03.f17745e.getClass();
                        final h1 h1Var2 = h1Var;
                        if (i7 != 27) {
                            aVar.n(c1912s02, i7, new InterfaceC1886f() { // from class: z2.d1
                                @Override // z2.InterfaceC1886f
                                public final g3.w run() {
                                    return (g3.w) h1.this.f(b03, c1912s02, i8);
                                }
                            });
                        } else {
                            h1Var2.f(b03, c1912s02, i8);
                            aVar.n(c1912s02, i7, new Object());
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void v(InterfaceC1902n interfaceC1902n, int i5, Bundle bundle, long j5) {
        if (interfaceC1902n == null || bundle == null) {
            return;
        }
        try {
            t1(interfaceC1902n, i5, 31, new C1874a1(new E1.b(new C1861C(j5, u1.G.a(bundle)), 18, new R0(23)), 1));
        } catch (RuntimeException e5) {
            x1.c.y("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
        }
    }

    @Override // z2.InterfaceC1906p
    public final void v0(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 12, w1(new R0(9)));
    }

    @Override // z2.InterfaceC1906p
    public final void w(InterfaceC1902n interfaceC1902n, int i5, boolean z4) {
        if (interfaceC1902n == null) {
            return;
        }
        t1(interfaceC1902n, i5, 1, w1(new C0137w(3, z4)));
    }

    @Override // z2.InterfaceC1906p
    public final void w0(InterfaceC1902n interfaceC1902n, int i5, int i6) {
        if (interfaceC1902n == null) {
            return;
        }
        if (i6 == 2 || i6 == 0 || i6 == 1) {
            t1(interfaceC1902n, i5, 15, w1(new C0136v(i6, 6)));
        }
    }

    @Override // z2.InterfaceC1906p
    public final void x(InterfaceC1902n interfaceC1902n, int i5) {
        C1912s0 v4;
        if (interfaceC1902n == null || (v4 = this.f18080e.v(interfaceC1902n.asBinder())) == null) {
            return;
        }
        u1(v4, i5, 3, w1(new R0(16)));
    }

    @Override // z2.InterfaceC1906p
    public final void y(InterfaceC1902n interfaceC1902n, int i5, float f5) {
        if (interfaceC1902n == null || f5 < 0.0f || f5 > 1.0f) {
            return;
        }
        t1(interfaceC1902n, i5, 24, w1(new C0139y(f5, 4)));
    }

    @Override // z2.InterfaceC1906p
    public final void y0(InterfaceC1902n interfaceC1902n, int i5, int i6, int i7) {
        if (interfaceC1902n == null || i6 < 0 || i7 < 0) {
            return;
        }
        t1(interfaceC1902n, i5, 20, w1(new C0140z(i6, i7, 3)));
    }
}
