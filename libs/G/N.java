package G;

import C.C0081j0;
import C.InterfaceC0100t0;
import C.R0;
import N.C0357i0;
import a.AbstractC0474a;
import f0.C0699c;
import o0.C1214b;
import o0.InterfaceC1213a;

/* loaded from: classes.dex */
public final class N implements InterfaceC0100t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f2551b;

    public /* synthetic */ N(P p4, int i5) {
        this.f2550a = i5;
        this.f2551b = p4;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void j() {
    }

    @Override // C.InterfaceC0100t0
    public final void a() {
        switch (this.f2550a) {
            case 0:
                P p4 = this.f2551b;
                P.b(p4, null);
                P.a(p4, null);
                return;
            default:
                i();
                return;
        }
    }

    @Override // C.InterfaceC0100t0
    public final void b() {
        switch (this.f2550a) {
            case 0:
                P p4 = this.f2551b;
                P.b(p4, null);
                P.a(p4, null);
                return;
            default:
                return;
        }
    }

    @Override // C.InterfaceC0100t0
    public final void c(long j5) {
        R0 d5;
        R0 d6;
        R0 d7;
        switch (this.f2550a) {
            case 0:
                P p4 = this.f2551b;
                long k5 = p4.k(true);
                float f5 = C.f2512a;
                long r5 = e3.d.r(C0699c.d(k5), C0699c.e(k5) - 1.0f);
                C0081j0 c0081j0 = p4.f2557d;
                if (c0081j0 == null || (d5 = c0081j0.d()) == null) {
                    return;
                }
                long e5 = d5.e(r5);
                p4.f2566m = e5;
                p4.f2570q.setValue(new C0699c(e5));
                p4.f2568o = 0L;
                p4.f2569p.setValue(C.V.f820n);
                p4.u(false);
                return;
            default:
                P p5 = this.f2551b;
                if (p5.j()) {
                    C0357i0 c0357i0 = p5.f2569p;
                    if (((C.V) c0357i0.getValue()) != null) {
                        return;
                    }
                    c0357i0.setValue(C.V.f822p);
                    p5.f2571r = -1;
                    p5.m();
                    C0081j0 c0081j02 = p5.f2557d;
                    if (c0081j02 == null || (d7 = c0081j02.d()) == null || !d7.c(j5)) {
                        C0081j0 c0081j03 = p5.f2557d;
                        if (c0081j03 != null && (d6 = c0081j03.d()) != null) {
                            int a5 = p5.f2555b.a(d6.b(j5, true));
                            N0.y e6 = P.e(p5.l().f5906a, J2.a.w(a5, a5));
                            p5.h(false);
                            InterfaceC1213a interfaceC1213a = p5.f2562i;
                            if (interfaceC1213a != null) {
                                ((C1214b) interfaceC1213a).a();
                            }
                            p5.f2556c.invoke(e6);
                        }
                    } else {
                        if (p5.l().f5906a.f2873a.length() == 0) {
                            return;
                        }
                        p5.h(false);
                        p5.f2567n = Integer.valueOf((int) (P.c(p5, N0.y.a(p5.l(), null, H0.I.f2846b, 5), j5, true, false, r.f2652e, true) >> 32));
                    }
                    p5.r(C.W.f824n);
                    p5.f2566m = j5;
                    p5.f2570q.setValue(new C0699c(j5));
                    p5.f2568o = 0L;
                    return;
                }
                return;
        }
    }

    @Override // C.InterfaceC0100t0
    public final void d() {
        int i5 = this.f2550a;
    }

    @Override // C.InterfaceC0100t0
    public final void e(long j5) {
        R0 d5;
        InterfaceC1213a interfaceC1213a;
        R0 d6;
        switch (this.f2550a) {
            case 0:
                P p4 = this.f2551b;
                p4.f2568o = C0699c.h(p4.f2568o, j5);
                C0081j0 c0081j0 = p4.f2557d;
                if (c0081j0 == null || (d5 = c0081j0.d()) == null) {
                    return;
                }
                p4.f2570q.setValue(new C0699c(C0699c.h(p4.f2566m, p4.f2568o)));
                N0.s sVar = p4.f2555b;
                C0699c i5 = p4.i();
                C3.l.c(i5);
                int a5 = sVar.a(d5.b(i5.f9515a, true));
                long w4 = J2.a.w(a5, a5);
                if (H0.I.a(w4, p4.l().f5907b)) {
                    return;
                }
                C0081j0 c0081j02 = p4.f2557d;
                if ((c0081j02 == null || ((Boolean) c0081j02.f931q.getValue()).booleanValue()) && (interfaceC1213a = p4.f2562i) != null) {
                    ((C1214b) interfaceC1213a).a();
                }
                p4.f2556c.invoke(P.e(p4.l().f5906a, w4));
                return;
            default:
                P p5 = this.f2551b;
                if (!p5.j() || p5.l().f5906a.f2873a.length() == 0) {
                    return;
                }
                p5.f2568o = C0699c.h(p5.f2568o, j5);
                C0081j0 c0081j03 = p5.f2557d;
                if (c0081j03 != null && (d6 = c0081j03.d()) != null) {
                    p5.f2570q.setValue(new C0699c(C0699c.h(p5.f2566m, p5.f2568o)));
                    Integer num = p5.f2567n;
                    C0188q c0188q = r.f2652e;
                    if (num == null) {
                        C0699c i6 = p5.i();
                        C3.l.c(i6);
                        if (!d6.c(i6.f9515a)) {
                            int a6 = p5.f2555b.a(d6.b(p5.f2566m, true));
                            N0.s sVar2 = p5.f2555b;
                            C0699c i7 = p5.i();
                            C3.l.c(i7);
                            if (a6 == sVar2.a(d6.b(i7.f9515a, true))) {
                                c0188q = r.f2651d;
                            }
                            N0.y l5 = p5.l();
                            C0699c i8 = p5.i();
                            C3.l.c(i8);
                            P.c(p5, l5, i8.f9515a, false, false, c0188q, true);
                            int i9 = H0.I.f2847c;
                        }
                    }
                    Integer num2 = p5.f2567n;
                    int intValue = num2 != null ? num2.intValue() : d6.b(p5.f2566m, false);
                    C0699c i10 = p5.i();
                    C3.l.c(i10);
                    int b5 = d6.b(i10.f9515a, false);
                    if (p5.f2567n == null && intValue == b5) {
                        return;
                    }
                    N0.y l6 = p5.l();
                    C0699c i11 = p5.i();
                    C3.l.c(i11);
                    P.c(p5, l6, i11.f9515a, false, false, c0188q, true);
                    int i92 = H0.I.f2847c;
                }
                p5.u(false);
                return;
        }
    }

    public void i() {
        P p4 = this.f2551b;
        P.b(p4, null);
        p4.f2570q.setValue(null);
        p4.u(true);
        p4.f2567n = null;
        boolean b5 = H0.I.b(p4.l().f5907b);
        p4.r(b5 ? C.W.f826p : C.W.f825o);
        C0081j0 c0081j0 = p4.f2557d;
        if (c0081j0 != null) {
            c0081j0.f927m.setValue(Boolean.valueOf(!b5 && AbstractC0474a.D(p4, true)));
        }
        C0081j0 c0081j02 = p4.f2557d;
        if (c0081j02 != null) {
            c0081j02.f928n.setValue(Boolean.valueOf(!b5 && AbstractC0474a.D(p4, false)));
        }
        C0081j0 c0081j03 = p4.f2557d;
        if (c0081j03 == null) {
            return;
        }
        c0081j03.f929o.setValue(Boolean.valueOf(b5 && AbstractC0474a.D(p4, true)));
    }

    @Override // C.InterfaceC0100t0
    public final void onCancel() {
        switch (this.f2550a) {
            case 0:
                return;
            default:
                i();
                return;
        }
    }
}
