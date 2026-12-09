package K1;

import G.C0182k;
import G.C0188q;
import android.util.SparseArray;
import java.io.EOFException;
import u1.C1526m;
import u1.C1529p;
import u1.C1530q;
import u1.InterfaceC1523j;

/* loaded from: classes.dex */
public final class W implements Q1.I {

    /* renamed from: B, reason: collision with root package name */
    public boolean f4453B;

    /* renamed from: a, reason: collision with root package name */
    public final T f4454a;

    /* renamed from: d, reason: collision with root package name */
    public final G1.p f4457d;

    /* renamed from: e, reason: collision with root package name */
    public final G1.l f4458e;

    /* renamed from: f, reason: collision with root package name */
    public V f4459f;

    /* renamed from: g, reason: collision with root package name */
    public C1530q f4460g;

    /* renamed from: h, reason: collision with root package name */
    public G1.i f4461h;

    /* renamed from: p, reason: collision with root package name */
    public int f4469p;

    /* renamed from: q, reason: collision with root package name */
    public int f4470q;

    /* renamed from: r, reason: collision with root package name */
    public int f4471r;

    /* renamed from: s, reason: collision with root package name */
    public int f4472s;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4476w;

    /* renamed from: z, reason: collision with root package name */
    public C1530q f4479z;

    /* renamed from: b, reason: collision with root package name */
    public final H1.g f4455b = new Object();

    /* renamed from: i, reason: collision with root package name */
    public int f4462i = 1000;

    /* renamed from: j, reason: collision with root package name */
    public long[] f4463j = new long[1000];

    /* renamed from: k, reason: collision with root package name */
    public long[] f4464k = new long[1000];

    /* renamed from: n, reason: collision with root package name */
    public long[] f4467n = new long[1000];

    /* renamed from: m, reason: collision with root package name */
    public int[] f4466m = new int[1000];

    /* renamed from: l, reason: collision with root package name */
    public int[] f4465l = new int[1000];

    /* renamed from: o, reason: collision with root package name */
    public Q1.H[] f4468o = new Q1.H[1000];

    /* renamed from: c, reason: collision with root package name */
    public final C0182k f4456c = new C0182k(new C0188q(10));

    /* renamed from: t, reason: collision with root package name */
    public long f4473t = Long.MIN_VALUE;

    /* renamed from: u, reason: collision with root package name */
    public long f4474u = Long.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    public long f4475v = Long.MIN_VALUE;

    /* renamed from: y, reason: collision with root package name */
    public boolean f4478y = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f4477x = true;

    /* renamed from: A, reason: collision with root package name */
    public boolean f4452A = true;

    /* JADX WARN: Type inference failed for: r1v1, types: [H1.g, java.lang.Object] */
    public W(N1.e eVar, G1.p pVar, G1.l lVar) {
        this.f4457d = pVar;
        this.f4458e = lVar;
        this.f4454a = new T(eVar);
    }

    @Override // Q1.I
    public final int a(InterfaceC1523j interfaceC1523j, int i5, boolean z4) {
        T t4 = this.f4454a;
        int b5 = t4.b(i5);
        S s5 = t4.f4448f;
        N1.a aVar = (N1.a) s5.f4441p;
        int n5 = interfaceC1523j.n(aVar.f5911a, ((int) (t4.f4449g - s5.f4439n)) + aVar.f5912b, b5);
        if (n5 == -1) {
            if (z4) {
                return -1;
            }
            throw new EOFException();
        }
        long j5 = t4.f4449g + n5;
        t4.f4449g = j5;
        S s6 = t4.f4448f;
        if (j5 != s6.f4440o) {
            return n5;
        }
        t4.f4448f = (S) s6.f4442q;
        return n5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
    
        if (((K1.U) r10.valueAt(r10.size() - 1)).f4450a.equals(r9.f4479z) == false) goto L43;
     */
    @Override // Q1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(long r10, int r12, int r13, int r14, Q1.H r15) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.W.b(long, int, int, int, Q1.H):void");
    }

    @Override // Q1.I
    public final void c(x1.r rVar, int i5, int i6) {
        while (true) {
            T t4 = this.f4454a;
            if (i5 <= 0) {
                t4.getClass();
                return;
            }
            int b5 = t4.b(i5);
            S s5 = t4.f4448f;
            N1.a aVar = (N1.a) s5.f4441p;
            rVar.e(aVar.f5911a, ((int) (t4.f4449g - s5.f4439n)) + aVar.f5912b, b5);
            i5 -= b5;
            long j5 = t4.f4449g + b5;
            t4.f4449g = j5;
            S s6 = t4.f4448f;
            if (j5 == s6.f4440o) {
                t4.f4448f = (S) s6.f4442q;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0109, code lost:
    
        if (r2 == 16) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    @Override // Q1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(u1.C1530q r7) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.W.d(u1.q):void");
    }

    public final long e(int i5) {
        this.f4474u = Math.max(this.f4474u, h(i5));
        this.f4469p -= i5;
        int i6 = this.f4470q + i5;
        this.f4470q = i6;
        int i7 = this.f4471r + i5;
        this.f4471r = i7;
        int i8 = this.f4462i;
        if (i7 >= i8) {
            this.f4471r = i7 - i8;
        }
        int i9 = this.f4472s - i5;
        this.f4472s = i9;
        int i10 = 0;
        if (i9 < 0) {
            this.f4472s = 0;
        }
        while (true) {
            C0182k c0182k = this.f4456c;
            SparseArray sparseArray = (SparseArray) c0182k.f2631p;
            if (i10 >= sparseArray.size() - 1) {
                break;
            }
            int i11 = i10 + 1;
            if (i6 < sparseArray.keyAt(i11)) {
                break;
            }
            ((x1.e) c0182k.f2632q).b(sparseArray.valueAt(i10));
            sparseArray.removeAt(i10);
            int i12 = c0182k.f2630o;
            if (i12 > 0) {
                c0182k.f2630o = i12 - 1;
            }
            i10 = i11;
        }
        if (this.f4469p != 0) {
            return this.f4464k[this.f4471r];
        }
        int i13 = this.f4471r;
        if (i13 == 0) {
            i13 = this.f4462i;
        }
        return this.f4464k[i13 - 1] + this.f4465l[r7];
    }

    public final void f() {
        long e5;
        T t4 = this.f4454a;
        synchronized (this) {
            int i5 = this.f4469p;
            e5 = i5 == 0 ? -1L : e(i5);
        }
        t4.a(e5);
    }

    public final int g(int i5, int i6, long j5, boolean z4) {
        int i7 = -1;
        for (int i8 = 0; i8 < i6; i8++) {
            long j6 = this.f4467n[i5];
            if (j6 > j5) {
                break;
            }
            if (!z4 || (this.f4466m[i5] & 1) != 0) {
                i7 = i8;
                if (j6 == j5) {
                    break;
                }
            }
            i5++;
            if (i5 == this.f4462i) {
                i5 = 0;
            }
        }
        return i7;
    }

    public final long h(int i5) {
        long j5 = Long.MIN_VALUE;
        if (i5 == 0) {
            return Long.MIN_VALUE;
        }
        int i6 = i(i5 - 1);
        for (int i7 = 0; i7 < i5; i7++) {
            j5 = Math.max(j5, this.f4467n[i6]);
            if ((this.f4466m[i6] & 1) != 0) {
                break;
            }
            i6--;
            if (i6 == -1) {
                i6 = this.f4462i - 1;
            }
        }
        return j5;
    }

    public final int i(int i5) {
        int i6 = this.f4471r + i5;
        int i7 = this.f4462i;
        return i6 < i7 ? i6 : i6 - i7;
    }

    public final synchronized boolean j(boolean z4) {
        C1530q c1530q;
        int i5 = this.f4472s;
        boolean z5 = false;
        if (i5 != this.f4469p) {
            if (((U) this.f4456c.k(this.f4470q + i5)).f4450a != this.f4460g) {
                return true;
            }
            return k(i(this.f4472s));
        }
        if (z4 || this.f4476w || ((c1530q = this.f4479z) != null && c1530q != this.f4460g)) {
            z5 = true;
        }
        return z5;
    }

    public final boolean k(int i5) {
        G1.i iVar = this.f4461h;
        return iVar == null || iVar.e() == 4 || ((this.f4466m[i5] & 1073741824) == 0 && this.f4461h.b());
    }

    public final void l(C1530q c1530q, E.v vVar) {
        C1530q c1530q2;
        C1530q c1530q3 = this.f4460g;
        boolean z4 = c1530q3 == null;
        C1526m c1526m = c1530q3 == null ? null : c1530q3.f15482r;
        this.f4460g = c1530q;
        C1526m c1526m2 = c1530q.f15482r;
        G1.p pVar = this.f4457d;
        if (pVar != null) {
            int e5 = pVar.e(c1530q);
            C1529p a5 = c1530q.a();
            a5.f15393J = e5;
            c1530q2 = a5.a();
        } else {
            c1530q2 = c1530q;
        }
        vVar.f1835p = c1530q2;
        vVar.f1834o = this.f4461h;
        if (pVar == null) {
            return;
        }
        if (z4 || !x1.y.a(c1526m, c1526m2)) {
            G1.i iVar = this.f4461h;
            G1.l lVar = this.f4458e;
            G1.i c5 = pVar.c(lVar, c1530q);
            this.f4461h = c5;
            vVar.f1834o = c5;
            if (iVar != null) {
                iVar.c(lVar);
            }
        }
    }

    public final void m(boolean z4) {
        SparseArray sparseArray;
        T t4 = this.f4454a;
        S s5 = t4.f4446d;
        if (((N1.a) s5.f4441p) != null) {
            N1.e eVar = t4.f4443a;
            synchronized (eVar) {
                S s6 = s5;
                while (s6 != null) {
                    try {
                        N1.a[] aVarArr = eVar.f5922f;
                        int i5 = eVar.f5921e;
                        eVar.f5921e = i5 + 1;
                        N1.a aVar = (N1.a) s6.f4441p;
                        aVar.getClass();
                        aVarArr[i5] = aVar;
                        eVar.f5920d--;
                        s6 = (S) s6.f4442q;
                        if (s6 == null || ((N1.a) s6.f4441p) == null) {
                            s6 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                eVar.notifyAll();
            }
            s5.f4441p = null;
            s5.f4442q = null;
        }
        S s7 = t4.f4446d;
        int i6 = t4.f4444b;
        int i7 = 0;
        x1.c.i(((N1.a) s7.f4441p) == null);
        s7.f4439n = 0L;
        s7.f4440o = i6;
        S s8 = t4.f4446d;
        t4.f4447e = s8;
        t4.f4448f = s8;
        t4.f4449g = 0L;
        t4.f4443a.b();
        this.f4469p = 0;
        this.f4470q = 0;
        this.f4471r = 0;
        this.f4472s = 0;
        this.f4477x = true;
        this.f4473t = Long.MIN_VALUE;
        this.f4474u = Long.MIN_VALUE;
        this.f4475v = Long.MIN_VALUE;
        this.f4476w = false;
        C0182k c0182k = this.f4456c;
        while (true) {
            sparseArray = (SparseArray) c0182k.f2631p;
            if (i7 >= sparseArray.size()) {
                break;
            }
            ((x1.e) c0182k.f2632q).b(sparseArray.valueAt(i7));
            i7++;
        }
        c0182k.f2630o = -1;
        sparseArray.clear();
        if (z4) {
            this.f4479z = null;
            this.f4478y = true;
            this.f4452A = true;
        }
    }

    public final synchronized boolean n(long j5, boolean z4) {
        int g5;
        synchronized (this) {
            this.f4472s = 0;
            T t4 = this.f4454a;
            t4.f4447e = t4.f4446d;
        }
        int i5 = i(0);
        int i6 = this.f4472s;
        int i7 = this.f4469p;
        if ((i6 != i7) && j5 >= this.f4467n[i5] && (j5 <= this.f4475v || z4)) {
            if (this.f4452A) {
                int i8 = i7 - i6;
                g5 = 0;
                while (true) {
                    if (g5 >= i8) {
                        if (!z4) {
                            i8 = -1;
                        }
                        g5 = i8;
                    } else {
                        if (this.f4467n[i5] >= j5) {
                            break;
                        }
                        i5++;
                        if (i5 == this.f4462i) {
                            i5 = 0;
                        }
                        g5++;
                    }
                }
            } else {
                g5 = g(i5, i7 - i6, j5, true);
            }
            if (g5 == -1) {
                return false;
            }
            this.f4473t = j5;
            this.f4472s += g5;
            return true;
        }
        return false;
    }
}
