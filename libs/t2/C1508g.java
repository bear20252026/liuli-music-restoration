package t2;

import android.text.Layout;

/* renamed from: t2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1508g {

    /* renamed from: a, reason: collision with root package name */
    public String f14845a;

    /* renamed from: b, reason: collision with root package name */
    public int f14846b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14847c;

    /* renamed from: d, reason: collision with root package name */
    public int f14848d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14849e;

    /* renamed from: k, reason: collision with root package name */
    public float f14855k;

    /* renamed from: l, reason: collision with root package name */
    public String f14856l;

    /* renamed from: o, reason: collision with root package name */
    public Layout.Alignment f14859o;

    /* renamed from: p, reason: collision with root package name */
    public Layout.Alignment f14860p;

    /* renamed from: r, reason: collision with root package name */
    public C1503b f14862r;

    /* renamed from: f, reason: collision with root package name */
    public int f14850f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f14851g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f14852h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f14853i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f14854j = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f14857m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f14858n = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f14861q = -1;

    /* renamed from: s, reason: collision with root package name */
    public float f14863s = Float.MAX_VALUE;

    public final void a(C1508g c1508g) {
        int i5;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c1508g != null) {
            if (!this.f14847c && c1508g.f14847c) {
                this.f14846b = c1508g.f14846b;
                this.f14847c = true;
            }
            if (this.f14852h == -1) {
                this.f14852h = c1508g.f14852h;
            }
            if (this.f14853i == -1) {
                this.f14853i = c1508g.f14853i;
            }
            if (this.f14845a == null && (str = c1508g.f14845a) != null) {
                this.f14845a = str;
            }
            if (this.f14850f == -1) {
                this.f14850f = c1508g.f14850f;
            }
            if (this.f14851g == -1) {
                this.f14851g = c1508g.f14851g;
            }
            if (this.f14858n == -1) {
                this.f14858n = c1508g.f14858n;
            }
            if (this.f14859o == null && (alignment2 = c1508g.f14859o) != null) {
                this.f14859o = alignment2;
            }
            if (this.f14860p == null && (alignment = c1508g.f14860p) != null) {
                this.f14860p = alignment;
            }
            if (this.f14861q == -1) {
                this.f14861q = c1508g.f14861q;
            }
            if (this.f14854j == -1) {
                this.f14854j = c1508g.f14854j;
                this.f14855k = c1508g.f14855k;
            }
            if (this.f14862r == null) {
                this.f14862r = c1508g.f14862r;
            }
            if (this.f14863s == Float.MAX_VALUE) {
                this.f14863s = c1508g.f14863s;
            }
            if (!this.f14849e && c1508g.f14849e) {
                this.f14848d = c1508g.f14848d;
                this.f14849e = true;
            }
            if (this.f14857m != -1 || (i5 = c1508g.f14857m) == -1) {
                return;
            }
            this.f14857m = i5;
        }
    }
}
