package G;

import C.C0081j0;
import C.InterfaceC0100t0;
import C.R0;
import f0.C0699c;

/* loaded from: classes.dex */
public final class O implements InterfaceC0100t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f2552a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2553b;

    public O(P p4, boolean z4) {
        this.f2552a = p4;
        this.f2553b = z4;
    }

    @Override // C.InterfaceC0100t0
    public final void a() {
        P p4 = this.f2552a;
        P.b(p4, null);
        P.a(p4, null);
        p4.u(true);
    }

    @Override // C.InterfaceC0100t0
    public final void b() {
        P p4 = this.f2552a;
        P.b(p4, null);
        P.a(p4, null);
        p4.u(true);
    }

    @Override // C.InterfaceC0100t0
    public final void c(long j5) {
    }

    @Override // C.InterfaceC0100t0
    public final void d() {
        R0 d5;
        boolean z4 = this.f2553b;
        C.V v4 = z4 ? C.V.f821o : C.V.f822p;
        P p4 = this.f2552a;
        P.b(p4, v4);
        long k5 = p4.k(z4);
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
        p4.f2571r = -1;
        C0081j0 c0081j02 = p4.f2557d;
        if (c0081j02 != null) {
            c0081j02.f931q.setValue(Boolean.TRUE);
        }
        p4.u(false);
    }

    @Override // C.InterfaceC0100t0
    public final void e(long j5) {
        P p4 = this.f2552a;
        long h5 = C0699c.h(p4.f2568o, j5);
        p4.f2568o = h5;
        p4.f2570q.setValue(new C0699c(C0699c.h(p4.f2566m, h5)));
        N0.y l5 = p4.l();
        C0699c i5 = p4.i();
        C3.l.c(i5);
        C0188q c0188q = r.f2654g;
        P.c(p4, l5, i5.f9515a, false, this.f2553b, c0188q, true);
        p4.u(false);
    }

    @Override // C.InterfaceC0100t0
    public final void onCancel() {
    }
}
