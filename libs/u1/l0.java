package u1;

import c3.AbstractC0582K;
import c3.C0579H;
import c3.C0580I;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class l0 {

    /* renamed from: A, reason: collision with root package name */
    public HashMap f15282A;

    /* renamed from: B, reason: collision with root package name */
    public HashSet f15283B;

    /* renamed from: e, reason: collision with root package name */
    public int f15288e;

    /* renamed from: f, reason: collision with root package name */
    public int f15289f;

    /* renamed from: g, reason: collision with root package name */
    public int f15290g;

    /* renamed from: h, reason: collision with root package name */
    public int f15291h;

    /* renamed from: l, reason: collision with root package name */
    public AbstractC0582K f15295l;

    /* renamed from: m, reason: collision with root package name */
    public int f15296m;

    /* renamed from: n, reason: collision with root package name */
    public AbstractC0582K f15297n;

    /* renamed from: o, reason: collision with root package name */
    public int f15298o;

    /* renamed from: p, reason: collision with root package name */
    public int f15299p;

    /* renamed from: q, reason: collision with root package name */
    public int f15300q;

    /* renamed from: r, reason: collision with root package name */
    public AbstractC0582K f15301r;

    /* renamed from: s, reason: collision with root package name */
    public k0 f15302s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC0582K f15303t;

    /* renamed from: u, reason: collision with root package name */
    public int f15304u;

    /* renamed from: v, reason: collision with root package name */
    public int f15305v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15306w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f15307x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f15308y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f15309z;

    /* renamed from: a, reason: collision with root package name */
    public int f15284a = Integer.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public int f15285b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f15286c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f15287d = Integer.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public int f15292i = Integer.MAX_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public int f15293j = Integer.MAX_VALUE;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15294k = true;

    public l0() {
        C0580I c0580i = AbstractC0582K.f8806o;
        c3.f0 f0Var = c3.f0.f8859r;
        this.f15295l = f0Var;
        this.f15296m = 0;
        this.f15297n = f0Var;
        this.f15298o = 0;
        this.f15299p = Integer.MAX_VALUE;
        this.f15300q = Integer.MAX_VALUE;
        this.f15301r = f0Var;
        this.f15302s = k0.f15270d;
        this.f15303t = f0Var;
        this.f15304u = 0;
        this.f15305v = 0;
        this.f15306w = false;
        this.f15307x = false;
        this.f15308y = false;
        this.f15309z = false;
        this.f15282A = new HashMap();
        this.f15283B = new HashSet();
    }

    public static c3.f0 e(String[] strArr) {
        C0579H j5 = AbstractC0582K.j();
        for (String str : strArr) {
            str.getClass();
            j5.a(x1.y.G(str));
        }
        return j5.h();
    }

    public void a(i0 i0Var) {
        this.f15282A.put(i0Var.f15256a, i0Var);
    }

    public m0 b() {
        return new m0(this);
    }

    public l0 c() {
        this.f15282A.clear();
        return this;
    }

    public final void d(m0 m0Var) {
        this.f15284a = m0Var.f15346a;
        this.f15285b = m0Var.f15347b;
        this.f15286c = m0Var.f15348c;
        this.f15287d = m0Var.f15349d;
        this.f15288e = m0Var.f15350e;
        this.f15289f = m0Var.f15351f;
        this.f15290g = m0Var.f15352g;
        this.f15291h = m0Var.f15353h;
        this.f15292i = m0Var.f15354i;
        this.f15293j = m0Var.f15355j;
        this.f15294k = m0Var.f15356k;
        this.f15295l = m0Var.f15357l;
        this.f15296m = m0Var.f15358m;
        this.f15297n = m0Var.f15359n;
        this.f15298o = m0Var.f15360o;
        this.f15299p = m0Var.f15361p;
        this.f15300q = m0Var.f15362q;
        this.f15301r = m0Var.f15363r;
        this.f15302s = m0Var.f15364s;
        this.f15303t = m0Var.f15365t;
        this.f15304u = m0Var.f15366u;
        this.f15305v = m0Var.f15367v;
        this.f15306w = m0Var.f15368w;
        this.f15307x = m0Var.f15369x;
        this.f15308y = m0Var.f15370y;
        this.f15309z = m0Var.f15371z;
        this.f15283B = new HashSet(m0Var.f15345B);
        this.f15282A = new HashMap(m0Var.f15344A);
    }

    public l0 f(int i5, int i6) {
        this.f15292i = i5;
        this.f15293j = i6;
        this.f15294k = true;
        return this;
    }
}
