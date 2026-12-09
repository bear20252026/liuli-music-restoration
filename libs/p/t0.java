package p;

import N.C0346d;
import N.C0349e0;
import N.C0353g0;
import N.C0357i0;
import N.U0;

/* loaded from: classes.dex */
public final class t0 implements U0 {

    /* renamed from: A, reason: collision with root package name */
    public final C1251g0 f13505A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ v0 f13506B;

    /* renamed from: n, reason: collision with root package name */
    public final B0 f13507n;

    /* renamed from: o, reason: collision with root package name */
    public final C0357i0 f13508o;

    /* renamed from: p, reason: collision with root package name */
    public final C0357i0 f13509p;

    /* renamed from: q, reason: collision with root package name */
    public final C0357i0 f13510q;

    /* renamed from: r, reason: collision with root package name */
    public S f13511r;

    /* renamed from: s, reason: collision with root package name */
    public o0 f13512s;

    /* renamed from: t, reason: collision with root package name */
    public final C0357i0 f13513t;

    /* renamed from: u, reason: collision with root package name */
    public final C0349e0 f13514u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13515v;

    /* renamed from: w, reason: collision with root package name */
    public final C0357i0 f13516w;

    /* renamed from: x, reason: collision with root package name */
    public r f13517x;

    /* renamed from: y, reason: collision with root package name */
    public final C0353g0 f13518y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f13519z;

    public t0(v0 v0Var, Object obj, r rVar, B0 b02) {
        this.f13506B = v0Var;
        this.f13507n = b02;
        N.V v4 = N.V.f5595s;
        C0357i0 Q4 = C0346d.Q(obj, v4);
        this.f13508o = Q4;
        Object obj2 = null;
        C0357i0 Q5 = C0346d.Q(AbstractC1244d.q(0.0f, 0.0f, null, 7), v4);
        this.f13509p = Q5;
        this.f13510q = C0346d.Q(new o0((InterfaceC1233B) Q5.getValue(), b02, obj, Q4.getValue(), rVar), v4);
        this.f13513t = C0346d.Q(Boolean.TRUE, v4);
        this.f13514u = C0346d.N(-1.0f);
        this.f13516w = C0346d.Q(obj, v4);
        this.f13517x = rVar;
        this.f13518y = C0346d.P(a().d());
        Float f5 = (Float) L0.f13250a.get(b02);
        if (f5 != null) {
            float floatValue = f5.floatValue();
            r rVar2 = (r) b02.f13180a.invoke(obj);
            int b5 = rVar2.b();
            for (int i5 = 0; i5 < b5; i5++) {
                rVar2.e(floatValue, i5);
            }
            obj2 = this.f13507n.f13181b.invoke(rVar2);
        }
        this.f13505A = AbstractC1244d.q(0.0f, 0.0f, obj2, 3);
    }

    public final o0 a() {
        return (o0) this.f13510q.getValue();
    }

    public final float b() {
        return this.f13514u.j();
    }

    public final void c(long j5) {
        if (b() == -1.0f) {
            this.f13519z = true;
            if (C3.l.a(a().f13463c, a().f13464d)) {
                d(a().f13463c);
            } else {
                d(a().c(j5));
                this.f13517x = a().g(j5);
            }
        }
    }

    public final void d(Object obj) {
        this.f13516w.setValue(obj);
    }

    public final void e(Object obj, boolean z4) {
        o0 o0Var = this.f13512s;
        Object obj2 = o0Var != null ? o0Var.f13463c : null;
        C0357i0 c0357i0 = this.f13508o;
        boolean a5 = C3.l.a(obj2, c0357i0.getValue());
        C0353g0 c0353g0 = this.f13518y;
        C0357i0 c0357i02 = this.f13510q;
        if (a5) {
            c0357i02.setValue(new o0(this.f13505A, this.f13507n, obj, obj, this.f13517x.c()));
            this.f13515v = true;
            c0353g0.k(a().d());
            return;
        }
        C0357i0 c0357i03 = this.f13509p;
        InterfaceC1233B interfaceC1233B = (!z4 || this.f13519z) ? (InterfaceC1233B) c0357i03.getValue() : ((InterfaceC1233B) c0357i03.getValue()) instanceof C1251g0 ? (InterfaceC1233B) c0357i03.getValue() : this.f13505A;
        v0 v0Var = this.f13506B;
        long j5 = 0;
        c0357i02.setValue(new o0(v0Var.e() <= 0 ? interfaceC1233B : new C1253h0(interfaceC1233B, v0Var.e()), this.f13507n, obj, c0357i0.getValue(), this.f13517x));
        c0353g0.k(a().d());
        this.f13515v = false;
        Boolean bool = Boolean.TRUE;
        C0357i0 c0357i04 = v0Var.f13538h;
        c0357i04.setValue(bool);
        if (v0Var.g()) {
            X.s sVar = v0Var.f13539i;
            int size = sVar.size();
            for (int i5 = 0; i5 < size; i5++) {
                t0 t0Var = (t0) sVar.get(i5);
                j5 = Math.max(j5, t0Var.f13518y.j());
                t0Var.c(v0Var.f13542l);
            }
            c0357i04.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, InterfaceC1233B interfaceC1233B) {
        this.f13508o.setValue(obj2);
        this.f13509p.setValue(interfaceC1233B);
        if (C3.l.a(a().f13464d, obj) && C3.l.a(a().f13463c, obj2)) {
            return;
        }
        e(obj, false);
    }

    @Override // N.U0
    public final Object getValue() {
        return this.f13516w.getValue();
    }

    public final void h(Object obj, InterfaceC1233B interfaceC1233B) {
        if (this.f13515v) {
            o0 o0Var = this.f13512s;
            if (C3.l.a(obj, o0Var != null ? o0Var.f13463c : null)) {
                return;
            }
        }
        C0357i0 c0357i0 = this.f13508o;
        boolean a5 = C3.l.a(c0357i0.getValue(), obj);
        C0349e0 c0349e0 = this.f13514u;
        if (a5 && c0349e0.j() == -1.0f) {
            return;
        }
        c0357i0.setValue(obj);
        this.f13509p.setValue(interfaceC1233B);
        Object value = c0349e0.j() == -3.0f ? obj : this.f13516w.getValue();
        C0357i0 c0357i02 = this.f13513t;
        e(value, !((Boolean) c0357i02.getValue()).booleanValue());
        c0357i02.setValue(Boolean.valueOf(c0349e0.j() == -3.0f));
        if (c0349e0.j() >= 0.0f) {
            d(a().c(c0349e0.j() * ((float) a().d())));
        } else if (c0349e0.j() == -3.0f) {
            d(obj);
        }
        this.f13515v = false;
        c0349e0.k(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.f13516w.getValue() + ", target: " + this.f13508o.getValue() + ", spec: " + ((InterfaceC1233B) this.f13509p.getValue());
    }
}
