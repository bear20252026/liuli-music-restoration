package q;

import C.C0074g;
import D1.C0139y;
import N.C0346d;
import N.C0351f0;
import N.C0357i0;
import N3.AbstractC0419y;
import e0.InterfaceC0660c;
import p.AbstractC1244d;
import p.C1242c;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import y0.AbstractC1753f;
import y0.InterfaceC1762o;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class m0 extends Z.n implements InterfaceC1769w, InterfaceC1762o, InterfaceC0660c {

    /* renamed from: A, reason: collision with root package name */
    public int f13832A;

    /* renamed from: B, reason: collision with root package name */
    public int f13833B;

    /* renamed from: C, reason: collision with root package name */
    public int f13834C;

    /* renamed from: D, reason: collision with root package name */
    public float f13835D;

    /* renamed from: E, reason: collision with root package name */
    public final C0351f0 f13836E = C0346d.O(0);

    /* renamed from: F, reason: collision with root package name */
    public final C0351f0 f13837F = C0346d.O(0);

    /* renamed from: G, reason: collision with root package name */
    public final C0357i0 f13838G;
    public N3.m0 H;
    public final C0357i0 I;

    /* renamed from: J, reason: collision with root package name */
    public final C0357i0 f13839J;

    /* renamed from: K, reason: collision with root package name */
    public final C1242c f13840K;

    /* renamed from: L, reason: collision with root package name */
    public final N.F f13841L;

    public m0(int i5, int i6, int i7, int i8, C0139y c0139y, float f5) {
        this.f13832A = i5;
        this.f13833B = i7;
        this.f13834C = i8;
        this.f13835D = f5;
        Boolean bool = Boolean.FALSE;
        N.V v4 = N.V.f5595s;
        this.f13838G = C0346d.Q(bool, v4);
        this.I = C0346d.Q(c0139y, v4);
        this.f13839J = C0346d.Q(new C1338h0(i6), v4);
        this.f13840K = AbstractC1244d.a(0.0f);
        this.f13841L = C0346d.F(new C0074g(c0139y, 10, this));
    }

    @Override // Z.n
    public final void H0() {
        T0();
    }

    @Override // Z.n
    public final void I0() {
        N3.m0 m0Var = this.H;
        if (m0Var != null) {
            m0Var.c(null);
        }
        this.H = null;
    }

    public final int P0() {
        return this.f13837F.j();
    }

    public final int Q0() {
        return this.f13836E.j();
    }

    public final float R0() {
        float signum = Math.signum(this.f13835D);
        int ordinal = AbstractC1753f.t(this).f16952E.ordinal();
        int i5 = 1;
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            i5 = -1;
        }
        return signum * i5;
    }

    public final int S0() {
        return ((Number) this.f13841L.getValue()).intValue();
    }

    public final void T0() {
        N3.m0 m0Var = this.H;
        if (m0Var != null) {
            m0Var.c(null);
        }
        if (this.f7945z) {
            this.H = AbstractC0419y.s(D0(), null, null, new j0(m0Var, this, null), 3);
        }
    }

    @Override // e0.InterfaceC0660c
    public final void U(e0.r rVar) {
        int ordinal = rVar.ordinal();
        boolean z4 = true;
        if (ordinal != 0 && ordinal != 1 && ordinal != 2) {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            z4 = false;
        }
        this.f13838G.setValue(Boolean.valueOf(z4));
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.c(Integer.MAX_VALUE);
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.e0(i5);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(T0.a.a(j5, 0, Integer.MAX_VALUE, 0, 0, 13));
        int N4 = J2.a.N(j5, b5.f16034n);
        C0351f0 c0351f0 = this.f13837F;
        c0351f0.k(N4);
        this.f13836E.k(b5.f16034n);
        return interfaceC1618L.l(c0351f0.j(), b5.f16035o, C1315w.f13648n, new r(b5, 3, this));
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.g0(Integer.MAX_VALUE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0072, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
    
        if (((java.lang.Number) r0.d()).floatValue() > S0()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0070, code lost:
    
        if (((java.lang.Number) r0.d()).floatValue() > ((S0() + r5.j()) - r3.j())) goto L15;
     */
    @Override // y0.InterfaceC1762o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(y0.F r13) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.m0.g(y0.F):void");
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return 0;
    }
}
