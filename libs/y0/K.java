package y0;

import p3.C1305m;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final D f17037a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17038b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17040d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17041e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17042f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17043g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17044h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17045i;

    /* renamed from: j, reason: collision with root package name */
    public int f17046j;

    /* renamed from: k, reason: collision with root package name */
    public int f17047k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17048l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17049m;

    /* renamed from: n, reason: collision with root package name */
    public int f17050n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f17051o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17052p;

    /* renamed from: q, reason: collision with root package name */
    public int f17053q;

    /* renamed from: s, reason: collision with root package name */
    public I f17055s;

    /* renamed from: c, reason: collision with root package name */
    public int f17039c = 5;

    /* renamed from: r, reason: collision with root package name */
    public final J f17054r = new J(this);

    /* renamed from: t, reason: collision with root package name */
    public long f17056t = J2.a.t(0, 0, 15);

    /* renamed from: u, reason: collision with root package name */
    public final C1305m f17057u = new C1305m(13, this);

    public K(D d5) {
        this.f17037a = d5;
    }

    public final Y a() {
        return (Y) this.f17037a.I.f5731d;
    }

    public final void b(int i5) {
        int i6 = this.f17050n;
        this.f17050n = i5;
        if ((i6 == 0) != (i5 == 0)) {
            D s5 = this.f17037a.s();
            K k5 = s5 != null ? s5.f16955J : null;
            if (k5 != null) {
                if (i5 == 0) {
                    k5.b(k5.f17050n - 1);
                } else {
                    k5.b(k5.f17050n + 1);
                }
            }
        }
    }

    public final void c(int i5) {
        int i6 = this.f17053q;
        this.f17053q = i5;
        if ((i6 == 0) != (i5 == 0)) {
            D s5 = this.f17037a.s();
            K k5 = s5 != null ? s5.f16955J : null;
            if (k5 != null) {
                if (i5 == 0) {
                    k5.c(k5.f17053q - 1);
                } else {
                    k5.c(k5.f17053q + 1);
                }
            }
        }
    }

    public final void d(boolean z4) {
        if (this.f17049m != z4) {
            this.f17049m = z4;
            if (z4 && !this.f17048l) {
                b(this.f17050n + 1);
            } else {
                if (z4 || this.f17048l) {
                    return;
                }
                b(this.f17050n - 1);
            }
        }
    }

    public final void e(boolean z4) {
        if (this.f17048l != z4) {
            this.f17048l = z4;
            if (z4 && !this.f17049m) {
                b(this.f17050n + 1);
            } else {
                if (z4 || this.f17049m) {
                    return;
                }
                b(this.f17050n - 1);
            }
        }
    }

    public final void f(boolean z4) {
        if (this.f17052p != z4) {
            this.f17052p = z4;
            if (z4 && !this.f17051o) {
                c(this.f17053q + 1);
            } else {
                if (z4 || this.f17051o) {
                    return;
                }
                c(this.f17053q - 1);
            }
        }
    }

    public final void g(boolean z4) {
        if (this.f17051o != z4) {
            this.f17051o = z4;
            if (z4 && !this.f17052p) {
                c(this.f17053q + 1);
            } else {
                if (z4 || this.f17052p) {
                    return;
                }
                c(this.f17053q - 1);
            }
        }
    }

    public final void h() {
        J j5 = this.f17054r;
        Object obj = j5.f17014D;
        D d5 = this.f17037a;
        K k5 = j5.f17028T;
        if ((obj != null || k5.a().h() != null) && j5.f17013C) {
            j5.f17013C = false;
            j5.f17014D = k5.a().h();
            D s5 = d5.s();
            if (s5 != null) {
                D.S(s5, false, 7);
            }
        }
        I i5 = this.f17055s;
        if (i5 != null) {
            Object obj2 = i5.I;
            K k6 = i5.f17002K;
            if (obj2 == null) {
                N V0 = k6.a().V0();
                C3.l.c(V0);
                if (V0.f17069y.h() == null) {
                    return;
                }
            }
            if (i5.H) {
                i5.H = false;
                N V02 = k6.a().V0();
                C3.l.c(V02);
                i5.I = V02.f17069y.h();
                if (AbstractC1753f.p(d5)) {
                    D s6 = d5.s();
                    if (s6 != null) {
                        D.S(s6, false, 7);
                        return;
                    }
                    return;
                }
                D s7 = d5.s();
                if (s7 != null) {
                    D.Q(s7, false, 7);
                }
            }
        }
    }
}
