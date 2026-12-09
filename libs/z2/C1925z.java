package z2;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import j3.C0853D;
import java.util.HashSet;
import java.util.List;
import u1.C1518e;
import u1.C1524k;
import w1.C1659c;

/* renamed from: z2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1925z implements u1.X {

    /* renamed from: a, reason: collision with root package name */
    public final u1.f0 f18314a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18315b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1923y f18316c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1921x f18317d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f18318e;

    /* renamed from: f, reason: collision with root package name */
    public final long f18319f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f18320g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC1919w f18321h;

    public C1925z(Context context, B1 b12, Bundle bundle, InterfaceC1921x interfaceC1921x, Looper looper, C1859A c1859a, C0853D c0853d) {
        InterfaceC1923y v4;
        x1.c.g(context, "context must not be null");
        x1.c.g(b12, "token must not be null");
        x1.c.r("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + x1.y.f16724e + "]");
        this.f18314a = new u1.f0();
        this.f18319f = -9223372036854775807L;
        this.f18317d = interfaceC1921x;
        this.f18318e = new Handler(looper);
        this.f18321h = c1859a;
        if (b12.f17769a.c()) {
            c0853d.getClass();
            v4 = new C1879c0(context, this, b12, looper, c0853d);
        } else {
            v4 = new V(context, this, b12, bundle, looper);
        }
        this.f18316c = v4;
        v4.N0();
    }

    @Override // u1.X
    public final void A(u1.G g5) {
        T0();
        x1.c.g(g5, "mediaItems must not be null");
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.A(g5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // u1.X
    public final void A0(u1.V v4) {
        this.f18316c.A0(v4);
    }

    @Override // u1.X
    public final void B(C1518e c1518e, boolean z4) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.B(c1518e, z4);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // u1.X
    public final void B0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.B0();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // u1.X
    public final long C() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.C();
        }
        return 0L;
    }

    @Override // u1.X
    public final void C0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.C0();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // u1.X
    public final boolean D() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.D();
    }

    @Override // u1.X
    public final void D0(long j5, int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.D0(j5, i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // u1.X
    public final void E() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.E();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // u1.X
    public final void E0(float f5) {
        T0();
        x1.c.c("volume must be between 0 and 1", f5 >= 0.0f && f5 <= 1.0f);
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.E0(f5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // u1.X
    public final void F(boolean z4) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.F(z4);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // u1.X
    public final u1.J F0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.F0() : u1.J.f15004J;
    }

    @Override // u1.X
    public final void G() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.G();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // u1.X
    public final void G0(List list) {
        T0();
        x1.c.g(list, "mediaItems must not be null");
        for (int i5 = 0; i5 < list.size(); i5++) {
            x1.c.c("items must not contain null, index=" + i5, list.get(i5) != null);
        }
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.G0(list);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // u1.X
    public final void H(int i5, u1.G g5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.H(i5, g5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // u1.X
    public final void H0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.H0();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // u1.X
    public final void I(int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.I(i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // u1.X
    public final long I0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.I0();
        }
        return 0L;
    }

    @Override // u1.X
    public final u1.o0 J() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.J() : u1.o0.f15383b;
    }

    @Override // u1.X
    public final long J0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.J0();
        }
        return 0L;
    }

    @Override // u1.X
    public final int K() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.K();
        }
        return 0;
    }

    @Override // u1.X
    public final boolean K0() {
        T0();
        u1.g0 p02 = p0();
        return !p02.q() && p02.n(Y(), this.f18314a, 0L).f15213h;
    }

    @Override // u1.X
    public final long L() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.L();
        }
        return 0L;
    }

    @Override // u1.X
    public final u1.G L0() {
        u1.g0 p02 = p0();
        if (p02.q()) {
            return null;
        }
        return p02.n(Y(), this.f18314a, 0L).f15208c;
    }

    @Override // u1.X
    public final boolean M() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.M();
    }

    @Override // u1.X
    public final boolean M0(int i5) {
        return z().a(i5);
    }

    @Override // u1.X
    public final u1.J N() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.N() : u1.J.f15004J;
    }

    @Override // u1.X
    public final boolean N0() {
        T0();
        u1.g0 p02 = p0();
        return !p02.q() && p02.n(Y(), this.f18314a, 0L).f15214i;
    }

    @Override // u1.X
    public final boolean O() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.O();
    }

    @Override // u1.X
    public final Looper O0() {
        return this.f18318e.getLooper();
    }

    @Override // u1.X
    public final long P() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.P();
        }
        return -9223372036854775807L;
    }

    @Override // u1.X
    public final int P0() {
        return p0().p();
    }

    @Override // u1.X
    public final int Q() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.Q();
        }
        return -1;
    }

    @Override // u1.X
    public final boolean Q0() {
        T0();
        u1.g0 p02 = p0();
        return !p02.q() && p02.n(Y(), this.f18314a, 0L).a();
    }

    @Override // u1.X
    public final C1659c R() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.R() : C1659c.f16158c;
    }

    public final void R0() {
        String str;
        T0();
        if (this.f18315b) {
            return;
        }
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.4.1] [");
        sb.append(x1.y.f16724e);
        sb.append("] [");
        HashSet hashSet = u1.H.f14969a;
        synchronized (u1.H.class) {
            str = u1.H.f14970b;
        }
        sb.append(str);
        sb.append("]");
        x1.c.r("MediaController", sb.toString());
        this.f18315b = true;
        Handler handler = this.f18318e;
        handler.removeCallbacksAndMessages(null);
        try {
            this.f18316c.a();
        } catch (Exception e5) {
            x1.c.m("MediaController", "Exception while releasing impl", e5);
        }
        if (this.f18320g) {
            x1.c.i(Looper.myLooper() == handler.getLooper());
            this.f18317d.b();
        } else {
            this.f18320g = true;
            C1859A c1859a = (C1859A) this.f18321h;
            c1859a.getClass();
            c1859a.m(new SecurityException("Session rejected the connection request."));
        }
    }

    @Override // u1.X
    public final u1.r0 S() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.S() : u1.r0.f15493e;
    }

    public final void S0(Runnable runnable) {
        x1.y.I(this.f18318e, runnable);
    }

    @Override // u1.X
    public final void T() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.T();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    public final void T0() {
        x1.c.h("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.f18318e.getLooper());
    }

    @Override // u1.X
    public final float U() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.U();
        }
        return 1.0f;
    }

    @Override // u1.X
    public final void V() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.V();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // u1.X
    public final C1518e W() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return !interfaceC1923y.K0() ? C1518e.f15174g : interfaceC1923y.W();
    }

    @Override // u1.X
    public final int X() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.X();
        }
        return -1;
    }

    @Override // u1.X
    public final int Y() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.Y();
        }
        return -1;
    }

    @Override // u1.X
    public final void Z(int i5, boolean z4) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.Z(i5, z4);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    public final void a() {
        x1.c.i(Looper.myLooper() == this.f18318e.getLooper());
        x1.c.i(!this.f18320g);
        this.f18320g = true;
        C1859A c1859a = (C1859A) this.f18321h;
        c1859a.f17736w = true;
        C1925z c1925z = c1859a.f17735v;
        if (c1925z != null) {
            c1859a.l(c1925z);
        }
    }

    @Override // u1.X
    public final C1524k a0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return !interfaceC1923y.K0() ? C1524k.f15261e : interfaceC1923y.a0();
    }

    @Override // u1.X
    public final void b() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.b();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // u1.X
    public final void b0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.b0();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // u1.X
    public final boolean c() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.c();
    }

    @Override // u1.X
    public final void c0(u1.V v4) {
        T0();
        x1.c.g(v4, "listener must not be null");
        this.f18316c.c0(v4);
    }

    @Override // u1.X
    public final void d(u1.Q q5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.d(q5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // u1.X
    public final void d0(int i5, int i6) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.d0(i5, i6);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // u1.X
    public final int e() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.e();
        }
        return 1;
    }

    @Override // u1.X
    public final void e0(boolean z4) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.e0(z4);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // u1.X
    public final void f() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.f();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring play().");
        }
    }

    @Override // u1.X
    public final boolean f0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.f0();
    }

    @Override // u1.X
    public final void g(int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.g(i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // u1.X
    public final void g0(int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.g0(i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // u1.X
    public final void h() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.h();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring pause().");
        }
    }

    @Override // u1.X
    public final int h0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.h0();
        }
        return -1;
    }

    @Override // u1.X
    public final int i() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.i();
        }
        return 0;
    }

    @Override // u1.X
    public final void i0(u1.J j5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.i0(j5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // u1.X
    public final u1.Q j() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.j() : u1.Q.f15089d;
    }

    @Override // u1.X
    public final void j0(int i5, int i6) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.j0(i5, i6);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // u1.X
    public final void k(long j5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.k(j5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // u1.X
    public final void k0(int i5, int i6, int i7) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.k0(i5, i6, i7);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // u1.X
    public final void l(float f5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.l(f5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // u1.X
    public final int l0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.l0();
        }
        return 0;
    }

    @Override // u1.X
    public final void m(List list, int i5, long j5) {
        T0();
        x1.c.g(list, "mediaItems must not be null");
        for (int i6 = 0; i6 < list.size(); i6++) {
            x1.c.c("items must not contain null, index=" + i6, list.get(i6) != null);
        }
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.m(list, i5, j5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // u1.X
    public final void m0(int i5, int i6, List list) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.m0(i5, i6, list);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // u1.X
    public final u1.P n() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.n();
        }
        return null;
    }

    @Override // u1.X
    public final void n0(List list) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.n0(list);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // u1.X
    public final int o() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.o();
        }
        return 0;
    }

    @Override // u1.X
    public final long o0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.o0();
        }
        return -9223372036854775807L;
    }

    @Override // u1.X
    public final void p(boolean z4) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.p(z4);
        }
    }

    @Override // u1.X
    public final u1.g0 p0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() ? interfaceC1923y.p0() : u1.g0.f15224a;
    }

    @Override // u1.X
    public final void q(Surface surface) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.q(surface);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // u1.X
    public final boolean q0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.q0();
        }
        return false;
    }

    @Override // u1.X
    public final boolean r() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.r();
    }

    @Override // u1.X
    public final void r0(int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.r0(i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // u1.X
    public final void s(int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.s(i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // u1.X
    public final void s0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.s0();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // u1.X
    public final void stop() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.stop();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring stop().");
        }
    }

    @Override // u1.X
    public final void t(u1.G g5, long j5) {
        T0();
        x1.c.g(g5, "mediaItems must not be null");
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.t(g5, j5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // u1.X
    public final boolean t0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return interfaceC1923y.K0() && interfaceC1923y.t0();
    }

    @Override // u1.X
    public final long u() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.u();
        }
        return 0L;
    }

    @Override // u1.X
    public final void u0(u1.m0 m0Var) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (!interfaceC1923y.K0()) {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        interfaceC1923y.u0(m0Var);
    }

    @Override // u1.X
    public final long v() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.v();
        }
        return -9223372036854775807L;
    }

    @Override // u1.X
    public final u1.m0 v0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return !interfaceC1923y.K0() ? u1.m0.f15314C : interfaceC1923y.v0();
    }

    @Override // u1.X
    public final long w() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.w();
        }
        return 0L;
    }

    @Override // u1.X
    public final long w0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.w0();
        }
        return 0L;
    }

    @Override // u1.X
    public final long x() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            return interfaceC1923y.x();
        }
        return 0L;
    }

    @Override // u1.X
    public final void x0(int i5, int i6) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.x0(i5, i6);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // u1.X
    public final void y(int i5, List list) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.y(i5, list);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // u1.X
    public final void y0(int i5) {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.y0(i5);
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // u1.X
    public final u1.T z() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        return !interfaceC1923y.K0() ? u1.T.f15097b : interfaceC1923y.z();
    }

    @Override // u1.X
    public final void z0() {
        T0();
        InterfaceC1923y interfaceC1923y = this.f18316c;
        if (interfaceC1923y.K0()) {
            interfaceC1923y.z0();
        } else {
            x1.c.x("MediaController", "The controller is not connected. Ignoring seekToNext().");
        }
    }
}
