package z2;

import D1.C0134t;
import D1.C0136v;
import D1.C0137w;
import D1.C0139y;
import D1.C0140z;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import c3.AbstractC0576E;
import c3.AbstractC0582K;
import c3.C0579H;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import j3.C0853D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import m.C1000e;
import m.C1001f;
import u1.BinderC1520g;
import u1.C1515b;
import u1.C1518e;
import u1.C1524k;
import u1.C1528o;
import v.AbstractC1557c;
import w1.C1659c;

/* loaded from: classes.dex */
public class V implements InterfaceC1923y {

    /* renamed from: A, reason: collision with root package name */
    public l1 f17911A;

    /* renamed from: a, reason: collision with root package name */
    public final C1925z f17912a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.T f17913b;

    /* renamed from: c, reason: collision with root package name */
    public final BinderC1887f0 f17914c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f17915d;

    /* renamed from: e, reason: collision with root package name */
    public final B1 f17916e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f17917f;

    /* renamed from: g, reason: collision with root package name */
    public final C1870L f17918g;

    /* renamed from: h, reason: collision with root package name */
    public final x1.n f17919h;

    /* renamed from: i, reason: collision with root package name */
    public final C0853D f17920i;

    /* renamed from: j, reason: collision with root package name */
    public final C1001f f17921j;

    /* renamed from: k, reason: collision with root package name */
    public B1 f17922k;

    /* renamed from: l, reason: collision with root package name */
    public U f17923l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17924m;

    /* renamed from: o, reason: collision with root package name */
    public AbstractC0582K f17926o;

    /* renamed from: p, reason: collision with root package name */
    public c3.f0 f17927p;

    /* renamed from: r, reason: collision with root package name */
    public u1.T f17929r;

    /* renamed from: s, reason: collision with root package name */
    public u1.T f17930s;

    /* renamed from: t, reason: collision with root package name */
    public u1.T f17931t;

    /* renamed from: u, reason: collision with root package name */
    public Surface f17932u;

    /* renamed from: w, reason: collision with root package name */
    public InterfaceC1906p f17934w;

    /* renamed from: x, reason: collision with root package name */
    public long f17935x;

    /* renamed from: y, reason: collision with root package name */
    public long f17936y;

    /* renamed from: z, reason: collision with root package name */
    public n1 f17937z;

    /* renamed from: n, reason: collision with root package name */
    public n1 f17925n = n1.f18137F;

    /* renamed from: v, reason: collision with root package name */
    public x1.s f17933v = x1.s.f16709c;

    /* renamed from: q, reason: collision with root package name */
    public w1 f17928q = w1.f18280b;

    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, j3.D] */
    /* JADX WARN: Type inference failed for: r5v4, types: [z2.L] */
    public V(Context context, C1925z c1925z, B1 b12, Bundle bundle, Looper looper) {
        c3.f0 f0Var = c3.f0.f8859r;
        this.f17926o = f0Var;
        this.f17927p = f0Var;
        u1.T t4 = u1.T.f15097b;
        this.f17929r = t4;
        this.f17930s = t4;
        this.f17931t = Q0(t4, t4);
        this.f17919h = new x1.n(looper, x1.t.f16712a, new C1862D(this, 2));
        this.f17912a = c1925z;
        x1.c.g(context, "context must not be null");
        x1.c.g(b12, "token must not be null");
        this.f17915d = context;
        this.f17913b = new y0.T();
        this.f17914c = new BinderC1887f0(this);
        this.f17921j = new C1001f(0);
        this.f17916e = b12;
        this.f17917f = bundle;
        this.f17918g = new IBinder.DeathRecipient() { // from class: z2.L
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                C1925z c1925z2 = V.this.f17912a;
                Objects.requireNonNull(c1925z2);
                c1925z2.S0(new F1.I(16, c1925z2));
            }
        };
        Bundle bundle2 = Bundle.EMPTY;
        this.f17923l = b12.f17769a.a() == 0 ? null : new U(this, bundle);
        ?? obj = new Object();
        obj.f10394o = this;
        obj.f10393n = new Handler(looper, new x1.j(1, obj));
        this.f17920i = obj;
        this.f17935x = -9223372036854775807L;
        this.f17936y = -9223372036854775807L;
    }

    public static u1.T Q0(u1.T t4, u1.T t5) {
        u1.T h5 = k1.h(t4, t5);
        if (h5.a(32)) {
            return h5;
        }
        c4.e eVar = new c4.e();
        eVar.b(h5.f15099a);
        eVar.a(32);
        return new u1.T(eVar.d());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [c3.H, c3.E] */
    /* JADX WARN: Type inference failed for: r3v0, types: [c3.H, c3.E] */
    public static u1.e0 R0(ArrayList arrayList, ArrayList arrayList2) {
        ?? abstractC0576E = new AbstractC0576E(4);
        abstractC0576E.d(arrayList);
        c3.f0 h5 = abstractC0576E.h();
        ?? abstractC0576E2 = new AbstractC0576E(4);
        abstractC0576E2.d(arrayList2);
        c3.f0 h6 = abstractC0576E2.h();
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr[i5] = i5;
        }
        return new u1.e0(h5, h6, iArr);
    }

    public static int V0(n1 n1Var) {
        int i5 = n1Var.f18175c.f18304a.f15109b;
        if (i5 == -1) {
            return 0;
        }
        return i5;
    }

    public static n1 a1(n1 n1Var, int i5, List list, long j5, long j6) {
        int i6;
        int i7;
        u1.g0 g0Var = n1Var.f18182j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i8 = 0; i8 < g0Var.p(); i8++) {
            arrayList.add(g0Var.n(i8, new u1.f0(), 0L));
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            u1.G g5 = (u1.G) list.get(i9);
            u1.f0 f0Var = new u1.f0();
            f0Var.b(0, g5, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
            arrayList.add(i9 + i5, f0Var);
        }
        h1(g0Var, arrayList, arrayList2);
        u1.e0 R02 = R0(arrayList, arrayList2);
        if (n1Var.f18182j.q()) {
            i7 = 0;
            i6 = 0;
        } else {
            y1 y1Var = n1Var.f18175c;
            i6 = y1Var.f18304a.f15109b;
            if (i6 >= i5) {
                i6 += list.size();
            }
            i7 = y1Var.f18304a.f15112e;
            if (i7 >= i5) {
                i7 += list.size();
            }
        }
        return c1(n1Var, R02, i6, i7, j5, j6, 5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0074, code lost:
    
        r8 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static z2.n1 b1(z2.n1 r46, int r47, int r48, boolean r49, long r50, long r52) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.V.b1(z2.n1, int, int, boolean, long, long):z2.n1");
    }

    public static n1 c1(n1 n1Var, u1.e0 e0Var, int i5, int i6, long j5, long j6, int i7) {
        u1.f0 f0Var = new u1.f0();
        e0Var.n(i5, f0Var, 0L);
        u1.G g5 = f0Var.f15208c;
        u1.W w4 = n1Var.f18175c.f18304a;
        u1.W w5 = new u1.W(null, i5, g5, null, i6, j5, j6, w4.f15115h, w4.f15116i);
        y1 y1Var = n1Var.f18175c;
        return d1(n1Var, e0Var, w5, new y1(w5, y1Var.f18305b, SystemClock.elapsedRealtime(), y1Var.f18307d, y1Var.f18308e, y1Var.f18309f, y1Var.f18310g, y1Var.f18311h, y1Var.f18312i, y1Var.f18313j), i7);
    }

    public static n1 d1(n1 n1Var, u1.g0 g0Var, u1.W w4, y1 y1Var, int i5) {
        u1.P p4 = n1Var.f18173a;
        u1.W w5 = n1Var.f18175c.f18304a;
        x1.c.i(g0Var.q() || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(p4, n1Var.f18174b, y1Var, w5, w4, i5, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
    }

    public static void h1(u1.g0 g0Var, ArrayList arrayList, ArrayList arrayList2) {
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            u1.f0 f0Var = (u1.f0) arrayList.get(i5);
            int i6 = f0Var.f15219n;
            int i7 = f0Var.f15220o;
            if (i6 == -1 || i7 == -1) {
                f0Var.f15219n = arrayList2.size();
                f0Var.f15220o = arrayList2.size();
                u1.d0 d0Var = new u1.d0();
                d0Var.j(null, null, i5, -9223372036854775807L, 0L, C1515b.f15146g, true);
                arrayList2.add(d0Var);
            } else {
                f0Var.f15219n = arrayList2.size();
                f0Var.f15220o = (i7 - i6) + arrayList2.size();
                while (i6 <= i7) {
                    u1.d0 d0Var2 = new u1.d0();
                    g0Var.g(i6, d0Var2, false);
                    d0Var2.f15169c = i5;
                    arrayList2.add(d0Var2);
                    i6++;
                }
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void A(u1.G g5) {
        if (Z0(31)) {
            T0(new C1871M(this, g5, 2));
            m1(Collections.singletonList(g5), -1, -9223372036854775807L, true);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void A0(u1.V v4) {
        this.f17919h.a(v4);
    }

    @Override // z2.InterfaceC1923y
    public final void B(C1518e c1518e, boolean z4) {
        if (Z0(35)) {
            T0(new C1871M(0, this, c1518e, z4));
            if (this.f17925n.f18187o.equals(c1518e)) {
                return;
            }
            this.f17925n = this.f17925n.a(c1518e);
            D1.B b5 = new D1.B(c1518e, 1);
            x1.n nVar = this.f17919h;
            nVar.c(20, b5);
            nVar.b();
        }
    }

    @Override // z2.InterfaceC1923y
    public final void B0() {
        if (Z0(12)) {
            T0(new C1862D(this, 0));
            l1(this.f17925n.f18169B);
        }
    }

    @Override // z2.InterfaceC1923y
    public final long C() {
        return this.f17925n.f18175c.f18308e;
    }

    @Override // z2.InterfaceC1923y
    public final void C0() {
        if (Z0(11)) {
            T0(new C1862D(this, 5));
            l1(-this.f17925n.f18168A);
        }
    }

    @Override // z2.InterfaceC1923y
    public final boolean D() {
        return this.f17925n.f18192t;
    }

    @Override // z2.InterfaceC1923y
    public final void D0(long j5, int i5) {
        if (Z0(10)) {
            x1.c.d(i5 >= 0);
            T0(new E1.e(i5, j5, this));
            k1(j5, i5);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void E() {
        if (Z0(20)) {
            T0(new C1862D(this, 4));
            i1(0, Integer.MAX_VALUE);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void E0(float f5) {
        if (Z0(24)) {
            T0(new C1866H(this, f5, 1));
            n1 n1Var = this.f17925n;
            if (n1Var.f18186n != f5) {
                this.f17925n = n1Var.p(f5);
                C0139y c0139y = new C0139y(f5, 2);
                x1.n nVar = this.f17919h;
                nVar.c(22, c0139y);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void F(boolean z4) {
        if (Z0(14)) {
            T0(new C1868J(this, z4, 1));
            n1 n1Var = this.f17925n;
            if (n1Var.f18181i != z4) {
                this.f17925n = n1Var.k(z4);
                C0137w c0137w = new C0137w(2, z4);
                x1.n nVar = this.f17919h;
                nVar.c(9, c0137w);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final u1.J F0() {
        return this.f17925n.f18198z;
    }

    @Override // z2.InterfaceC1923y
    public final void G() {
        if (Z0(8)) {
            T0(new C1862D(this, 12));
            if (W0() != -1) {
                k1(-9223372036854775807L, W0());
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void G0(List list) {
        if (Z0(20)) {
            T0(new C1871M(this, list, 1));
            m1(list, -1, -9223372036854775807L, true);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void H(int i5, u1.G g5) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0);
            T0(new D1.D(this, i5, g5, 2));
            j1(i5, i5 + 1, AbstractC0582K.p(g5));
        }
    }

    @Override // z2.InterfaceC1923y
    public final void H0() {
        if (Z0(7)) {
            T0(new C1862D(this, 3));
            u1.g0 g0Var = this.f17925n.f18182j;
            if (g0Var.q() || r()) {
                return;
            }
            boolean f02 = f0();
            u1.f0 n5 = g0Var.n(V0(this.f17925n), new u1.f0(), 0L);
            if (n5.f15214i && n5.a()) {
                if (f02) {
                    k1(-9223372036854775807L, Y0());
                }
            } else if (!f02 || I0() > this.f17925n.f18170C) {
                k1(0L, V0(this.f17925n));
            } else {
                k1(-9223372036854775807L, Y0());
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void I(int i5) {
        if (Z0(34)) {
            T0(new C1865G(this, i5, 10));
            n1 n1Var = this.f17925n;
            int i6 = n1Var.f18190r - 1;
            if (i6 >= n1Var.f18189q.f15267b) {
                this.f17925n = n1Var.c(i6, n1Var.f18191s);
                C1865G c1865g = new C1865G(this, i6, 11);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1865g);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final long I0() {
        long g5 = k1.g(this.f17925n, this.f17935x, this.f17936y, this.f17912a.f18319f);
        this.f17935x = g5;
        return g5;
    }

    @Override // z2.InterfaceC1923y
    public final u1.o0 J() {
        return this.f17925n.f18171D;
    }

    @Override // z2.InterfaceC1923y
    public final long J0() {
        return this.f17925n.f18168A;
    }

    @Override // z2.InterfaceC1923y
    public final int K() {
        return this.f17925n.f18175c.f18309f;
    }

    @Override // z2.InterfaceC1923y
    public final boolean K0() {
        return this.f17934w != null;
    }

    @Override // z2.InterfaceC1923y
    public final long L() {
        return this.f17925n.f18170C;
    }

    @Override // z2.InterfaceC1923y
    public final w1 L0() {
        return this.f17928q;
    }

    @Override // z2.InterfaceC1923y
    public final boolean M() {
        return W0() != -1;
    }

    @Override // z2.InterfaceC1923y
    public final g3.w M0(v1 v1Var, Bundle bundle) {
        InterfaceC1906p interfaceC1906p;
        C1863E c1863e = new C1863E(this, v1Var, bundle, 0);
        x1.c.d(v1Var.f18273a == 0);
        w1 w1Var = this.f17928q;
        w1Var.getClass();
        if (w1Var.f18282a.contains(v1Var)) {
            interfaceC1906p = this.f17934w;
        } else {
            x1.c.x("MCImplBase", "Controller isn't allowed to call custom session command:" + v1Var.f18274b);
            interfaceC1906p = null;
        }
        return S0(interfaceC1906p, c1863e, false);
    }

    @Override // z2.InterfaceC1923y
    public final u1.J N() {
        return this.f17925n.f18185m;
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [z2.o, java.lang.Object] */
    @Override // z2.InterfaceC1923y
    public final void N0() {
        InterfaceC1906p interfaceC1906p;
        B1 b12 = this.f17916e;
        int a5 = b12.f17769a.a();
        A1 a12 = b12.f17769a;
        Context context = this.f17915d;
        Bundle bundle = this.f17917f;
        if (a5 == 0) {
            this.f17923l = null;
            Object e5 = a12.e();
            x1.c.j(e5);
            IBinder iBinder = (IBinder) e5;
            int i5 = i1.f18077i;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1906p)) {
                ?? obj = new Object();
                obj.f18199c = iBinder;
                interfaceC1906p = obj;
            } else {
                interfaceC1906p = (InterfaceC1906p) queryLocalInterface;
            }
            try {
                interfaceC1906p.o0(this.f17914c, this.f17913b.b(), new C1890h(context.getPackageName(), Process.myPid(), bundle).b());
                return;
            } catch (RemoteException e6) {
                x1.c.y("MCImplBase", "Failed to call connection request.", e6);
            }
        } else {
            this.f17923l = new U(this, bundle);
            int i6 = x1.y.f16720a >= 29 ? 4097 : 1;
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(a12.n(), a12.f());
            if (context.bindService(intent, this.f17923l, i6)) {
                return;
            }
            x1.c.x("MCImplBase", "bind to " + b12 + " failed");
        }
        C1925z c1925z = this.f17912a;
        Objects.requireNonNull(c1925z);
        c1925z.S0(new F1.I(16, c1925z));
    }

    @Override // z2.InterfaceC1923y
    public final boolean O() {
        return this.f17925n.f18194v;
    }

    @Override // z2.InterfaceC1923y
    public final AbstractC0582K O0() {
        return this.f17927p;
    }

    @Override // z2.InterfaceC1923y
    public final long P() {
        return this.f17925n.f18175c.f18312i;
    }

    public final void P0(int i5, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f17925n.f18182j.q()) {
            m1(list, -1, -9223372036854775807L, false);
        } else {
            o1(a1(this.f17925n, Math.min(i5, this.f17925n.f18182j.p()), list, I0(), w()), 0, null, null, this.f17925n.f18182j.q() ? 3 : null);
        }
    }

    @Override // z2.InterfaceC1923y
    public final int Q() {
        return this.f17925n.f18175c.f18304a.f15112e;
    }

    @Override // z2.InterfaceC1923y
    public final C1659c R() {
        return this.f17925n.f18188p;
    }

    @Override // z2.InterfaceC1923y
    public final u1.r0 S() {
        return this.f17925n.f18184l;
    }

    public final g3.w S0(InterfaceC1906p interfaceC1906p, T t4, boolean z4) {
        int b5;
        u1 u1Var;
        if (interfaceC1906p == null) {
            return AbstractC0691c.v(new z1(-4));
        }
        y0.T t5 = this.f17913b;
        z1 z1Var = new z1(1);
        synchronized (t5.f17085c) {
            try {
                b5 = t5.b();
                u1Var = new u1(b5, z1Var);
                if (t5.f17084b) {
                    u1Var.n();
                } else {
                    ((C1000e) t5.f17086d).put(Integer.valueOf(b5), u1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            this.f17921j.add(Integer.valueOf(b5));
        }
        try {
            t4.d(interfaceC1906p, b5);
        } catch (RemoteException e5) {
            x1.c.y("MCImplBase", "Cannot connect to the service or the session is gone", e5);
            this.f17921j.remove(Integer.valueOf(b5));
            this.f17913b.d(b5, new z1(-100));
        }
        return u1Var;
    }

    @Override // z2.InterfaceC1923y
    public final void T() {
        if (Z0(6)) {
            T0(new C1862D(this, 11));
            if (Y0() != -1) {
                k1(-9223372036854775807L, Y0());
            }
        }
    }

    public final void T0(T t4) {
        C0853D c0853d = this.f17920i;
        if (((V) c0853d.f10394o).f17934w != null) {
            Handler handler = (Handler) c0853d.f10393n;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        S0(this.f17934w, t4, true);
    }

    @Override // z2.InterfaceC1923y
    public final float U() {
        return this.f17925n.f18186n;
    }

    public final void U0(T t4) {
        C0853D c0853d = this.f17920i;
        if (((V) c0853d.f10394o).f17934w != null) {
            Handler handler = (Handler) c0853d.f10393n;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        g3.w S02 = S0(this.f17934w, t4, true);
        try {
            AbstractC1913t.v(S02);
        } catch (ExecutionException e5) {
            throw new IllegalStateException(e5);
        } catch (TimeoutException e6) {
            if (S02 instanceof u1) {
                int i5 = ((u1) S02).f18261u;
                this.f17921j.remove(Integer.valueOf(i5));
                this.f17913b.d(i5, new z1(-1));
            }
            x1.c.y("MCImplBase", "Synchronous command takes too long on the session side.", e6);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void V() {
        if (Z0(4)) {
            T0(new C1862D(this, 1));
            k1(-9223372036854775807L, V0(this.f17925n));
        }
    }

    @Override // z2.InterfaceC1923y
    public final C1518e W() {
        return this.f17925n.f18187o;
    }

    public final int W0() {
        if (this.f17925n.f18182j.q()) {
            return -1;
        }
        n1 n1Var = this.f17925n;
        u1.g0 g0Var = n1Var.f18182j;
        int V0 = V0(n1Var);
        n1 n1Var2 = this.f17925n;
        int i5 = n1Var2.f18180h;
        if (i5 == 1) {
            i5 = 0;
        }
        return g0Var.e(V0, i5, n1Var2.f18181i);
    }

    @Override // z2.InterfaceC1923y
    public final int X() {
        return this.f17925n.f18175c.f18304a.f15115h;
    }

    public final N1.i X0(u1.g0 g0Var, int i5, long j5) {
        if (g0Var.q()) {
            return null;
        }
        u1.f0 f0Var = new u1.f0();
        u1.d0 d0Var = new u1.d0();
        if (i5 == -1 || i5 >= g0Var.p()) {
            i5 = g0Var.a(this.f17925n.f18181i);
            j5 = x1.y.Q(g0Var.n(i5, f0Var, 0L).f15217l);
        }
        long F4 = x1.y.F(j5);
        x1.c.f(i5, g0Var.p());
        g0Var.o(i5, f0Var);
        if (F4 == -9223372036854775807L) {
            F4 = f0Var.f15217l;
            if (F4 == -9223372036854775807L) {
                return null;
            }
        }
        int i6 = f0Var.f15219n;
        g0Var.g(i6, d0Var, false);
        while (i6 < f0Var.f15220o && d0Var.f15171e != F4) {
            int i7 = i6 + 1;
            if (g0Var.g(i7, d0Var, false).f15171e > F4) {
                break;
            }
            i6 = i7;
        }
        g0Var.g(i6, d0Var, false);
        return new N1.i(F4 - d0Var.f15171e, i6);
    }

    @Override // z2.InterfaceC1923y
    public final int Y() {
        return V0(this.f17925n);
    }

    public final int Y0() {
        if (this.f17925n.f18182j.q()) {
            return -1;
        }
        n1 n1Var = this.f17925n;
        u1.g0 g0Var = n1Var.f18182j;
        int V0 = V0(n1Var);
        n1 n1Var2 = this.f17925n;
        int i5 = n1Var2.f18180h;
        if (i5 == 1) {
            i5 = 0;
        }
        return g0Var.l(V0, i5, n1Var2.f18181i);
    }

    @Override // z2.InterfaceC1923y
    public final void Z(final int i5, final boolean z4) {
        if (Z0(34)) {
            T0(new T() { // from class: z2.I
                @Override // z2.T
                public final void d(InterfaceC1906p interfaceC1906p, int i6) {
                    interfaceC1906p.l1(V.this.f17914c, i6, z4, i5);
                }
            });
            n1 n1Var = this.f17925n;
            if (n1Var.f18191s != z4) {
                this.f17925n = n1Var.c(n1Var.f18190r, z4);
                C1868J c1868j = new C1868J(this, z4, 0);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1868j);
                nVar.b();
            }
        }
    }

    public final boolean Z0(int i5) {
        if (this.f17931t.a(i5)) {
            return true;
        }
        AbstractC0703a.q("Controller isn't allowed to call command= ", i5, "MCImplBase");
        return false;
    }

    @Override // z2.InterfaceC1923y
    public final void a() {
        InterfaceC1906p interfaceC1906p = this.f17934w;
        if (this.f17924m) {
            return;
        }
        this.f17924m = true;
        this.f17922k = null;
        C0853D c0853d = this.f17920i;
        Handler handler = (Handler) c0853d.f10393n;
        if (handler.hasMessages(1)) {
            try {
                V v4 = (V) c0853d.f10394o;
                v4.f17934w.q0(v4.f17914c);
            } catch (RemoteException unused) {
                x1.c.x("MCImplBase", "Error in sending flushCommandQueue");
            }
        }
        handler.removeCallbacksAndMessages(null);
        this.f17934w = null;
        if (interfaceC1906p != null) {
            int b5 = this.f17913b.b();
            try {
                interfaceC1906p.asBinder().unlinkToDeath(this.f17918g, 0);
                interfaceC1906p.L(this.f17914c, b5);
            } catch (RemoteException unused2) {
            }
        }
        this.f17919h.d();
        y0.T t4 = this.f17913b;
        F1.I i5 = new F1.I(17, this);
        synchronized (t4.f17085c) {
            try {
                Handler l5 = x1.y.l(null);
                t4.f17088f = l5;
                t4.f17087e = i5;
                if (((C1000e) t4.f17086d).isEmpty()) {
                    t4.c();
                } else {
                    l5.postDelayed(new F1.I(19, t4), 30000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final C1524k a0() {
        return this.f17925n.f18189q;
    }

    @Override // z2.InterfaceC1923y
    public final void b() {
        if (Z0(2)) {
            T0(new C1862D(this, 10));
            n1 n1Var = this.f17925n;
            if (n1Var.f18197y == 1) {
                o1(n1Var.f(n1Var.f18182j.q() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void b0() {
        if (Z0(26)) {
            T0(new C1862D(this, 13));
            n1 n1Var = this.f17925n;
            int i5 = n1Var.f18190r - 1;
            if (i5 >= n1Var.f18189q.f15267b) {
                this.f17925n = n1Var.c(i5, n1Var.f18191s);
                C1865G c1865g = new C1865G(this, i5, 9);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1865g);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final boolean c() {
        return this.f17925n.f18195w;
    }

    @Override // z2.InterfaceC1923y
    public final void c0(u1.V v4) {
        this.f17919h.e(v4);
    }

    @Override // z2.InterfaceC1923y
    public final void d(u1.Q q5) {
        if (Z0(13)) {
            T0(new E1.b(this, 10, q5));
            if (this.f17925n.f18179g.equals(q5)) {
                return;
            }
            this.f17925n = this.f17925n.e(q5);
            C1860B c1860b = new C1860B(q5, 0);
            x1.n nVar = this.f17919h;
            nVar.c(12, c1860b);
            nVar.b();
        }
    }

    @Override // z2.InterfaceC1923y
    public final void d0(int i5, int i6) {
        if (Z0(33)) {
            T0(new C1864F(this, i5, i6, 1));
            n1 n1Var = this.f17925n;
            C1524k c1524k = n1Var.f18189q;
            if (n1Var.f18190r == i5 || c1524k.f15267b > i5) {
                return;
            }
            int i7 = c1524k.f15268c;
            if (i7 == 0 || i5 <= i7) {
                this.f17925n = n1Var.c(i5, n1Var.f18191s);
                C1865G c1865g = new C1865G(this, i5, 0);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1865g);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final int e() {
        return this.f17925n.f18197y;
    }

    @Override // z2.InterfaceC1923y
    public final void e0(boolean z4) {
        if (Z0(26)) {
            T0(new C1868J(this, z4, 2));
            n1 n1Var = this.f17925n;
            if (n1Var.f18191s != z4) {
                this.f17925n = n1Var.c(n1Var.f18190r, z4);
                C1868J c1868j = new C1868J(this, z4, 3);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1868j);
                nVar.b();
            }
        }
    }

    public final void e1(int i5, int i6) {
        x1.s sVar = this.f17933v;
        if (sVar.f16710a == i5 && sVar.f16711b == i6) {
            return;
        }
        this.f17933v = new x1.s(i5, i6);
        this.f17919h.f(24, new C0140z(i5, i6, 1));
    }

    @Override // z2.InterfaceC1923y
    public final void f() {
        if (!Z0(1)) {
            x1.c.x("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            T0(new C1862D(this, 8));
            n1(true);
        }
    }

    @Override // z2.InterfaceC1923y
    public final boolean f0() {
        return Y0() != -1;
    }

    public final void f1(int i5, int i6, int i7) {
        int i8;
        int i9;
        u1.g0 g0Var = this.f17925n.f18182j;
        int p4 = g0Var.p();
        int min = Math.min(i6, p4);
        int i10 = min - i5;
        int min2 = Math.min(i7, p4 - i10);
        if (i5 >= p4 || i5 == min || i5 == min2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < p4; i11++) {
            arrayList.add(g0Var.n(i11, new u1.f0(), 0L));
        }
        x1.y.E(arrayList, i5, min, min2);
        h1(g0Var, arrayList, arrayList2);
        u1.e0 R02 = R0(arrayList, arrayList2);
        if (R02.q()) {
            return;
        }
        int V0 = V0(this.f17925n);
        if (V0 >= i5 && V0 < min) {
            i9 = (V0 - i5) + min2;
        } else {
            if (min > V0 || min2 <= V0) {
                i8 = (min <= V0 || min2 > V0) ? V0 : i10 + V0;
                u1.f0 f0Var = new u1.f0();
                int i12 = this.f17925n.f18175c.f18304a.f15112e - g0Var.n(V0, f0Var, 0L).f15219n;
                R02.n(i8, f0Var, 0L);
                o1(c1(this.f17925n, R02, i8, f0Var.f15219n + i12, I0(), w(), 5), 0, null, null, null);
            }
            i9 = V0 - i10;
        }
        i8 = i9;
        u1.f0 f0Var2 = new u1.f0();
        int i122 = this.f17925n.f18175c.f18304a.f15112e - g0Var.n(V0, f0Var2, 0L).f15219n;
        R02.n(i8, f0Var2, 0L);
        o1(c1(this.f17925n, R02, i8, f0Var2.f15219n + i122, I0(), w(), 5), 0, null, null, null);
    }

    @Override // z2.InterfaceC1923y
    public final void g(int i5) {
        if (Z0(15)) {
            T0(new C1865G(this, i5, 6));
            n1 n1Var = this.f17925n;
            if (n1Var.f18180h != i5) {
                this.f17925n = n1Var.i(i5);
                C0136v c0136v = new C0136v(i5, 2);
                x1.n nVar = this.f17919h;
                nVar.c(8, c0136v);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void g0(int i5) {
        if (Z0(34)) {
            T0(new C1865G(this, i5, 3));
            n1 n1Var = this.f17925n;
            int i6 = n1Var.f18190r + 1;
            int i7 = n1Var.f18189q.f15268c;
            if (i7 == 0 || i6 <= i7) {
                this.f17925n = n1Var.c(i6, n1Var.f18191s);
                C1865G c1865g = new C1865G(this, i6, 4);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1865g);
                nVar.b();
            }
        }
    }

    public final void g1(n1 n1Var, final n1 n1Var2, final Integer num, final Integer num2, final Integer num3, Integer num4) {
        x1.n nVar = this.f17919h;
        if (num != null) {
            final int i5 = 0;
            nVar.c(0, new x1.k() { // from class: z2.P
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i5) {
                        case 0:
                            v4.z(n1Var2.f18182j, num.intValue());
                            return;
                        case 1:
                            n1 n1Var3 = n1Var2;
                            v4.j(num.intValue(), n1Var3.f18176d, n1Var3.f18177e);
                            return;
                        default:
                            v4.t(num.intValue(), n1Var2.f18192t);
                            return;
                    }
                }
            });
        }
        if (num3 != null) {
            final int i6 = 1;
            nVar.c(11, new x1.k() { // from class: z2.P
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i6) {
                        case 0:
                            v4.z(n1Var2.f18182j, num3.intValue());
                            return;
                        case 1:
                            n1 n1Var3 = n1Var2;
                            v4.j(num3.intValue(), n1Var3.f18176d, n1Var3.f18177e);
                            return;
                        default:
                            v4.t(num3.intValue(), n1Var2.f18192t);
                            return;
                    }
                }
            });
        }
        u1.G s5 = n1Var2.s();
        if (num4 != null) {
            nVar.c(1, new E1.b(s5, 8, num4));
        }
        u1.P p4 = n1Var.f18173a;
        u1.P p5 = n1Var2.f18173a;
        if (p4 != p5 && (p4 == null || !p4.a(p5))) {
            nVar.c(10, new E1.c(1, p5));
            if (p5 != null) {
                nVar.c(10, new E1.c(2, p5));
            }
        }
        if (!n1Var.f18171D.equals(n1Var2.f18171D)) {
            final int i7 = 17;
            nVar.c(2, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i7) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18198z.equals(n1Var2.f18198z)) {
            final int i8 = 18;
            nVar.c(14, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i8) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18195w != n1Var2.f18195w) {
            final int i9 = 19;
            nVar.c(3, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i9) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18197y != n1Var2.f18197y) {
            final int i10 = 20;
            nVar.c(4, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i10) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (num2 != null) {
            final int i11 = 2;
            nVar.c(5, new x1.k() { // from class: z2.P
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i11) {
                        case 0:
                            v4.z(n1Var2.f18182j, num2.intValue());
                            return;
                        case 1:
                            n1 n1Var3 = n1Var2;
                            v4.j(num2.intValue(), n1Var3.f18176d, n1Var3.f18177e);
                            return;
                        default:
                            v4.t(num2.intValue(), n1Var2.f18192t);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18196x != n1Var2.f18196x) {
            final int i12 = 0;
            nVar.c(6, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i12) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18194v != n1Var2.f18194v) {
            final int i13 = 1;
            nVar.c(7, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i13) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18179g.equals(n1Var2.f18179g)) {
            final int i14 = 2;
            nVar.c(12, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i14) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18180h != n1Var2.f18180h) {
            final int i15 = 3;
            nVar.c(8, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i15) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18181i != n1Var2.f18181i) {
            final int i16 = 4;
            nVar.c(9, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i16) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18185m.equals(n1Var2.f18185m)) {
            final int i17 = 5;
            nVar.c(15, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i17) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18186n != n1Var2.f18186n) {
            final int i18 = 6;
            nVar.c(22, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i18) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18187o.equals(n1Var2.f18187o)) {
            final int i19 = 7;
            nVar.c(20, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i19) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18188p.f16161a.equals(n1Var2.f18188p.f16161a)) {
            final int i20 = 8;
            nVar.c(27, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i20) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
            final int i21 = 9;
            nVar.c(27, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i21) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18189q.equals(n1Var2.f18189q)) {
            final int i22 = 10;
            nVar.c(29, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i22) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18190r != n1Var2.f18190r || n1Var.f18191s != n1Var2.f18191s) {
            final int i23 = 11;
            nVar.c(30, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i23) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18184l.equals(n1Var2.f18184l)) {
            final int i24 = 12;
            nVar.c(25, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i24) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18168A != n1Var2.f18168A) {
            final int i25 = 13;
            nVar.c(16, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i25) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18169B != n1Var2.f18169B) {
            final int i26 = 14;
            nVar.c(17, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i26) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (n1Var.f18170C != n1Var2.f18170C) {
            final int i27 = 15;
            nVar.c(18, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i27) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        if (!n1Var.f18172E.equals(n1Var2.f18172E)) {
            final int i28 = 16;
            nVar.c(19, new x1.k() { // from class: z2.Q
                @Override // x1.k
                public final void invoke(Object obj) {
                    u1.V v4 = (u1.V) obj;
                    switch (i28) {
                        case 0:
                            v4.c(n1Var2.f18196x);
                            return;
                        case 1:
                            v4.W(n1Var2.f18194v);
                            return;
                        case 2:
                            v4.G(n1Var2.f18179g);
                            return;
                        case 3:
                            v4.a(n1Var2.f18180h);
                            return;
                        case 4:
                            v4.J(n1Var2.f18181i);
                            return;
                        case AbstractC1557c.f15657f /* 5 */:
                            v4.P(n1Var2.f18185m);
                            return;
                        case AbstractC1557c.f15655d /* 6 */:
                            v4.v(n1Var2.f18186n);
                            return;
                        case 7:
                            v4.U(n1Var2.f18187o);
                            return;
                        case 8:
                            v4.q(n1Var2.f18188p.f16161a);
                            return;
                        case AbstractC1557c.f15654c /* 9 */:
                            v4.l(n1Var2.f18188p);
                            return;
                        case AbstractC1557c.f15656e /* 10 */:
                            v4.E(n1Var2.f18189q);
                            return;
                        case 11:
                            n1 n1Var3 = n1Var2;
                            v4.V(n1Var3.f18190r, n1Var3.f18191s);
                            return;
                        case 12:
                            v4.y(n1Var2.f18184l);
                            return;
                        case 13:
                            v4.d(n1Var2.f18168A);
                            return;
                        case 14:
                            v4.h(n1Var2.f18169B);
                            return;
                        case 15:
                            v4.B(n1Var2.f18170C);
                            return;
                        case 16:
                            v4.n(n1Var2.f18172E);
                            return;
                        case 17:
                            v4.H(n1Var2.f18171D);
                            return;
                        case 18:
                            v4.s(n1Var2.f18198z);
                            return;
                        case 19:
                            v4.m(n1Var2.f18195w);
                            return;
                        default:
                            v4.A(n1Var2.f18197y);
                            return;
                    }
                }
            });
        }
        nVar.b();
    }

    @Override // z2.InterfaceC1923y
    public final void h() {
        if (Z0(1)) {
            T0(new C1862D(this, 6));
            n1(false);
        }
    }

    @Override // z2.InterfaceC1923y
    public final int h0() {
        return this.f17925n.f18175c.f18304a.f15116i;
    }

    @Override // z2.InterfaceC1923y
    public final int i() {
        return this.f17925n.f18180h;
    }

    @Override // z2.InterfaceC1923y
    public final void i0(u1.J j5) {
        if (Z0(19)) {
            T0(new E1.b(this, 5, j5));
            if (this.f17925n.f18185m.equals(j5)) {
                return;
            }
            this.f17925n = this.f17925n.g(j5);
            C0134t c0134t = new C0134t(j5, 1);
            x1.n nVar = this.f17919h;
            nVar.c(15, c0134t);
            nVar.b();
        }
    }

    public final void i1(int i5, int i6) {
        int p4 = this.f17925n.f18182j.p();
        int min = Math.min(i6, p4);
        if (i5 >= p4 || i5 == min || p4 == 0) {
            return;
        }
        boolean z4 = V0(this.f17925n) >= i5 && V0(this.f17925n) < min;
        n1 b12 = b1(this.f17925n, i5, min, false, I0(), w());
        int i7 = this.f17925n.f18175c.f18304a.f15109b;
        o1(b12, 0, null, z4 ? 4 : null, i7 >= i5 && i7 < min ? 3 : null);
    }

    @Override // z2.InterfaceC1923y
    public final u1.Q j() {
        return this.f17925n.f18179g;
    }

    @Override // z2.InterfaceC1923y
    public final void j0(int i5, int i6) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0 && i6 >= 0);
            T0(new C1864F(this, i5, i6, 2));
            f1(i5, i5 + 1, i6);
        }
    }

    public final void j1(int i5, int i6, List list) {
        int p4 = this.f17925n.f18182j.p();
        if (i5 > p4) {
            return;
        }
        if (this.f17925n.f18182j.q()) {
            m1(list, -1, -9223372036854775807L, false);
            return;
        }
        int min = Math.min(i6, p4);
        n1 b12 = b1(a1(this.f17925n, min, list, I0(), w()), i5, min, true, I0(), w());
        int i7 = this.f17925n.f18175c.f18304a.f15109b;
        boolean z4 = i7 >= i5 && i7 < min;
        o1(b12, 0, null, z4 ? 4 : null, z4 ? 3 : null);
    }

    @Override // z2.InterfaceC1923y
    public final void k(long j5) {
        if (Z0(5)) {
            T0(new C1861C(j5, this));
            k1(j5, V0(this.f17925n));
        }
    }

    @Override // z2.InterfaceC1923y
    public final void k0(final int i5, final int i6, final int i7) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0 && i5 <= i6 && i7 >= 0);
            T0(new T() { // from class: z2.K
                @Override // z2.T
                public final void d(InterfaceC1906p interfaceC1906p, int i8) {
                    interfaceC1906p.M(V.this.f17914c, i8, i5, i6, i7);
                }
            });
            f1(i5, i6, i7);
        }
    }

    public final void k1(long j5, int i5) {
        n1 j6;
        n1 n1Var;
        u1.g0 g0Var = this.f17925n.f18182j;
        if ((g0Var.q() || i5 < g0Var.p()) && !r()) {
            n1 n1Var2 = this.f17925n;
            n1 f5 = n1Var2.f(n1Var2.f18197y == 1 ? 1 : 2, n1Var2.f18173a);
            N1.i X02 = X0(g0Var, i5, j5);
            if (X02 == null) {
                u1.W w4 = new u1.W(null, i5, null, null, i5, j5 == -9223372036854775807L ? 0L : j5, j5 == -9223372036854775807L ? 0L : j5, -1, -1);
                n1 n1Var3 = this.f17925n;
                u1.g0 g0Var2 = n1Var3.f18182j;
                boolean z4 = this.f17925n.f18175c.f18305b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                y1 y1Var = this.f17925n.f18175c;
                n1Var = d1(n1Var3, g0Var2, w4, new y1(w4, z4, elapsedRealtime, y1Var.f18307d, j5 == -9223372036854775807L ? 0L : j5, 0, 0L, y1Var.f18311h, y1Var.f18312i, j5 == -9223372036854775807L ? 0L : j5), 1);
            } else {
                y1 y1Var2 = f5.f18175c;
                int i6 = y1Var2.f18304a.f15112e;
                u1.d0 d0Var = new u1.d0();
                g0Var.g(i6, d0Var, false);
                u1.d0 d0Var2 = new u1.d0();
                int i7 = X02.f5944a;
                g0Var.g(i7, d0Var2, false);
                boolean z5 = i6 != i7;
                long F4 = x1.y.F(I0()) - d0Var.f15171e;
                long j7 = X02.f5945b;
                if (z5 || j7 != F4) {
                    u1.W w5 = y1Var2.f18304a;
                    x1.c.i(w5.f15115h == -1);
                    u1.W w6 = new u1.W(null, d0Var.f15169c, w5.f15110c, null, i6, x1.y.Q(d0Var.f15171e + F4), x1.y.Q(d0Var.f15171e + F4), -1, -1);
                    g0Var.g(i7, d0Var2, false);
                    u1.f0 f0Var = new u1.f0();
                    g0Var.o(d0Var2.f15169c, f0Var);
                    u1.W w7 = new u1.W(null, d0Var2.f15169c, f0Var.f15208c, null, i7, x1.y.Q(d0Var2.f15171e + j7), x1.y.Q(d0Var2.f15171e + j7), -1, -1);
                    n1 h5 = f5.h(1, w6, w7);
                    if (z5 || j7 < F4) {
                        j6 = h5.j(new y1(w7, false, SystemClock.elapsedRealtime(), x1.y.Q(f0Var.f15218m), x1.y.Q(d0Var2.f15171e + j7), k1.f(x1.y.Q(d0Var2.f15171e + j7), x1.y.Q(f0Var.f15218m)), 0L, -9223372036854775807L, -9223372036854775807L, x1.y.Q(d0Var2.f15171e + j7)));
                    } else {
                        long max = Math.max(0L, x1.y.F(h5.f18175c.f18310g) - (j7 - F4));
                        long j8 = j7 + max;
                        j6 = h5.j(new y1(w7, false, SystemClock.elapsedRealtime(), x1.y.Q(f0Var.f15218m), x1.y.Q(j8), k1.f(x1.y.Q(j8), x1.y.Q(f0Var.f15218m)), x1.y.Q(max), -9223372036854775807L, -9223372036854775807L, x1.y.Q(j8)));
                    }
                    f5 = j6;
                }
                n1Var = f5;
            }
            boolean q5 = this.f17925n.f18182j.q();
            y1 y1Var3 = n1Var.f18175c;
            boolean z6 = (q5 || y1Var3.f18304a.f15109b == this.f17925n.f18175c.f18304a.f15109b) ? false : true;
            if (z6 || y1Var3.f18304a.f15113f != this.f17925n.f18175c.f18304a.f15113f) {
                o1(n1Var, null, null, 1, z6 ? 2 : null);
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void l(float f5) {
        if (Z0(13)) {
            T0(new C1866H(this, f5, 0));
            u1.Q q5 = this.f17925n.f18179g;
            if (q5.f15092a != f5) {
                u1.Q q6 = new u1.Q(f5, q5.f15093b);
                this.f17925n = this.f17925n.e(q6);
                C1860B c1860b = new C1860B(q6, 1);
                x1.n nVar = this.f17919h;
                nVar.c(12, c1860b);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final int l0() {
        return this.f17925n.f18196x;
    }

    public final void l1(long j5) {
        long I02 = I0() + j5;
        long o02 = o0();
        if (o02 != -9223372036854775807L) {
            I02 = Math.min(I02, o02);
        }
        k1(Math.max(I02, 0L), V0(this.f17925n));
    }

    @Override // z2.InterfaceC1923y
    public final void m(final List list, final int i5, final long j5) {
        if (Z0(20)) {
            T0(new T() { // from class: z2.O
                @Override // z2.T
                public final void d(InterfaceC1906p interfaceC1906p, int i6) {
                    V v4 = V.this;
                    v4.getClass();
                    C0579H j6 = AbstractC0582K.j();
                    int i7 = 0;
                    while (true) {
                        List list2 = list;
                        if (i7 >= list2.size()) {
                            interfaceC1906p.f0(v4.f17914c, i6, new BinderC1520g(j6.h()), i5, j5);
                            return;
                        }
                        j6.a(((u1.G) list2.get(i7)).b(true));
                        i7++;
                    }
                }
            });
            m1(list, i5, j5, false);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void m0(final int i5, final int i6, final List list) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0 && i5 <= i6);
            T0(new T() { // from class: z2.S
                @Override // z2.T
                public final void d(InterfaceC1906p interfaceC1906p, int i7) {
                    V v4 = V.this;
                    v4.getClass();
                    C0579H j5 = AbstractC0582K.j();
                    int i8 = 0;
                    while (true) {
                        List list2 = list;
                        if (i8 >= list2.size()) {
                            break;
                        }
                        j5.a(((u1.G) list2.get(i8)).b(true));
                        i8++;
                    }
                    BinderC1520g binderC1520g = new BinderC1520g(j5.h());
                    B1 b12 = v4.f17922k;
                    b12.getClass();
                    int g5 = b12.f17769a.g();
                    int i9 = i5;
                    int i10 = i6;
                    if (g5 >= 2) {
                        interfaceC1906p.o(v4.f17914c, i7, i9, i10, binderC1520g);
                        return;
                    }
                    BinderC1887f0 binderC1887f0 = v4.f17914c;
                    interfaceC1906p.F(binderC1887f0, i7, i10, binderC1520g);
                    interfaceC1906p.t0(binderC1887f0, i7, i9, i10);
                }
            });
            j1(i5, i6, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1(java.util.List r66, int r67, long r68, boolean r70) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.V.m1(java.util.List, int, long, boolean):void");
    }

    @Override // z2.InterfaceC1923y
    public final u1.P n() {
        return this.f17925n.f18173a;
    }

    @Override // z2.InterfaceC1923y
    public final void n0(List list) {
        if (Z0(20)) {
            T0(new E1.b(this, 9, list));
            P0(this.f17925n.f18182j.p(), list);
        }
    }

    public final void n1(boolean z4) {
        n1 n1Var = this.f17925n;
        int i5 = n1Var.f18196x;
        int i6 = i5 == 1 ? 0 : i5;
        if (n1Var.f18192t == z4 && i5 == i6) {
            return;
        }
        this.f17935x = k1.g(n1Var, this.f17935x, this.f17936y, this.f17912a.f18319f);
        this.f17936y = SystemClock.elapsedRealtime();
        o1(this.f17925n.d(1, i6, z4), null, 1, null, null);
    }

    @Override // z2.InterfaceC1923y
    public final int o() {
        return this.f17925n.f18190r;
    }

    @Override // z2.InterfaceC1923y
    public final long o0() {
        return this.f17925n.f18175c.f18307d;
    }

    public final void o1(n1 n1Var, Integer num, Integer num2, Integer num3, Integer num4) {
        n1 n1Var2 = this.f17925n;
        this.f17925n = n1Var;
        g1(n1Var2, n1Var, num, num2, num3, num4);
    }

    @Override // z2.InterfaceC1923y
    public final void p(boolean z4) {
        if (Z0(1)) {
            T0(new C1868J(this, z4, 4));
            n1(z4);
        } else if (z4) {
            x1.c.x("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    @Override // z2.InterfaceC1923y
    public final u1.g0 p0() {
        return this.f17925n.f18182j;
    }

    @Override // z2.InterfaceC1923y
    public final void q(Surface surface) {
        if (Z0(27)) {
            if (this.f17932u != null) {
                this.f17932u = null;
            }
            this.f17932u = surface;
            U0(new E1.b(this, 7, surface));
            int i5 = surface == null ? 0 : -1;
            e1(i5, i5);
        }
    }

    @Override // z2.InterfaceC1923y
    public final boolean q0() {
        return this.f17925n.f18191s;
    }

    @Override // z2.InterfaceC1923y
    public final boolean r() {
        return this.f17925n.f18175c.f18305b;
    }

    @Override // z2.InterfaceC1923y
    public final void r0(int i5) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0);
            T0(new C1865G(this, i5, 1));
            i1(i5, i5 + 1);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void s(int i5) {
        if (Z0(10)) {
            x1.c.d(i5 >= 0);
            T0(new C1865G(this, i5, 5));
            k1(-9223372036854775807L, i5);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void s0() {
        if (Z0(26)) {
            T0(new C1862D(this, 7));
            n1 n1Var = this.f17925n;
            int i5 = n1Var.f18190r + 1;
            int i6 = n1Var.f18189q.f15268c;
            if (i6 == 0 || i5 <= i6) {
                this.f17925n = n1Var.c(i5, n1Var.f18191s);
                C1865G c1865g = new C1865G(this, i5, 2);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1865g);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void stop() {
        if (Z0(3)) {
            T0(new C1862D(this, 9));
            n1 n1Var = this.f17925n;
            y1 y1Var = this.f17925n.f18175c;
            u1.W w4 = y1Var.f18304a;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            y1 y1Var2 = this.f17925n.f18175c;
            long j5 = y1Var2.f18307d;
            long j6 = y1Var2.f18304a.f15113f;
            int f5 = k1.f(j6, j5);
            y1 y1Var3 = this.f17925n.f18175c;
            n1 j7 = n1Var.j(new y1(w4, y1Var.f18305b, elapsedRealtime, j5, j6, f5, 0L, y1Var3.f18311h, y1Var3.f18312i, y1Var3.f18304a.f15113f));
            this.f17925n = j7;
            if (j7.f18197y != 1) {
                this.f17925n = j7.f(1, j7.f18173a);
                C1528o c1528o = new C1528o(18);
                x1.n nVar = this.f17919h;
                nVar.c(4, c1528o);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final void t(final u1.G g5, final long j5) {
        if (Z0(31)) {
            T0(new T() { // from class: z2.N
                @Override // z2.T
                public final void d(InterfaceC1906p interfaceC1906p, int i5) {
                    V v4 = V.this;
                    v4.getClass();
                    interfaceC1906p.v(v4.f17914c, i5, g5.b(true), j5);
                }
            });
            m1(Collections.singletonList(g5), -1, j5, false);
        }
    }

    @Override // z2.InterfaceC1923y
    public final boolean t0() {
        return this.f17925n.f18181i;
    }

    @Override // z2.InterfaceC1923y
    public final long u() {
        return this.f17925n.f18169B;
    }

    @Override // z2.InterfaceC1923y
    public final void u0(u1.m0 m0Var) {
        if (Z0(29)) {
            T0(new E1.b(this, 6, m0Var));
            n1 n1Var = this.f17925n;
            if (m0Var != n1Var.f18172E) {
                this.f17925n = n1Var.o(m0Var);
                D1.C c5 = new D1.C(m0Var, 1);
                x1.n nVar = this.f17919h;
                nVar.c(19, c5);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final long v() {
        return this.f17925n.f18175c.f18311h;
    }

    @Override // z2.InterfaceC1923y
    public final u1.m0 v0() {
        return this.f17925n.f18172E;
    }

    @Override // z2.InterfaceC1923y
    public final long w() {
        y1 y1Var = this.f17925n.f18175c;
        return !y1Var.f18305b ? I0() : y1Var.f18304a.f15114g;
    }

    @Override // z2.InterfaceC1923y
    public final long w0() {
        return this.f17925n.f18175c.f18313j;
    }

    @Override // z2.InterfaceC1923y
    public final long x() {
        return this.f17925n.f18175c.f18310g;
    }

    @Override // z2.InterfaceC1923y
    public final void x0(int i5, int i6) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0 && i6 >= i5);
            T0(new C1864F(this, i5, i6, 0));
            i1(i5, i6);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void y(int i5, List list) {
        if (Z0(20)) {
            x1.c.d(i5 >= 0);
            T0(new D1.D(this, i5, list, 1));
            P0(i5, list);
        }
    }

    @Override // z2.InterfaceC1923y
    public final void y0(int i5) {
        if (Z0(25)) {
            T0(new C1865G(this, i5, 7));
            n1 n1Var = this.f17925n;
            C1524k c1524k = n1Var.f18189q;
            if (n1Var.f18190r == i5 || c1524k.f15267b > i5) {
                return;
            }
            int i6 = c1524k.f15268c;
            if (i6 == 0 || i5 <= i6) {
                this.f17925n = n1Var.c(i5, n1Var.f18191s);
                C1865G c1865g = new C1865G(this, i5, 8);
                x1.n nVar = this.f17919h;
                nVar.c(30, c1865g);
                nVar.b();
            }
        }
    }

    @Override // z2.InterfaceC1923y
    public final u1.T z() {
        return this.f17931t;
    }

    @Override // z2.InterfaceC1923y
    public final void z0() {
        if (Z0(9)) {
            T0(new C1862D(this, 14));
            u1.g0 g0Var = this.f17925n.f18182j;
            if (g0Var.q() || r()) {
                return;
            }
            if (M()) {
                k1(-9223372036854775807L, W0());
                return;
            }
            u1.f0 n5 = g0Var.n(V0(this.f17925n), new u1.f0(), 0L);
            if (n5.f15214i && n5.a()) {
                k1(-9223372036854775807L, V0(this.f17925n));
            }
        }
    }
}
