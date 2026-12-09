package y0;

import f1.AbstractC0703a;
import g0.C0743u;
import j0.C0839b;
import w0.AbstractC1624S;
import w0.C1635e;
import w0.C1646p;
import w0.InterfaceC1617K;
import z0.C1842s;

/* renamed from: y0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1771y extends Y {

    /* renamed from: b0, reason: collision with root package name */
    public static final x1.q f17213b0;

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceC1769w f17214Y;

    /* renamed from: Z, reason: collision with root package name */
    public N f17215Z;

    /* renamed from: a0, reason: collision with root package name */
    public C1635e f17216a0;

    static {
        x1.q g5 = g0.L.g();
        int i5 = C0743u.f9688h;
        g5.j(C0743u.f9685e);
        g5.r(1.0f);
        g5.s(1);
        f17213b0 = g5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1771y(D d5, InterfaceC1769w interfaceC1769w) {
        super(d5);
        this.f17214Y = interfaceC1769w;
        this.f17215Z = d5.f16967p != null ? new C1770x(this) : null;
        if ((((Z.n) interfaceC1769w).f7933n.f7935p & 512) == 0) {
            this.f17216a0 = null;
        } else {
            AbstractC0703a.r(interfaceC1769w);
            throw null;
        }
    }

    @Override // y0.Y
    public final void S0() {
        if (this.f17215Z == null) {
            this.f17215Z = new C1770x(this);
        }
    }

    @Override // y0.Y
    public final N V0() {
        return this.f17215Z;
    }

    @Override // y0.Y
    public final Z.n X0() {
        return ((Z.n) this.f17214Y).f7933n;
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        if (this.f17216a0 != null) {
            C3.l.c(this.f17111A);
            throw null;
        }
        InterfaceC1769w interfaceC1769w = this.f17214Y;
        Y y2 = this.f17111A;
        C3.l.c(y2);
        return interfaceC1769w.h(this, y2, i5);
    }

    @Override // w0.InterfaceC1615I
    public final AbstractC1624S b(long j5) {
        p0(j5);
        C1635e c1635e = this.f17216a0;
        if (c1635e == null) {
            InterfaceC1769w interfaceC1769w = this.f17214Y;
            Y y2 = this.f17111A;
            C3.l.c(y2);
            n1(interfaceC1769w.e(this, y2, j5));
            h1();
            return this;
        }
        N n5 = c1635e.f16067n.f17215Z;
        C3.l.c(n5);
        InterfaceC1617K G02 = n5.G0();
        G02.l();
        G02.d();
        throw null;
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        if (this.f17216a0 != null) {
            C3.l.c(this.f17111A);
            throw null;
        }
        InterfaceC1769w interfaceC1769w = this.f17214Y;
        Y y2 = this.f17111A;
        C3.l.c(y2);
        return interfaceC1769w.b(this, y2, i5);
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        if (this.f17216a0 != null) {
            C3.l.c(this.f17111A);
            throw null;
        }
        InterfaceC1769w interfaceC1769w = this.f17214Y;
        Y y2 = this.f17111A;
        C3.l.c(y2);
        return interfaceC1769w.c(this, y2, i5);
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        if (this.f17216a0 != null) {
            C3.l.c(this.f17111A);
            throw null;
        }
        InterfaceC1769w interfaceC1769w = this.f17214Y;
        Y y2 = this.f17111A;
        C3.l.c(y2);
        return interfaceC1769w.f(this, y2, i5);
    }

    @Override // y0.Y
    public final void j1(g0.r rVar, C0839b c0839b) {
        Y y2 = this.f17111A;
        C3.l.c(y2);
        y2.P0(rVar, c0839b);
        if (((C1842s) G.a(this.f17128y)).getShowLayoutBounds()) {
            Q0(rVar, f17213b0);
        }
    }

    @Override // w0.AbstractC1624S
    public final void k0(long j5, float f5, B3.c cVar) {
        if (this.f17129z) {
            N V0 = V0();
            C3.l.c(V0);
            l1(V0.f17070z, f5, cVar, null);
        } else {
            l1(j5, f5, cVar, null);
        }
        v1();
    }

    @Override // y0.Y
    public final void k1(long j5, float f5, C0839b c0839b) {
        if (this.f17129z) {
            N V0 = V0();
            C3.l.c(V0);
            l1(V0.f17070z, f5, null, c0839b);
        } else {
            l1(j5, f5, null, c0839b);
        }
        v1();
    }

    @Override // y0.M
    public final int q0(C1646p c1646p) {
        N n5 = this.f17215Z;
        if (n5 == null) {
            return AbstractC1753f.c(this, c1646p);
        }
        Integer num = (Integer) n5.f17068D.get(c1646p);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    public final void v1() {
        if (this.f17060t) {
            return;
        }
        i1();
        if (this.f17216a0 != null) {
            C3.l.c(this.f17215Z);
            throw null;
        }
        G0().n();
        Y y2 = this.f17111A;
        C3.l.c(y2);
        y2.f17129z = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w1(InterfaceC1769w interfaceC1769w) {
        if (!C3.l.a(interfaceC1769w, this.f17214Y)) {
            if ((((Z.n) interfaceC1769w).f7933n.f7935p & 512) != 0) {
                AbstractC0703a.p(interfaceC1769w);
                C1635e c1635e = this.f17216a0;
                if (c1635e != null) {
                    AbstractC0703a.p(interfaceC1769w);
                } else {
                    AbstractC0703a.p(interfaceC1769w);
                    c1635e = new C1635e(this);
                }
                this.f17216a0 = c1635e;
            } else {
                this.f17216a0 = null;
            }
        }
        this.f17214Y = interfaceC1769w;
    }
}
