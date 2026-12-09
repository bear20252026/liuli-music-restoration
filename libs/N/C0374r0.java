package N;

/* renamed from: N.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0374r0 {

    /* renamed from: a, reason: collision with root package name */
    public int f5712a;

    /* renamed from: b, reason: collision with root package name */
    public C0381v f5713b;

    /* renamed from: c, reason: collision with root package name */
    public C0344c f5714c;

    /* renamed from: d, reason: collision with root package name */
    public B3.e f5715d;

    /* renamed from: e, reason: collision with root package name */
    public int f5716e;

    /* renamed from: f, reason: collision with root package name */
    public m.u f5717f;

    /* renamed from: g, reason: collision with root package name */
    public m.x f5718g;

    public C0374r0(C0381v c0381v) {
        this.f5713b = c0381v;
    }

    public static boolean a(F f5, m.x xVar) {
        C3.l.d(f5, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        L0 l02 = f5.f5500p;
        if (l02 == null) {
            l02 = V.f5595s;
        }
        return !l02.a(f5.k().f5487f, xVar.e(f5));
    }

    public final boolean b() {
        if (this.f5713b == null) {
            return false;
        }
        C0344c c0344c = this.f5714c;
        return c0344c != null ? c0344c.a() : false;
    }

    public final int c(Object obj) {
        int q5;
        C0381v c0381v = this.f5713b;
        if (c0381v == null || (q5 = c0381v.q(this, obj)) == 0) {
            return 1;
        }
        return q5;
    }

    public final void d() {
        C0381v c0381v = this.f5713b;
        if (c0381v != null) {
            c0381v.x();
        }
        this.f5713b = null;
        this.f5717f = null;
        this.f5718g = null;
    }

    public final void e(boolean z4) {
        if (z4) {
            this.f5712a |= 32;
        } else {
            this.f5712a &= -33;
        }
    }

    public final void f(B3.e eVar) {
        this.f5715d = eVar;
    }
}
