package p;

import N.C0346d;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final P.d f13236a = new P.d(new G[16]);

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f13237b;

    /* renamed from: c, reason: collision with root package name */
    public long f13238c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f13239d;

    public J() {
        Boolean bool = Boolean.FALSE;
        N.V v4 = N.V.f5595s;
        this.f13237b = C0346d.Q(bool, v4);
        this.f13238c = Long.MIN_VALUE;
        this.f13239d = C0346d.Q(Boolean.TRUE, v4);
    }

    public final void a(int i5, C0372q c0372q) {
        int i6;
        c0372q.Z(-318043801);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(this) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (N4 == v4) {
                N4 = C0346d.Q(null, N.V.f5595s);
                c0372q.h0(N4);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
            if (((Boolean) this.f13239d.getValue()).booleanValue() || ((Boolean) this.f13237b.getValue()).booleanValue()) {
                c0372q.X(1719915818);
                boolean i7 = c0372q.i(this);
                Object N5 = c0372q.N();
                if (i7 || N5 == v4) {
                    N5 = new I(interfaceC0341a0, this, null);
                    c0372q.h0(N5);
                }
                C0346d.e((B3.e) N5, c0372q, this);
                c0372q.q(false);
            } else {
                c0372q.X(1721436120);
                c0372q.q(false);
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.S(i5, 6, this);
        }
    }
}
