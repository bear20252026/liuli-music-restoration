package z2;

import G.C0185n;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.C0580I;
import java.util.ArrayList;
import java.util.Arrays;
import u1.BinderC1520g;
import u1.C1513A;
import u1.C1514a;
import u1.C1515b;
import u1.C1518e;
import u1.C1524k;
import u1.C1528o;
import w1.C1658b;
import w1.C1659c;

/* loaded from: classes.dex */
public final class n1 {

    /* renamed from: F, reason: collision with root package name */
    public static final n1 f18137F;

    /* renamed from: G, reason: collision with root package name */
    public static final String f18138G;
    public static final String H;
    public static final String I;

    /* renamed from: J, reason: collision with root package name */
    public static final String f18139J;

    /* renamed from: K, reason: collision with root package name */
    public static final String f18140K;

    /* renamed from: L, reason: collision with root package name */
    public static final String f18141L;

    /* renamed from: M, reason: collision with root package name */
    public static final String f18142M;

    /* renamed from: N, reason: collision with root package name */
    public static final String f18143N;

    /* renamed from: O, reason: collision with root package name */
    public static final String f18144O;

    /* renamed from: P, reason: collision with root package name */
    public static final String f18145P;

    /* renamed from: Q, reason: collision with root package name */
    public static final String f18146Q;

    /* renamed from: R, reason: collision with root package name */
    public static final String f18147R;

    /* renamed from: S, reason: collision with root package name */
    public static final String f18148S;

    /* renamed from: T, reason: collision with root package name */
    public static final String f18149T;

    /* renamed from: U, reason: collision with root package name */
    public static final String f18150U;

    /* renamed from: V, reason: collision with root package name */
    public static final String f18151V;

    /* renamed from: W, reason: collision with root package name */
    public static final String f18152W;

    /* renamed from: X, reason: collision with root package name */
    public static final String f18153X;

    /* renamed from: Y, reason: collision with root package name */
    public static final String f18154Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final String f18155Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final String f18156a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final String f18157b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final String f18158c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final String f18159d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final String f18160e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final String f18161f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final String f18162g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final String f18163h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final String f18164i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final String f18165j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final String f18166k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final String f18167l0;

    /* renamed from: A, reason: collision with root package name */
    public final long f18168A;

    /* renamed from: B, reason: collision with root package name */
    public final long f18169B;

    /* renamed from: C, reason: collision with root package name */
    public final long f18170C;

    /* renamed from: D, reason: collision with root package name */
    public final u1.o0 f18171D;

    /* renamed from: E, reason: collision with root package name */
    public final u1.m0 f18172E;

    /* renamed from: a, reason: collision with root package name */
    public final u1.P f18173a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18174b;

    /* renamed from: c, reason: collision with root package name */
    public final y1 f18175c;

    /* renamed from: d, reason: collision with root package name */
    public final u1.W f18176d;

    /* renamed from: e, reason: collision with root package name */
    public final u1.W f18177e;

    /* renamed from: f, reason: collision with root package name */
    public final int f18178f;

    /* renamed from: g, reason: collision with root package name */
    public final u1.Q f18179g;

    /* renamed from: h, reason: collision with root package name */
    public final int f18180h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f18181i;

    /* renamed from: j, reason: collision with root package name */
    public final u1.g0 f18182j;

    /* renamed from: k, reason: collision with root package name */
    public final int f18183k;

    /* renamed from: l, reason: collision with root package name */
    public final u1.r0 f18184l;

    /* renamed from: m, reason: collision with root package name */
    public final u1.J f18185m;

    /* renamed from: n, reason: collision with root package name */
    public final float f18186n;

    /* renamed from: o, reason: collision with root package name */
    public final C1518e f18187o;

    /* renamed from: p, reason: collision with root package name */
    public final C1659c f18188p;

    /* renamed from: q, reason: collision with root package name */
    public final C1524k f18189q;

    /* renamed from: r, reason: collision with root package name */
    public final int f18190r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f18191s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f18192t;

    /* renamed from: u, reason: collision with root package name */
    public final int f18193u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f18194v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f18195w;

    /* renamed from: x, reason: collision with root package name */
    public final int f18196x;

    /* renamed from: y, reason: collision with root package name */
    public final int f18197y;

    /* renamed from: z, reason: collision with root package name */
    public final u1.J f18198z;

    static {
        y1 y1Var = y1.f18293l;
        u1.W w4 = y1.f18292k;
        u1.Q q5 = u1.Q.f15089d;
        u1.r0 r0Var = u1.r0.f15493e;
        u1.c0 c0Var = u1.g0.f15224a;
        u1.J j5 = u1.J.f15004J;
        f18137F = new n1(null, 0, y1Var, w4, w4, 0, q5, 0, false, r0Var, c0Var, 0, j5, 1.0f, C1518e.f15174g, C1659c.f16158c, C1524k.f15261e, 0, false, false, 1, 0, 1, false, false, j5, 5000L, 15000L, 3000L, u1.o0.f15383b, u1.m0.f15314C);
        int i5 = x1.y.f16720a;
        f18138G = Integer.toString(1, 36);
        H = Integer.toString(2, 36);
        I = Integer.toString(3, 36);
        f18139J = Integer.toString(4, 36);
        f18140K = Integer.toString(5, 36);
        f18141L = Integer.toString(6, 36);
        f18142M = Integer.toString(7, 36);
        f18143N = Integer.toString(8, 36);
        f18144O = Integer.toString(9, 36);
        f18145P = Integer.toString(10, 36);
        f18146Q = Integer.toString(11, 36);
        f18147R = Integer.toString(12, 36);
        f18148S = Integer.toString(13, 36);
        f18149T = Integer.toString(14, 36);
        f18150U = Integer.toString(15, 36);
        f18151V = Integer.toString(16, 36);
        f18152W = Integer.toString(17, 36);
        f18153X = Integer.toString(18, 36);
        f18154Y = Integer.toString(19, 36);
        f18155Z = Integer.toString(20, 36);
        f18156a0 = Integer.toString(21, 36);
        f18157b0 = Integer.toString(22, 36);
        f18158c0 = Integer.toString(23, 36);
        f18159d0 = Integer.toString(24, 36);
        f18160e0 = Integer.toString(25, 36);
        f18161f0 = Integer.toString(26, 36);
        f18162g0 = Integer.toString(27, 36);
        f18163h0 = Integer.toString(28, 36);
        f18164i0 = Integer.toString(29, 36);
        f18165j0 = Integer.toString(30, 36);
        f18166k0 = Integer.toString(31, 36);
        f18167l0 = Integer.toString(32, 36);
    }

    public n1(u1.P p4, int i5, y1 y1Var, u1.W w4, u1.W w5, int i6, u1.Q q5, int i7, boolean z4, u1.r0 r0Var, u1.g0 g0Var, int i8, u1.J j5, float f5, C1518e c1518e, C1659c c1659c, C1524k c1524k, int i9, boolean z5, boolean z6, int i10, int i11, int i12, boolean z7, boolean z8, u1.J j6, long j7, long j8, long j9, u1.o0 o0Var, u1.m0 m0Var) {
        this.f18173a = p4;
        this.f18174b = i5;
        this.f18175c = y1Var;
        this.f18176d = w4;
        this.f18177e = w5;
        this.f18178f = i6;
        this.f18179g = q5;
        this.f18180h = i7;
        this.f18181i = z4;
        this.f18184l = r0Var;
        this.f18182j = g0Var;
        this.f18183k = i8;
        this.f18185m = j5;
        this.f18186n = f5;
        this.f18187o = c1518e;
        this.f18188p = c1659c;
        this.f18189q = c1524k;
        this.f18190r = i9;
        this.f18191s = z5;
        this.f18192t = z6;
        this.f18193u = i10;
        this.f18196x = i11;
        this.f18197y = i12;
        this.f18194v = z7;
        this.f18195w = z8;
        this.f18198z = j6;
        this.f18168A = j7;
        this.f18169B = j8;
        this.f18170C = j9;
        this.f18171D = o0Var;
        this.f18172E = m0Var;
    }

    public static n1 r(int i5, Bundle bundle) {
        u1.P p4;
        c3.f0 p5;
        c3.f0 p6;
        u1.g0 e0Var;
        c3.f0 h5;
        C1659c c1659c;
        C1524k c5;
        u1.o0 o0Var;
        int i6 = 4;
        IBinder binder = bundle.getBinder(f18167l0);
        if (binder instanceof m1) {
            return ((m1) binder).f18126c;
        }
        Bundle bundle2 = bundle.getBundle(f18153X);
        if (bundle2 == null) {
            p4 = null;
        } else {
            String string = bundle2.getString(u1.P.f15082s);
            String string2 = bundle2.getString(u1.P.f15083t);
            String string3 = bundle2.getString(u1.P.f15084u);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    Class<?> cls = Class.forName(string2, true, u1.P.class.getClassLoader());
                    r5 = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string3) : null;
                    if (r5 == null) {
                        r5 = new RemoteException(string3);
                    }
                } catch (Throwable unused) {
                    r5 = new RemoteException(string3);
                }
            }
            Throwable th = r5;
            int i7 = bundle2.getInt(u1.P.f15080q, 1000);
            Bundle bundle3 = bundle2.getBundle(u1.P.f15085v);
            if (bundle3 == null) {
                bundle3 = Bundle.EMPTY;
            }
            p4 = new u1.P(string, th, i7, bundle3, bundle2.getLong(u1.P.f15081r, SystemClock.elapsedRealtime()));
        }
        int i8 = bundle.getInt(f18155Z, 0);
        Bundle bundle4 = bundle.getBundle(f18154Y);
        y1 b5 = bundle4 == null ? y1.f18293l : y1.b(bundle4);
        Bundle bundle5 = bundle.getBundle(f18156a0);
        u1.W c6 = bundle5 == null ? y1.f18292k : u1.W.c(bundle5);
        Bundle bundle6 = bundle.getBundle(f18157b0);
        u1.W c7 = bundle6 == null ? y1.f18292k : u1.W.c(bundle6);
        int i9 = bundle.getInt(f18158c0, 0);
        Bundle bundle7 = bundle.getBundle(f18138G);
        u1.Q q5 = bundle7 == null ? u1.Q.f15089d : new u1.Q(bundle7.getFloat(u1.Q.f15090e, 1.0f), bundle7.getFloat(u1.Q.f15091f, 1.0f));
        int i10 = bundle.getInt(H, 0);
        boolean z4 = bundle.getBoolean(I, false);
        Bundle bundle8 = bundle.getBundle(f18139J);
        if (bundle8 == null) {
            e0Var = u1.g0.f15224a;
        } else {
            C1528o c1528o = new C1528o(i6);
            IBinder binder2 = bundle8.getBinder(u1.g0.f15225b);
            if (binder2 == null) {
                C0580I c0580i = AbstractC0582K.f8806o;
                p5 = c3.f0.f8859r;
            } else {
                p5 = x1.c.p(c1528o, BinderC1520g.a(binder2));
            }
            C1528o c1528o2 = new C1528o(5);
            IBinder binder3 = bundle8.getBinder(u1.g0.f15226c);
            if (binder3 == null) {
                C0580I c0580i2 = AbstractC0582K.f8806o;
                p6 = c3.f0.f8859r;
            } else {
                p6 = x1.c.p(c1528o2, BinderC1520g.a(binder3));
            }
            int[] intArray = bundle8.getIntArray(u1.g0.f15227d);
            if (intArray == null) {
                int i11 = p5.f8861q;
                int[] iArr = new int[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    iArr[i12] = i12;
                }
                intArray = iArr;
            }
            e0Var = new u1.e0(p5, p6, intArray);
        }
        int i13 = bundle.getInt(f18166k0, 0);
        Bundle bundle9 = bundle.getBundle(f18140K);
        u1.r0 r0Var = bundle9 == null ? u1.r0.f15493e : new u1.r0(bundle9.getInt(u1.r0.f15494f, 0), bundle9.getInt(u1.r0.f15495g, 0), bundle9.getInt(u1.r0.f15496h, 0), bundle9.getFloat(u1.r0.f15497i, 1.0f));
        Bundle bundle10 = bundle.getBundle(f18141L);
        u1.J b6 = bundle10 == null ? u1.J.f15004J : u1.J.b(bundle10);
        float f5 = bundle.getFloat(f18142M, 1.0f);
        Bundle bundle11 = bundle.getBundle(f18143N);
        C1518e a5 = bundle11 == null ? C1518e.f15174g : C1518e.a(bundle11);
        Bundle bundle12 = bundle.getBundle(f18159d0);
        if (bundle12 == null) {
            c1659c = C1659c.f16158c;
        } else {
            ArrayList parcelableArrayList = bundle12.getParcelableArrayList(C1659c.f16159d);
            if (parcelableArrayList == null) {
                h5 = c3.f0.f8859r;
            } else {
                C0579H j5 = AbstractC0582K.j();
                for (int i14 = 0; i14 < parcelableArrayList.size(); i14++) {
                    Bundle bundle13 = (Bundle) parcelableArrayList.get(i14);
                    bundle13.getClass();
                    j5.a(C1658b.a(bundle13));
                }
                h5 = j5.h();
            }
            c1659c = new C1659c(bundle12.getLong(C1659c.f16160e), h5);
        }
        C1659c c1659c2 = c1659c;
        Bundle bundle14 = bundle.getBundle(f18144O);
        if (bundle14 == null) {
            c5 = C1524k.f15261e;
        } else {
            int i15 = bundle14.getInt(C1524k.f15262f, 0);
            int i16 = bundle14.getInt(C1524k.f15263g, 0);
            int i17 = bundle14.getInt(C1524k.f15264h, 0);
            String string4 = bundle14.getString(C1524k.f15265i);
            C0185n c0185n = new C0185n(i15);
            c0185n.f2638c = i16;
            c0185n.f2639d = i17;
            x1.c.d(i15 != 0 || string4 == null);
            c0185n.f2640e = string4;
            c5 = c0185n.c();
        }
        C1524k c1524k = c5;
        int i18 = bundle.getInt(f18145P, 0);
        boolean z5 = bundle.getBoolean(f18146Q, false);
        boolean z6 = bundle.getBoolean(f18147R, false);
        int i19 = bundle.getInt(f18148S, 1);
        int i20 = bundle.getInt(f18149T, 0);
        int i21 = bundle.getInt(f18150U, 1);
        boolean z7 = bundle.getBoolean(f18151V, false);
        boolean z8 = bundle.getBoolean(f18152W, false);
        Bundle bundle15 = bundle.getBundle(f18160e0);
        u1.J b7 = bundle15 == null ? u1.J.f15004J : u1.J.b(bundle15);
        long j6 = bundle.getLong(f18161f0, i5 < 4 ? 0L : 5000L);
        long j7 = bundle.getLong(f18162g0, i5 < 4 ? 0L : 15000L);
        long j8 = bundle.getLong(f18163h0, i5 >= 4 ? 3000L : 0L);
        Bundle bundle16 = bundle.getBundle(f18165j0);
        if (bundle16 == null) {
            o0Var = u1.o0.f15383b;
        } else {
            ArrayList parcelableArrayList2 = bundle16.getParcelableArrayList(u1.o0.f15384c);
            o0Var = new u1.o0(parcelableArrayList2 == null ? c3.f0.f8859r : x1.c.p(new C1528o(9), parcelableArrayList2));
        }
        Bundle bundle17 = bundle.getBundle(f18164i0);
        return new n1(p4, i8, b5, c6, c7, i9, q5, i10, z4, r0Var, e0Var, i13, b6, f5, a5, c1659c2, c1524k, i18, z5, z6, i19, i20, i21, z7, z8, b7, j6, j7, j8, o0Var, bundle17 == null ? u1.m0.f15314C : u1.m0.b(bundle17));
    }

    public final n1 a(C1518e c1518e) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, c1518e, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 b(u1.o0 o0Var) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, o0Var, this.f18172E);
    }

    public final n1 c(int i5, boolean z4) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, i5, z4, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 d(int i5, int i6, boolean z4) {
        boolean z5 = this.f18197y == 3 && z4 && i6 == 0;
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, z4, i5, i6, this.f18197y, z5, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 e(u1.Q q5) {
        u1.g0 g0Var = this.f18182j;
        boolean q6 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q6 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, q5, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 f(int i5, u1.P p4) {
        boolean z4 = i5 == 3 && this.f18192t && this.f18196x == 0;
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(p4, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, i5, z4, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 g(u1.J j5) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, j5, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 h(int i5, u1.W w4, u1.W w5) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, w4, w5, i5, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 i(int i5) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, i5, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 j(y1 y1Var) {
        u1.g0 g0Var = this.f18182j;
        x1.c.i(g0Var.q() || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 k(boolean z4) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, z4, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 l(u1.g0 g0Var) {
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 m(t1 t1Var, int i5) {
        y1 y1Var = this.f18175c;
        u1.W w4 = y1Var.f18304a;
        y1 y1Var2 = new y1(new u1.W(w4.f15108a, i5, w4.f15110c, w4.f15111d, w4.f15112e, w4.f15113f, w4.f15114g, w4.f15115h, w4.f15116i), y1Var.f18305b, y1Var.f18306c, y1Var.f18307d, y1Var.f18308e, y1Var.f18309f, y1Var.f18310g, y1Var.f18311h, y1Var.f18312i, y1Var.f18313j);
        x1.c.i(t1Var.q() || y1Var2.f18304a.f15109b < t1Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var2, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, t1Var, 0, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 n(u1.g0 g0Var, y1 y1Var, int i5) {
        boolean z4;
        if (!g0Var.q() && y1Var.f18304a.f15109b >= g0Var.p()) {
            z4 = false;
            x1.c.i(z4);
            return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, i5, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
        }
        z4 = true;
        x1.c.i(z4);
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, i5, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    public final n1 o(u1.m0 m0Var) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, this.f18186n, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, m0Var);
    }

    public final n1 p(float f5) {
        u1.g0 g0Var = this.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = this.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        return new n1(this.f18173a, this.f18174b, y1Var, this.f18176d, this.f18177e, this.f18178f, this.f18179g, this.f18180h, this.f18181i, this.f18184l, g0Var, this.f18183k, this.f18185m, f5, this.f18187o, this.f18188p, this.f18189q, this.f18190r, this.f18191s, this.f18192t, this.f18193u, this.f18196x, this.f18197y, this.f18194v, this.f18195w, this.f18198z, this.f18168A, this.f18169B, this.f18170C, this.f18171D, this.f18172E);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z2.n1 q(u1.T r41, boolean r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.n1.q(u1.T, boolean, boolean):z2.n1");
    }

    public final u1.G s() {
        u1.g0 g0Var = this.f18182j;
        if (g0Var.q()) {
            return null;
        }
        return g0Var.n(this.f18175c.f18304a.f15109b, new u1.f0(), 0L).f15208c;
    }

    public final Bundle t(int i5) {
        long j5;
        long j6;
        int i6;
        Bundle bundle;
        int i7;
        u1.d0 d0Var;
        long j7;
        u1.G[] gArr;
        Bundle b5;
        Bundle bundle2 = new Bundle();
        u1.P p4 = this.f18173a;
        if (p4 != null) {
            bundle2.putBundle(f18153X, p4.b());
        }
        int i8 = this.f18174b;
        if (i8 != 0) {
            bundle2.putInt(f18155Z, i8);
        }
        y1 y1Var = this.f18175c;
        if (i5 < 3 || !y1Var.equals(y1.f18293l)) {
            bundle2.putBundle(f18154Y, y1Var.c(i5));
        }
        u1.W w4 = this.f18176d;
        if (i5 < 3 || !y1.f18292k.a(w4)) {
            bundle2.putBundle(f18156a0, w4.d(i5));
        }
        u1.W w5 = this.f18177e;
        if (i5 < 3 || !y1.f18292k.a(w5)) {
            bundle2.putBundle(f18157b0, w5.d(i5));
        }
        int i9 = this.f18178f;
        if (i9 != 0) {
            bundle2.putInt(f18158c0, i9);
        }
        u1.Q q5 = u1.Q.f15089d;
        u1.Q q6 = this.f18179g;
        if (!q6.equals(q5)) {
            Bundle bundle3 = new Bundle();
            bundle3.putFloat(u1.Q.f15090e, q6.f15092a);
            bundle3.putFloat(u1.Q.f15091f, q6.f15093b);
            bundle2.putBundle(f18138G, bundle3);
        }
        int i10 = this.f18180h;
        if (i10 != 0) {
            bundle2.putInt(H, i10);
        }
        boolean z4 = this.f18181i;
        if (z4) {
            bundle2.putBoolean(I, z4);
        }
        u1.c0 c0Var = u1.g0.f15224a;
        u1.g0 g0Var = this.f18182j;
        boolean z5 = false;
        long j8 = 0;
        if (g0Var.equals(c0Var)) {
            j5 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            int p5 = g0Var.p();
            u1.f0 f0Var = new u1.f0();
            int i11 = 0;
            while (true) {
                j6 = -9223372036854775807L;
                if (i11 >= p5) {
                    break;
                }
                u1.f0 n5 = g0Var.n(i11, f0Var, j8);
                n5.getClass();
                Bundle bundle4 = new Bundle();
                if (!u1.G.f14956g.equals(n5.f15208c)) {
                    bundle4.putBundle(u1.f0.f15199t, n5.f15208c.b(false));
                }
                long j9 = n5.f15210e;
                if (j9 != -9223372036854775807L) {
                    bundle4.putLong(u1.f0.f15200u, j9);
                }
                long j10 = n5.f15211f;
                if (j10 != -9223372036854775807L) {
                    bundle4.putLong(u1.f0.f15201v, j10);
                }
                long j11 = n5.f15212g;
                if (j11 != -9223372036854775807L) {
                    bundle4.putLong(u1.f0.f15202w, j11);
                }
                boolean z6 = n5.f15213h;
                if (z6) {
                    bundle4.putBoolean(u1.f0.f15203x, z6);
                }
                boolean z7 = n5.f15214i;
                if (z7) {
                    bundle4.putBoolean(u1.f0.f15204y, z7);
                }
                C1513A c1513a = n5.f15215j;
                if (c1513a != null) {
                    bundle4.putBundle(u1.f0.f15205z, c1513a.c());
                }
                boolean z8 = n5.f15216k;
                if (z8) {
                    bundle4.putBoolean(u1.f0.f15190A, z8);
                }
                long j12 = n5.f15217l;
                if (j12 != 0) {
                    bundle4.putLong(u1.f0.f15191B, j12);
                }
                long j13 = n5.f15218m;
                if (j13 != -9223372036854775807L) {
                    bundle4.putLong(u1.f0.f15192C, j13);
                }
                int i12 = n5.f15219n;
                if (i12 != 0) {
                    bundle4.putInt(u1.f0.f15193D, i12);
                }
                int i13 = n5.f15220o;
                if (i13 != 0) {
                    bundle4.putInt(u1.f0.f15194E, i13);
                }
                long j14 = n5.f15221p;
                if (j14 != 0) {
                    bundle4.putLong(u1.f0.f15195F, j14);
                }
                arrayList.add(bundle4);
                i11++;
                j8 = 0;
            }
            ArrayList arrayList2 = new ArrayList();
            int i14 = g0Var.i();
            u1.d0 d0Var2 = new u1.d0();
            int i15 = 0;
            while (i15 < i14) {
                u1.d0 g5 = g0Var.g(i15, d0Var2, z5);
                g5.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = g5.f15169c;
                if (i16 != 0) {
                    bundle5.putInt(u1.d0.f15162h, i16);
                }
                int i17 = i14;
                u1.d0 d0Var3 = d0Var2;
                long j15 = g5.f15170d;
                if (j15 != j6) {
                    bundle5.putLong(u1.d0.f15163i, j15);
                }
                long j16 = g5.f15171e;
                if (j16 != 0) {
                    bundle5.putLong(u1.d0.f15164j, j16);
                }
                boolean z9 = g5.f15172f;
                if (z9) {
                    bundle5.putBoolean(u1.d0.f15165k, z9);
                }
                if (g5.f15173g.equals(C1515b.f15146g)) {
                    bundle = bundle2;
                    i7 = i17;
                    d0Var = d0Var3;
                    j7 = -9223372036854775807L;
                } else {
                    C1515b c1515b = g5.f15173g;
                    c1515b.getClass();
                    Bundle bundle6 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    C1514a[] c1514aArr = c1515b.f15157f;
                    int length = c1514aArr.length;
                    i7 = i17;
                    int i18 = 0;
                    while (i18 < length) {
                        int i19 = length;
                        C1514a c1514a = c1514aArr[i18];
                        c1514a.getClass();
                        C1514a[] c1514aArr2 = c1514aArr;
                        Bundle bundle7 = new Bundle();
                        u1.d0 d0Var4 = d0Var3;
                        bundle7.putLong(C1514a.f15122j, c1514a.f15131a);
                        bundle7.putInt(C1514a.f15123k, c1514a.f15132b);
                        bundle7.putInt(C1514a.f15129q, c1514a.f15133c);
                        bundle7.putParcelableArrayList(C1514a.f15124l, new ArrayList<>(Arrays.asList(c1514a.f15134d)));
                        ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                        u1.G[] gArr2 = c1514a.f15135e;
                        int length2 = gArr2.length;
                        Bundle bundle8 = bundle2;
                        int i20 = 0;
                        while (i20 < length2) {
                            int i21 = length2;
                            u1.G g6 = gArr2[i20];
                            if (g6 == null) {
                                b5 = null;
                                gArr = gArr2;
                            } else {
                                gArr = gArr2;
                                b5 = g6.b(true);
                            }
                            arrayList4.add(b5);
                            i20++;
                            length2 = i21;
                            gArr2 = gArr;
                        }
                        bundle7.putParcelableArrayList(C1514a.f15130r, arrayList4);
                        bundle7.putIntArray(C1514a.f15125m, c1514a.f15136f);
                        bundle7.putLongArray(C1514a.f15126n, c1514a.f15137g);
                        bundle7.putLong(C1514a.f15127o, c1514a.f15138h);
                        bundle7.putBoolean(C1514a.f15128p, c1514a.f15139i);
                        arrayList3.add(bundle7);
                        i18++;
                        length = i19;
                        c1514aArr = c1514aArr2;
                        d0Var3 = d0Var4;
                        bundle2 = bundle8;
                    }
                    bundle = bundle2;
                    d0Var = d0Var3;
                    if (!arrayList3.isEmpty()) {
                        bundle6.putParcelableArrayList(C1515b.f15148i, arrayList3);
                    }
                    long j17 = c1515b.f15154c;
                    if (j17 != 0) {
                        bundle6.putLong(C1515b.f15149j, j17);
                    }
                    long j18 = c1515b.f15155d;
                    j7 = -9223372036854775807L;
                    if (j18 != -9223372036854775807L) {
                        bundle6.putLong(C1515b.f15150k, j18);
                    }
                    int i22 = c1515b.f15156e;
                    if (i22 != 0) {
                        bundle6.putInt(C1515b.f15151l, i22);
                    }
                    bundle5.putBundle(u1.d0.f15166l, bundle6);
                }
                arrayList2.add(bundle5);
                i15++;
                j6 = j7;
                i14 = i7;
                d0Var2 = d0Var;
                bundle2 = bundle;
                z5 = false;
            }
            Bundle bundle9 = bundle2;
            j5 = 0;
            int[] iArr = new int[p5];
            boolean z10 = true;
            if (p5 > 0) {
                i6 = 0;
                iArr[0] = g0Var.a(true);
            } else {
                i6 = 0;
            }
            int i23 = 1;
            while (i23 < p5) {
                iArr[i23] = g0Var.e(iArr[i23 - 1], i6, z10);
                i23++;
                z10 = true;
                i6 = 0;
            }
            Bundle bundle10 = new Bundle();
            bundle10.putBinder(u1.g0.f15225b, new BinderC1520g(arrayList));
            bundle10.putBinder(u1.g0.f15226c, new BinderC1520g(arrayList2));
            bundle10.putIntArray(u1.g0.f15227d, iArr);
            bundle2 = bundle9;
            bundle2.putBundle(f18139J, bundle10);
        }
        int i24 = this.f18183k;
        if (i24 != 0) {
            bundle2.putInt(f18166k0, i24);
        }
        u1.r0 r0Var = u1.r0.f15493e;
        u1.r0 r0Var2 = this.f18184l;
        if (!r0Var2.equals(r0Var)) {
            Bundle bundle11 = new Bundle();
            bundle11.putInt(u1.r0.f15494f, r0Var2.f15498a);
            bundle11.putInt(u1.r0.f15495g, r0Var2.f15499b);
            bundle11.putInt(u1.r0.f15496h, r0Var2.f15500c);
            bundle11.putFloat(u1.r0.f15497i, r0Var2.f15501d);
            bundle2.putBundle(f18140K, bundle11);
        }
        u1.J j19 = u1.J.f15004J;
        u1.J j20 = this.f18185m;
        if (!j20.equals(j19)) {
            bundle2.putBundle(f18141L, j20.c());
        }
        float f5 = this.f18186n;
        if (f5 != 1.0f) {
            bundle2.putFloat(f18142M, f5);
        }
        C1518e c1518e = C1518e.f15174g;
        C1518e c1518e2 = this.f18187o;
        if (!c1518e2.equals(c1518e)) {
            bundle2.putBundle(f18143N, c1518e2.c());
        }
        C1659c c1659c = C1659c.f16158c;
        C1659c c1659c2 = this.f18188p;
        if (!c1659c2.equals(c1659c)) {
            Bundle bundle12 = new Bundle();
            C0579H j21 = AbstractC0582K.j();
            int i25 = 0;
            while (true) {
                AbstractC0582K abstractC0582K = c1659c2.f16161a;
                if (i25 >= abstractC0582K.size()) {
                    break;
                }
                if (((C1658b) abstractC0582K.get(i25)).f16144d == null) {
                    j21.a((C1658b) abstractC0582K.get(i25));
                }
                i25++;
            }
            c3.f0 h5 = j21.h();
            ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(h5.f8861q);
            C0580I listIterator = h5.listIterator(0);
            while (listIterator.hasNext()) {
                C1658b c1658b = (C1658b) listIterator.next();
                Bundle b6 = c1658b.b();
                Bitmap bitmap = c1658b.f16144d;
                if (bitmap != null) {
                    b6.putParcelable(C1658b.f16136v, bitmap);
                }
                arrayList5.add(b6);
            }
            bundle12.putParcelableArrayList(C1659c.f16159d, arrayList5);
            bundle12.putLong(C1659c.f16160e, c1659c2.f16162b);
            bundle2.putBundle(f18159d0, bundle12);
        }
        C1524k c1524k = C1524k.f15261e;
        C1524k c1524k2 = this.f18189q;
        if (!c1524k2.equals(c1524k)) {
            Bundle bundle13 = new Bundle();
            int i26 = c1524k2.f15266a;
            if (i26 != 0) {
                bundle13.putInt(C1524k.f15262f, i26);
            }
            int i27 = c1524k2.f15267b;
            if (i27 != 0) {
                bundle13.putInt(C1524k.f15263g, i27);
            }
            int i28 = c1524k2.f15268c;
            if (i28 != 0) {
                bundle13.putInt(C1524k.f15264h, i28);
            }
            String str = c1524k2.f15269d;
            if (str != null) {
                bundle13.putString(C1524k.f15265i, str);
            }
            bundle2.putBundle(f18144O, bundle13);
        }
        int i29 = this.f18190r;
        if (i29 != 0) {
            bundle2.putInt(f18145P, i29);
        }
        boolean z11 = this.f18191s;
        if (z11) {
            bundle2.putBoolean(f18146Q, z11);
        }
        boolean z12 = this.f18192t;
        if (z12) {
            bundle2.putBoolean(f18147R, z12);
        }
        int i30 = this.f18193u;
        if (i30 != 1) {
            bundle2.putInt(f18148S, i30);
        }
        int i31 = this.f18196x;
        if (i31 != 0) {
            bundle2.putInt(f18149T, i31);
        }
        int i32 = this.f18197y;
        if (i32 != 1) {
            bundle2.putInt(f18150U, i32);
        }
        boolean z13 = this.f18194v;
        if (z13) {
            bundle2.putBoolean(f18151V, z13);
        }
        boolean z14 = this.f18195w;
        if (z14) {
            bundle2.putBoolean(f18152W, z14);
        }
        u1.J j22 = u1.J.f15004J;
        u1.J j23 = this.f18198z;
        if (!j23.equals(j22)) {
            bundle2.putBundle(f18160e0, j23.c());
        }
        long j24 = i5 < 6 ? j5 : 5000L;
        long j25 = this.f18168A;
        if (j25 != j24) {
            bundle2.putLong(f18161f0, j25);
        }
        long j26 = i5 < 6 ? j5 : 15000L;
        long j27 = this.f18169B;
        if (j27 != j26) {
            bundle2.putLong(f18162g0, j27);
        }
        long j28 = i5 < 6 ? j5 : 3000L;
        long j29 = this.f18170C;
        if (j29 != j28) {
            bundle2.putLong(f18163h0, j29);
        }
        u1.o0 o0Var = u1.o0.f15383b;
        u1.o0 o0Var2 = this.f18171D;
        if (!o0Var2.equals(o0Var)) {
            Bundle bundle14 = new Bundle();
            bundle14.putParcelableArrayList(u1.o0.f15384c, x1.c.w(o0Var2.f15385a, new C1528o(8)));
            bundle2.putBundle(f18165j0, bundle14);
        }
        u1.m0 m0Var = u1.m0.f15314C;
        u1.m0 m0Var2 = this.f18172E;
        if (!m0Var2.equals(m0Var)) {
            bundle2.putBundle(f18164i0, m0Var2.c());
        }
        return bundle2;
    }
}
