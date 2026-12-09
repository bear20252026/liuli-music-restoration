package l2;

import Q1.AbstractC0430b;
import Q1.C0439k;
import Q1.o;
import Q1.p;
import Q1.q;
import u1.N;
import x1.r;
import x1.y;

/* renamed from: l2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0949d implements o {

    /* renamed from: a, reason: collision with root package name */
    public q f11041a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0953h f11042b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11043c;

    @Override // Q1.o
    public final void a() {
    }

    public final boolean c(C0439k c0439k) {
        boolean z4;
        C0950e c0950e = new C0950e();
        if (c0950e.a(c0439k, true) && (c0950e.f11044a & 2) == 2) {
            int min = Math.min(c0950e.f11048e, 8);
            r rVar = new r(min);
            c0439k.i(rVar.f16706a, 0, min, false);
            rVar.G(0);
            if (rVar.a() >= 5 && rVar.u() == 127 && rVar.w() == 1179402563) {
                this.f11042b = new AbstractC0953h();
            } else {
                rVar.G(0);
                try {
                    z4 = AbstractC0430b.t(1, rVar, true);
                } catch (N unused) {
                    z4 = false;
                }
                if (z4) {
                    this.f11042b = new AbstractC0953h();
                } else {
                    rVar.G(0);
                    if (C0952g.e(rVar, C0952g.f11051o)) {
                        this.f11042b = new AbstractC0953h();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        AbstractC0953h abstractC0953h = this.f11042b;
        if (abstractC0953h != null) {
            A1.q qVar = abstractC0953h.f11054a;
            C0950e c0950e = (C0950e) qVar.f107q;
            c0950e.f11044a = 0;
            c0950e.f11045b = 0L;
            c0950e.f11046c = 0;
            c0950e.f11047d = 0;
            c0950e.f11048e = 0;
            ((r) qVar.f108r).D(0);
            qVar.f104n = -1;
            qVar.f106p = false;
            if (j5 == 0) {
                abstractC0953h.d(!abstractC0953h.f11065l);
                return;
            }
            if (abstractC0953h.f11061h != 0) {
                long j7 = (abstractC0953h.f11062i * j6) / 1000000;
                abstractC0953h.f11058e = j7;
                InterfaceC0951f interfaceC0951f = abstractC0953h.f11057d;
                int i5 = y.f16720a;
                interfaceC0951f.j(j7);
                abstractC0953h.f11061h = 2;
            }
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        try {
            return c((C0439k) pVar);
        } catch (N unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0188  */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r21, Q1.s r22) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.C0949d.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f11041a = qVar;
    }
}
