package N;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import m.C1011p;
import p3.AbstractC1304l;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class G0 {

    /* renamed from: a, reason: collision with root package name */
    public final E0 f5507a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f5508b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f5509c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f5510d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f5511e;

    /* renamed from: f, reason: collision with root package name */
    public C1011p f5512f;

    /* renamed from: g, reason: collision with root package name */
    public int f5513g;

    /* renamed from: h, reason: collision with root package name */
    public int f5514h;

    /* renamed from: i, reason: collision with root package name */
    public int f5515i;

    /* renamed from: j, reason: collision with root package name */
    public int f5516j;

    /* renamed from: k, reason: collision with root package name */
    public int f5517k;

    /* renamed from: l, reason: collision with root package name */
    public int f5518l;

    /* renamed from: m, reason: collision with root package name */
    public int f5519m;

    /* renamed from: n, reason: collision with root package name */
    public int f5520n;

    /* renamed from: o, reason: collision with root package name */
    public int f5521o;

    /* renamed from: p, reason: collision with root package name */
    public final N f5522p;

    /* renamed from: q, reason: collision with root package name */
    public final N f5523q;

    /* renamed from: r, reason: collision with root package name */
    public final N f5524r;

    /* renamed from: s, reason: collision with root package name */
    public C1011p f5525s;

    /* renamed from: t, reason: collision with root package name */
    public int f5526t;

    /* renamed from: u, reason: collision with root package name */
    public int f5527u;

    /* renamed from: v, reason: collision with root package name */
    public int f5528v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5529w;

    /* renamed from: x, reason: collision with root package name */
    public C0367n0 f5530x;

    public G0(E0 e02) {
        this.f5507a = e02;
        int[] iArr = e02.f5489n;
        this.f5508b = iArr;
        Object[] objArr = e02.f5491p;
        this.f5509c = objArr;
        this.f5510d = e02.f5496u;
        this.f5511e = e02.f5497v;
        this.f5512f = e02.f5498w;
        int i5 = e02.f5490o;
        this.f5513g = i5;
        this.f5514h = (iArr.length / 5) - i5;
        int i6 = e02.f5492q;
        this.f5517k = i6;
        this.f5518l = objArr.length - i6;
        this.f5519m = i5;
        this.f5522p = new N();
        this.f5523q = new N();
        this.f5524r = new N();
        this.f5527u = i5;
        this.f5528v = -1;
    }

    public static int h(int i5, int i6, int i7, int i8) {
        return i5 > i6 ? -(((i8 - i7) - i5) + 1) : i5;
    }

    public static void u(G0 g02) {
        int i5 = g02.f5528v;
        int p4 = g02.p(i5);
        int[] iArr = g02.f5508b;
        int i6 = (p4 * 5) + 1;
        int i7 = iArr[i6];
        if ((i7 & 134217728) != 0) {
            return;
        }
        iArr[i6] = i7 | 134217728;
        if (C0346d.h(iArr, p4)) {
            return;
        }
        g02.P(g02.z(g02.f5508b, i5));
    }

    public final Object A(Object obj) {
        if (this.f5520n > 0) {
            t(1, this.f5528v);
        }
        Object[] objArr = this.f5509c;
        int i5 = this.f5515i;
        this.f5515i = i5 + 1;
        Object obj2 = objArr[g(i5)];
        int i6 = this.f5515i;
        if (i6 <= this.f5516j) {
            this.f5509c[g(i6 - 1)] = obj;
            return obj2;
        }
        C0346d.y("Writing to an invalid slot");
        throw null;
    }

    public final void B() {
        boolean z4;
        C0367n0 c0367n0 = this.f5530x;
        if (c0367n0 != null) {
            while (!c0367n0.f5653n.isEmpty()) {
                int c5 = c0367n0.c();
                int p4 = p(c5);
                int i5 = c5 + 1;
                int q5 = q(c5) + c5;
                while (true) {
                    if (i5 >= q5) {
                        z4 = false;
                        break;
                    } else {
                        if ((this.f5508b[(p(i5) * 5) + 1] & 201326592) != 0) {
                            z4 = true;
                            break;
                        }
                        i5 += q(i5);
                    }
                }
                if (C0346d.h(this.f5508b, p4) != z4) {
                    int[] iArr = this.f5508b;
                    int i6 = (p4 * 5) + 1;
                    if (z4) {
                        iArr[i6] = iArr[i6] | 67108864;
                    } else {
                        iArr[i6] = iArr[i6] & (-67108865);
                    }
                    int z5 = z(iArr, c5);
                    if (z5 >= 0) {
                        c0367n0.a(z5);
                    }
                }
            }
        }
    }

    public final boolean C() {
        if (this.f5520n != 0) {
            C0346d.y("Cannot remove group while inserting");
            throw null;
        }
        int i5 = this.f5526t;
        int i6 = this.f5515i;
        int f5 = f(this.f5508b, p(i5));
        int F4 = F();
        J(this.f5528v);
        C0367n0 c0367n0 = this.f5530x;
        if (c0367n0 != null) {
            while (true) {
                List list = c0367n0.f5653n;
                if (!(!list.isEmpty()) || ((Number) AbstractC1306n.m0(list)).intValue() < i5) {
                    break;
                }
                c0367n0.c();
            }
        }
        boolean D4 = D(i5, this.f5526t - i5);
        E(f5, this.f5515i - f5, i5 - 1);
        this.f5526t = i5;
        this.f5515i = i6;
        this.f5521o -= F4;
        return D4;
    }

    public final boolean D(int i5, int i6) {
        if (i6 > 0) {
            ArrayList arrayList = this.f5510d;
            w(i5);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.f5511e;
                int i7 = i5 + i6;
                int n5 = C0346d.n(this.f5510d, i7, m() - this.f5514h);
                if (n5 >= this.f5510d.size()) {
                    n5--;
                }
                int i8 = n5 + 1;
                int i9 = 0;
                while (n5 >= 0) {
                    C0344c c0344c = (C0344c) this.f5510d.get(n5);
                    int c5 = c(c0344c);
                    if (c5 < i5) {
                        break;
                    }
                    if (c5 < i7) {
                        c0344c.f5608a = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i9 == 0) {
                            i9 = n5 + 1;
                        }
                        i8 = n5;
                    }
                    n5--;
                }
                r0 = i8 < i9;
                if (r0) {
                    this.f5510d.subList(i8, i9).clear();
                }
            }
            this.f5513g = i5;
            this.f5514h += i6;
            int i10 = this.f5519m;
            if (i10 > i5) {
                this.f5519m = Math.max(i5, i10 - i6);
            }
            int i11 = this.f5527u;
            if (i11 >= this.f5513g) {
                this.f5527u = i11 - i6;
            }
            int i12 = this.f5528v;
            if (i12 >= 0 && C0346d.h(this.f5508b, p(i12))) {
                P(i12);
            }
        }
        return r0;
    }

    public final void E(int i5, int i6, int i7) {
        if (i6 > 0) {
            int i8 = this.f5518l;
            int i9 = i5 + i6;
            x(i9, i7);
            this.f5517k = i5;
            this.f5518l = i8 + i6;
            AbstractC1304l.O(i5, i9, null, this.f5509c);
            int i10 = this.f5516j;
            if (i10 >= i5) {
                this.f5516j = i10 - i6;
            }
        }
    }

    public final int F() {
        int p4 = p(this.f5526t);
        int j5 = C0346d.j(this.f5508b, p4) + this.f5526t;
        this.f5526t = j5;
        this.f5515i = f(this.f5508b, p(j5));
        if (C0346d.m(this.f5508b, p4)) {
            return 1;
        }
        return C0346d.o(this.f5508b, p4);
    }

    public final void G() {
        int i5 = this.f5527u;
        this.f5526t = i5;
        this.f5515i = f(this.f5508b, p(i5));
    }

    public final int H(int[] iArr, int i5) {
        if (i5 >= m()) {
            return this.f5509c.length - this.f5518l;
        }
        int r5 = C0346d.r(iArr, i5);
        return r5 < 0 ? (this.f5509c.length - this.f5518l) + r5 + 1 : r5;
    }

    public final int I(int i5, int i6) {
        int H = H(this.f5508b, p(i5));
        int i7 = H + i6;
        if (i7 >= H && i7 < f(this.f5508b, p(i5 + 1))) {
            return i7;
        }
        C0346d.y("Write to an invalid slot index " + i6 + " for group " + i5);
        throw null;
    }

    public final M J(int i5) {
        C0344c M4;
        HashMap hashMap = this.f5511e;
        if (hashMap == null || (M4 = M(i5)) == null) {
            return null;
        }
        return (M) hashMap.get(M4);
    }

    public final void K() {
        if (this.f5520n != 0) {
            C0346d.y("Key must be supplied when inserting");
            throw null;
        }
        V v4 = C0364m.f5651a;
        L(0, v4, v4, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(int i5, Object obj, Object obj2, boolean z4) {
        int j5;
        int i6 = this.f5528v;
        Object[] objArr = this.f5520n > 0;
        this.f5524r.b(this.f5521o);
        V v4 = C0364m.f5651a;
        if (objArr == true) {
            int i7 = this.f5526t;
            int f5 = f(this.f5508b, p(i7));
            s(1);
            this.f5515i = f5;
            this.f5516j = f5;
            int p4 = p(i7);
            int i8 = obj != v4 ? 1 : 0;
            int i9 = (z4 || obj2 == v4) ? 0 : 1;
            int h5 = h(f5, this.f5517k, this.f5518l, this.f5509c.length);
            if (h5 >= 0 && this.f5519m < i7) {
                h5 = -(((this.f5509c.length - this.f5518l) - h5) + 1);
            }
            int[] iArr = this.f5508b;
            int i10 = this.f5528v;
            int i11 = z4 ? 1073741824 : 0;
            int i12 = i8 != 0 ? 536870912 : 0;
            int i13 = i9 != 0 ? 268435456 : 0;
            int i14 = p4 * 5;
            iArr[i14] = i5;
            iArr[i14 + 1] = i11 | i12 | i13;
            iArr[i14 + 2] = i10;
            iArr[i14 + 3] = 0;
            iArr[i14 + 4] = h5;
            int i15 = (z4 ? 1 : 0) + i8 + i9;
            if (i15 > 0) {
                t(i15, i7);
                Object[] objArr2 = this.f5509c;
                int i16 = this.f5515i;
                if (z4) {
                    objArr2[i16] = obj2;
                    i16++;
                }
                if (i8 != 0) {
                    objArr2[i16] = obj;
                    i16++;
                }
                if (i9 != 0) {
                    objArr2[i16] = obj2;
                    i16++;
                }
                this.f5515i = i16;
            }
            this.f5521o = 0;
            j5 = i7 + 1;
            this.f5528v = i7;
            this.f5526t = j5;
            if (i6 >= 0) {
                J(i6);
            }
        } else {
            this.f5522p.b(i6);
            this.f5523q.b((m() - this.f5514h) - this.f5527u);
            int i17 = this.f5526t;
            int p5 = p(i17);
            if (!C3.l.a(obj2, v4)) {
                if (z4) {
                    Q(this.f5526t, obj2);
                } else {
                    O(obj2);
                }
            }
            this.f5515i = H(this.f5508b, p5);
            this.f5516j = f(this.f5508b, p(this.f5526t + 1));
            this.f5521o = C0346d.o(this.f5508b, p5);
            this.f5528v = i17;
            this.f5526t = i17 + 1;
            j5 = i17 + C0346d.j(this.f5508b, p5);
        }
        this.f5527u = j5;
    }

    public final C0344c M(int i5) {
        ArrayList arrayList;
        int X3;
        if (i5 < 0 || i5 >= n() || (X3 = C0346d.X((arrayList = this.f5510d), i5, n())) < 0) {
            return null;
        }
        return (C0344c) arrayList.get(X3);
    }

    public final void N(Object obj) {
        if (this.f5520n <= 0 || this.f5515i == this.f5517k) {
            A(obj);
            return;
        }
        C1011p c1011p = this.f5525s;
        if (c1011p == null) {
            c1011p = new C1011p();
        }
        this.f5525s = c1011p;
        int i5 = this.f5528v;
        Object f5 = c1011p.f(i5);
        if (f5 == null) {
            f5 = new m.v();
            c1011p.i(i5, f5);
        }
        ((m.v) f5).a(obj);
    }

    public final void O(Object obj) {
        int p4 = p(this.f5526t);
        if (!C0346d.k(this.f5508b, p4)) {
            C0346d.y("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f5509c;
        int[] iArr = this.f5508b;
        objArr[g(C0346d.A(iArr[(p4 * 5) + 1] >> 29) + f(iArr, p4))] = obj;
    }

    public final void P(int i5) {
        if (i5 >= 0) {
            C0367n0 c0367n0 = this.f5530x;
            if (c0367n0 == null) {
                c0367n0 = new C0367n0();
                this.f5530x = c0367n0;
            }
            c0367n0.a(i5);
        }
    }

    public final void Q(int i5, Object obj) {
        int p4 = p(i5);
        int[] iArr = this.f5508b;
        if (p4 < iArr.length && C0346d.m(iArr, p4)) {
            this.f5509c[g(f(this.f5508b, p4))] = obj;
            return;
        }
        C0346d.y("Updating the node of a group at " + i5 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i5) {
        boolean z4 = false;
        if (!(i5 >= 0)) {
            C0346d.y("Cannot seek backwards");
            throw null;
        }
        if (!(this.f5520n <= 0)) {
            C0346d.b0("Cannot call seek() while inserting");
            throw null;
        }
        if (i5 == 0) {
            return;
        }
        int i6 = this.f5526t + i5;
        if (i6 >= this.f5528v && i6 <= this.f5527u) {
            z4 = true;
        }
        if (z4) {
            this.f5526t = i6;
            int f5 = f(this.f5508b, p(i6));
            this.f5515i = f5;
            this.f5516j = f5;
            return;
        }
        C0346d.y("Cannot seek outside the current group (" + this.f5528v + '-' + this.f5527u + ')');
        throw null;
    }

    public final C0344c b(int i5) {
        ArrayList arrayList = this.f5510d;
        int X3 = C0346d.X(arrayList, i5, n());
        if (X3 >= 0) {
            return (C0344c) arrayList.get(X3);
        }
        if (i5 > this.f5513g) {
            i5 = -(n() - i5);
        }
        C0344c c0344c = new C0344c(i5);
        arrayList.add(-(X3 + 1), c0344c);
        return c0344c;
    }

    public final int c(C0344c c0344c) {
        int i5 = c0344c.f5608a;
        return i5 < 0 ? i5 + n() : i5;
    }

    public final void d() {
        int i5 = this.f5520n;
        this.f5520n = i5 + 1;
        if (i5 == 0) {
            this.f5523q.b((m() - this.f5514h) - this.f5527u);
        }
    }

    public final void e(boolean z4) {
        this.f5529w = true;
        if (z4 && this.f5522p.f5548b == 0) {
            w(n());
            x(this.f5509c.length - this.f5518l, this.f5513g);
            int i5 = this.f5517k;
            AbstractC1304l.O(i5, this.f5518l + i5, null, this.f5509c);
            B();
        }
        int[] iArr = this.f5508b;
        int i6 = this.f5513g;
        Object[] objArr = this.f5509c;
        int i7 = this.f5517k;
        ArrayList arrayList = this.f5510d;
        HashMap hashMap = this.f5511e;
        C1011p c1011p = this.f5512f;
        E0 e02 = this.f5507a;
        e02.getClass();
        if (!e02.f5494s) {
            C0346d.a0("Unexpected writer close()");
            throw null;
        }
        e02.f5494s = false;
        e02.f5489n = iArr;
        e02.f5490o = i6;
        e02.f5491p = objArr;
        e02.f5492q = i7;
        e02.f5496u = arrayList;
        e02.f5497v = hashMap;
        e02.f5498w = c1011p;
    }

    public final int f(int[] iArr, int i5) {
        if (i5 >= m()) {
            return this.f5509c.length - this.f5518l;
        }
        int i6 = C0346d.i(iArr, i5);
        return i6 < 0 ? (this.f5509c.length - this.f5518l) + i6 + 1 : i6;
    }

    public final int g(int i5) {
        return i5 < this.f5517k ? i5 : i5 + this.f5518l;
    }

    public final void i() {
        m.v vVar;
        boolean z4 = this.f5520n > 0;
        int i5 = this.f5526t;
        int i6 = this.f5527u;
        int i7 = this.f5528v;
        int p4 = p(i7);
        int i8 = this.f5521o;
        int i9 = i5 - i7;
        boolean m2 = C0346d.m(this.f5508b, p4);
        N n5 = this.f5524r;
        if (z4) {
            C1011p c1011p = this.f5525s;
            if (c1011p != null && (vVar = (m.v) c1011p.f(i7)) != null) {
                Object[] objArr = vVar.f11622a;
                int i10 = vVar.f11623b;
                for (int i11 = 0; i11 < i10; i11++) {
                    A(objArr[i11]);
                }
            }
            C0346d.s(this.f5508b, p4, i9);
            C0346d.t(this.f5508b, p4, i8);
            int a5 = n5.a();
            if (m2) {
                i8 = 1;
            }
            this.f5521o = a5 + i8;
            int z5 = z(this.f5508b, i7);
            this.f5528v = z5;
            int n6 = z5 < 0 ? n() : p(z5 + 1);
            int f5 = n6 >= 0 ? f(this.f5508b, n6) : 0;
            this.f5515i = f5;
            this.f5516j = f5;
            return;
        }
        if (i5 != i6) {
            C0346d.y("Expected to be at the end of a group");
            throw null;
        }
        int j5 = C0346d.j(this.f5508b, p4);
        int o5 = C0346d.o(this.f5508b, p4);
        C0346d.s(this.f5508b, p4, i9);
        C0346d.t(this.f5508b, p4, i8);
        int a6 = this.f5522p.a();
        this.f5527u = (m() - this.f5514h) - this.f5523q.a();
        this.f5528v = a6;
        int z6 = z(this.f5508b, i7);
        int a7 = n5.a();
        this.f5521o = a7;
        if (z6 == a6) {
            this.f5521o = a7 + (m2 ? 0 : i8 - o5);
            return;
        }
        int i12 = i9 - j5;
        int i13 = m2 ? 0 : i8 - o5;
        if (i12 != 0 || i13 != 0) {
            while (z6 != 0 && z6 != a6 && (i13 != 0 || i12 != 0)) {
                int p5 = p(z6);
                if (i12 != 0) {
                    C0346d.s(this.f5508b, p5, C0346d.j(this.f5508b, p5) + i12);
                }
                if (i13 != 0) {
                    int[] iArr = this.f5508b;
                    C0346d.t(iArr, p5, C0346d.o(iArr, p5) + i13);
                }
                if (C0346d.m(this.f5508b, p5)) {
                    i13 = 0;
                }
                z6 = z(this.f5508b, z6);
            }
        }
        this.f5521o += i13;
    }

    public final void j() {
        int i5 = this.f5520n;
        if (!(i5 > 0)) {
            C0346d.b0("Unbalanced begin/end insert");
            throw null;
        }
        int i6 = i5 - 1;
        this.f5520n = i6;
        if (i6 == 0) {
            if (this.f5524r.f5548b == this.f5522p.f5548b) {
                this.f5527u = (m() - this.f5514h) - this.f5523q.a();
            } else {
                C0346d.y("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i5) {
        boolean z4 = false;
        if (!(this.f5520n <= 0)) {
            C0346d.y("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i6 = this.f5528v;
        if (i6 != i5) {
            if (i5 >= i6 && i5 < this.f5527u) {
                z4 = true;
            }
            if (!z4) {
                C0346d.y("Started group at " + i5 + " must be a subgroup of the group at " + i6);
                throw null;
            }
            int i7 = this.f5526t;
            int i8 = this.f5515i;
            int i9 = this.f5516j;
            this.f5526t = i5;
            K();
            this.f5526t = i7;
            this.f5515i = i8;
            this.f5516j = i9;
        }
    }

    public final void l(int i5, int i6, int i7) {
        if (i5 >= this.f5513g) {
            i5 = -((n() - i5) + 2);
        }
        while (i7 < i6) {
            this.f5508b[(p(i7) * 5) + 2] = i5;
            int j5 = C0346d.j(this.f5508b, p(i7)) + i7;
            l(i7, j5, i7 + 1);
            i7 = j5;
        }
    }

    public final int m() {
        return this.f5508b.length / 5;
    }

    public final int n() {
        return m() - this.f5514h;
    }

    public final int o() {
        return this.f5509c.length - this.f5518l;
    }

    public final int p(int i5) {
        return i5 < this.f5513g ? i5 : i5 + this.f5514h;
    }

    public final int q(int i5) {
        return C0346d.j(this.f5508b, p(i5));
    }

    public final boolean r(int i5, int i6) {
        int m2;
        int q5;
        if (i6 == this.f5528v) {
            m2 = this.f5527u;
        } else {
            N n5 = this.f5522p;
            int i7 = n5.f5548b;
            if (i6 > (i7 > 0 ? n5.f5547a[i7 - 1] : 0)) {
                q5 = q(i6);
            } else {
                int i8 = 0;
                while (true) {
                    if (i8 >= i7) {
                        i8 = -1;
                        break;
                    }
                    if (n5.f5547a[i8] == i6) {
                        break;
                    }
                    i8++;
                }
                if (i8 < 0) {
                    q5 = q(i6);
                } else {
                    m2 = (m() - this.f5514h) - this.f5523q.f5547a[i8];
                }
            }
            m2 = q5 + i6;
        }
        return i5 > i6 && i5 < m2;
    }

    public final void s(int i5) {
        if (i5 > 0) {
            int i6 = this.f5526t;
            w(i6);
            int i7 = this.f5513g;
            int i8 = this.f5514h;
            int[] iArr = this.f5508b;
            int length = iArr.length / 5;
            int i9 = length - i8;
            if (i8 < i5) {
                int max = Math.max(Math.max(length * 2, i9 + i5), 32);
                int[] iArr2 = new int[max * 5];
                int i10 = max - i9;
                AbstractC1304l.H(0, 0, i7 * 5, iArr, iArr2);
                AbstractC1304l.H((i7 + i10) * 5, (i8 + i7) * 5, length * 5, iArr, iArr2);
                this.f5508b = iArr2;
                i8 = i10;
            }
            int i11 = this.f5527u;
            if (i11 >= i7) {
                this.f5527u = i11 + i5;
            }
            int i12 = i7 + i5;
            this.f5513g = i12;
            this.f5514h = i8 - i5;
            int h5 = h(i9 > 0 ? f(this.f5508b, p(i6 + i5)) : 0, this.f5519m >= i7 ? this.f5517k : 0, this.f5518l, this.f5509c.length);
            for (int i13 = i7; i13 < i12; i13++) {
                this.f5508b[(i13 * 5) + 4] = h5;
            }
            int i14 = this.f5519m;
            if (i14 >= i7) {
                this.f5519m = i14 + i5;
            }
        }
    }

    public final void t(int i5, int i6) {
        if (i5 > 0) {
            x(this.f5515i, i6);
            int i7 = this.f5517k;
            int i8 = this.f5518l;
            if (i8 < i5) {
                Object[] objArr = this.f5509c;
                int length = objArr.length;
                int i9 = length - i8;
                int max = Math.max(Math.max(length * 2, i9 + i5), 32);
                Object[] objArr2 = new Object[max];
                for (int i10 = 0; i10 < max; i10++) {
                    objArr2[i10] = null;
                }
                int i11 = max - i9;
                AbstractC1304l.I(0, 0, i7, objArr, objArr2);
                AbstractC1304l.I(i7 + i11, i8 + i7, length, objArr, objArr2);
                this.f5509c = objArr2;
                i8 = i11;
            }
            int i12 = this.f5516j;
            if (i12 >= i7) {
                this.f5516j = i12 + i5;
            }
            this.f5517k = i7 + i5;
            this.f5518l = i8 - i5;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f5526t + " end=" + this.f5527u + " size = " + n() + " gap=" + this.f5513g + '-' + (this.f5513g + this.f5514h) + ')';
    }

    public final void v(E0 e02, int i5) {
        C0346d.W(this.f5520n > 0);
        if (i5 == 0 && this.f5526t == 0 && this.f5507a.f5490o == 0) {
            int j5 = C0346d.j(e02.f5489n, i5);
            int i6 = e02.f5490o;
            if (j5 == i6) {
                int[] iArr = this.f5508b;
                Object[] objArr = this.f5509c;
                ArrayList arrayList = this.f5510d;
                HashMap hashMap = this.f5511e;
                C1011p c1011p = this.f5512f;
                int[] iArr2 = e02.f5489n;
                Object[] objArr2 = e02.f5491p;
                int i7 = e02.f5492q;
                HashMap hashMap2 = e02.f5497v;
                C1011p c1011p2 = e02.f5498w;
                this.f5508b = iArr2;
                this.f5509c = objArr2;
                this.f5510d = e02.f5496u;
                this.f5513g = i6;
                this.f5514h = (iArr2.length / 5) - i6;
                this.f5517k = i7;
                this.f5518l = objArr2.length - i7;
                this.f5519m = i6;
                this.f5511e = hashMap2;
                this.f5512f = c1011p2;
                e02.f5489n = iArr;
                e02.f5490o = 0;
                e02.f5491p = objArr;
                e02.f5492q = 0;
                e02.f5496u = arrayList;
                e02.f5497v = hashMap;
                e02.f5498w = c1011p;
                return;
            }
        }
        G0 g5 = e02.g();
        try {
            C0346d.M(g5, i5, this, true, true, false);
            g5.e(true);
        } catch (Throwable th) {
            g5.e(false);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r2 = r8.f5508b;
        r4 = r9 * 5;
        r5 = r0 * 5;
        r6 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        p3.AbstractC1304l.H(r5 + r4, r4, r6, r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        p3.AbstractC1304l.H(r6, r6 + r5, r4 + r5, r2, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(int r9) {
        /*
            r8 = this;
            int r0 = r8.f5514h
            int r1 = r8.f5513g
            if (r1 == r9) goto Lb0
            java.util.ArrayList r2 = r8.f5510d
            boolean r2 = r2.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L5d
            int r2 = r8.f5514h
            int r4 = r8.m()
            int r4 = r4 - r2
            if (r1 >= r9) goto L3b
            java.util.ArrayList r2 = r8.f5510d
            int r2 = N.C0346d.n(r2, r1, r4)
        L1f:
            java.util.ArrayList r5 = r8.f5510d
            int r5 = r5.size()
            if (r2 >= r5) goto L5d
            java.util.ArrayList r5 = r8.f5510d
            java.lang.Object r5 = r5.get(r2)
            N.c r5 = (N.C0344c) r5
            int r6 = r5.f5608a
            if (r6 >= 0) goto L5d
            int r6 = r6 + r4
            if (r6 >= r9) goto L5d
            r5.f5608a = r6
            int r2 = r2 + 1
            goto L1f
        L3b:
            java.util.ArrayList r2 = r8.f5510d
            int r2 = N.C0346d.n(r2, r9, r4)
        L41:
            java.util.ArrayList r5 = r8.f5510d
            int r5 = r5.size()
            if (r2 >= r5) goto L5d
            java.util.ArrayList r5 = r8.f5510d
            java.lang.Object r5 = r5.get(r2)
            N.c r5 = (N.C0344c) r5
            int r6 = r5.f5608a
            if (r6 < 0) goto L5d
            int r6 = r4 - r6
            int r6 = -r6
            r5.f5608a = r6
            int r2 = r2 + 1
            goto L41
        L5d:
            if (r0 <= 0) goto L74
            int[] r2 = r8.f5508b
            int r4 = r9 * 5
            int r5 = r0 * 5
            int r6 = r1 * 5
            if (r9 >= r1) goto L6e
            int r5 = r5 + r4
            p3.AbstractC1304l.H(r5, r4, r6, r2, r2)
            goto L74
        L6e:
            int r7 = r6 + r5
            int r4 = r4 + r5
            p3.AbstractC1304l.H(r6, r7, r4, r2, r2)
        L74:
            if (r9 >= r1) goto L78
            int r1 = r9 + r0
        L78:
            int r2 = r8.m()
            if (r1 >= r2) goto L7f
            goto L80
        L7f:
            r3 = 0
        L80:
            N.C0346d.W(r3)
        L83:
            if (r1 >= r2) goto Lb0
            int[] r3 = r8.f5508b
            int r3 = N.C0346d.p(r3, r1)
            r4 = -2
            if (r3 <= r4) goto L90
            r5 = r3
            goto L96
        L90:
            int r5 = r8.n()
            int r5 = r5 + r3
            int r5 = r5 - r4
        L96:
            if (r5 >= r9) goto L99
            goto La0
        L99:
            int r6 = r8.n()
            int r6 = r6 - r5
            int r6 = r6 - r4
            int r5 = -r6
        La0:
            if (r5 == r3) goto Laa
            int[] r3 = r8.f5508b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3[r4] = r5
        Laa:
            int r1 = r1 + 1
            if (r1 != r9) goto L83
            int r1 = r1 + r0
            goto L83
        Lb0:
            r8.f5513g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N.G0.w(int):void");
    }

    public final void x(int i5, int i6) {
        int i7 = this.f5518l;
        int i8 = this.f5517k;
        int i9 = this.f5519m;
        if (i8 != i5) {
            Object[] objArr = this.f5509c;
            if (i5 < i8) {
                AbstractC1304l.I(i5 + i7, i5, i8, objArr, objArr);
            } else {
                AbstractC1304l.I(i8, i8 + i7, i5 + i7, objArr, objArr);
            }
        }
        int min = Math.min(i6 + 1, n());
        if (i9 != min) {
            int length = this.f5509c.length - i7;
            if (min < i9) {
                int p4 = p(min);
                int p5 = p(i9);
                int i10 = this.f5513g;
                while (p4 < p5) {
                    int i11 = C0346d.i(this.f5508b, p4);
                    if (i11 < 0) {
                        C0346d.y("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    this.f5508b[(p4 * 5) + 4] = -((length - i11) + 1);
                    p4++;
                    if (p4 == i10) {
                        p4 += this.f5514h;
                    }
                }
            } else {
                int p6 = p(i9);
                int p7 = p(min);
                while (p6 < p7) {
                    int i12 = C0346d.i(this.f5508b, p6);
                    if (i12 >= 0) {
                        C0346d.y("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    this.f5508b[(p6 * 5) + 4] = i12 + length + 1;
                    p6++;
                    if (p6 == this.f5513g) {
                        p6 += this.f5514h;
                    }
                }
            }
            this.f5519m = min;
        }
        this.f5517k = i5;
    }

    public final Object y(int i5) {
        int p4 = p(i5);
        if (C0346d.m(this.f5508b, p4)) {
            return this.f5509c[g(f(this.f5508b, p4))];
        }
        return null;
    }

    public final int z(int[] iArr, int i5) {
        int p4 = C0346d.p(iArr, p(i5));
        return p4 > -2 ? p4 : n() + p4 + 2;
    }
}
