package N;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class D0 {

    /* renamed from: a, reason: collision with root package name */
    public final E0 f5469a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f5470b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5471c;

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f5472d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5473e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5474f;

    /* renamed from: g, reason: collision with root package name */
    public int f5475g;

    /* renamed from: h, reason: collision with root package name */
    public int f5476h;

    /* renamed from: i, reason: collision with root package name */
    public int f5477i;

    /* renamed from: j, reason: collision with root package name */
    public final N f5478j;

    /* renamed from: k, reason: collision with root package name */
    public int f5479k;

    /* renamed from: l, reason: collision with root package name */
    public int f5480l;

    /* renamed from: m, reason: collision with root package name */
    public int f5481m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5482n;

    public D0(E0 e02) {
        this.f5469a = e02;
        this.f5470b = e02.f5489n;
        int i5 = e02.f5490o;
        this.f5471c = i5;
        this.f5472d = e02.f5491p;
        this.f5473e = e02.f5492q;
        this.f5476h = i5;
        this.f5477i = -1;
        this.f5478j = new N();
    }

    public final C0344c a(int i5) {
        ArrayList arrayList = this.f5469a.f5496u;
        int X3 = C0346d.X(arrayList, i5, this.f5471c);
        if (X3 >= 0) {
            return (C0344c) arrayList.get(X3);
        }
        C0344c c0344c = new C0344c(i5);
        arrayList.add(-(X3 + 1), c0344c);
        return c0344c;
    }

    public final Object b(int[] iArr, int i5) {
        int A4;
        if (!C0346d.k(iArr, i5)) {
            return C0364m.f5651a;
        }
        int i6 = i5 * 5;
        if (i6 >= iArr.length) {
            A4 = iArr.length;
        } else {
            A4 = C0346d.A(iArr[i6 + 1] >> 29) + iArr[i6 + 4];
        }
        return this.f5472d[A4];
    }

    public final void c() {
        int i5;
        this.f5474f = true;
        E0 e02 = this.f5469a;
        e02.getClass();
        if (this.f5469a != e02 || (i5 = e02.f5493r) <= 0) {
            C0346d.y("Unexpected reader close()");
            throw null;
        }
        e02.f5493r = i5 - 1;
    }

    public final void d() {
        if (this.f5479k == 0) {
            if (!(this.f5475g == this.f5476h)) {
                C0346d.y("endGroup() not called at the end of a group");
                throw null;
            }
            int i5 = this.f5477i;
            int[] iArr = this.f5470b;
            int p4 = C0346d.p(iArr, i5);
            this.f5477i = p4;
            int i6 = this.f5471c;
            this.f5476h = p4 < 0 ? i6 : C0346d.j(iArr, p4) + p4;
            int a5 = this.f5478j.a();
            if (a5 < 0) {
                this.f5480l = 0;
                this.f5481m = 0;
            } else {
                this.f5480l = a5;
                this.f5481m = p4 >= i6 - 1 ? this.f5473e : C0346d.i(iArr, p4 + 1);
            }
        }
    }

    public final Object e() {
        int i5 = this.f5475g;
        if (i5 < this.f5476h) {
            return b(this.f5470b, i5);
        }
        return 0;
    }

    public final int f() {
        int i5 = this.f5475g;
        if (i5 >= this.f5476h) {
            return 0;
        }
        return this.f5470b[i5 * 5];
    }

    public final Object g(int i5, int i6) {
        int[] iArr = this.f5470b;
        int r5 = C0346d.r(iArr, i5);
        int i7 = i5 + 1;
        int i8 = r5 + i6;
        return i8 < (i7 < this.f5471c ? iArr[(i7 * 5) + 4] : this.f5473e) ? this.f5472d[i8] : C0364m.f5651a;
    }

    public final Object h() {
        int i5;
        if (this.f5479k > 0 || (i5 = this.f5480l) >= this.f5481m) {
            this.f5482n = false;
            return C0364m.f5651a;
        }
        this.f5482n = true;
        this.f5480l = i5 + 1;
        return this.f5472d[i5];
    }

    public final Object i(int i5) {
        int[] iArr = this.f5470b;
        if (!C0346d.m(iArr, i5)) {
            return null;
        }
        if (!C0346d.m(iArr, i5)) {
            return C0364m.f5651a;
        }
        return this.f5472d[iArr[(i5 * 5) + 4]];
    }

    public final Object j(int[] iArr, int i5) {
        if (!C0346d.l(iArr, i5)) {
            return null;
        }
        int i6 = i5 * 5;
        return this.f5472d[C0346d.A(iArr[i6 + 1] >> 30) + iArr[i6 + 4]];
    }

    public final void k(int i5) {
        if (!(this.f5479k == 0)) {
            C0346d.y("Cannot reposition while in an empty region");
            throw null;
        }
        this.f5475g = i5;
        int[] iArr = this.f5470b;
        int i6 = this.f5471c;
        int p4 = i5 < i6 ? C0346d.p(iArr, i5) : -1;
        this.f5477i = p4;
        if (p4 < 0) {
            this.f5476h = i6;
        } else {
            this.f5476h = C0346d.j(iArr, p4) + p4;
        }
        this.f5480l = 0;
        this.f5481m = 0;
    }

    public final int l() {
        if (!(this.f5479k == 0)) {
            C0346d.y("Cannot skip while in an empty region");
            throw null;
        }
        int i5 = this.f5475g;
        int[] iArr = this.f5470b;
        int o5 = C0346d.m(iArr, i5) ? 1 : C0346d.o(iArr, this.f5475g);
        int i6 = this.f5475g;
        this.f5475g = C0346d.j(iArr, i6) + i6;
        return o5;
    }

    public final void m() {
        if (!(this.f5479k == 0)) {
            C0346d.y("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f5475g = this.f5476h;
        this.f5480l = 0;
        this.f5481m = 0;
    }

    public final void n() {
        if (this.f5479k <= 0) {
            int i5 = this.f5477i;
            int i6 = this.f5475g;
            int[] iArr = this.f5470b;
            if (!(C0346d.p(iArr, i6) == i5)) {
                C0346d.a0("Invalid slot table detected");
                throw null;
            }
            int i7 = this.f5480l;
            int i8 = this.f5481m;
            N n5 = this.f5478j;
            if (i7 == 0 && i8 == 0) {
                n5.b(-1);
            } else {
                n5.b(i7);
            }
            this.f5477i = i6;
            this.f5476h = C0346d.j(iArr, i6) + i6;
            int i9 = i6 + 1;
            this.f5475g = i9;
            this.f5480l = C0346d.r(iArr, i6);
            this.f5481m = i6 >= this.f5471c - 1 ? this.f5473e : C0346d.i(iArr, i9);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f5475g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.f5477i);
        sb.append(", end=");
        return B1.s.j(sb, this.f5476h, ')');
    }
}
