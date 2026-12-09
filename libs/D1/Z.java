package D1;

import B2.C0045i;
import K1.C0297c;
import K1.C0312s;
import K1.InterfaceC0318y;
import android.util.Pair;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0318y f1477a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1478b;

    /* renamed from: c, reason: collision with root package name */
    public final K1.X[] f1479c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1480d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1481e;

    /* renamed from: f, reason: collision with root package name */
    public a0 f1482f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1483g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f1484h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC0120e[] f1485i;

    /* renamed from: j, reason: collision with root package name */
    public final M1.t f1486j;

    /* renamed from: k, reason: collision with root package name */
    public final m0 f1487k;

    /* renamed from: l, reason: collision with root package name */
    public Z f1488l;

    /* renamed from: m, reason: collision with root package name */
    public K1.h0 f1489m;

    /* renamed from: n, reason: collision with root package name */
    public M1.v f1490n;

    /* renamed from: o, reason: collision with root package name */
    public long f1491o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [K1.c] */
    public Z(AbstractC0120e[] abstractC0120eArr, long j5, M1.t tVar, N1.e eVar, m0 m0Var, a0 a0Var, M1.v vVar) {
        this.f1485i = abstractC0120eArr;
        this.f1491o = j5;
        this.f1486j = tVar;
        this.f1487k = m0Var;
        K1.A a5 = a0Var.f1495a;
        this.f1478b = a5.f4332a;
        this.f1482f = a0Var;
        this.f1489m = K1.h0.f4560d;
        this.f1490n = vVar;
        this.f1479c = new K1.X[abstractC0120eArr.length];
        this.f1484h = new boolean[abstractC0120eArr.length];
        m0Var.getClass();
        int i5 = s0.f1719n;
        Pair pair = (Pair) a5.f4332a;
        Object obj = pair.first;
        K1.A a6 = a5.a(pair.second);
        k0 k0Var = (k0) m0Var.f1644d.get(obj);
        k0Var.getClass();
        m0Var.f1647g.add(k0Var);
        j0 j0Var = (j0) m0Var.f1646f.get(k0Var);
        if (j0Var != null) {
            j0Var.f1616a.e(j0Var.f1617b);
        }
        k0Var.f1621c.add(a6);
        C0312s b5 = k0Var.f1619a.b(a6, eVar, a0Var.f1496b);
        m0Var.f1643c.put(b5, k0Var);
        m0Var.c();
        long j6 = a0Var.f1498d;
        this.f1477a = j6 != -9223372036854775807L ? new C0297c(b5, true, 0L, j6) : b5;
    }

    public final long a(M1.v vVar, long j5, boolean z4, boolean[] zArr) {
        AbstractC0120e[] abstractC0120eArr;
        K1.X[] xArr;
        int i5 = 0;
        while (true) {
            boolean z5 = true;
            if (i5 >= vVar.f5412a) {
                break;
            }
            if (z4 || !vVar.a(this.f1490n, i5)) {
                z5 = false;
            }
            this.f1484h[i5] = z5;
            i5++;
        }
        int i6 = 0;
        while (true) {
            abstractC0120eArr = this.f1485i;
            int length = abstractC0120eArr.length;
            xArr = this.f1479c;
            if (i6 >= length) {
                break;
            }
            if (abstractC0120eArr[i6].f1541o == -2) {
                xArr[i6] = null;
            }
            i6++;
        }
        b();
        this.f1490n = vVar;
        c();
        long e5 = this.f1477a.e(vVar.f5414c, this.f1484h, this.f1479c, zArr, j5);
        for (int i7 = 0; i7 < abstractC0120eArr.length; i7++) {
            if (abstractC0120eArr[i7].f1541o == -2 && this.f1490n.b(i7)) {
                xArr[i7] = new C0045i(9);
            }
        }
        this.f1481e = false;
        for (int i8 = 0; i8 < xArr.length; i8++) {
            if (xArr[i8] != null) {
                x1.c.i(vVar.b(i8));
                if (abstractC0120eArr[i8].f1541o != -2) {
                    this.f1481e = true;
                }
            } else {
                x1.c.i(vVar.f5414c[i8] == null);
            }
        }
        return e5;
    }

    public final void b() {
        if (this.f1488l != null) {
            return;
        }
        int i5 = 0;
        while (true) {
            M1.v vVar = this.f1490n;
            if (i5 >= vVar.f5412a) {
                return;
            }
            boolean b5 = vVar.b(i5);
            M1.r rVar = this.f1490n.f5414c[i5];
            if (b5 && rVar != null) {
                rVar.e();
            }
            i5++;
        }
    }

    public final void c() {
        if (this.f1488l != null) {
            return;
        }
        int i5 = 0;
        while (true) {
            M1.v vVar = this.f1490n;
            if (i5 >= vVar.f5412a) {
                return;
            }
            boolean b5 = vVar.b(i5);
            M1.r rVar = this.f1490n.f5414c[i5];
            if (b5 && rVar != null) {
                rVar.c();
            }
            i5++;
        }
    }

    public final long d() {
        if (!this.f1480d) {
            return this.f1482f.f1496b;
        }
        long l5 = this.f1481e ? this.f1477a.l() : Long.MIN_VALUE;
        return l5 == Long.MIN_VALUE ? this.f1482f.f1499e : l5;
    }

    public final long e() {
        return this.f1482f.f1496b + this.f1491o;
    }

    public final boolean f() {
        return this.f1480d && (!this.f1481e || this.f1477a.l() == Long.MIN_VALUE);
    }

    public final void g() {
        b();
        InterfaceC0318y interfaceC0318y = this.f1477a;
        try {
            boolean z4 = interfaceC0318y instanceof C0297c;
            m0 m0Var = this.f1487k;
            if (z4) {
                m0Var.f(((C0297c) interfaceC0318y).f4502n);
            } else {
                m0Var.f(interfaceC0318y);
            }
        } catch (RuntimeException e5) {
            x1.c.o("MediaPeriodHolder", "Period release failed.", e5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x02bd, code lost:
    
        if (c3.AbstractC0572A.f8790a.c(r13.f5315o, r7.f5315o).c(r13.f5314n, r7.f5314n).e() > 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0415, code lost:
    
        if (r11 != 2) goto L213;
     */
    /* JADX WARN: Type inference failed for: r3v26, types: [c3.H, c3.E] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final M1.v h(float r30, u1.g0 r31) {
        /*
            Method dump skipped, instructions count: 1671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.Z.h(float, u1.g0):M1.v");
    }

    public final void i() {
        InterfaceC0318y interfaceC0318y = this.f1477a;
        if (interfaceC0318y instanceof C0297c) {
            long j5 = this.f1482f.f1498d;
            if (j5 == -9223372036854775807L) {
                j5 = Long.MIN_VALUE;
            }
            C0297c c0297c = (C0297c) interfaceC0318y;
            c0297c.f4506r = 0L;
            c0297c.f4507s = j5;
        }
    }
}
