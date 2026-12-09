package w2;

import B2.C0045i;
import N.C0367n0;
import Q1.C0439k;
import Q1.K;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.List;
import p3.AbstractC1291E;

/* renamed from: w2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1666E implements Q1.o {

    /* renamed from: a, reason: collision with root package name */
    public final int f16196a;

    /* renamed from: b, reason: collision with root package name */
    public final List f16197b;

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f16198c = new x1.r(new byte[9400], 0);

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f16199d;

    /* renamed from: e, reason: collision with root package name */
    public final C0367n0 f16200e;

    /* renamed from: f, reason: collision with root package name */
    public final n2.k f16201f;

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f16202g;

    /* renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f16203h;

    /* renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f16204i;

    /* renamed from: j, reason: collision with root package name */
    public final C1665D f16205j;

    /* renamed from: k, reason: collision with root package name */
    public V1.a f16206k;

    /* renamed from: l, reason: collision with root package name */
    public Q1.q f16207l;

    /* renamed from: m, reason: collision with root package name */
    public int f16208m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16209n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16210o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16211p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1669H f16212q;

    /* renamed from: r, reason: collision with root package name */
    public int f16213r;

    /* JADX WARN: Type inference failed for: r7v6, types: [w2.A, java.lang.Object, j3.D] */
    public C1666E(int i5, n2.k kVar, x1.w wVar, C0367n0 c0367n0) {
        this.f16200e = c0367n0;
        this.f16196a = i5;
        this.f16201f = kVar;
        this.f16197b = Collections.singletonList(wVar);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f16203h = sparseBooleanArray;
        this.f16204i = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f16202g = sparseArray;
        this.f16199d = new SparseIntArray();
        this.f16205j = new C1665D();
        this.f16207l = Q1.q.f6636i;
        this.f16213r = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i6 = 0; i6 < size; i6++) {
            sparseArray.put(sparseArray2.keyAt(i6), (InterfaceC1669H) sparseArray2.valueAt(i6));
        }
        ?? obj = new Object();
        obj.f10394o = this;
        obj.f10393n = new K(new byte[4], 4);
        sparseArray.put(0, new C1663B(obj));
        this.f16212q = null;
    }

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        V1.a aVar;
        long j7;
        List list = this.f16197b;
        int size = list.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            x1.w wVar = (x1.w) list.get(i6);
            synchronized (wVar) {
                j7 = wVar.f16717b;
            }
            boolean z4 = j7 == -9223372036854775807L;
            if (!z4) {
                long d5 = wVar.d();
                z4 = (d5 == -9223372036854775807L || d5 == 0 || d5 == j6) ? false : true;
            }
            if (z4) {
                wVar.e(j6);
            }
        }
        if (j6 != 0 && (aVar = this.f16206k) != null) {
            aVar.d(j6);
        }
        this.f16198c.D(0);
        this.f16199d.clear();
        while (true) {
            SparseArray sparseArray = this.f16202g;
            if (i5 >= sparseArray.size()) {
                return;
            }
            ((InterfaceC1669H) sparseArray.valueAt(i5)).a();
            i5++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r2 + 1;
     */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(Q1.p r7) {
        /*
            r6 = this;
            x1.r r0 = r6.f16198c
            byte[] r0 = r0.f16706a
            Q1.k r7 = (Q1.C0439k) r7
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.i(r0, r1, r2, r1)
            r2 = r1
        Ld:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L29
            r3 = r1
        L12:
            r4 = 5
            if (r3 >= r4) goto L24
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L21
            int r2 = r2 + 1
            goto Ld
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            r7.f(r2)
            r7 = 1
            return r7
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C1666E.e(Q1.p):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v31 */
    @Override // Q1.o
    public final int i(Q1.p pVar, Q1.s sVar) {
        ?? r32;
        ?? r22;
        long j5;
        boolean z4;
        long j6;
        long j7;
        long j8 = ((C0439k) pVar).f6621p;
        if (this.f16209n) {
            C1665D c1665d = this.f16205j;
            if (j8 != -1 && !c1665d.f16190d) {
                int i5 = this.f16213r;
                if (i5 <= 0) {
                    c1665d.a((C0439k) pVar);
                    return 0;
                }
                boolean z5 = c1665d.f16192f;
                x1.r rVar = c1665d.f16189c;
                int i6 = c1665d.f16187a;
                if (!z5) {
                    C0439k c0439k = (C0439k) pVar;
                    long j9 = c0439k.f6621p;
                    int min = (int) Math.min(i6, j9);
                    long j10 = j9 - min;
                    if (c0439k.f6622q == j10) {
                        rVar.D(min);
                        c0439k.f6624s = 0;
                        c0439k.i(rVar.f16706a, 0, min, false);
                        int i7 = rVar.f16707b;
                        int i8 = rVar.f16708c;
                        int i9 = i8 - 188;
                        while (true) {
                            if (i9 < i7) {
                                j7 = -9223372036854775807L;
                                break;
                            }
                            byte[] bArr = rVar.f16706a;
                            int i10 = -4;
                            int i11 = 0;
                            while (true) {
                                if (i10 > 4) {
                                    break;
                                }
                                int i12 = (i10 * 188) + i9;
                                if (i12 < i7 || i12 >= i8 || bArr[i12] != 71) {
                                    i11 = 0;
                                } else {
                                    i11++;
                                    if (i11 == 5) {
                                        long z6 = AbstractC1291E.z(rVar, i9, i5);
                                        if (z6 != -9223372036854775807L) {
                                            j7 = z6;
                                            break;
                                        }
                                    }
                                }
                                i10++;
                            }
                            i9--;
                        }
                        c1665d.f16194h = j7;
                        c1665d.f16192f = true;
                        return 0;
                    }
                    sVar.f6637a = j10;
                } else {
                    if (c1665d.f16194h == -9223372036854775807L) {
                        c1665d.a((C0439k) pVar);
                        return 0;
                    }
                    if (c1665d.f16191e) {
                        long j11 = c1665d.f16193g;
                        if (j11 == -9223372036854775807L) {
                            c1665d.a((C0439k) pVar);
                            return 0;
                        }
                        x1.w wVar = c1665d.f16188b;
                        c1665d.f16195i = wVar.c(c1665d.f16194h) - wVar.b(j11);
                        c1665d.a((C0439k) pVar);
                        return 0;
                    }
                    C0439k c0439k2 = (C0439k) pVar;
                    int min2 = (int) Math.min(i6, c0439k2.f6621p);
                    long j12 = 0;
                    if (c0439k2.f6622q == j12) {
                        rVar.D(min2);
                        c0439k2.f6624s = 0;
                        c0439k2.i(rVar.f16706a, 0, min2, false);
                        int i13 = rVar.f16707b;
                        int i14 = rVar.f16708c;
                        while (true) {
                            if (i13 >= i14) {
                                j6 = -9223372036854775807L;
                                break;
                            }
                            if (rVar.f16706a[i13] == 71) {
                                long z7 = AbstractC1291E.z(rVar, i13, i5);
                                if (z7 != -9223372036854775807L) {
                                    j6 = z7;
                                    break;
                                }
                            }
                            i13++;
                        }
                        c1665d.f16193g = j6;
                        c1665d.f16191e = true;
                        return 0;
                    }
                    sVar.f6637a = j12;
                }
                return 1;
            }
            if (this.f16210o) {
                j5 = j8;
            } else {
                this.f16210o = true;
                long j13 = c1665d.f16195i;
                if (j13 != -9223372036854775807L) {
                    j5 = j8;
                    V1.a aVar = new V1.a(new C0045i(18), new J0.g(this.f16213r, c1665d.f16188b), j13, j13 + 1, 0L, j8, 188L, 940);
                    this.f16206k = aVar;
                    this.f16207l.K(aVar.f7331a);
                } else {
                    j5 = j8;
                    this.f16207l.K(new Q1.t(j13));
                }
            }
            if (this.f16211p) {
                z4 = false;
                this.f16211p = false;
                d(0L, 0L);
                if (((C0439k) pVar).f6622q != 0) {
                    sVar.f6637a = 0L;
                    return 1;
                }
            } else {
                z4 = false;
            }
            r32 = 1;
            r32 = 1;
            V1.a aVar2 = this.f16206k;
            r22 = z4;
            if (aVar2 != null) {
                r22 = z4;
                if (aVar2.f7333c != null) {
                    return aVar2.b((C0439k) pVar, sVar);
                }
            }
        } else {
            r32 = 1;
            r22 = 0;
            j5 = j8;
        }
        x1.r rVar2 = this.f16198c;
        byte[] bArr2 = rVar2.f16706a;
        if (9400 - rVar2.f16707b < 188) {
            int a5 = rVar2.a();
            if (a5 > 0) {
                System.arraycopy(bArr2, rVar2.f16707b, bArr2, r22, a5);
            }
            rVar2.E(bArr2, a5);
        }
        while (true) {
            int a6 = rVar2.a();
            SparseArray sparseArray = this.f16202g;
            if (a6 >= 188) {
                int i15 = rVar2.f16707b;
                int i16 = rVar2.f16708c;
                byte[] bArr3 = rVar2.f16706a;
                while (i15 < i16 && bArr3[i15] != 71) {
                    i15++;
                }
                rVar2.G(i15);
                int i17 = i15 + 188;
                int i18 = rVar2.f16708c;
                if (i17 > i18) {
                    return r22;
                }
                int g5 = rVar2.g();
                if ((8388608 & g5) != 0) {
                    rVar2.G(i17);
                    return r22;
                }
                int i19 = (4194304 & g5) != 0 ? r32 : r22;
                int i20 = (2096896 & g5) >> 8;
                boolean z8 = (g5 & 32) != 0 ? r32 : r22;
                InterfaceC1669H interfaceC1669H = (g5 & 16) != 0 ? (InterfaceC1669H) sparseArray.get(i20) : null;
                if (interfaceC1669H == null) {
                    rVar2.G(i17);
                    return r22;
                }
                int i21 = g5 & 15;
                SparseIntArray sparseIntArray = this.f16199d;
                int i22 = sparseIntArray.get(i20, i21 - 1);
                sparseIntArray.put(i20, i21);
                if (i22 == i21) {
                    rVar2.G(i17);
                    return r22;
                }
                if (i21 != ((i22 + r32) & 15)) {
                    interfaceC1669H.a();
                }
                if (z8) {
                    int u4 = rVar2.u();
                    i19 |= (rVar2.u() & 64) != 0 ? 2 : r22;
                    rVar2.H(u4 - r32);
                }
                boolean z9 = this.f16209n;
                if (z9 || !this.f16204i.get(i20, r22)) {
                    rVar2.F(i17);
                    interfaceC1669H.b(i19, rVar2);
                    rVar2.F(i18);
                }
                if (!z9 && this.f16209n && j5 != -1) {
                    this.f16211p = r32;
                }
                rVar2.G(i17);
                return r22;
            }
            int i23 = rVar2.f16708c;
            int n5 = ((C0439k) pVar).n(bArr2, i23, 9400 - i23);
            if (n5 == -1) {
                for (int i24 = r22; i24 < sparseArray.size(); i24++) {
                    InterfaceC1669H interfaceC1669H2 = (InterfaceC1669H) sparseArray.valueAt(i24);
                    if (interfaceC1669H2 instanceof w) {
                        w wVar2 = (w) interfaceC1669H2;
                        if (wVar2.f16485c == 3 && wVar2.f16492j == -1) {
                            wVar2.b(r32, new x1.r());
                        }
                    }
                }
                return -1;
            }
            rVar2.F(i23 + n5);
        }
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        if ((this.f16196a & 1) == 0) {
            qVar = new B2.C(qVar, this.f16201f);
        }
        this.f16207l = qVar;
    }
}
