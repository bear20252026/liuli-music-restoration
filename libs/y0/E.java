package y0;

import f0.C0699c;
import java.util.HashMap;
import java.util.Map;
import p3.AbstractC1288B;
import r.C1370d;
import w0.AbstractC1633c;
import w0.C1646p;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1748a f16978a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16980c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16981d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16982e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16983f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16984g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1748a f16985h;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16987j;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16979b = true;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f16986i = new HashMap();

    public E(InterfaceC1748a interfaceC1748a, int i5) {
        this.f16987j = i5;
        this.f16978a = interfaceC1748a;
    }

    public static final void a(E e5, C1646p c1646p, int i5, Y y2) {
        e5.getClass();
        float f5 = i5;
        long r5 = e3.d.r(f5, f5);
        while (true) {
            r5 = e5.b(y2, r5);
            y2 = y2.f17112B;
            C3.l.c(y2);
            if (y2.equals(e5.f16978a.n())) {
                break;
            } else if (e5.c(y2).containsKey(c1646p)) {
                float d5 = e5.d(y2, c1646p);
                r5 = e3.d.r(d5, d5);
            }
        }
        int round = Math.round(c1646p instanceof C1646p ? C0699c.e(r5) : C0699c.d(r5));
        HashMap hashMap = e5.f16986i;
        if (hashMap.containsKey(c1646p)) {
            int intValue = ((Number) AbstractC1288B.E(c1646p, hashMap)).intValue();
            C1646p c1646p2 = AbstractC1633c.f16057a;
            round = ((Number) c1646p.f16083a.invoke(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
        }
        hashMap.put(c1646p, Integer.valueOf(round));
    }

    public final long b(Y y2, long j5) {
        switch (this.f16987j) {
            case 0:
                g0.O o5 = Y.f17106T;
                return y2.q1(j5, true);
            default:
                N V0 = y2.V0();
                C3.l.c(V0);
                long j6 = V0.f17070z;
                return C0699c.h(e3.d.r((int) (j6 >> 32), (int) (j6 & 4294967295L)), j5);
        }
    }

    public final Map c(Y y2) {
        switch (this.f16987j) {
            case 0:
                return y2.G0().m();
            default:
                N V0 = y2.V0();
                C3.l.c(V0);
                return V0.G0().m();
        }
    }

    public final int d(Y y2, C1646p c1646p) {
        switch (this.f16987j) {
            case 0:
                return y2.v0(c1646p);
            default:
                N V0 = y2.V0();
                C3.l.c(V0);
                return V0.v0(c1646p);
        }
    }

    public final boolean e() {
        return this.f16980c || this.f16982e || this.f16983f || this.f16984g;
    }

    public final boolean f() {
        i();
        return this.f16985h != null;
    }

    public final void g() {
        this.f16979b = true;
        InterfaceC1748a interfaceC1748a = this.f16978a;
        InterfaceC1748a q5 = interfaceC1748a.q();
        if (q5 == null) {
            return;
        }
        if (this.f16980c) {
            q5.b0();
        } else if (this.f16982e || this.f16981d) {
            q5.requestLayout();
        }
        if (this.f16983f) {
            interfaceC1748a.b0();
        }
        if (this.f16984g) {
            interfaceC1748a.requestLayout();
        }
        q5.m().g();
    }

    public final void h() {
        HashMap hashMap = this.f16986i;
        hashMap.clear();
        C1370d c1370d = new C1370d(9, this);
        InterfaceC1748a interfaceC1748a = this.f16978a;
        interfaceC1748a.k(c1370d);
        hashMap.putAll(c(interfaceC1748a.n()));
        this.f16979b = false;
    }

    public final void i() {
        E m2;
        E m5;
        boolean e5 = e();
        InterfaceC1748a interfaceC1748a = this.f16978a;
        if (!e5) {
            InterfaceC1748a q5 = interfaceC1748a.q();
            if (q5 == null) {
                return;
            }
            interfaceC1748a = q5.m().f16985h;
            if (interfaceC1748a == null || !interfaceC1748a.m().e()) {
                InterfaceC1748a interfaceC1748a2 = this.f16985h;
                if (interfaceC1748a2 == null || interfaceC1748a2.m().e()) {
                    return;
                }
                InterfaceC1748a q6 = interfaceC1748a2.q();
                if (q6 != null && (m5 = q6.m()) != null) {
                    m5.i();
                }
                InterfaceC1748a q7 = interfaceC1748a2.q();
                interfaceC1748a = (q7 == null || (m2 = q7.m()) == null) ? null : m2.f16985h;
            }
        }
        this.f16985h = interfaceC1748a;
    }
}
