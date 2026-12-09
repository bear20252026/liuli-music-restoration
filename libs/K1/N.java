package K1;

import A1.InterfaceC0007h;
import B2.C0045i;
import D1.v0;
import G.C0182k;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import d2.C0645b;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import u1.C1529p;
import u1.C1530q;

/* loaded from: classes.dex */
public final class N implements InterfaceC0318y, Q1.q, N1.h, N1.l, V {

    /* renamed from: b0, reason: collision with root package name */
    public static final Map f4383b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final C1530q f4384c0;

    /* renamed from: E, reason: collision with root package name */
    public InterfaceC0317x f4389E;

    /* renamed from: F, reason: collision with root package name */
    public C0645b f4390F;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4392J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f4393K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f4394L;

    /* renamed from: M, reason: collision with root package name */
    public D2.a f4395M;

    /* renamed from: N, reason: collision with root package name */
    public Q1.C f4396N;

    /* renamed from: O, reason: collision with root package name */
    public long f4397O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f4398P;

    /* renamed from: R, reason: collision with root package name */
    public boolean f4400R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f4401S;

    /* renamed from: T, reason: collision with root package name */
    public int f4402T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f4403U;

    /* renamed from: V, reason: collision with root package name */
    public long f4404V;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4406X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4407Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f4408Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4409a0;

    /* renamed from: n, reason: collision with root package name */
    public final Uri f4410n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0007h f4411o;

    /* renamed from: p, reason: collision with root package name */
    public final G1.p f4412p;

    /* renamed from: q, reason: collision with root package name */
    public final C0045i f4413q;

    /* renamed from: r, reason: collision with root package name */
    public final C0182k f4414r;

    /* renamed from: s, reason: collision with root package name */
    public final G1.l f4415s;

    /* renamed from: t, reason: collision with root package name */
    public final Q f4416t;

    /* renamed from: u, reason: collision with root package name */
    public final N1.e f4417u;

    /* renamed from: v, reason: collision with root package name */
    public final String f4418v;

    /* renamed from: w, reason: collision with root package name */
    public final long f4419w;

    /* renamed from: x, reason: collision with root package name */
    public final long f4420x;

    /* renamed from: z, reason: collision with root package name */
    public final B2.C f4422z;

    /* renamed from: y, reason: collision with root package name */
    public final N1.n f4421y = new N1.n("ProgressiveMediaPeriod");

    /* renamed from: A, reason: collision with root package name */
    public final B2.e0 f4385A = new Object();

    /* renamed from: B, reason: collision with root package name */
    public final I f4386B = new I(this, 1);

    /* renamed from: C, reason: collision with root package name */
    public final I f4387C = new I(this, 2);

    /* renamed from: D, reason: collision with root package name */
    public final Handler f4388D = x1.y.l(null);
    public M[] H = new M[0];

    /* renamed from: G, reason: collision with root package name */
    public W[] f4391G = new W[0];

    /* renamed from: W, reason: collision with root package name */
    public long f4405W = -9223372036854775807L;

    /* renamed from: Q, reason: collision with root package name */
    public int f4399Q = 1;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f4383b0 = Collections.unmodifiableMap(hashMap);
        C1529p c1529p = new C1529p();
        c1529p.f15394a = "icy";
        c1529p.f15406m = u1.M.i("application/x-icy");
        f4384c0 = c1529p.a();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [B2.e0, java.lang.Object] */
    public N(Uri uri, InterfaceC0007h interfaceC0007h, B2.C c5, G1.p pVar, G1.l lVar, C0045i c0045i, C0182k c0182k, Q q5, N1.e eVar, String str, int i5, long j5) {
        this.f4410n = uri;
        this.f4411o = interfaceC0007h;
        this.f4412p = pVar;
        this.f4415s = lVar;
        this.f4413q = c0045i;
        this.f4414r = c0182k;
        this.f4416t = q5;
        this.f4417u = eVar;
        this.f4418v = str;
        this.f4419w = i5;
        this.f4422z = c5;
        this.f4420x = j5;
    }

    public final void A() {
        K k5 = new K(this, this.f4410n, this.f4411o, this.f4422z, this, this.f4385A);
        if (this.f4392J) {
            x1.c.i(u());
            long j5 = this.f4397O;
            if (j5 != -9223372036854775807L && this.f4405W > j5) {
                this.f4408Z = true;
                this.f4405W = -9223372036854775807L;
                return;
            }
            Q1.C c5 = this.f4396N;
            c5.getClass();
            long j6 = c5.j(this.f4405W).f6519a.f6523b;
            long j7 = this.f4405W;
            k5.f4371f.f6637a = j6;
            k5.f4374i = j7;
            k5.f4373h = true;
            k5.f4377l = false;
            for (W w4 : this.f4391G) {
                w4.f4473t = this.f4405W;
            }
            this.f4405W = -9223372036854775807L;
        }
        this.f4407Y = s();
        int U4 = this.f4413q.U(this.f4399Q);
        N1.n nVar = this.f4421y;
        nVar.getClass();
        Looper myLooper = Looper.myLooper();
        x1.c.j(myLooper);
        nVar.f5959c = null;
        N1.j jVar = new N1.j(nVar, myLooper, k5, this, U4, SystemClock.elapsedRealtime());
        x1.c.i(nVar.f5958b == null);
        nVar.f5958b = jVar;
        jVar.f5949q = null;
        nVar.f5957a.execute(jVar);
        r rVar = new r(k5.f4375j);
        long j8 = k5.f4374i;
        long j9 = this.f4397O;
        C0182k c0182k = this.f4414r;
        c0182k.getClass();
        c0182k.s(rVar, new C0316w(-1, null, x1.y.Q(j8), x1.y.Q(j9)));
    }

    public final boolean B() {
        return this.f4401S || u();
    }

    @Override // Q1.q
    public final void K(Q1.C c5) {
        this.f4388D.post(new D1.A(this, 6, c5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Type inference failed for: r5v0, types: [K1.r, java.lang.Object] */
    @Override // N1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final N1.i a(N1.k r18, java.io.IOException r19, int r20) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.N.a(N1.k, java.io.IOException, int):N1.i");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [K1.r, java.lang.Object] */
    @Override // N1.h
    public final void b(N1.k kVar, boolean z4) {
        K k5 = (K) kVar;
        Uri uri = k5.f4367b.f25p;
        ?? obj = new Object();
        this.f4413q.getClass();
        long j5 = k5.f4374i;
        long j6 = this.f4397O;
        C0182k c0182k = this.f4414r;
        c0182k.getClass();
        c0182k.p(obj, new C0316w(-1, null, x1.y.Q(j5), x1.y.Q(j6)));
        if (z4) {
            return;
        }
        for (W w4 : this.f4391G) {
            w4.m(false);
        }
        if (this.f4402T > 0) {
            InterfaceC0317x interfaceC0317x = this.f4389E;
            interfaceC0317x.getClass();
            interfaceC0317x.b(this);
        }
    }

    @Override // K1.Y
    public final boolean c() {
        boolean z4;
        if (this.f4421y.a()) {
            B2.e0 e0Var = this.f4385A;
            synchronized (e0Var) {
                z4 = e0Var.f579a;
            }
            if (z4) {
                return true;
            }
        }
        return false;
    }

    @Override // K1.InterfaceC0318y
    public final void d(InterfaceC0317x interfaceC0317x, long j5) {
        this.f4389E = interfaceC0317x;
        this.f4385A.e();
        A();
    }

    @Override // K1.InterfaceC0318y
    public final long e(M1.r[] rVarArr, boolean[] zArr, X[] xArr, boolean[] zArr2, long j5) {
        boolean[] zArr3;
        M1.r rVar;
        r();
        D2.a aVar = this.f4395M;
        h0 h0Var = (h0) aVar.f1760o;
        int i5 = this.f4402T;
        int i6 = 0;
        while (true) {
            int length = rVarArr.length;
            zArr3 = (boolean[]) aVar.f1762q;
            if (i6 >= length) {
                break;
            }
            X x4 = xArr[i6];
            if (x4 != null && (rVarArr[i6] == null || !zArr[i6])) {
                int i7 = ((L) x4).f4379n;
                x1.c.i(zArr3[i7]);
                this.f4402T--;
                zArr3[i7] = false;
                xArr[i6] = null;
            }
            i6++;
        }
        boolean z4 = !this.f4400R ? j5 == 0 || this.f4394L : i5 != 0;
        for (int i8 = 0; i8 < rVarArr.length; i8++) {
            if (xArr[i8] == null && (rVar = rVarArr[i8]) != null) {
                x1.c.i(rVar.length() == 1);
                x1.c.i(rVar.d(0) == 0);
                int indexOf = h0Var.f4563b.indexOf(rVar.g());
                if (indexOf < 0) {
                    indexOf = -1;
                }
                x1.c.i(!zArr3[indexOf]);
                this.f4402T++;
                zArr3[indexOf] = true;
                xArr[i8] = new L(this, indexOf);
                zArr2[i8] = true;
                if (!z4) {
                    W w4 = this.f4391G[indexOf];
                    z4 = (w4.f4470q + w4.f4472s == 0 || w4.n(j5, true)) ? false : true;
                }
            }
        }
        if (this.f4402T == 0) {
            this.f4406X = false;
            this.f4401S = false;
            N1.n nVar = this.f4421y;
            if (nVar.a()) {
                for (W w5 : this.f4391G) {
                    w5.f();
                }
                N1.j jVar = nVar.f5958b;
                x1.c.j(jVar);
                jVar.a(false);
            } else {
                this.f4408Z = false;
                for (W w6 : this.f4391G) {
                    w6.m(false);
                }
            }
        } else if (z4) {
            j5 = n(j5);
            for (int i9 = 0; i9 < xArr.length; i9++) {
                if (xArr[i9] != null) {
                    zArr2[i9] = true;
                }
            }
        }
        this.f4400R = true;
        return j5;
    }

    @Override // K1.Y
    public final long f() {
        return l();
    }

    @Override // K1.InterfaceC0318y
    public final long g() {
        if (!this.f4401S) {
            return -9223372036854775807L;
        }
        if (!this.f4408Z && s() <= this.f4407Y) {
            return -9223372036854775807L;
        }
        this.f4401S = false;
        return this.f4404V;
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        if (this.f4408Z) {
            return false;
        }
        N1.n nVar = this.f4421y;
        if (nVar.f5959c != null || this.f4406X) {
            return false;
        }
        if (this.f4392J && this.f4402T == 0) {
            return false;
        }
        boolean e5 = this.f4385A.e();
        if (nVar.a()) {
            return e5;
        }
        A();
        return true;
    }

    @Override // K1.InterfaceC0318y
    public final h0 i() {
        r();
        return (h0) this.f4395M.f1760o;
    }

    @Override // K1.InterfaceC0318y
    public final long j(long j5, v0 v0Var) {
        r();
        if (!this.f4396N.g()) {
            return 0L;
        }
        Q1.B j6 = this.f4396N.j(j5);
        long j7 = j6.f6519a.f6522a;
        long j8 = j6.f6520b.f6522a;
        long j9 = v0Var.f1739a;
        long j10 = v0Var.f1740b;
        if (j9 == 0 && j10 == 0) {
            return j5;
        }
        int i5 = x1.y.f16720a;
        long j11 = j5 - j9;
        if (((j9 ^ j5) & (j5 ^ j11)) < 0) {
            j11 = Long.MIN_VALUE;
        }
        long j12 = j5 + j10;
        if (((j10 ^ j12) & (j5 ^ j12)) < 0) {
            j12 = Long.MAX_VALUE;
        }
        boolean z4 = false;
        boolean z5 = j11 <= j7 && j7 <= j12;
        if (j11 <= j8 && j8 <= j12) {
            z4 = true;
        }
        if (z5 && z4) {
            if (Math.abs(j7 - j5) <= Math.abs(j8 - j5)) {
                return j7;
            }
        } else {
            if (z5) {
                return j7;
            }
            if (!z4) {
                return j11;
            }
        }
        return j8;
    }

    @Override // Q1.q
    public final void k() {
        this.I = true;
        this.f4388D.post(this.f4386B);
    }

    @Override // K1.Y
    public final long l() {
        long j5;
        boolean z4;
        long j6;
        r();
        if (this.f4408Z || this.f4402T == 0) {
            return Long.MIN_VALUE;
        }
        if (u()) {
            return this.f4405W;
        }
        if (this.f4393K) {
            int length = this.f4391G.length;
            j5 = Long.MAX_VALUE;
            for (int i5 = 0; i5 < length; i5++) {
                D2.a aVar = this.f4395M;
                if (((boolean[]) aVar.f1761p)[i5] && ((boolean[]) aVar.f1762q)[i5]) {
                    W w4 = this.f4391G[i5];
                    synchronized (w4) {
                        z4 = w4.f4476w;
                    }
                    if (z4) {
                        continue;
                    } else {
                        W w5 = this.f4391G[i5];
                        synchronized (w5) {
                            j6 = w5.f4475v;
                        }
                        j5 = Math.min(j5, j6);
                    }
                }
            }
        } else {
            j5 = Long.MAX_VALUE;
        }
        if (j5 == Long.MAX_VALUE) {
            j5 = t(false);
        }
        return j5 == Long.MIN_VALUE ? this.f4404V : j5;
    }

    @Override // K1.InterfaceC0318y
    public final void m() {
        int U4 = this.f4413q.U(this.f4399Q);
        N1.n nVar = this.f4421y;
        IOException iOException = nVar.f5959c;
        if (iOException != null) {
            throw iOException;
        }
        N1.j jVar = nVar.f5958b;
        if (jVar != null) {
            if (U4 == Integer.MIN_VALUE) {
                U4 = jVar.f5946n;
            }
            IOException iOException2 = jVar.f5949q;
            if (iOException2 != null && jVar.f5950r > U4) {
                throw iOException2;
            }
        }
        if (this.f4408Z && !this.f4392J) {
            throw u1.N.a(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // K1.InterfaceC0318y
    public final long n(long j5) {
        int i5;
        boolean z4;
        r();
        boolean[] zArr = (boolean[]) this.f4395M.f1761p;
        if (!this.f4396N.g()) {
            j5 = 0;
        }
        this.f4401S = false;
        this.f4404V = j5;
        if (u()) {
            this.f4405W = j5;
            return j5;
        }
        if (this.f4399Q != 7 && (this.f4408Z || this.f4421y.a())) {
            int length = this.f4391G.length;
            while (true) {
                z4 = true;
                if (i5 >= length) {
                    break;
                }
                W w4 = this.f4391G[i5];
                if (this.f4394L) {
                    int i6 = w4.f4470q;
                    synchronized (w4) {
                        synchronized (w4) {
                            w4.f4472s = 0;
                            T t4 = w4.f4454a;
                            t4.f4447e = t4.f4446d;
                        }
                    }
                    int i7 = w4.f4470q;
                    if (i6 >= i7 && i6 <= w4.f4469p + i7) {
                        w4.f4473t = Long.MIN_VALUE;
                        w4.f4472s = i6 - i7;
                    }
                    z4 = false;
                } else {
                    z4 = w4.n(j5, false);
                }
                i5 = (z4 || (!zArr[i5] && this.f4393K)) ? i5 + 1 : 0;
            }
            z4 = false;
            if (z4) {
                return j5;
            }
        }
        this.f4406X = false;
        this.f4405W = j5;
        this.f4408Z = false;
        if (this.f4421y.a()) {
            for (W w5 : this.f4391G) {
                w5.f();
            }
            N1.j jVar = this.f4421y.f5958b;
            x1.c.j(jVar);
            jVar.a(false);
        } else {
            this.f4421y.f5959c = null;
            for (W w6 : this.f4391G) {
                w6.m(false);
            }
        }
        return j5;
    }

    @Override // K1.InterfaceC0318y
    public final void o(long j5) {
        long j6;
        int i5;
        if (this.f4394L) {
            return;
        }
        r();
        if (u()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f4395M.f1762q;
        int length = this.f4391G.length;
        for (int i6 = 0; i6 < length; i6++) {
            W w4 = this.f4391G[i6];
            boolean z4 = zArr[i6];
            T t4 = w4.f4454a;
            synchronized (w4) {
                try {
                    int i7 = w4.f4469p;
                    j6 = -1;
                    if (i7 != 0) {
                        long[] jArr = w4.f4467n;
                        int i8 = w4.f4471r;
                        if (j5 >= jArr[i8]) {
                            int g5 = w4.g(i8, (!z4 || (i5 = w4.f4472s) == i7) ? i7 : i5 + 1, j5, false);
                            if (g5 != -1) {
                                j6 = w4.e(g5);
                            }
                        }
                    }
                } finally {
                }
            }
            t4.a(j6);
        }
    }

    @Override // K1.Y
    public final void p(long j5) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [K1.r, java.lang.Object] */
    @Override // N1.h
    public final void q(N1.k kVar) {
        Q1.C c5;
        K k5 = (K) kVar;
        if (this.f4397O == -9223372036854775807L && (c5 = this.f4396N) != null) {
            boolean g5 = c5.g();
            long t4 = t(true);
            long j5 = t4 == Long.MIN_VALUE ? 0L : t4 + 10000;
            this.f4397O = j5;
            this.f4416t.u(j5, g5, this.f4398P);
        }
        Uri uri = k5.f4367b.f25p;
        ?? obj = new Object();
        this.f4413q.getClass();
        long j6 = k5.f4374i;
        long j7 = this.f4397O;
        C0182k c0182k = this.f4414r;
        c0182k.getClass();
        c0182k.q(obj, new C0316w(-1, null, x1.y.Q(j6), x1.y.Q(j7)));
        this.f4408Z = true;
        InterfaceC0317x interfaceC0317x = this.f4389E;
        interfaceC0317x.getClass();
        interfaceC0317x.b(this);
    }

    public final void r() {
        x1.c.i(this.f4392J);
        this.f4395M.getClass();
        this.f4396N.getClass();
    }

    public final int s() {
        int i5 = 0;
        for (W w4 : this.f4391G) {
            i5 += w4.f4470q + w4.f4469p;
        }
        return i5;
    }

    public final long t(boolean z4) {
        long j5;
        long j6 = Long.MIN_VALUE;
        for (int i5 = 0; i5 < this.f4391G.length; i5++) {
            if (!z4) {
                D2.a aVar = this.f4395M;
                aVar.getClass();
                if (!((boolean[]) aVar.f1762q)[i5]) {
                    continue;
                }
            }
            W w4 = this.f4391G[i5];
            synchronized (w4) {
                j5 = w4.f4475v;
            }
            j6 = Math.max(j6, j5);
        }
        return j6;
    }

    public final boolean u() {
        return this.f4405W != -9223372036854775807L;
    }

    public final void v() {
        long j5;
        C1530q c1530q;
        int i5;
        C1530q c1530q2;
        if (this.f4409a0 || this.f4392J || !this.I || this.f4396N == null) {
            return;
        }
        for (W w4 : this.f4391G) {
            synchronized (w4) {
                c1530q2 = w4.f4478y ? null : w4.f4479z;
            }
            if (c1530q2 == null) {
                return;
            }
        }
        this.f4385A.d();
        int length = this.f4391G.length;
        u1.h0[] h0VarArr = new u1.h0[length];
        boolean[] zArr = new boolean[length];
        int i6 = 0;
        while (true) {
            j5 = this.f4420x;
            if (i6 >= length) {
                break;
            }
            W w5 = this.f4391G[i6];
            synchronized (w5) {
                c1530q = w5.f4478y ? null : w5.f4479z;
            }
            c1530q.getClass();
            String str = c1530q.f15478n;
            boolean equals = "audio".equals(u1.M.d(str));
            boolean z4 = equals || u1.M.h(str);
            zArr[i6] = z4;
            this.f4393K |= z4;
            this.f4394L = j5 != -9223372036854775807L && length == 1 && u1.M.f(str);
            C0645b c0645b = this.f4390F;
            if (c0645b != null) {
                if (equals || this.H[i6].f4382b) {
                    u1.L l5 = c1530q.f15475k;
                    u1.L l6 = l5 == null ? new u1.L(c0645b) : l5.a(c0645b);
                    C1529p a5 = c1530q.a();
                    a5.f15403j = l6;
                    c1530q = new C1530q(a5);
                }
                if (equals && c1530q.f15471g == -1 && c1530q.f15472h == -1 && (i5 = c0645b.f9166n) != -1) {
                    C1529p a6 = c1530q.a();
                    a6.f15400g = i5;
                    c1530q = new C1530q(a6);
                }
            }
            int e5 = this.f4412p.e(c1530q);
            C1529p a7 = c1530q.a();
            a7.f15393J = e5;
            h0VarArr[i6] = new u1.h0(Integer.toString(i6), a7.a());
            i6++;
        }
        this.f4395M = new D2.a(new h0(h0VarArr), zArr);
        if (this.f4394L && this.f4397O == -9223372036854775807L) {
            this.f4397O = j5;
            this.f4396N = new J(this, this.f4396N);
        }
        this.f4416t.u(this.f4397O, this.f4396N.g(), this.f4398P);
        this.f4392J = true;
        InterfaceC0317x interfaceC0317x = this.f4389E;
        interfaceC0317x.getClass();
        interfaceC0317x.a(this);
    }

    public final void w(int i5) {
        r();
        D2.a aVar = this.f4395M;
        boolean[] zArr = (boolean[]) aVar.f1763r;
        if (zArr[i5]) {
            return;
        }
        C1530q c1530q = ((h0) aVar.f1760o).a(i5).f15238d[0];
        int e5 = u1.M.e(c1530q.f15478n);
        long j5 = this.f4404V;
        C0182k c0182k = this.f4414r;
        c0182k.getClass();
        c0182k.i(new C0316w(e5, c1530q, x1.y.Q(j5), -9223372036854775807L));
        zArr[i5] = true;
    }

    public final void x(int i5) {
        r();
        boolean[] zArr = (boolean[]) this.f4395M.f1761p;
        if (this.f4406X && zArr[i5] && !this.f4391G[i5].j(false)) {
            this.f4405W = 0L;
            this.f4406X = false;
            this.f4401S = true;
            this.f4404V = 0L;
            this.f4407Y = 0;
            for (W w4 : this.f4391G) {
                w4.m(false);
            }
            InterfaceC0317x interfaceC0317x = this.f4389E;
            interfaceC0317x.getClass();
            interfaceC0317x.b(this);
        }
    }

    public final Q1.I y(M m2) {
        int length = this.f4391G.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (m2.equals(this.H[i5])) {
                return this.f4391G[i5];
            }
        }
        if (this.I) {
            x1.c.x("ProgressiveMediaPeriod", "Extractor added new track (id=" + m2.f4381a + ") after finishing tracks.");
            return new Q1.m();
        }
        G1.p pVar = this.f4412p;
        pVar.getClass();
        G1.l lVar = this.f4415s;
        lVar.getClass();
        W w4 = new W(this.f4417u, pVar, lVar);
        w4.f4459f = this;
        int i6 = length + 1;
        M[] mArr = (M[]) Arrays.copyOf(this.H, i6);
        mArr[length] = m2;
        int i7 = x1.y.f16720a;
        this.H = mArr;
        W[] wArr = (W[]) Arrays.copyOf(this.f4391G, i6);
        wArr[length] = w4;
        this.f4391G = wArr;
        return w4;
    }

    @Override // Q1.q
    public final Q1.I z(int i5, int i6) {
        return y(new M(i5, false));
    }
}
