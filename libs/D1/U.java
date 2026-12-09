package D1;

import A1.C0011l;
import K1.InterfaceC0317x;
import K1.InterfaceC0318y;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import c3.AbstractC0576E;
import c3.AbstractC0582K;
import c3.C0580I;
import f1.AbstractC0703a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import u1.C1513A;
import u1.C1530q;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class U implements Handler.Callback, InterfaceC0317x, M1.u, l0, InterfaceC0126k, o0 {

    /* renamed from: f0, reason: collision with root package name */
    public static final long f1425f0 = x1.y.Q(10000);

    /* renamed from: A, reason: collision with root package name */
    public final C0127l f1426A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f1427B;

    /* renamed from: C, reason: collision with root package name */
    public final x1.t f1428C;

    /* renamed from: D, reason: collision with root package name */
    public final C0138x f1429D;

    /* renamed from: E, reason: collision with root package name */
    public final c0 f1430E;

    /* renamed from: F, reason: collision with root package name */
    public final m0 f1431F;

    /* renamed from: G, reason: collision with root package name */
    public final C0123h f1432G;
    public final E1.l H;
    public v0 I;

    /* renamed from: J, reason: collision with root package name */
    public n0 f1433J;

    /* renamed from: K, reason: collision with root package name */
    public Q f1434K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f1435L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f1436M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f1437N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f1438O;

    /* renamed from: P, reason: collision with root package name */
    public long f1439P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f1440Q;

    /* renamed from: R, reason: collision with root package name */
    public int f1441R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f1442S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f1443T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f1444U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f1445V;

    /* renamed from: W, reason: collision with root package name */
    public int f1446W;

    /* renamed from: X, reason: collision with root package name */
    public T f1447X;

    /* renamed from: Y, reason: collision with root package name */
    public long f1448Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f1449Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f1450a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f1451b0;

    /* renamed from: c0, reason: collision with root package name */
    public C0128m f1452c0;

    /* renamed from: d0, reason: collision with root package name */
    public long f1453d0;

    /* renamed from: e0, reason: collision with root package name */
    public r f1454e0;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC0120e[] f1455n;

    /* renamed from: o, reason: collision with root package name */
    public final Set f1456o;

    /* renamed from: p, reason: collision with root package name */
    public final AbstractC0120e[] f1457p;

    /* renamed from: q, reason: collision with root package name */
    public final M1.t f1458q;

    /* renamed from: r, reason: collision with root package name */
    public final M1.v f1459r;

    /* renamed from: s, reason: collision with root package name */
    public final C0125j f1460s;

    /* renamed from: t, reason: collision with root package name */
    public final N1.d f1461t;

    /* renamed from: u, reason: collision with root package name */
    public final x1.v f1462u;

    /* renamed from: v, reason: collision with root package name */
    public final HandlerThread f1463v;

    /* renamed from: w, reason: collision with root package name */
    public final Looper f1464w;

    /* renamed from: x, reason: collision with root package name */
    public final u1.f0 f1465x;

    /* renamed from: y, reason: collision with root package name */
    public final u1.d0 f1466y;

    /* renamed from: z, reason: collision with root package name */
    public final long f1467z;

    public U(AbstractC0120e[] abstractC0120eArr, M1.t tVar, M1.v vVar, C0125j c0125j, N1.d dVar, int i5, boolean z4, E1.f fVar, v0 v0Var, C0123h c0123h, boolean z5, Looper looper, x1.t tVar2, C0138x c0138x, E1.l lVar) {
        r rVar = r.f1713a;
        this.f1429D = c0138x;
        this.f1455n = abstractC0120eArr;
        this.f1458q = tVar;
        this.f1459r = vVar;
        this.f1460s = c0125j;
        this.f1461t = dVar;
        this.f1441R = i5;
        this.f1442S = z4;
        this.I = v0Var;
        this.f1432G = c0123h;
        this.f1436M = z5;
        this.f1428C = tVar2;
        this.H = lVar;
        this.f1454e0 = rVar;
        this.f1453d0 = -9223372036854775807L;
        this.f1439P = -9223372036854775807L;
        this.f1467z = c0125j.f1613g;
        u1.c0 c0Var = u1.g0.f15224a;
        n0 h5 = n0.h(vVar);
        this.f1433J = h5;
        this.f1434K = new Q(h5);
        this.f1457p = new AbstractC0120e[abstractC0120eArr.length];
        M1.p pVar = (M1.p) tVar;
        pVar.getClass();
        for (int i6 = 0; i6 < abstractC0120eArr.length; i6++) {
            AbstractC0120e abstractC0120e = abstractC0120eArr[i6];
            abstractC0120e.f1544r = i6;
            abstractC0120e.f1545s = lVar;
            abstractC0120e.f1546t = tVar2;
            AbstractC0120e[] abstractC0120eArr2 = this.f1457p;
            abstractC0120e.getClass();
            abstractC0120eArr2[i6] = abstractC0120e;
            AbstractC0120e abstractC0120e2 = this.f1457p[i6];
            synchronized (abstractC0120e2.f1540n) {
                abstractC0120e2.f1539D = pVar;
            }
        }
        this.f1426A = new C0127l(this, tVar2);
        this.f1427B = new ArrayList();
        this.f1456o = Collections.newSetFromMap(new IdentityHashMap());
        this.f1465x = new u1.f0();
        this.f1466y = new u1.d0();
        tVar.f5410a = this;
        tVar.f5411b = dVar;
        this.f1451b0 = true;
        x1.v a5 = tVar2.a(looper, null);
        this.f1430E = new c0(fVar, a5, new G(3, this));
        this.f1431F = new m0(this, fVar, a5, lVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f1463v = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f1464w = looper2;
        this.f1462u = tVar2.a(looper2, this);
    }

    public static Pair F(u1.g0 g0Var, T t4, boolean z4, int i5, boolean z5, u1.f0 f0Var, u1.d0 d0Var) {
        Pair j5;
        int G4;
        u1.g0 g0Var2 = t4.f1422a;
        if (g0Var.q()) {
            return null;
        }
        u1.g0 g0Var3 = g0Var2.q() ? g0Var : g0Var2;
        try {
            j5 = g0Var3.j(f0Var, d0Var, t4.f1423b, t4.f1424c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (g0Var.equals(g0Var3)) {
            return j5;
        }
        if (g0Var.b(j5.first) != -1) {
            return (g0Var3.h(j5.first, d0Var).f15172f && g0Var3.n(d0Var.f15169c, f0Var, 0L).f15219n == g0Var3.b(j5.first)) ? g0Var.j(f0Var, d0Var, g0Var.h(j5.first, d0Var).f15169c, t4.f1424c) : j5;
        }
        if (z4 && (G4 = G(f0Var, d0Var, i5, z5, j5.first, g0Var3, g0Var)) != -1) {
            return g0Var.j(f0Var, d0Var, G4, -9223372036854775807L);
        }
        return null;
    }

    public static int G(u1.f0 f0Var, u1.d0 d0Var, int i5, boolean z4, Object obj, u1.g0 g0Var, u1.g0 g0Var2) {
        Object obj2 = g0Var.n(g0Var.h(obj, d0Var).f15169c, f0Var, 0L).f15206a;
        for (int i6 = 0; i6 < g0Var2.p(); i6++) {
            if (g0Var2.n(i6, f0Var, 0L).f15206a.equals(obj2)) {
                return i6;
            }
        }
        int b5 = g0Var.b(obj);
        int i7 = g0Var.i();
        int i8 = b5;
        int i9 = -1;
        for (int i10 = 0; i10 < i7 && i9 == -1; i10++) {
            i8 = g0Var.d(i8, d0Var, f0Var, i5, z4);
            if (i8 == -1) {
                break;
            }
            i9 = g0Var2.b(g0Var.m(i8));
        }
        if (i9 == -1) {
            return -1;
        }
        return g0Var2.g(i9, d0Var, false).f15169c;
    }

    public static void M(AbstractC0120e abstractC0120e, long j5) {
        abstractC0120e.f1536A = true;
        if (abstractC0120e instanceof L1.e) {
            L1.e eVar = (L1.e) abstractC0120e;
            x1.c.i(eVar.f1536A);
            eVar.f4893X = j5;
        }
    }

    public static boolean q(AbstractC0120e abstractC0120e) {
        return abstractC0120e.f1547u != 0;
    }

    public final void A() {
        float f5 = this.f1426A.j().f15092a;
        c0 c0Var = this.f1430E;
        Z z4 = c0Var.f1521i;
        Z z5 = c0Var.f1522j;
        M1.v vVar = null;
        Z z6 = z4;
        boolean z7 = true;
        while (z6 != null && z6.f1480d) {
            M1.v h5 = z6.h(f5, this.f1433J.f1656a);
            M1.v vVar2 = z6 == this.f1430E.f1521i ? h5 : vVar;
            M1.v vVar3 = z6.f1490n;
            if (vVar3 != null) {
                int length = vVar3.f5414c.length;
                M1.r[] rVarArr = h5.f5414c;
                if (length == rVarArr.length) {
                    for (int i5 = 0; i5 < rVarArr.length; i5++) {
                        if (h5.a(vVar3, i5)) {
                        }
                    }
                    if (z6 == z5) {
                        z7 = false;
                    }
                    z6 = z6.f1488l;
                    vVar = vVar2;
                }
            }
            if (z7) {
                c0 c0Var2 = this.f1430E;
                Z z8 = c0Var2.f1521i;
                boolean l5 = c0Var2.l(z8);
                boolean[] zArr = new boolean[this.f1455n.length];
                vVar2.getClass();
                long a5 = z8.a(vVar2, this.f1433J.f1674s, l5, zArr);
                n0 n0Var = this.f1433J;
                boolean z9 = (n0Var.f1660e == 4 || a5 == n0Var.f1674s) ? false : true;
                n0 n0Var2 = this.f1433J;
                this.f1433J = o(n0Var2.f1657b, a5, n0Var2.f1658c, n0Var2.f1659d, z9, 5);
                if (z9) {
                    D(a5);
                }
                boolean[] zArr2 = new boolean[this.f1455n.length];
                int i6 = 0;
                while (true) {
                    AbstractC0120e[] abstractC0120eArr = this.f1455n;
                    if (i6 >= abstractC0120eArr.length) {
                        break;
                    }
                    AbstractC0120e abstractC0120e = abstractC0120eArr[i6];
                    boolean q5 = q(abstractC0120e);
                    zArr2[i6] = q5;
                    K1.X x4 = z8.f1479c[i6];
                    if (q5) {
                        if (x4 != abstractC0120e.f1548v) {
                            d(abstractC0120e);
                        } else if (zArr[i6]) {
                            long j5 = this.f1448Y;
                            abstractC0120e.f1536A = false;
                            abstractC0120e.f1551y = j5;
                            abstractC0120e.f1552z = j5;
                            abstractC0120e.t(j5, false);
                            i6++;
                        }
                    }
                    i6++;
                }
                f(zArr2, this.f1448Y);
            } else {
                this.f1430E.l(z6);
                if (z6.f1480d) {
                    z6.a(h5, Math.max(z6.f1482f.f1496b, this.f1448Y - z6.f1491o), false, new boolean[z6.f1485i.length]);
                }
            }
            k(true);
            if (this.f1433J.f1660e != 4) {
                s();
                f0();
                this.f1462u.e(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.U.B(boolean, boolean, boolean, boolean):void");
    }

    public final void C() {
        Z z4 = this.f1430E.f1521i;
        this.f1437N = z4 != null && z4.f1482f.f1502h && this.f1436M;
    }

    public final void D(long j5) {
        Z z4 = this.f1430E.f1521i;
        long j6 = j5 + (z4 == null ? 1000000000000L : z4.f1491o);
        this.f1448Y = j6;
        this.f1426A.f1624n.a(j6);
        for (AbstractC0120e abstractC0120e : this.f1455n) {
            if (q(abstractC0120e)) {
                long j7 = this.f1448Y;
                abstractC0120e.f1536A = false;
                abstractC0120e.f1551y = j7;
                abstractC0120e.f1552z = j7;
                abstractC0120e.t(j7, false);
            }
        }
        for (Z z5 = r0.f1521i; z5 != null; z5 = z5.f1488l) {
            for (M1.r rVar : z5.f1490n.f5414c) {
                if (rVar != null) {
                    rVar.j();
                }
            }
        }
    }

    public final void E(u1.g0 g0Var, u1.g0 g0Var2) {
        if (g0Var.q() && g0Var2.q()) {
            return;
        }
        ArrayList arrayList = this.f1427B;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            AbstractC0703a.p(arrayList.get(size));
            throw null;
        }
    }

    public final void H(long j5) {
        this.f1462u.f16715a.sendEmptyMessageAtTime(2, j5 + ((this.f1433J.f1660e != 3 || X()) ? f1425f0 : 1000L));
    }

    public final void I(boolean z4) {
        K1.A a5 = this.f1430E.f1521i.f1482f.f1495a;
        long K4 = K(a5, this.f1433J.f1674s, true, false);
        if (K4 != this.f1433J.f1674s) {
            n0 n0Var = this.f1433J;
            this.f1433J = o(a5, K4, n0Var.f1658c, n0Var.f1659d, z4, 5);
        }
    }

    public final void J(T t4) {
        long j5;
        long j6;
        boolean z4;
        K1.A a5;
        long j7;
        long j8;
        long j9;
        n0 n0Var;
        int i5;
        this.f1434K.c(1);
        Pair F4 = F(this.f1433J.f1656a, t4, true, this.f1441R, this.f1442S, this.f1465x, this.f1466y);
        if (F4 == null) {
            Pair h5 = h(this.f1433J.f1656a);
            a5 = (K1.A) h5.first;
            long longValue = ((Long) h5.second).longValue();
            z4 = !this.f1433J.f1656a.q();
            j5 = longValue;
            j6 = -9223372036854775807L;
        } else {
            Object obj = F4.first;
            long longValue2 = ((Long) F4.second).longValue();
            long j10 = t4.f1424c == -9223372036854775807L ? -9223372036854775807L : longValue2;
            K1.A n5 = this.f1430E.n(this.f1433J.f1656a, obj, longValue2);
            if (n5.b()) {
                this.f1433J.f1656a.h(n5.f4332a, this.f1466y);
                j5 = this.f1466y.f(n5.f4333b) == n5.f4334c ? this.f1466y.f15173g.f15154c : 0L;
                j6 = j10;
                a5 = n5;
                z4 = true;
            } else {
                j5 = longValue2;
                j6 = j10;
                z4 = t4.f1424c == -9223372036854775807L;
                a5 = n5;
            }
        }
        try {
            if (this.f1433J.f1656a.q()) {
                this.f1447X = t4;
            } else {
                if (F4 != null) {
                    if (a5.equals(this.f1433J.f1657b)) {
                        Z z5 = this.f1430E.f1521i;
                        long j11 = (z5 == null || !z5.f1480d || j5 == 0) ? j5 : z5.f1477a.j(j5, this.I);
                        if (x1.y.Q(j11) == x1.y.Q(this.f1433J.f1674s) && ((i5 = (n0Var = this.f1433J).f1660e) == 2 || i5 == 3)) {
                            long j12 = n0Var.f1674s;
                            this.f1433J = o(a5, j12, j6, j12, z4, 2);
                            return;
                        }
                        j8 = j11;
                    } else {
                        j8 = j5;
                    }
                    boolean z6 = this.f1433J.f1660e == 4;
                    c0 c0Var = this.f1430E;
                    long K4 = K(a5, j8, c0Var.f1521i != c0Var.f1522j, z6);
                    z4 |= j5 != K4;
                    try {
                        n0 n0Var2 = this.f1433J;
                        u1.g0 g0Var = n0Var2.f1656a;
                        g0(g0Var, a5, g0Var, n0Var2.f1657b, j6, true);
                        j9 = K4;
                        this.f1433J = o(a5, j9, j6, j9, z4, 2);
                    } catch (Throwable th) {
                        th = th;
                        j7 = K4;
                        this.f1433J = o(a5, j7, j6, j7, z4, 2);
                        throw th;
                    }
                }
                if (this.f1433J.f1660e != 1) {
                    W(4);
                }
                B(false, true, false, true);
            }
            j9 = j5;
            this.f1433J = o(a5, j9, j6, j9, z4, 2);
        } catch (Throwable th2) {
            th = th2;
            j7 = j5;
        }
    }

    public final long K(K1.A a5, long j5, boolean z4, boolean z5) {
        b0();
        h0(false, true);
        if (z5 || this.f1433J.f1660e == 3) {
            W(2);
        }
        c0 c0Var = this.f1430E;
        Z z6 = c0Var.f1521i;
        Z z7 = z6;
        while (z7 != null && !a5.equals(z7.f1482f.f1495a)) {
            z7 = z7.f1488l;
        }
        if (z4 || z6 != z7 || (z7 != null && z7.f1491o + j5 < 0)) {
            AbstractC0120e[] abstractC0120eArr = this.f1455n;
            for (AbstractC0120e abstractC0120e : abstractC0120eArr) {
                d(abstractC0120e);
            }
            if (z7 != null) {
                while (c0Var.f1521i != z7) {
                    c0Var.a();
                }
                c0Var.l(z7);
                z7.f1491o = 1000000000000L;
                f(new boolean[abstractC0120eArr.length], c0Var.f1522j.e());
            }
        }
        if (z7 != null) {
            c0Var.l(z7);
            if (!z7.f1480d) {
                z7.f1482f = z7.f1482f.b(j5);
            } else if (z7.f1481e) {
                InterfaceC0318y interfaceC0318y = z7.f1477a;
                j5 = interfaceC0318y.n(j5);
                interfaceC0318y.o(j5 - this.f1467z);
            }
            D(j5);
            s();
        } else {
            c0Var.b();
            D(j5);
        }
        k(false);
        this.f1462u.e(2);
        return j5;
    }

    public final void L(q0 q0Var) {
        Looper looper = q0Var.f1709f;
        if (looper.getThread().isAlive()) {
            this.f1428C.a(looper, null).c(new A(this, 1, q0Var));
        } else {
            x1.c.x("TAG", "Trying to send message on a dead thread.");
            q0Var.b(false);
        }
    }

    public final void N(boolean z4, AtomicBoolean atomicBoolean) {
        if (this.f1443T != z4) {
            this.f1443T = z4;
            if (!z4) {
                for (AbstractC0120e abstractC0120e : this.f1455n) {
                    if (!q(abstractC0120e) && this.f1456o.remove(abstractC0120e)) {
                        abstractC0120e.C();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void O(O o5) {
        this.f1434K.c(1);
        int i5 = o5.f1405c;
        K1.Z z4 = o5.f1404b;
        List list = o5.f1403a;
        if (i5 != -1) {
            this.f1447X = new T(new s0(list, z4), o5.f1405c, o5.f1406d);
        }
        m0 m0Var = this.f1431F;
        ArrayList arrayList = m0Var.f1642b;
        m0Var.g(0, arrayList.size());
        l(m0Var.a(arrayList.size(), list, z4), false);
    }

    public final void P(boolean z4) {
        this.f1436M = z4;
        C();
        if (this.f1437N) {
            c0 c0Var = this.f1430E;
            if (c0Var.f1522j != c0Var.f1521i) {
                I(true);
                k(false);
            }
        }
    }

    public final void Q(boolean z4, int i5, boolean z5, int i6) {
        this.f1434K.c(z5 ? 1 : 0);
        this.f1433J = this.f1433J.c(i6, i5, z4);
        h0(false, false);
        for (Z z6 = this.f1430E.f1521i; z6 != null; z6 = z6.f1488l) {
            for (M1.r rVar : z6.f1490n.f5414c) {
                if (rVar != null) {
                    rVar.a(z4);
                }
            }
        }
        if (!X()) {
            b0();
            f0();
            return;
        }
        int i7 = this.f1433J.f1660e;
        x1.v vVar = this.f1462u;
        if (i7 != 3) {
            if (i7 == 2) {
                vVar.e(2);
            }
        } else {
            C0127l c0127l = this.f1426A;
            c0127l.f1629s = true;
            c0127l.f1624n.b();
            Z();
            vVar.e(2);
        }
    }

    public final void R(u1.Q q5) {
        this.f1462u.d(16);
        C0127l c0127l = this.f1426A;
        c0127l.d(q5);
        u1.Q j5 = c0127l.j();
        n(j5, j5.f15092a, true, true);
    }

    public final void S(r rVar) {
        this.f1454e0 = rVar;
        u1.g0 g0Var = this.f1433J.f1656a;
        c0 c0Var = this.f1430E;
        c0Var.getClass();
        rVar.getClass();
        if (c0Var.f1527o.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < c0Var.f1527o.size(); i5++) {
            ((Z) c0Var.f1527o.get(i5)).g();
        }
        c0Var.f1527o = arrayList;
    }

    public final void T(int i5) {
        this.f1441R = i5;
        u1.g0 g0Var = this.f1433J.f1656a;
        c0 c0Var = this.f1430E;
        c0Var.f1519g = i5;
        if (!c0Var.p(g0Var)) {
            I(true);
        }
        k(false);
    }

    public final void U(boolean z4) {
        this.f1442S = z4;
        u1.g0 g0Var = this.f1433J.f1656a;
        c0 c0Var = this.f1430E;
        c0Var.f1520h = z4;
        if (!c0Var.p(g0Var)) {
            I(true);
        }
        k(false);
    }

    public final void V(K1.Z z4) {
        this.f1434K.c(1);
        m0 m0Var = this.f1431F;
        int size = m0Var.f1642b.size();
        if (z4.f4481b.length != size) {
            z4 = new K1.Z(new Random(z4.f4480a.nextLong())).a(0, size);
        }
        m0Var.f1650j = z4;
        l(m0Var.b(), false);
    }

    public final void W(int i5) {
        n0 n0Var = this.f1433J;
        if (n0Var.f1660e != i5) {
            if (i5 != 2) {
                this.f1453d0 = -9223372036854775807L;
            }
            this.f1433J = n0Var.f(i5);
        }
    }

    public final boolean X() {
        n0 n0Var = this.f1433J;
        return n0Var.f1667l && n0Var.f1669n == 0;
    }

    public final boolean Y(u1.g0 g0Var, K1.A a5) {
        if (a5.b() || g0Var.q()) {
            return false;
        }
        int i5 = g0Var.h(a5.f4332a, this.f1466y).f15169c;
        u1.f0 f0Var = this.f1465x;
        g0Var.o(i5, f0Var);
        return f0Var.a() && f0Var.f15214i && f0Var.f15211f != -9223372036854775807L;
    }

    public final void Z() {
        Z z4 = this.f1430E.f1521i;
        if (z4 == null) {
            return;
        }
        M1.v vVar = z4.f1490n;
        int i5 = 0;
        while (true) {
            AbstractC0120e[] abstractC0120eArr = this.f1455n;
            if (i5 >= abstractC0120eArr.length) {
                return;
            }
            if (vVar.b(i5)) {
                AbstractC0120e abstractC0120e = abstractC0120eArr[i5];
                int i6 = abstractC0120e.f1547u;
                if (i6 == 1) {
                    x1.c.i(i6 == 1);
                    abstractC0120e.f1547u = 2;
                    abstractC0120e.w();
                }
            }
            i5++;
        }
    }

    @Override // K1.InterfaceC0317x
    public final void a(InterfaceC0318y interfaceC0318y) {
        this.f1462u.a(8, interfaceC0318y).b();
    }

    public final void a0(boolean z4, boolean z5) {
        B(z4 || !this.f1443T, false, true, false);
        this.f1434K.c(z5 ? 1 : 0);
        C0125j c0125j = this.f1460s;
        if (c0125j.f1614h.remove(this.H) != null) {
            c0125j.d();
        }
        W(1);
    }

    @Override // K1.InterfaceC0317x
    public final void b(K1.Y y2) {
        this.f1462u.a(9, (InterfaceC0318y) y2).b();
    }

    public final void b0() {
        int i5;
        C0127l c0127l = this.f1426A;
        c0127l.f1629s = false;
        w0 w0Var = c0127l.f1624n;
        if (w0Var.f1744o) {
            w0Var.a(w0Var.l());
            w0Var.f1744o = false;
        }
        for (AbstractC0120e abstractC0120e : this.f1455n) {
            if (q(abstractC0120e) && (i5 = abstractC0120e.f1547u) == 2) {
                x1.c.i(i5 == 2);
                abstractC0120e.f1547u = 1;
                abstractC0120e.x();
            }
        }
    }

    public final void c(O o5, int i5) {
        this.f1434K.c(1);
        m0 m0Var = this.f1431F;
        if (i5 == -1) {
            i5 = m0Var.f1642b.size();
        }
        l(m0Var.a(i5, o5.f1403a, o5.f1404b), false);
    }

    public final void c0() {
        Z z4 = this.f1430E.f1523k;
        boolean z5 = this.f1440Q || (z4 != null && z4.f1477a.c());
        n0 n0Var = this.f1433J;
        if (z5 != n0Var.f1662g) {
            this.f1433J = new n0(n0Var.f1656a, n0Var.f1657b, n0Var.f1658c, n0Var.f1659d, n0Var.f1660e, n0Var.f1661f, z5, n0Var.f1663h, n0Var.f1664i, n0Var.f1665j, n0Var.f1666k, n0Var.f1667l, n0Var.f1668m, n0Var.f1669n, n0Var.f1670o, n0Var.f1672q, n0Var.f1673r, n0Var.f1674s, n0Var.f1675t, n0Var.f1671p);
        }
    }

    public final void d(AbstractC0120e abstractC0120e) {
        if (q(abstractC0120e)) {
            C0127l c0127l = this.f1426A;
            if (abstractC0120e == c0127l.f1626p) {
                c0127l.f1627q = null;
                c0127l.f1626p = null;
                c0127l.f1628r = true;
            }
            int i5 = abstractC0120e.f1547u;
            if (i5 == 2) {
                x1.c.i(i5 == 2);
                abstractC0120e.f1547u = 1;
                abstractC0120e.x();
            }
            x1.c.i(abstractC0120e.f1547u == 1);
            abstractC0120e.f1542p.o();
            abstractC0120e.f1547u = 0;
            abstractC0120e.f1548v = null;
            abstractC0120e.f1549w = null;
            abstractC0120e.f1536A = false;
            abstractC0120e.r();
            this.f1446W--;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002e. Please report as an issue. */
    public final void d0(M1.v vVar) {
        u1.g0 g0Var = this.f1433J.f1656a;
        M1.r[] rVarArr = vVar.f5414c;
        C0125j c0125j = this.f1460s;
        C0124i c0124i = (C0124i) c0125j.f1614h.get(this.H);
        c0124i.getClass();
        int i5 = c0125j.f1612f;
        if (i5 == -1) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                AbstractC0120e[] abstractC0120eArr = this.f1455n;
                int i8 = 13107200;
                if (i6 < abstractC0120eArr.length) {
                    if (rVarArr[i6] != null) {
                        switch (abstractC0120eArr[i6].f1541o) {
                            case -2:
                                i8 = 0;
                                i7 += i8;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i8 = 144310272;
                                i7 += i8;
                                break;
                            case 1:
                                i7 += i8;
                                break;
                            case 2:
                                i8 = 131072000;
                                i7 += i8;
                                break;
                            case 3:
                            case 4:
                            case AbstractC1557c.f15657f /* 5 */:
                            case AbstractC1557c.f15655d /* 6 */:
                                i8 = 131072;
                                i7 += i8;
                                break;
                        }
                    }
                    i6++;
                } else {
                    i5 = Math.max(13107200, i7);
                }
            }
        }
        c0124i.f1599b = i5;
        c0125j.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:306:0x05cd, code lost:
    
        if (r2 >= r6.b()) goto L321;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x035d A[EDGE_INSN: B:79:0x035d->B:80:0x035d BREAK  A[LOOP:0: B:39:0x02e1->B:50:0x035a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x039b  */
    /* JADX WARN: Type inference failed for: r0v65, types: [M1.v] */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [int] */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r4v84, types: [M1.r[]] */
    /* JADX WARN: Type inference failed for: r4v85, types: [M1.r] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [int] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 1904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.U.e():void");
    }

    public final void e0(int i5, int i6, List list) {
        this.f1434K.c(1);
        m0 m0Var = this.f1431F;
        m0Var.getClass();
        ArrayList arrayList = m0Var.f1642b;
        x1.c.d(i5 >= 0 && i5 <= i6 && i6 <= arrayList.size());
        x1.c.d(list.size() == i6 - i5);
        for (int i7 = i5; i7 < i6; i7++) {
            ((k0) arrayList.get(i7)).f1619a.s((u1.G) list.get(i7 - i5));
        }
        l(m0Var.b(), false);
    }

    public final void f(boolean[] zArr, long j5) {
        AbstractC0120e[] abstractC0120eArr;
        Set set;
        int i5;
        c0 c0Var;
        Z z4;
        M1.v vVar;
        Set set2;
        int i6;
        Y y2;
        c0 c0Var2 = this.f1430E;
        Z z5 = c0Var2.f1522j;
        M1.v vVar2 = z5.f1490n;
        int i7 = 0;
        while (true) {
            abstractC0120eArr = this.f1455n;
            int length = abstractC0120eArr.length;
            set = this.f1456o;
            if (i7 >= length) {
                break;
            }
            if (!vVar2.b(i7) && set.remove(abstractC0120eArr[i7])) {
                abstractC0120eArr[i7].C();
            }
            i7++;
        }
        int i8 = 0;
        while (i8 < abstractC0120eArr.length) {
            if (vVar2.b(i8)) {
                boolean z6 = zArr[i8];
                AbstractC0120e abstractC0120e = abstractC0120eArr[i8];
                if (!q(abstractC0120e)) {
                    Z z7 = c0Var2.f1522j;
                    boolean z8 = z7 == c0Var2.f1521i;
                    M1.v vVar3 = z7.f1490n;
                    u0 u0Var = vVar3.f5413b[i8];
                    M1.r rVar = vVar3.f5414c[i8];
                    if (rVar != null) {
                        c0Var = c0Var2;
                        i6 = rVar.length();
                    } else {
                        c0Var = c0Var2;
                        i6 = 0;
                    }
                    C1530q[] c1530qArr = new C1530q[i6];
                    vVar = vVar2;
                    for (int i9 = 0; i9 < i6; i9++) {
                        c1530qArr[i9] = rVar.b(i9);
                    }
                    boolean z9 = X() && this.f1433J.f1660e == 3;
                    boolean z10 = !z6 && z9;
                    this.f1446W++;
                    set.add(abstractC0120e);
                    K1.X x4 = z7.f1479c[i8];
                    z4 = z5;
                    boolean z11 = z9;
                    long j6 = z7.f1491o;
                    K1.A a5 = z7.f1482f.f1495a;
                    x1.c.i(abstractC0120e.f1547u == 0);
                    abstractC0120e.f1543q = u0Var;
                    abstractC0120e.f1547u = 1;
                    abstractC0120e.s(z10, z8);
                    boolean z12 = z8;
                    i5 = i8;
                    set2 = set;
                    abstractC0120e.B(c1530qArr, x4, j5, j6, a5);
                    abstractC0120e.f1536A = false;
                    abstractC0120e.f1551y = j5;
                    abstractC0120e.f1552z = j5;
                    abstractC0120e.t(j5, z10);
                    abstractC0120e.a(11, new N(this));
                    C0127l c0127l = this.f1426A;
                    c0127l.getClass();
                    Y i10 = abstractC0120e.i();
                    if (i10 != null && i10 != (y2 = c0127l.f1627q)) {
                        if (y2 != null) {
                            throw new C0128m(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
                        }
                        c0127l.f1627q = i10;
                        c0127l.f1626p = abstractC0120e;
                        ((F1.Y) i10).d(c0127l.f1624n.f1747r);
                    }
                    if (z11 && z12) {
                        x1.c.i(abstractC0120e.f1547u == 1);
                        abstractC0120e.f1547u = 2;
                        abstractC0120e.w();
                    }
                    i8 = i5 + 1;
                    set = set2;
                    c0Var2 = c0Var;
                    vVar2 = vVar;
                    z5 = z4;
                }
            }
            i5 = i8;
            c0Var = c0Var2;
            z4 = z5;
            vVar = vVar2;
            set2 = set;
            i8 = i5 + 1;
            set = set2;
            c0Var2 = c0Var;
            vVar2 = vVar;
            z5 = z4;
        }
        z5.f1483g = true;
    }

    public final void f0() {
        Z z4 = this.f1430E.f1521i;
        if (z4 == null) {
            return;
        }
        long g5 = z4.f1480d ? z4.f1477a.g() : -9223372036854775807L;
        if (g5 != -9223372036854775807L) {
            if (!z4.f()) {
                this.f1430E.l(z4);
                k(false);
                s();
            }
            D(g5);
            if (g5 != this.f1433J.f1674s) {
                n0 n0Var = this.f1433J;
                this.f1433J = o(n0Var.f1657b, g5, n0Var.f1658c, g5, true, 5);
            }
        } else {
            C0127l c0127l = this.f1426A;
            boolean z5 = z4 != this.f1430E.f1522j;
            AbstractC0120e abstractC0120e = c0127l.f1626p;
            w0 w0Var = c0127l.f1624n;
            if (abstractC0120e == null || abstractC0120e.o() || ((z5 && c0127l.f1626p.f1547u != 2) || (!c0127l.f1626p.q() && (z5 || c0127l.f1626p.n())))) {
                c0127l.f1628r = true;
                if (c0127l.f1629s) {
                    w0Var.b();
                }
            } else {
                Y y2 = c0127l.f1627q;
                y2.getClass();
                long l5 = y2.l();
                if (c0127l.f1628r) {
                    if (l5 >= w0Var.l()) {
                        c0127l.f1628r = false;
                        if (c0127l.f1629s) {
                            w0Var.b();
                        }
                    } else if (w0Var.f1744o) {
                        w0Var.a(w0Var.l());
                        w0Var.f1744o = false;
                    }
                }
                w0Var.a(l5);
                u1.Q j5 = y2.j();
                if (!j5.equals(w0Var.f1747r)) {
                    w0Var.d(j5);
                    ((U) c0127l.f1625o).f1462u.a(16, j5).b();
                }
            }
            long l6 = c0127l.l();
            this.f1448Y = l6;
            long j6 = l6 - z4.f1491o;
            long j7 = this.f1433J.f1674s;
            if (!this.f1427B.isEmpty() && !this.f1433J.f1657b.b()) {
                if (this.f1451b0) {
                    this.f1451b0 = false;
                }
                n0 n0Var2 = this.f1433J;
                n0Var2.f1656a.b(n0Var2.f1657b.f4332a);
                int min = Math.min(this.f1450a0, this.f1427B.size());
                if (min > 0) {
                    AbstractC0703a.p(this.f1427B.get(min - 1));
                }
                if (min < this.f1427B.size()) {
                    AbstractC0703a.p(this.f1427B.get(min));
                }
                this.f1450a0 = min;
            }
            if (this.f1426A.k()) {
                boolean z6 = !this.f1434K.f1413c;
                n0 n0Var3 = this.f1433J;
                this.f1433J = o(n0Var3.f1657b, j6, n0Var3.f1658c, j6, z6, 6);
            } else {
                n0 n0Var4 = this.f1433J;
                n0Var4.f1674s = j6;
                n0Var4.f1675t = SystemClock.elapsedRealtime();
            }
        }
        this.f1433J.f1672q = this.f1430E.f1523k.d();
        n0 n0Var5 = this.f1433J;
        long j8 = n0Var5.f1672q;
        Z z7 = this.f1430E.f1523k;
        n0Var5.f1673r = z7 == null ? 0L : Math.max(0L, j8 - (this.f1448Y - z7.f1491o));
        n0 n0Var6 = this.f1433J;
        if (n0Var6.f1667l && n0Var6.f1660e == 3 && Y(n0Var6.f1656a, n0Var6.f1657b)) {
            n0 n0Var7 = this.f1433J;
            float f5 = 1.0f;
            if (n0Var7.f1670o.f15092a == 1.0f) {
                C0123h c0123h = this.f1432G;
                long g6 = g(n0Var7.f1656a, n0Var7.f1657b.f4332a, n0Var7.f1674s);
                long j9 = this.f1433J.f1672q;
                Z z8 = this.f1430E.f1523k;
                long max = z8 == null ? 0L : Math.max(0L, j9 - (this.f1448Y - z8.f1491o));
                if (c0123h.f1582d != -9223372036854775807L) {
                    long j10 = g6 - max;
                    if (c0123h.f1592n == -9223372036854775807L) {
                        c0123h.f1592n = j10;
                        c0123h.f1593o = 0L;
                    } else {
                        float f6 = 1.0f - c0123h.f1581c;
                        c0123h.f1592n = Math.max(j10, (((float) j10) * f6) + (((float) r12) * r0));
                        c0123h.f1593o = (f6 * ((float) Math.abs(j10 - r12))) + (r0 * ((float) c0123h.f1593o));
                    }
                    if (c0123h.f1591m == -9223372036854775807L || SystemClock.elapsedRealtime() - c0123h.f1591m >= 1000) {
                        c0123h.f1591m = SystemClock.elapsedRealtime();
                        long j11 = (c0123h.f1593o * 3) + c0123h.f1592n;
                        if (c0123h.f1587i > j11) {
                            float F4 = (float) x1.y.F(1000L);
                            long[] jArr = {j11, c0123h.f1584f, c0123h.f1587i - (((c0123h.f1590l - 1.0f) * F4) + ((c0123h.f1588j - 1.0f) * F4))};
                            long j12 = jArr[0];
                            for (int i5 = 1; i5 < 3; i5++) {
                                long j13 = jArr[i5];
                                if (j13 > j12) {
                                    j12 = j13;
                                }
                            }
                            c0123h.f1587i = j12;
                        } else {
                            long j14 = x1.y.j(g6 - (Math.max(0.0f, c0123h.f1590l - 1.0f) / 1.0E-7f), c0123h.f1587i, j11);
                            c0123h.f1587i = j14;
                            long j15 = c0123h.f1586h;
                            if (j15 != -9223372036854775807L && j14 > j15) {
                                c0123h.f1587i = j15;
                            }
                        }
                        long j16 = g6 - c0123h.f1587i;
                        if (Math.abs(j16) < c0123h.f1579a) {
                            c0123h.f1590l = 1.0f;
                        } else {
                            c0123h.f1590l = x1.y.h((1.0E-7f * ((float) j16)) + 1.0f, c0123h.f1589k, c0123h.f1588j);
                        }
                        f5 = c0123h.f1590l;
                    } else {
                        f5 = c0123h.f1590l;
                    }
                }
                if (this.f1426A.j().f15092a != f5) {
                    u1.Q q5 = new u1.Q(f5, this.f1433J.f1670o.f15093b);
                    this.f1462u.d(16);
                    this.f1426A.d(q5);
                    n(this.f1433J.f1670o, this.f1426A.j().f15092a, false, false);
                }
            }
        }
    }

    public final long g(u1.g0 g0Var, Object obj, long j5) {
        u1.d0 d0Var = this.f1466y;
        int i5 = g0Var.h(obj, d0Var).f15169c;
        u1.f0 f0Var = this.f1465x;
        g0Var.o(i5, f0Var);
        if (f0Var.f15211f == -9223372036854775807L || !f0Var.a() || !f0Var.f15214i) {
            return -9223372036854775807L;
        }
        long j6 = f0Var.f15212g;
        return x1.y.F((j6 == -9223372036854775807L ? System.currentTimeMillis() : j6 + SystemClock.elapsedRealtime()) - f0Var.f15211f) - (j5 + d0Var.f15171e);
    }

    public final void g0(u1.g0 g0Var, K1.A a5, u1.g0 g0Var2, K1.A a6, long j5, boolean z4) {
        if (!Y(g0Var, a5)) {
            u1.Q q5 = a5.b() ? u1.Q.f15089d : this.f1433J.f1670o;
            C0127l c0127l = this.f1426A;
            if (c0127l.j().equals(q5)) {
                return;
            }
            this.f1462u.d(16);
            c0127l.d(q5);
            n(this.f1433J.f1670o, q5.f15092a, false, false);
            return;
        }
        Object obj = a5.f4332a;
        u1.d0 d0Var = this.f1466y;
        int i5 = g0Var.h(obj, d0Var).f15169c;
        u1.f0 f0Var = this.f1465x;
        g0Var.o(i5, f0Var);
        C1513A c1513a = f0Var.f15215j;
        C0123h c0123h = this.f1432G;
        c0123h.getClass();
        c0123h.f1582d = x1.y.F(c1513a.f14906a);
        c0123h.f1585g = x1.y.F(c1513a.f14907b);
        c0123h.f1586h = x1.y.F(c1513a.f14908c);
        float f5 = c1513a.f14909d;
        if (f5 == -3.4028235E38f) {
            f5 = 0.97f;
        }
        c0123h.f1589k = f5;
        float f6 = c1513a.f14910e;
        if (f6 == -3.4028235E38f) {
            f6 = 1.03f;
        }
        c0123h.f1588j = f6;
        if (f5 == 1.0f && f6 == 1.0f) {
            c0123h.f1582d = -9223372036854775807L;
        }
        c0123h.a();
        if (j5 != -9223372036854775807L) {
            c0123h.f1583e = g(g0Var, obj, j5);
            c0123h.a();
            return;
        }
        if (!x1.y.a(!g0Var2.q() ? g0Var2.n(g0Var2.h(a6.f4332a, d0Var).f15169c, f0Var, 0L).f15206a : null, f0Var.f15206a) || z4) {
            c0123h.f1583e = -9223372036854775807L;
            c0123h.a();
        }
    }

    public final Pair h(u1.g0 g0Var) {
        if (g0Var.q()) {
            return Pair.create(n0.f1655u, 0L);
        }
        Pair j5 = g0Var.j(this.f1465x, this.f1466y, g0Var.a(this.f1442S), -9223372036854775807L);
        K1.A n5 = this.f1430E.n(g0Var, j5.first, 0L);
        long longValue = ((Long) j5.second).longValue();
        if (n5.b()) {
            Object obj = n5.f4332a;
            u1.d0 d0Var = this.f1466y;
            g0Var.h(obj, d0Var);
            longValue = n5.f4334c == d0Var.f(n5.f4333b) ? d0Var.f15173g.f15154c : 0L;
        }
        return Pair.create(n5, Long.valueOf(longValue));
    }

    public final void h0(boolean z4, boolean z5) {
        long j5;
        this.f1438O = z4;
        if (!z4 || z5) {
            j5 = -9223372036854775807L;
        } else {
            this.f1428C.getClass();
            j5 = SystemClock.elapsedRealtime();
        }
        this.f1439P = j5;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i5;
        Z z4;
        int i6;
        Z z5;
        try {
            switch (message.what) {
                case 1:
                    boolean z6 = message.arg1 != 0;
                    int i7 = message.arg2;
                    Q(z6, i7 >> 4, true, i7 & 15);
                    break;
                case 2:
                    e();
                    break;
                case 3:
                    J((T) message.obj);
                    break;
                case 4:
                    R((u1.Q) message.obj);
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    this.I = (v0) message.obj;
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    a0(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    m((InterfaceC0318y) message.obj);
                    break;
                case AbstractC1557c.f15654c /* 9 */:
                    i((InterfaceC0318y) message.obj);
                    break;
                case AbstractC1557c.f15656e /* 10 */:
                    A();
                    break;
                case 11:
                    T(message.arg1);
                    break;
                case 12:
                    U(message.arg1 != 0);
                    break;
                case 13:
                    N(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    q0 q0Var = (q0) message.obj;
                    q0Var.getClass();
                    Looper looper = q0Var.f1709f;
                    Looper looper2 = this.f1464w;
                    x1.v vVar = this.f1462u;
                    if (looper != looper2) {
                        vVar.a(15, q0Var).b();
                        break;
                    } else {
                        synchronized (q0Var) {
                        }
                        try {
                            q0Var.f1704a.a(q0Var.f1707d, q0Var.f1708e);
                            q0Var.b(true);
                            int i8 = this.f1433J.f1660e;
                            if (i8 == 3 || i8 == 2) {
                                vVar.e(2);
                                break;
                            }
                        } catch (Throwable th) {
                            q0Var.b(true);
                            throw th;
                        }
                    }
                case 15:
                    L((q0) message.obj);
                    break;
                case 16:
                    u1.Q q5 = (u1.Q) message.obj;
                    n(q5, q5.f15092a, true, false);
                    break;
                case 17:
                    O((O) message.obj);
                    break;
                case 18:
                    c((O) message.obj, message.arg1);
                    break;
                case 19:
                    v((P) message.obj);
                    break;
                case 20:
                    z(message.arg1, message.arg2, (K1.Z) message.obj);
                    break;
                case 21:
                    V((K1.Z) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    P(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    A();
                    I(true);
                    break;
                case 26:
                    A();
                    I(true);
                    break;
                case 27:
                    e0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    S((r) message.obj);
                    break;
                case 29:
                    w();
                    break;
            }
        } catch (C0011l e5) {
            j(e5.f66n, e5);
        } catch (C0128m e6) {
            C0128m c0128m = e6;
            int i9 = c0128m.f1637w;
            c0 c0Var = this.f1430E;
            if (i9 == 1 && (z5 = c0Var.f1522j) != null) {
                c0128m = c0128m.c(z5.f1482f.f1495a);
            }
            if (c0128m.f1636C && (this.f1452c0 == null || (i6 = c0128m.f15086n) == 5004 || i6 == 5003)) {
                x1.c.y("ExoPlayerImplInternal", "Recoverable renderer error", c0128m);
                C0128m c0128m2 = this.f1452c0;
                if (c0128m2 != null) {
                    c0128m2.addSuppressed(c0128m);
                    c0128m = this.f1452c0;
                } else {
                    this.f1452c0 = c0128m;
                }
                x1.v vVar2 = this.f1462u;
                x1.u a5 = vVar2.a(25, c0128m);
                vVar2.getClass();
                Message message2 = a5.f16713a;
                message2.getClass();
                vVar2.f16715a.sendMessageAtFrontOfQueue(message2);
                a5.a();
            } else {
                C0128m c0128m3 = this.f1452c0;
                if (c0128m3 != null) {
                    c0128m3.addSuppressed(c0128m);
                    c0128m = this.f1452c0;
                }
                C0128m c0128m4 = c0128m;
                x1.c.o("ExoPlayerImplInternal", "Playback error", c0128m4);
                if (c0128m4.f1637w == 1 && c0Var.f1521i != c0Var.f1522j) {
                    while (true) {
                        z4 = c0Var.f1521i;
                        if (z4 == c0Var.f1522j) {
                            break;
                        }
                        c0Var.a();
                    }
                    z4.getClass();
                    t();
                    a0 a0Var = z4.f1482f;
                    K1.A a6 = a0Var.f1495a;
                    long j5 = a0Var.f1496b;
                    this.f1433J = o(a6, j5, a0Var.f1497c, j5, true, 0);
                }
                a0(true, false);
                this.f1433J = this.f1433J.d(c0128m4);
            }
        } catch (G1.h e7) {
            j(e7.f2752n, e7);
        } catch (RuntimeException e8) {
            C0128m c0128m5 = new C0128m(2, e8, ((e8 instanceof IllegalStateException) || (e8 instanceof IllegalArgumentException)) ? 1004 : 1000);
            x1.c.o("ExoPlayerImplInternal", "Playback error", c0128m5);
            a0(true, false);
            this.f1433J = this.f1433J.d(c0128m5);
        } catch (u1.N e9) {
            boolean z7 = e9.f15076n;
            int i10 = e9.f15077o;
            if (i10 == 1) {
                i5 = z7 ? 3001 : 3003;
            } else {
                if (i10 == 4) {
                    i5 = z7 ? 3002 : 3004;
                }
                j(r5, e9);
            }
            r5 = i5;
            j(r5, e9);
        } catch (IOException e10) {
            j(2000, e10);
        }
        t();
        return true;
    }

    public final void i(InterfaceC0318y interfaceC0318y) {
        Z z4 = this.f1430E.f1523k;
        if (z4 == null || z4.f1477a != interfaceC0318y) {
            return;
        }
        long j5 = this.f1448Y;
        if (z4 != null) {
            x1.c.i(z4.f1488l == null);
            if (z4.f1480d) {
                z4.f1477a.p(j5 - z4.f1491o);
            }
        }
        s();
    }

    public final void j(int i5, IOException iOException) {
        C0128m c0128m = new C0128m(0, iOException, i5);
        Z z4 = this.f1430E.f1521i;
        if (z4 != null) {
            c0128m = c0128m.c(z4.f1482f.f1495a);
        }
        x1.c.o("ExoPlayerImplInternal", "Playback error", c0128m);
        a0(false, false);
        this.f1433J = this.f1433J.d(c0128m);
    }

    public final void k(boolean z4) {
        Z z5 = this.f1430E.f1523k;
        K1.A a5 = z5 == null ? this.f1433J.f1657b : z5.f1482f.f1495a;
        boolean z6 = !this.f1433J.f1666k.equals(a5);
        if (z6) {
            this.f1433J = this.f1433J.a(a5);
        }
        n0 n0Var = this.f1433J;
        n0Var.f1672q = z5 == null ? n0Var.f1674s : z5.d();
        n0 n0Var2 = this.f1433J;
        long j5 = n0Var2.f1672q;
        Z z7 = this.f1430E.f1523k;
        n0Var2.f1673r = z7 != null ? Math.max(0L, j5 - (this.f1448Y - z7.f1491o)) : 0L;
        if ((z6 || z4) && z5 != null && z5.f1480d) {
            K1.A a6 = z5.f1482f.f1495a;
            d0(z5.f1490n);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0418, code lost:
    
        if (r1.h(r2, r39.f1466y).f15172f != false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x01e4, code lost:
    
        if (r5.e(r6, r8) != 2) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x01e6, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x01f5, code lost:
    
        if (r5.i(r3.f4333b) != false) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0408 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0228  */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r40v0, types: [java.lang.Object, u1.g0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [D1.c0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(u1.g0 r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.U.l(u1.g0, boolean):void");
    }

    public final void m(InterfaceC0318y interfaceC0318y) {
        c0 c0Var = this.f1430E;
        Z z4 = c0Var.f1523k;
        if (z4 == null || z4.f1477a != interfaceC0318y) {
            return;
        }
        float f5 = this.f1426A.j().f15092a;
        u1.g0 g0Var = this.f1433J.f1656a;
        z4.f1480d = true;
        z4.f1489m = z4.f1477a.i();
        M1.v h5 = z4.h(f5, g0Var);
        a0 a0Var = z4.f1482f;
        long j5 = a0Var.f1496b;
        long j6 = a0Var.f1499e;
        if (j6 != -9223372036854775807L && j5 >= j6) {
            j5 = Math.max(0L, j6 - 1);
        }
        long a5 = z4.a(h5, j5, false, new boolean[z4.f1485i.length]);
        long j7 = z4.f1491o;
        a0 a0Var2 = z4.f1482f;
        z4.f1491o = (a0Var2.f1496b - a5) + j7;
        z4.f1482f = a0Var2.b(a5);
        d0(z4.f1490n);
        if (z4 == c0Var.f1521i) {
            D(z4.f1482f.f1496b);
            f(new boolean[this.f1455n.length], c0Var.f1522j.e());
            n0 n0Var = this.f1433J;
            K1.A a6 = n0Var.f1657b;
            long j8 = z4.f1482f.f1496b;
            this.f1433J = o(a6, j8, n0Var.f1658c, j8, false, 5);
        }
        s();
    }

    public final void n(u1.Q q5, float f5, boolean z4, boolean z5) {
        int i5;
        if (z4) {
            if (z5) {
                this.f1434K.c(1);
            }
            this.f1433J = this.f1433J.e(q5);
        }
        float f6 = q5.f15092a;
        Z z6 = this.f1430E.f1521i;
        while (true) {
            i5 = 0;
            if (z6 == null) {
                break;
            }
            M1.r[] rVarArr = z6.f1490n.f5414c;
            int length = rVarArr.length;
            while (i5 < length) {
                M1.r rVar = rVarArr[i5];
                if (rVar != null) {
                    rVar.i(f6);
                }
                i5++;
            }
            z6 = z6.f1488l;
        }
        AbstractC0120e[] abstractC0120eArr = this.f1455n;
        int length2 = abstractC0120eArr.length;
        while (i5 < length2) {
            AbstractC0120e abstractC0120e = abstractC0120eArr[i5];
            if (abstractC0120e != null) {
                abstractC0120e.D(f5, q5.f15092a);
            }
            i5++;
        }
    }

    /* JADX WARN: Type inference failed for: r11v5, types: [c3.H, c3.E] */
    public final n0 o(K1.A a5, long j5, long j6, long j7, boolean z4, int i5) {
        K1.h0 h0Var;
        M1.v vVar;
        List list;
        c3.f0 f0Var;
        boolean z5;
        int i6;
        int i7;
        this.f1451b0 = (!this.f1451b0 && j5 == this.f1433J.f1674s && a5.equals(this.f1433J.f1657b)) ? false : true;
        C();
        n0 n0Var = this.f1433J;
        K1.h0 h0Var2 = n0Var.f1663h;
        M1.v vVar2 = n0Var.f1664i;
        List list2 = n0Var.f1665j;
        if (this.f1431F.f1651k) {
            Z z6 = this.f1430E.f1521i;
            K1.h0 h0Var3 = z6 == null ? K1.h0.f4560d : z6.f1489m;
            M1.v vVar3 = z6 == null ? this.f1459r : z6.f1490n;
            M1.r[] rVarArr = vVar3.f5414c;
            ?? abstractC0576E = new AbstractC0576E(4);
            int length = rVarArr.length;
            int i8 = 0;
            boolean z7 = false;
            while (i8 < length) {
                M1.r rVar = rVarArr[i8];
                if (rVar != null) {
                    u1.L l5 = rVar.b(0).f15475k;
                    if (l5 == null) {
                        abstractC0576E.a(new u1.L(new u1.K[0]));
                    } else {
                        abstractC0576E.a(l5);
                        i7 = 1;
                        z7 = true;
                        i8 += i7;
                    }
                }
                i7 = 1;
                i8 += i7;
            }
            if (z7) {
                f0Var = abstractC0576E.h();
            } else {
                C0580I c0580i = AbstractC0582K.f8806o;
                f0Var = c3.f0.f8859r;
            }
            if (z6 != null) {
                a0 a0Var = z6.f1482f;
                if (a0Var.f1497c != j6) {
                    z6.f1482f = a0Var.a(j6);
                }
            }
            Z z8 = this.f1430E.f1521i;
            if (z8 != null) {
                M1.v vVar4 = z8.f1490n;
                boolean z9 = false;
                int i9 = 0;
                while (true) {
                    AbstractC0120e[] abstractC0120eArr = this.f1455n;
                    if (i9 >= abstractC0120eArr.length) {
                        z5 = true;
                        break;
                    }
                    if (vVar4.b(i9)) {
                        i6 = 1;
                        if (abstractC0120eArr[i9].f1541o != 1) {
                            z5 = false;
                            break;
                        }
                        if (vVar4.f5413b[i9].f1734a != 0) {
                            z9 = true;
                        }
                    } else {
                        i6 = 1;
                    }
                    i9 += i6;
                }
                boolean z10 = z9 && z5;
                if (z10 != this.f1445V) {
                    this.f1445V = z10;
                    if (!z10 && this.f1433J.f1671p) {
                        this.f1462u.e(2);
                    }
                }
            }
            list = f0Var;
            h0Var = h0Var3;
            vVar = vVar3;
        } else if (a5.equals(n0Var.f1657b)) {
            h0Var = h0Var2;
            vVar = vVar2;
            list = list2;
        } else {
            h0Var = K1.h0.f4560d;
            vVar = this.f1459r;
            list = c3.f0.f8859r;
        }
        if (z4) {
            Q q5 = this.f1434K;
            if (!q5.f1413c || q5.f1414d == 5) {
                q5.f1412b = true;
                q5.f1413c = true;
                q5.f1414d = i5;
            } else {
                x1.c.d(i5 == 5);
            }
        }
        n0 n0Var2 = this.f1433J;
        long j8 = n0Var2.f1672q;
        Z z11 = this.f1430E.f1523k;
        return n0Var2.b(a5, j5, j6, j7, z11 == null ? 0L : Math.max(0L, j8 - (this.f1448Y - z11.f1491o)), h0Var, vVar, list);
    }

    public final boolean p() {
        Z z4 = this.f1430E.f1523k;
        if (z4 == null) {
            return false;
        }
        try {
            InterfaceC0318y interfaceC0318y = z4.f1477a;
            if (z4.f1480d) {
                for (K1.X x4 : z4.f1479c) {
                    if (x4 != null) {
                        x4.D();
                    }
                }
            } else {
                interfaceC0318y.m();
            }
            return (!z4.f1480d ? 0L : interfaceC0318y.f()) != Long.MIN_VALUE;
        } catch (IOException unused) {
            return false;
        }
    }

    public final boolean r() {
        Z z4 = this.f1430E.f1521i;
        long j5 = z4.f1482f.f1499e;
        return z4.f1480d && (j5 == -9223372036854775807L || this.f1433J.f1674s < j5 || !X());
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [D1.W, java.lang.Object] */
    public final void s() {
        boolean c5;
        if (p()) {
            Z z4 = this.f1430E.f1523k;
            long f5 = !z4.f1480d ? 0L : z4.f1477a.f();
            Z z5 = this.f1430E.f1523k;
            long max = z5 == null ? 0L : Math.max(0L, f5 - (this.f1448Y - z5.f1491o));
            if (z4 != this.f1430E.f1521i) {
                long j5 = z4.f1482f.f1496b;
            }
            long j6 = Y(this.f1433J.f1656a, z4.f1482f.f1495a) ? this.f1432G.f1587i : -9223372036854775807L;
            E1.l lVar = this.H;
            u1.g0 g0Var = this.f1433J.f1656a;
            K1.A a5 = z4.f1482f.f1495a;
            float f6 = this.f1426A.j().f15092a;
            boolean z6 = this.f1433J.f1667l;
            V v4 = new V(lVar, max, f6, this.f1438O, j6);
            c5 = this.f1460s.c(v4);
            Z z7 = this.f1430E.f1521i;
            if (!c5 && z7.f1480d && max < 500000 && this.f1467z > 0) {
                z7.f1477a.o(this.f1433J.f1674s);
                c5 = this.f1460s.c(v4);
            }
        } else {
            c5 = false;
        }
        this.f1440Q = c5;
        if (c5) {
            Z z8 = this.f1430E.f1523k;
            long j7 = this.f1448Y;
            float f7 = this.f1426A.j().f15092a;
            long j8 = this.f1439P;
            x1.c.i(z8.f1488l == null);
            long j9 = j7 - z8.f1491o;
            InterfaceC0318y interfaceC0318y = z8.f1477a;
            ?? obj = new Object();
            obj.f1472b = -3.4028235E38f;
            obj.f1473c = -9223372036854775807L;
            obj.f1471a = j9;
            x1.c.d(f7 > 0.0f || f7 == -3.4028235E38f);
            obj.f1472b = f7;
            x1.c.d(j8 >= 0 || j8 == -9223372036854775807L);
            obj.f1473c = j8;
            interfaceC0318y.h(new X(obj));
        }
        c0();
    }

    public final void t() {
        Q q5 = this.f1434K;
        n0 n0Var = this.f1433J;
        boolean z4 = q5.f1412b | (((n0) q5.f1415e) != n0Var);
        q5.f1412b = z4;
        q5.f1415e = n0Var;
        if (z4) {
            M m2 = this.f1429D.f1749o;
            m2.f1383h.c(new A(m2, 0, q5));
            this.f1434K = new Q(this.f1433J);
        }
    }

    public final void u() {
        l(this.f1431F.b(), true);
    }

    public final void v(P p4) {
        u1.g0 b5;
        this.f1434K.c(1);
        int i5 = p4.f1407a;
        m0 m0Var = this.f1431F;
        m0Var.getClass();
        ArrayList arrayList = m0Var.f1642b;
        int i6 = p4.f1408b;
        int i7 = p4.f1409c;
        x1.c.d(i5 >= 0 && i5 <= i6 && i6 <= arrayList.size() && i7 >= 0);
        m0Var.f1650j = p4.f1410d;
        if (i5 == i6 || i5 == i7) {
            b5 = m0Var.b();
        } else {
            int min = Math.min(i5, i7);
            int max = Math.max(((i6 - i5) + i7) - 1, i6 - 1);
            int i8 = ((k0) arrayList.get(min)).f1622d;
            x1.y.E(arrayList, i5, i6, i7);
            while (min <= max) {
                k0 k0Var = (k0) arrayList.get(min);
                k0Var.f1622d = i8;
                i8 += k0Var.f1619a.f4614o.f4593e.p();
                min++;
            }
            b5 = m0Var.b();
        }
        l(b5, false);
    }

    public final void w() {
        this.f1434K.c(1);
        int i5 = 0;
        B(false, false, false, true);
        C0125j c0125j = this.f1460s;
        c0125j.getClass();
        long id = Thread.currentThread().getId();
        long j5 = c0125j.f1615i;
        x1.c.h("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j5 == -1 || j5 == id);
        c0125j.f1615i = id;
        HashMap hashMap = c0125j.f1614h;
        E1.l lVar = this.H;
        if (!hashMap.containsKey(lVar)) {
            hashMap.put(lVar, new Object());
        }
        C0124i c0124i = (C0124i) hashMap.get(lVar);
        c0124i.getClass();
        int i6 = c0125j.f1612f;
        if (i6 == -1) {
            i6 = 13107200;
        }
        c0124i.f1599b = i6;
        c0124i.f1598a = false;
        W(this.f1433J.f1656a.q() ? 4 : 2);
        N1.g gVar = (N1.g) this.f1461t;
        gVar.getClass();
        m0 m0Var = this.f1431F;
        x1.c.i(!m0Var.f1651k);
        m0Var.f1652l = gVar;
        while (true) {
            ArrayList arrayList = m0Var.f1642b;
            if (i5 >= arrayList.size()) {
                m0Var.f1651k = true;
                this.f1462u.e(2);
                return;
            } else {
                k0 k0Var = (k0) arrayList.get(i5);
                m0Var.e(k0Var);
                m0Var.f1647g.add(k0Var);
                i5++;
            }
        }
    }

    public final void x() {
        try {
            B(true, false, true, false);
            y();
            C0125j c0125j = this.f1460s;
            if (c0125j.f1614h.remove(this.H) != null) {
                c0125j.d();
            }
            if (c0125j.f1614h.isEmpty()) {
                c0125j.f1615i = -1L;
            }
            W(1);
            HandlerThread handlerThread = this.f1463v;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.f1435L = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.f1463v;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.f1435L = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void y() {
        for (int i5 = 0; i5 < this.f1455n.length; i5++) {
            AbstractC0120e abstractC0120e = this.f1457p[i5];
            synchronized (abstractC0120e.f1540n) {
                abstractC0120e.f1539D = null;
            }
            AbstractC0120e abstractC0120e2 = this.f1455n[i5];
            x1.c.i(abstractC0120e2.f1547u == 0);
            abstractC0120e2.u();
        }
    }

    public final void z(int i5, int i6, K1.Z z4) {
        this.f1434K.c(1);
        m0 m0Var = this.f1431F;
        m0Var.getClass();
        x1.c.d(i5 >= 0 && i5 <= i6 && i6 <= m0Var.f1642b.size());
        m0Var.f1650j = z4;
        m0Var.g(i5, i6);
        l(m0Var.b(), false);
    }
}
