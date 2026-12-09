package z2;

import A2.C0020i;
import A2.C0023l;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import c3.AbstractC0576E;
import c3.AbstractC0582K;
import c3.AbstractC0586O;
import e4.AbstractC0691c;
import j3.C0853D;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import u1.C1518e;
import u1.C1524k;
import v.AbstractC1557c;
import w1.C1659c;

/* renamed from: z2.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1879c0 implements InterfaceC1923y {

    /* renamed from: a, reason: collision with root package name */
    public final Context f18011a;

    /* renamed from: b, reason: collision with root package name */
    public final C1925z f18012b;

    /* renamed from: c, reason: collision with root package name */
    public final B1 f18013c;

    /* renamed from: d, reason: collision with root package name */
    public final x1.n f18014d;

    /* renamed from: e, reason: collision with root package name */
    public final C1873a0 f18015e;

    /* renamed from: f, reason: collision with root package name */
    public final x1.b f18016f;

    /* renamed from: g, reason: collision with root package name */
    public E.v f18017g;

    /* renamed from: h, reason: collision with root package name */
    public C0023l f18018h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18019i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f18020j;

    /* renamed from: k, reason: collision with root package name */
    public C1876b0 f18021k = new C1876b0();

    /* renamed from: l, reason: collision with root package name */
    public C1876b0 f18022l = new C1876b0();

    /* renamed from: m, reason: collision with root package name */
    public B0.b f18023m = new B0.b();

    /* renamed from: n, reason: collision with root package name */
    public long f18024n = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public long f18025o = -9223372036854775807L;

    public C1879c0(Context context, C1925z c1925z, B1 b12, Looper looper, C0853D c0853d) {
        this.f18014d = new x1.n(looper, x1.t.f16712a, new X(this));
        this.f18011a = context;
        this.f18012b = c1925z;
        this.f18015e = new C1873a0(this, looper);
        this.f18013c = b12;
        this.f18016f = c0853d;
    }

    public static List Q0(List list) {
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static A2.r0 R0(A2.r0 r0Var) {
        if (r0Var == null) {
            return null;
        }
        if (r0Var.f295q > 0.0f) {
            return r0Var;
        }
        x1.c.x("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        AbstractCollection abstractCollection = r0Var.f300v;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new A2.r0(r0Var.f292n, r0Var.f293o, r0Var.f294p, 1.0f, r0Var.f296r, r0Var.f297s, r0Var.f298t, r0Var.f299u, arrayList, r0Var.f301w, r0Var.f302x);
    }

    public static u1.W S0(int i5, u1.G g5, long j5, boolean z4) {
        return new u1.W(null, i5, g5, null, i5, j5, j5, z4 ? 0 : -1, z4 ? 0 : -1);
    }

    @Override // z2.InterfaceC1923y
    public final void A(u1.G g5) {
        t(g5, -9223372036854775807L);
    }

    @Override // z2.InterfaceC1923y
    public final void A0(u1.V v4) {
        this.f18014d.a(v4);
    }

    @Override // z2.InterfaceC1923y
    public final void B(C1518e c1518e, boolean z4) {
        x1.c.x("MCImplLegacy", "Legacy session doesn't support setting audio attributes remotely");
    }

    @Override // z2.InterfaceC1923y
    public final void B0() {
        this.f18017g.z().f166m.fastForward();
    }

    @Override // z2.InterfaceC1923y
    public final long C() {
        return ((n1) this.f18023m.f340a).f18175c.f18308e;
    }

    @Override // z2.InterfaceC1923y
    public final void C0() {
        this.f18017g.z().f166m.rewind();
    }

    @Override // z2.InterfaceC1923y
    public final boolean D() {
        return ((n1) this.f18023m.f340a).f18192t;
    }

    @Override // z2.InterfaceC1923y
    public final void D0(long j5, int i5) {
        X0(j5, i5);
    }

    @Override // z2.InterfaceC1923y
    public final void E() {
        x0(0, Integer.MAX_VALUE);
    }

    @Override // z2.InterfaceC1923y
    public final void E0(float f5) {
        x1.c.x("MCImplLegacy", "Session doesn't support setting player volume");
    }

    @Override // z2.InterfaceC1923y
    public final void F(boolean z4) {
        if (z4 != t0()) {
            n1 k5 = ((n1) this.f18023m.f340a).k(z4);
            B0.b bVar = this.f18023m;
            a1(new B0.b(k5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        A2.L z5 = this.f18017g.z();
        AbstractC0586O abstractC0586O = AbstractC1913t.f18238a;
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", z4 ? 1 : 0);
        z5.T("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
    }

    @Override // z2.InterfaceC1923y
    public final u1.J F0() {
        u1.G s5 = ((n1) this.f18023m.f340a).s();
        return s5 == null ? u1.J.f15004J : s5.f14966d;
    }

    @Override // z2.InterfaceC1923y
    public final void G() {
        this.f18017g.z().f166m.skipToNext();
    }

    @Override // z2.InterfaceC1923y
    public final void G0(List list) {
        Y0(list);
    }

    @Override // z2.InterfaceC1923y
    public final void H(int i5, u1.G g5) {
        m0(i5, i5 + 1, AbstractC0582K.p(g5));
    }

    @Override // z2.InterfaceC1923y
    public final void H0() {
        this.f18017g.z().f166m.skipToPrevious();
    }

    @Override // z2.InterfaceC1923y
    public final void I(int i5) {
        int o5 = o() - 1;
        if (o5 >= a0().f15267b) {
            n1 c5 = ((n1) this.f18023m.f340a).c(o5, q0());
            B0.b bVar = this.f18023m;
            a1(new B0.b(c5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        ((A2.I) this.f18017g.f1834o).f156a.adjustVolume(-1, i5);
    }

    @Override // z2.InterfaceC1923y
    public final long I0() {
        long g5 = k1.g((n1) this.f18023m.f340a, this.f18024n, this.f18025o, this.f18012b.f18319f);
        this.f18024n = g5;
        return g5;
    }

    @Override // z2.InterfaceC1923y
    public final u1.o0 J() {
        return u1.o0.f15383b;
    }

    @Override // z2.InterfaceC1923y
    public final long J0() {
        return ((n1) this.f18023m.f340a).f18168A;
    }

    @Override // z2.InterfaceC1923y
    public final int K() {
        return ((n1) this.f18023m.f340a).f18175c.f18309f;
    }

    @Override // z2.InterfaceC1923y
    public final boolean K0() {
        return this.f18020j;
    }

    @Override // z2.InterfaceC1923y
    public final long L() {
        return ((n1) this.f18023m.f340a).f18170C;
    }

    @Override // z2.InterfaceC1923y
    public final w1 L0() {
        return (w1) this.f18023m.f341b;
    }

    @Override // z2.InterfaceC1923y
    public final boolean M() {
        return this.f18020j;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, g3.w, g3.C] */
    @Override // z2.InterfaceC1923y
    public final g3.w M0(v1 v1Var, Bundle bundle) {
        w1 w1Var = (w1) this.f18023m.f341b;
        w1Var.getClass();
        boolean contains = w1Var.f18282a.contains(v1Var);
        String str = v1Var.f18274b;
        if (contains) {
            this.f18017g.z().T(str, bundle);
            return AbstractC0691c.v(new z1(0));
        }
        ?? obj = new Object();
        A2.G g5 = new A2.G(this.f18012b.f18318e, obj);
        E.v vVar = this.f18017g;
        vVar.getClass();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command must neither be null nor empty");
        }
        ((A2.I) vVar.f1834o).f156a.sendCommand(str, bundle, g5);
        return obj;
    }

    @Override // z2.InterfaceC1923y
    public final u1.J N() {
        return ((n1) this.f18023m.f340a).f18185m;
    }

    @Override // z2.InterfaceC1923y
    public final void N0() {
        B1 b12 = this.f18013c;
        int a5 = b12.f17769a.a();
        C1925z c1925z = this.f18012b;
        if (a5 != 0) {
            c1925z.S0(new Y(this, 1));
            return;
        }
        Object e5 = b12.f17769a.e();
        x1.c.j(e5);
        c1925z.S0(new D1.A(this, 14, (A2.d0) e5));
        c1925z.f18318e.post(new Y(this, 0));
    }

    @Override // z2.InterfaceC1923y
    public final boolean O() {
        return ((n1) this.f18023m.f340a).f18194v;
    }

    @Override // z2.InterfaceC1923y
    public final AbstractC0582K O0() {
        return (AbstractC0582K) this.f18023m.f343d;
    }

    @Override // z2.InterfaceC1923y
    public final long P() {
        return o0();
    }

    public final void P0(int i5, List list) {
        ArrayList arrayList = new ArrayList();
        Z z4 = new Z(this, new AtomicInteger(0), list, arrayList, i5);
        for (int i6 = 0; i6 < list.size(); i6++) {
            byte[] bArr = ((u1.G) list.get(i6)).f14966d.f15056k;
            if (bArr == null) {
                arrayList.add(null);
                z4.run();
            } else {
                g3.w g5 = this.f18016f.g(bArr);
                arrayList.add(g5);
                Handler handler = this.f18012b.f18318e;
                Objects.requireNonNull(handler);
                g5.a(z4, new F1.S(handler, 0));
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final int Q() {
        return Y();
    }

    @Override // z2.InterfaceC1923y
    public final C1659c R() {
        x1.c.x("MCImplLegacy", "Session doesn't support getting Cue");
        return C1659c.f16158c;
    }

    @Override // z2.InterfaceC1923y
    public final u1.r0 S() {
        x1.c.x("MCImplLegacy", "Session doesn't support getting VideoSize");
        return u1.r0.f15493e;
    }

    @Override // z2.InterfaceC1923y
    public final void T() {
        this.f18017g.z().f166m.skipToPrevious();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:222:0x0601. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0744 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x074c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v20, types: [u1.I, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.util.AbstractCollection, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T0(boolean r86, z2.C1876b0 r87) {
        /*
            Method dump skipped, instructions count: 2102
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.C1879c0.T0(boolean, z2.b0):void");
    }

    @Override // z2.InterfaceC1923y
    public final float U() {
        return 1.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
    
        if ((!((z2.n1) r13.f18023m.f340a).f18182j.q()) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0() {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.C1879c0.U0():void");
    }

    @Override // z2.InterfaceC1923y
    public final void V() {
        X0(0L, Y());
    }

    public final boolean V0() {
        return ((n1) this.f18023m.f340a).f18197y != 1;
    }

    @Override // z2.InterfaceC1923y
    public final C1518e W() {
        return ((n1) this.f18023m.f340a).f18187o;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0() {
        /*
            r12 = this;
            boolean r0 = r12.f18019i
            if (r0 != 0) goto Lbc
            boolean r0 = r12.f18020j
            if (r0 == 0) goto La
            goto Lbc
        La:
            r0 = 1
            r12.f18020j = r0
            z2.b0 r10 = new z2.b0
            E.v r1 = r12.f18017g
            A2.K r2 = r1.v()
            E.v r1 = r12.f18017g
            A2.r0 r1 = r1.x()
            A2.r0 r3 = R0(r1)
            E.v r1 = r12.f18017g
            java.lang.Object r1 = r1.f1834o
            A2.I r1 = (A2.I) r1
            android.media.session.MediaController r1 = r1.f156a
            android.media.MediaMetadata r1 = r1.getMetadata()
            r4 = 0
            if (r1 == 0) goto L49
            m.e r5 = A2.S.f176p
            android.os.Parcel r5 = android.os.Parcel.obtain()
            r6 = 0
            r1.writeToParcel(r5, r6)
            r5.setDataPosition(r6)
            android.os.Parcelable$Creator<A2.S> r6 = A2.S.CREATOR
            java.lang.Object r6 = r6.createFromParcel(r5)
            A2.S r6 = (A2.S) r6
            r5.recycle()
            r6.f179o = r1
            goto L4a
        L49:
            r6 = r4
        L4a:
            E.v r1 = r12.f18017g
            java.lang.Object r1 = r1.f1834o
            A2.I r1 = (A2.I) r1
            android.media.session.MediaController r1 = r1.f156a
            java.util.List r1 = r1.getQueue()
            if (r1 == 0) goto L5c
            java.util.ArrayList r4 = A2.b0.a(r1)
        L5c:
            java.util.List r5 = Q0(r4)
            E.v r1 = r12.f18017g
            java.lang.Object r1 = r1.f1834o
            A2.I r1 = (A2.I) r1
            android.media.session.MediaController r1 = r1.f156a
            java.lang.CharSequence r7 = r1.getQueueTitle()
            E.v r1 = r12.f18017g
            java.lang.Object r1 = r1.f1834o
            A2.I r1 = (A2.I) r1
            A2.d0 r1 = r1.f160e
            A2.f r1 = r1.a()
            r4 = -1
            java.lang.String r8 = "MediaControllerCompat"
            if (r1 == 0) goto L89
            int r1 = r1.i()     // Catch: android.os.RemoteException -> L83
            r9 = r1
            goto L8a
        L83:
            r1 = move-exception
            java.lang.String r9 = "Dead object in getRepeatMode."
            android.util.Log.e(r8, r9, r1)
        L89:
            r9 = r4
        L8a:
            E.v r1 = r12.f18017g
            java.lang.Object r1 = r1.f1834o
            A2.I r1 = (A2.I) r1
            A2.d0 r1 = r1.f160e
            A2.f r1 = r1.a()
            if (r1 == 0) goto La4
            int r1 = r1.T()     // Catch: android.os.RemoteException -> L9e
            r8 = r1
            goto La5
        L9e:
            r1 = move-exception
            java.lang.String r11 = "Dead object in getShuffleMode."
            android.util.Log.e(r8, r11, r1)
        La4:
            r8 = r4
        La5:
            E.v r1 = r12.f18017g
            java.lang.Object r1 = r1.f1834o
            A2.I r1 = (A2.I) r1
            android.media.session.MediaController r1 = r1.f156a
            android.os.Bundle r11 = r1.getExtras()
            r1 = r10
            r4 = r6
            r6 = r7
            r7 = r9
            r9 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r12.T0(r0, r10)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.C1879c0.W0():void");
    }

    @Override // z2.InterfaceC1923y
    public final int X() {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(long r36, int r38) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.C1879c0.X0(long, int):void");
    }

    @Override // z2.InterfaceC1923y
    public final int Y() {
        return ((n1) this.f18023m.f340a).f18175c.f18304a.f15109b;
    }

    public final void Y0(List list) {
        m(list, 0, -9223372036854775807L);
    }

    @Override // z2.InterfaceC1923y
    public final void Z(int i5, boolean z4) {
        if (x1.y.f16720a < 23) {
            x1.c.x("MCImplLegacy", "Session doesn't support setting mute state at API level less than 23");
            return;
        }
        if (z4 != q0()) {
            n1 c5 = ((n1) this.f18023m.f340a).c(o(), z4);
            B0.b bVar = this.f18023m;
            a1(new B0.b(c5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        ((A2.I) this.f18017g.f1834o).f156a.adjustVolume(z4 ? -100 : 100, i5);
    }

    public final void Z0(boolean z4, C1876b0 c1876b0, final B0.b bVar, Integer num, Integer num2) {
        C1876b0 c1876b02 = this.f18021k;
        B0.b bVar2 = this.f18023m;
        if (c1876b02 != c1876b0) {
            this.f18021k = new C1876b0(c1876b0);
        }
        this.f18022l = this.f18021k;
        this.f18023m = bVar;
        AbstractC0582K abstractC0582K = (AbstractC0582K) bVar.f343d;
        C1925z c1925z = this.f18012b;
        if (z4) {
            c1925z.a();
            if (((AbstractC0582K) bVar2.f343d).equals(abstractC0582K)) {
                return;
            }
            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
            InterfaceC1921x interfaceC1921x = c1925z.f18317d;
            interfaceC1921x.getClass();
            AbstractC0691c.v(new z1(-6));
            interfaceC1921x.i();
            return;
        }
        u1.g0 g0Var = ((n1) bVar2.f340a).f18182j;
        n1 n1Var = (n1) bVar.f340a;
        boolean equals = g0Var.equals(n1Var.f18182j);
        x1.n nVar = this.f18014d;
        if (!equals) {
            final int i5 = 4;
            nVar.c(0, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i5) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var2 = (n1) bVar.f340a;
                            v4.V(n1Var2.f18190r, n1Var2.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (!x1.y.a(c1876b02.f18001e, c1876b0.f18001e)) {
            final int i6 = 5;
            nVar.c(15, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i6) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var2 = (n1) bVar.f340a;
                            v4.V(n1Var2.f18190r, n1Var2.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (num != null) {
            nVar.c(11, new C1863E(bVar2, bVar, num, 1));
        }
        if (num2 != null) {
            nVar.c(1, new E1.b(bVar, 11, num2));
        }
        A2.r0 r0Var = c1876b02.f17998b;
        boolean z5 = r0Var != null && r0Var.f292n == 7;
        A2.r0 r0Var2 = c1876b0.f17998b;
        boolean z6 = r0Var2 != null && r0Var2.f292n == 7;
        if (!z5 || !z6 ? z5 != z6 : r0Var.f297s != r0Var2.f297s || !TextUtils.equals(r0Var.f298t, r0Var2.f298t)) {
            u1.P m2 = AbstractC1913t.m(r0Var2);
            nVar.c(10, new E1.c(3, m2));
            if (m2 != null) {
                nVar.c(10, new E1.c(4, m2));
            }
        }
        if (c1876b02.f17999c != c1876b0.f17999c) {
            nVar.c(14, new X(this));
        }
        n1 n1Var2 = (n1) bVar2.f340a;
        if (n1Var2.f18197y != n1Var.f18197y) {
            final int i7 = 6;
            nVar.c(4, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i7) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (n1Var2.f18192t != n1Var.f18192t) {
            final int i8 = 7;
            nVar.c(5, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i8) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (n1Var2.f18194v != n1Var.f18194v) {
            final int i9 = 8;
            nVar.c(7, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i9) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (!n1Var2.f18179g.equals(n1Var.f18179g)) {
            final int i10 = 9;
            nVar.c(12, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i10) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (n1Var2.f18180h != n1Var.f18180h) {
            final int i11 = 10;
            nVar.c(8, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i11) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (n1Var2.f18181i != n1Var.f18181i) {
            final int i12 = 11;
            nVar.c(9, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i12) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (!n1Var2.f18187o.equals(n1Var.f18187o)) {
            final int i13 = 0;
            nVar.c(20, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i13) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (!n1Var2.f18189q.equals(n1Var.f18189q)) {
            final int i14 = 1;
            nVar.c(29, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i14) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (n1Var2.f18190r != n1Var.f18190r || n1Var2.f18191s != n1Var.f18191s) {
            final int i15 = 2;
            nVar.c(30, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i15) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (!((u1.T) bVar2.f342c).equals((u1.T) bVar.f342c)) {
            final int i16 = 3;
            nVar.c(13, new x1.k() { // from class: z2.W
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i16) {
                        case 0:
                            v4.U(((n1) bVar.f340a).f18187o);
                            return;
                        case 1:
                            v4.E(((n1) bVar.f340a).f18189q);
                            return;
                        case 2:
                            n1 n1Var22 = (n1) bVar.f340a;
                            v4.V(n1Var22.f18190r, n1Var22.f18191s);
                            return;
                        case 3:
                            v4.R((u1.T) bVar.f342c);
                            return;
                        case 4:
                            n1 n1Var3 = (n1) bVar.f340a;
                            v4.z(n1Var3.f18182j, n1Var3.f18183k);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(((n1) bVar.f340a).f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.A(((n1) bVar.f340a).f18197y);
                            return;
                        case 7:
                            v4.t(4, ((n1) bVar.f340a).f18192t);
                            return;
                        case 8:
                            v4.W(((n1) bVar.f340a).f18194v);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.G(((n1) bVar.f340a).f18179g);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.a(((n1) bVar.f340a).f18180h);
                            return;
                        default:
                            v4.J(((n1) bVar.f340a).f18181i);
                            return;
                    }
                }
            });
        }
        if (!((w1) bVar2.f341b).equals((w1) bVar.f341b)) {
            c1925z.getClass();
            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
            c1925z.f18317d.u();
        }
        if (!((AbstractC0582K) bVar2.f343d).equals(abstractC0582K)) {
            c1925z.getClass();
            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
            InterfaceC1921x interfaceC1921x2 = c1925z.f18317d;
            interfaceC1921x2.getClass();
            AbstractC0691c.v(new z1(-6));
            interfaceC1921x2.i();
        }
        if (((x1) bVar.f345f) != null) {
            c1925z.getClass();
            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
            c1925z.f18317d.getClass();
        }
        nVar.b();
    }

    @Override // z2.InterfaceC1923y
    public final void a() {
        Messenger messenger;
        if (this.f18019i) {
            return;
        }
        this.f18019i = true;
        C0023l c0023l = this.f18018h;
        if (c0023l != null) {
            C0020i c0020i = c0023l.f241a;
            E.v vVar = c0020i.f230f;
            if (vVar != null && (messenger = c0020i.f231g) != null) {
                try {
                    vVar.K(7, null, messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            c0020i.f226b.disconnect();
            this.f18018h = null;
        }
        E.v vVar2 = this.f18017g;
        if (vVar2 != null) {
            C1873a0 c1873a0 = this.f18015e;
            if (c1873a0 == null) {
                throw new IllegalArgumentException("callback must not be null");
            }
            if (((Set) vVar2.f1835p).remove(c1873a0)) {
                try {
                    ((A2.I) vVar2.f1834o).b(c1873a0);
                } finally {
                    c1873a0.j(null);
                }
            } else {
                Log.w("MediaControllerCompat", "the callback has never been registered");
            }
            c1873a0.f17977d.removeCallbacksAndMessages(null);
            this.f18017g = null;
        }
        this.f18020j = false;
        this.f18014d.d();
    }

    @Override // z2.InterfaceC1923y
    public final C1524k a0() {
        return ((n1) this.f18023m.f340a).f18189q;
    }

    public final void a1(B0.b bVar, Integer num, Integer num2) {
        Z0(false, this.f18021k, bVar, num, num2);
    }

    @Override // z2.InterfaceC1923y
    public final void b() {
        n1 n1Var = (n1) this.f18023m.f340a;
        if (n1Var.f18197y != 1) {
            return;
        }
        n1 f5 = n1Var.f(n1Var.f18182j.q() ? 4 : 2, null);
        B0.b bVar = this.f18023m;
        a1(new B0.b(f5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        if (!((n1) this.f18023m.f340a).f18182j.q()) {
            U0();
        }
    }

    @Override // z2.InterfaceC1923y
    public final void b0() {
        I(1);
    }

    @Override // z2.InterfaceC1923y
    public final boolean c() {
        return false;
    }

    @Override // z2.InterfaceC1923y
    public final void c0(u1.V v4) {
        this.f18014d.e(v4);
    }

    @Override // z2.InterfaceC1923y
    public final void d(u1.Q q5) {
        if (!q5.equals(j())) {
            n1 e5 = ((n1) this.f18023m.f340a).e(q5);
            B0.b bVar = this.f18023m;
            a1(new B0.b(e5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        this.f18017g.z().U(q5.f15092a);
    }

    @Override // z2.InterfaceC1923y
    public final void d0(int i5, int i6) {
        int i7;
        C1524k a02 = a0();
        if (a02.f15267b <= i5 && ((i7 = a02.f15268c) == 0 || i5 <= i7)) {
            n1 c5 = ((n1) this.f18023m.f340a).c(i5, q0());
            B0.b bVar = this.f18023m;
            a1(new B0.b(c5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        ((A2.I) this.f18017g.f1834o).f156a.setVolumeTo(i5, i6);
    }

    @Override // z2.InterfaceC1923y
    public final int e() {
        return ((n1) this.f18023m.f340a).f18197y;
    }

    @Override // z2.InterfaceC1923y
    public final void e0(boolean z4) {
        Z(1, z4);
    }

    @Override // z2.InterfaceC1923y
    public final void f() {
        p(true);
    }

    @Override // z2.InterfaceC1923y
    public final boolean f0() {
        return this.f18020j;
    }

    @Override // z2.InterfaceC1923y
    public final void g(int i5) {
        if (i5 != i()) {
            n1 i6 = ((n1) this.f18023m.f340a).i(i5);
            B0.b bVar = this.f18023m;
            a1(new B0.b(i6, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        A2.L z4 = this.f18017g.z();
        int n5 = AbstractC1913t.n(i5);
        Bundle bundle = new Bundle();
        bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", n5);
        z4.T("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
    }

    @Override // z2.InterfaceC1923y
    public final void g0(int i5) {
        int o5 = o();
        int i6 = a0().f15268c;
        if (i6 == 0 || o5 + 1 <= i6) {
            n1 c5 = ((n1) this.f18023m.f340a).c(o5 + 1, q0());
            B0.b bVar = this.f18023m;
            a1(new B0.b(c5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        ((A2.I) this.f18017g.f1834o).f156a.adjustVolume(1, i5);
    }

    @Override // z2.InterfaceC1923y
    public final void h() {
        p(false);
    }

    @Override // z2.InterfaceC1923y
    public final int h0() {
        return -1;
    }

    @Override // z2.InterfaceC1923y
    public final int i() {
        return ((n1) this.f18023m.f340a).f18180h;
    }

    @Override // z2.InterfaceC1923y
    public final void i0(u1.J j5) {
        x1.c.x("MCImplLegacy", "Session doesn't support setting playlist metadata");
    }

    @Override // z2.InterfaceC1923y
    public final u1.Q j() {
        return ((n1) this.f18023m.f340a).f18179g;
    }

    @Override // z2.InterfaceC1923y
    public final void j0(int i5, int i6) {
        k0(i5, i5 + 1, i6);
    }

    @Override // z2.InterfaceC1923y
    public final void k(long j5) {
        X0(j5, Y());
    }

    @Override // z2.InterfaceC1923y
    public final void k0(int i5, int i6, int i7) {
        x1.c.d(i5 >= 0 && i5 <= i6 && i7 >= 0);
        t1 t1Var = (t1) ((n1) this.f18023m.f340a).f18182j;
        int p4 = t1Var.p();
        int min = Math.min(i6, p4);
        int i8 = min - i5;
        int i9 = p4 - i8;
        int i10 = i9 - 1;
        int min2 = Math.min(i7, i9);
        if (i5 >= p4 || i5 == min || i5 == min2) {
            return;
        }
        int Y4 = Y();
        if (Y4 >= i5) {
            Y4 = Y4 < min ? -1 : Y4 - i8;
        }
        if (Y4 == -1) {
            Y4 = x1.y.i(i5, 0, i10);
            x1.c.x("MCImplLegacy", "Currently playing item will be removed and added back to mimic move. Assumes item at " + Y4 + " would be the new current item");
        }
        if (Y4 >= min2) {
            Y4 += i8;
        }
        ArrayList arrayList = new ArrayList(t1Var.f18244e);
        x1.y.E(arrayList, i5, min, min2);
        n1 m2 = ((n1) this.f18023m.f340a).m(new t1(AbstractC0582K.k(arrayList), t1Var.f18245f), Y4);
        B0.b bVar = this.f18023m;
        a1(new B0.b(m2, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        if (V0()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < i8; i11++) {
                arrayList2.add((A2.b0) this.f18021k.f18000d.get(i5));
                this.f18017g.H(((A2.b0) this.f18021k.f18000d.get(i5)).f204n);
            }
            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                this.f18017g.m(((A2.b0) arrayList2.get(i12)).f204n, i12 + min2);
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void l(float f5) {
        if (f5 != j().f15092a) {
            n1 e5 = ((n1) this.f18023m.f340a).e(new u1.Q(f5));
            B0.b bVar = this.f18023m;
            a1(new B0.b(e5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        }
        this.f18017g.z().U(f5);
    }

    @Override // z2.InterfaceC1923y
    public final int l0() {
        return 0;
    }

    @Override // z2.InterfaceC1923y
    public final void m(List list, int i5, long j5) {
        if (list.isEmpty()) {
            E();
            return;
        }
        n1 n5 = ((n1) this.f18023m.f340a).n(t1.f18242g.t(0, list), new y1(S0(i5, (u1.G) list.get(i5), j5 == -9223372036854775807L ? 0L : j5, false), false, SystemClock.elapsedRealtime(), -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L), 0);
        B0.b bVar = this.f18023m;
        a1(new B0.b(n5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        if (V0()) {
            U0();
        }
    }

    @Override // z2.InterfaceC1923y
    public final void m0(int i5, int i6, List list) {
        x1.c.d(i5 >= 0 && i5 <= i6);
        int p4 = ((t1) ((n1) this.f18023m.f340a).f18182j).p();
        if (i5 > p4) {
            return;
        }
        int min = Math.min(i6, p4);
        y(min, list);
        x0(i5, min);
    }

    @Override // z2.InterfaceC1923y
    public final u1.P n() {
        return ((n1) this.f18023m.f340a).f18173a;
    }

    @Override // z2.InterfaceC1923y
    public final void n0(List list) {
        y(Integer.MAX_VALUE, list);
    }

    @Override // z2.InterfaceC1923y
    public final int o() {
        n1 n1Var = (n1) this.f18023m.f340a;
        if (n1Var.f18189q.f15266a == 1) {
            return n1Var.f18190r;
        }
        E.v vVar = this.f18017g;
        if (vVar == null) {
            return 0;
        }
        A2.K v4 = vVar.v();
        AbstractC0586O abstractC0586O = AbstractC1913t.f18238a;
        if (v4 == null) {
            return 0;
        }
        return v4.f165e;
    }

    @Override // z2.InterfaceC1923y
    public final long o0() {
        return ((n1) this.f18023m.f340a).f18175c.f18307d;
    }

    @Override // z2.InterfaceC1923y
    public final void p(boolean z4) {
        n1 n1Var = (n1) this.f18023m.f340a;
        if (n1Var.f18192t == z4) {
            return;
        }
        this.f18024n = k1.g(n1Var, this.f18024n, this.f18025o, this.f18012b.f18319f);
        this.f18025o = SystemClock.elapsedRealtime();
        n1 d5 = ((n1) this.f18023m.f340a).d(1, 0, z4);
        B0.b bVar = this.f18023m;
        a1(new B0.b(d5, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        if (V0() && (!((n1) this.f18023m.f340a).f18182j.q())) {
            if (z4) {
                this.f18017g.z().f166m.play();
            } else {
                this.f18017g.z().f166m.pause();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final u1.g0 p0() {
        return ((n1) this.f18023m.f340a).f18182j;
    }

    @Override // z2.InterfaceC1923y
    public final void q(Surface surface) {
        x1.c.x("MCImplLegacy", "Session doesn't support setting Surface");
    }

    @Override // z2.InterfaceC1923y
    public final boolean q0() {
        n1 n1Var = (n1) this.f18023m.f340a;
        if (n1Var.f18189q.f15266a == 1) {
            return n1Var.f18191s;
        }
        E.v vVar = this.f18017g;
        if (vVar != null) {
            A2.K v4 = vVar.v();
            AbstractC0586O abstractC0586O = AbstractC1913t.f18238a;
            if (v4 != null && v4.f165e == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // z2.InterfaceC1923y
    public final boolean r() {
        return ((n1) this.f18023m.f340a).f18175c.f18305b;
    }

    @Override // z2.InterfaceC1923y
    public final void r0(int i5) {
        x0(i5, i5 + 1);
    }

    @Override // z2.InterfaceC1923y
    public final void s(int i5) {
        X0(0L, i5);
    }

    @Override // z2.InterfaceC1923y
    public final void s0() {
        g0(1);
    }

    @Override // z2.InterfaceC1923y
    public final void stop() {
        n1 n1Var = (n1) this.f18023m.f340a;
        if (n1Var.f18197y == 1) {
            return;
        }
        y1 y1Var = n1Var.f18175c;
        u1.W w4 = y1Var.f18304a;
        long j5 = w4.f15113f;
        long j6 = y1Var.f18307d;
        n1 j7 = n1Var.j(new y1(w4, false, SystemClock.elapsedRealtime(), j6, j5, k1.f(j5, j6), 0L, -9223372036854775807L, j6, j5));
        n1 n1Var2 = (n1) this.f18023m.f340a;
        if (n1Var2.f18197y != 1) {
            j7 = j7.f(1, n1Var2.f18173a);
        }
        B0.b bVar = this.f18023m;
        a1(new B0.b(j7, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        this.f18017g.z().f166m.stop();
    }

    @Override // z2.InterfaceC1923y
    public final void t(u1.G g5, long j5) {
        m(AbstractC0582K.p(g5), 0, j5);
    }

    @Override // z2.InterfaceC1923y
    public final boolean t0() {
        return ((n1) this.f18023m.f340a).f18181i;
    }

    @Override // z2.InterfaceC1923y
    public final long u() {
        return ((n1) this.f18023m.f340a).f18169B;
    }

    @Override // z2.InterfaceC1923y
    public final void u0(u1.m0 m0Var) {
    }

    @Override // z2.InterfaceC1923y
    public final long v() {
        return -9223372036854775807L;
    }

    @Override // z2.InterfaceC1923y
    public final u1.m0 v0() {
        return u1.m0.f15314C;
    }

    @Override // z2.InterfaceC1923y
    public final long w() {
        return I0();
    }

    @Override // z2.InterfaceC1923y
    public final long w0() {
        return C();
    }

    @Override // z2.InterfaceC1923y
    public final long x() {
        return ((n1) this.f18023m.f340a).f18175c.f18310g;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [c3.H, c3.E] */
    @Override // z2.InterfaceC1923y
    public final void x0(int i5, int i6) {
        x1.c.d(i5 >= 0 && i6 >= i5);
        int p4 = p0().p();
        int min = Math.min(i6, p4);
        if (i5 >= p4 || i5 == min) {
            return;
        }
        t1 t1Var = (t1) ((n1) this.f18023m.f340a).f18182j;
        t1Var.getClass();
        ?? abstractC0576E = new AbstractC0576E(4);
        AbstractC0582K abstractC0582K = t1Var.f18244e;
        abstractC0576E.d(abstractC0582K.subList(0, i5));
        abstractC0576E.d(abstractC0582K.subList(min, abstractC0582K.size()));
        t1 t1Var2 = new t1(abstractC0576E.h(), t1Var.f18245f);
        int Y4 = Y();
        int i7 = min - i5;
        if (Y4 >= i5) {
            Y4 = Y4 < min ? -1 : Y4 - i7;
        }
        if (Y4 == -1) {
            Y4 = x1.y.i(i5, 0, t1Var2.p() - 1);
            x1.c.x("MCImplLegacy", "Currently playing item is removed. Assumes item at " + Y4 + " is the new current item");
        }
        n1 m2 = ((n1) this.f18023m.f340a).m(t1Var2, Y4);
        B0.b bVar = this.f18023m;
        a1(new B0.b(m2, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        if (V0()) {
            while (i5 < min && i5 < this.f18021k.f18000d.size()) {
                this.f18017g.H(((A2.b0) this.f18021k.f18000d.get(i5)).f204n);
                i5++;
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void y(int i5, List list) {
        x1.c.d(i5 >= 0);
        if (list.isEmpty()) {
            return;
        }
        t1 t1Var = (t1) ((n1) this.f18023m.f340a).f18182j;
        if (t1Var.q()) {
            m(list, 0, -9223372036854775807L);
            return;
        }
        int min = Math.min(i5, p0().p());
        t1 t4 = t1Var.t(min, list);
        int Y4 = Y();
        int size = list.size();
        if (Y4 >= min) {
            Y4 += size;
        }
        n1 m2 = ((n1) this.f18023m.f340a).m(t4, Y4);
        B0.b bVar = this.f18023m;
        a1(new B0.b(m2, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, (Bundle) bVar.f344e, null), null, null);
        if (V0()) {
            P0(min, list);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void y0(int i5) {
        d0(i5, 1);
    }

    @Override // z2.InterfaceC1923y
    public final u1.T z() {
        return (u1.T) this.f18023m.f342c;
    }

    @Override // z2.InterfaceC1923y
    public final void z0() {
        this.f18017g.z().f166m.skipToNext();
    }
}
