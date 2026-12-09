package androidx.compose.foundation.lazy.layout;

import C3.l;
import G.C0182k;
import Z.n;
import Z.o;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import m.AbstractC0990D;
import m.AbstractC0992F;
import m.C0987A;
import m.x;
import p3.AbstractC1306n;
import p3.AbstractC1311s;
import w.C1606m;
import w.q;
import w0.AbstractC1624S;
import x.C1705f;
import x.C1719t;
import x.C1721v;
import x.InterfaceC1680A;
import y0.Q;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final x f8369a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1680A f8370b;

    /* renamed from: c, reason: collision with root package name */
    public final C0987A f8371c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8372d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f8373e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f8374f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f8375g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f8376h;

    /* renamed from: i, reason: collision with root package name */
    public final o f8377i;

    public a() {
        long[] jArr = AbstractC0990D.f11539a;
        this.f8369a = new x();
        int i5 = AbstractC0992F.f11541a;
        this.f8371c = new C0987A();
        this.f8372d = new ArrayList();
        this.f8373e = new ArrayList();
        this.f8374f = new ArrayList();
        this.f8375g = new ArrayList();
        this.f8376h = new ArrayList();
        this.f8377i = new Q(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* renamed from: b, reason: collision with root package name */
            public final a f8362b;

            {
                this.f8362b = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && l.a(this.f8362b, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f8362b);
            }

            public final int hashCode() {
                return this.f8362b.hashCode();
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, x.t] */
            @Override // y0.Q
            public final n j() {
                ?? nVar = new n();
                nVar.f16636A = this.f8362b;
                return nVar;
            }

            @Override // y0.Q
            public final void k(n nVar) {
                C1719t c1719t = (C1719t) nVar;
                a aVar = c1719t.f16636A;
                a aVar2 = this.f8362b;
                if (l.a(aVar, aVar2) || !c1719t.f7933n.f7945z) {
                    return;
                }
                c1719t.f16636A.d();
                aVar2.getClass();
                c1719t.f16636A = aVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f8362b + ')';
            }
        };
    }

    public static int f(int[] iArr, q qVar) {
        qVar.getClass();
        int i5 = 0;
        for (int i6 = 0; i6 < 1; i6++) {
            int i7 = iArr[i6] + qVar.f15949o;
            iArr[i6] = i7;
            i5 = Math.max(i5, i7);
        }
        return i5;
    }

    public final long a() {
        ArrayList arrayList = this.f8376h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        AbstractC0703a.p(arrayList.get(0));
        throw null;
    }

    public final void b(int i5, int i6, ArrayList arrayList, C0182k c0182k, C1606m c1606m, boolean z4, boolean z5, int i7, int i8) {
        ArrayList arrayList2;
        boolean z6;
        int i9;
        int i10;
        C0987A c0987a;
        int[] iArr;
        int i11;
        int i12;
        C0987A c0987a2;
        int i13;
        InterfaceC1680A interfaceC1680A = this.f8370b;
        this.f8370b = c0182k;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            q qVar = (q) arrayList.get(i14);
            int size2 = qVar.f15936b.size();
            for (int i15 = 0; i15 < size2; i15++) {
                ((AbstractC1624S) qVar.f15936b.get(i15)).h();
            }
        }
        x xVar = this.f8369a;
        if (xVar.f11634e == 0) {
            d();
            return;
        }
        q qVar2 = (q) AbstractC1306n.n0(arrayList);
        if (qVar2 != null) {
            int i16 = qVar2.f15935a;
        }
        boolean z7 = z4 || !z5;
        Object[] objArr = xVar.f11631b;
        long[] jArr = xVar.f11630a;
        int length = jArr.length - 2;
        long j5 = 255;
        C0987A c0987a3 = this.f8371c;
        if (length >= 0) {
            int i17 = 0;
            while (true) {
                long j6 = jArr[i17];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j6 & j5) < 128) {
                            c0987a3.a(objArr[(i17 << 3) + i19]);
                        }
                        j6 >>= 8;
                        i19++;
                        j5 = 255;
                    }
                    if (i18 != 8) {
                        break;
                    }
                }
                if (i17 == length) {
                    break;
                }
                i17++;
                j5 = 255;
            }
        }
        int size3 = arrayList.size();
        for (int i20 = 0; i20 < size3; i20++) {
            q qVar3 = (q) arrayList.get(i20);
            c0987a3.j(qVar3.f15944j);
            int size4 = qVar3.f15936b.size();
            for (int i21 = 0; i21 < size4; i21++) {
                ((AbstractC1624S) qVar3.f15936b.get(i21)).h();
            }
            c(qVar3.f15944j);
        }
        int[] iArr2 = {0};
        ArrayList arrayList3 = this.f8373e;
        ArrayList arrayList4 = this.f8372d;
        if (z7 && interfaceC1680A != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    AbstractC1311s.d0(arrayList4, new C1721v(interfaceC1680A, 2));
                }
                if (arrayList4.size() > 0) {
                    q qVar4 = (q) arrayList4.get(0);
                    f(iArr2, qVar4);
                    Object e5 = xVar.e(qVar4.f15944j);
                    l.c(e5);
                    AbstractC0703a.p(e5);
                    qVar4.a(0);
                    throw null;
                }
                Arrays.fill(iArr2, 0, 1, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    AbstractC1311s.d0(arrayList3, new C1721v(interfaceC1680A, 0));
                }
                if (arrayList3.size() > 0) {
                    q qVar5 = (q) arrayList3.get(0);
                    f(iArr2, qVar5);
                    Object e6 = xVar.e(qVar5.f15944j);
                    l.c(e6);
                    AbstractC0703a.p(e6);
                    qVar5.a(0);
                    throw null;
                }
                Arrays.fill(iArr2, 0, 1, 0);
            }
        }
        Object[] objArr2 = c0987a3.f11533b;
        long[] jArr2 = c0987a3.f11532a;
        int length2 = jArr2.length - 2;
        ArrayList arrayList5 = this.f8375g;
        ArrayList arrayList6 = this.f8374f;
        if (length2 >= 0) {
            z6 = z7;
            int i22 = 0;
            while (true) {
                long j7 = jArr2[i22];
                arrayList2 = arrayList3;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i23 = 8;
                    int i24 = 8 - ((~(i22 - length2)) >>> 31);
                    long j8 = j7;
                    int i25 = 0;
                    while (i25 < i24) {
                        if ((j8 & 255) < 128) {
                            Object obj = objArr2[(i22 << 3) + i25];
                            Object e7 = xVar.e(obj);
                            l.c(e7);
                            AbstractC0703a.p(e7);
                            c0182k.c(obj);
                            throw null;
                        }
                        j8 >>= i23;
                        i25++;
                        i23 = 8;
                    }
                    if (i24 != i23) {
                        break;
                    }
                }
                if (i22 == length2) {
                    break;
                }
                i22++;
                arrayList3 = arrayList2;
            }
        } else {
            arrayList2 = arrayList3;
            z6 = z7;
        }
        int i26 = 1;
        long j9 = 4294967295L;
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                AbstractC1311s.d0(arrayList6, new C1721v(c0182k, 3));
            }
            int size5 = arrayList6.size();
            int i27 = 0;
            while (i27 < size5) {
                q qVar6 = (q) arrayList6.get(i27);
                Object e8 = xVar.e(qVar6.f15944j);
                l.c(e8);
                AbstractC0703a.p(e8);
                int f5 = f(iArr2, qVar6);
                if (!z4) {
                    throw null;
                }
                q qVar7 = (q) AbstractC1306n.m0(arrayList);
                long a5 = qVar7.a(0);
                if (qVar7.f15937c) {
                    c0987a2 = c0987a3;
                    i13 = (int) (a5 & j9);
                } else {
                    c0987a2 = c0987a3;
                    i13 = (int) (a5 >> 32);
                }
                qVar6.c(i13 - f5, i5, i6);
                if (z6) {
                    e(qVar6, true);
                    throw null;
                }
                i27++;
                c0987a3 = c0987a2;
                j9 = 4294967295L;
            }
            i9 = i5;
            i10 = i6;
            c0987a = c0987a3;
            i26 = 1;
            Arrays.fill(iArr2, 0, 1, 0);
        } else {
            i9 = i5;
            i10 = i6;
            c0987a = c0987a3;
        }
        if (((arrayList5.isEmpty() ? 1 : 0) ^ i26) != 0) {
            if (arrayList5.size() > i26) {
                AbstractC1311s.d0(arrayList5, new C1721v(c0182k, 1));
            }
            int size6 = arrayList5.size();
            int i28 = 0;
            while (i28 < size6) {
                q qVar8 = (q) arrayList5.get(i28);
                Object e9 = xVar.e(qVar8.f15944j);
                l.c(e9);
                AbstractC0703a.p(e9);
                int f6 = f(iArr2, qVar8);
                if (!z4) {
                    throw null;
                }
                q qVar9 = (q) AbstractC1306n.t0(arrayList);
                long a6 = qVar9.a(0);
                if (qVar9.f15937c) {
                    iArr = iArr2;
                    i11 = size6;
                    i12 = (int) (a6 & 4294967295L);
                } else {
                    iArr = iArr2;
                    i11 = size6;
                    i12 = (int) (a6 >> 32);
                }
                qVar8.c(i12 + f6, i9, i10);
                if (z6) {
                    e(qVar8, true);
                    throw null;
                }
                i28++;
                size6 = i11;
                iArr2 = iArr;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        c0987a.b();
    }

    public final void c(Object obj) {
    }

    public final void d() {
        x xVar = this.f8369a;
        if (xVar.f11634e != 0) {
            Object[] objArr = xVar.f11632c;
            long[] jArr = xVar.f11630a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j5 = jArr[i5];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((255 & j5) < 128) {
                                AbstractC0703a.p(objArr[(i5 << 3) + i7]);
                                throw null;
                            }
                            j5 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        }
                    }
                    if (i5 == length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            xVar.a();
        }
        this.f8370b = C1705f.f16590o;
    }

    public final void e(q qVar, boolean z4) {
        Object e5 = this.f8369a.e(qVar.f15944j);
        l.c(e5);
        AbstractC0703a.p(e5);
        throw null;
    }
}
