package d0;

import C.P0;
import Z.n;
import e4.AbstractC0691c;
import f0.C0702f;
import g0.C0735l;
import h1.C0792h;
import i0.C0809b;
import l0.AbstractC0944b;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.AbstractC1629X;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1642l;
import w0.InterfaceC1647q;
import y0.F;
import y0.InterfaceC1762o;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class i extends n implements InterfaceC1769w, InterfaceC1762o {

    /* renamed from: A, reason: collision with root package name */
    public AbstractC0944b f9157A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f9158B;

    /* renamed from: C, reason: collision with root package name */
    public Z.c f9159C;

    /* renamed from: D, reason: collision with root package name */
    public InterfaceC1642l f9160D;

    /* renamed from: E, reason: collision with root package name */
    public float f9161E;

    /* renamed from: F, reason: collision with root package name */
    public C0735l f9162F;

    public static boolean Q0(long j5) {
        if (!C0702f.a(j5, 9205357640488583168L)) {
            float b5 = C0702f.b(j5);
            if (!Float.isInfinite(b5) && !Float.isNaN(b5)) {
                return true;
            }
        }
        return false;
    }

    public static boolean R0(long j5) {
        if (!C0702f.a(j5, 9205357640488583168L)) {
            float d5 = C0702f.d(j5);
            if (!Float.isInfinite(d5) && !Float.isNaN(d5)) {
                return true;
            }
        }
        return false;
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    public final boolean P0() {
        return this.f9158B && this.f9157A.h() != 9205357640488583168L;
    }

    public final long S0(long j5) {
        boolean z4 = false;
        boolean z5 = T0.a.d(j5) && T0.a.c(j5);
        if (T0.a.f(j5) && T0.a.e(j5)) {
            z4 = true;
        }
        if ((!P0() && z5) || z4) {
            return T0.a.a(j5, T0.a.h(j5), 0, T0.a.g(j5), 0, 10);
        }
        long h5 = this.f9157A.h();
        long i5 = AbstractC0691c.i(J2.a.N(j5, R0(h5) ? Math.round(C0702f.d(h5)) : T0.a.j(j5)), J2.a.M(j5, Q0(h5) ? Math.round(C0702f.b(h5)) : T0.a.i(j5)));
        if (P0()) {
            long i6 = AbstractC0691c.i(!R0(this.f9157A.h()) ? C0702f.d(i5) : C0702f.d(this.f9157A.h()), !Q0(this.f9157A.h()) ? C0702f.b(i5) : C0702f.b(this.f9157A.h()));
            i5 = (C0702f.d(i5) == 0.0f || C0702f.b(i5) == 0.0f) ? 0L : AbstractC1629X.i(i6, this.f9160D.a(i6, i5));
        }
        return T0.a.a(j5, J2.a.N(j5, Math.round(C0702f.d(i5))), 0, J2.a.M(j5, Math.round(C0702f.b(i5))), 0, 10);
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (!P0()) {
            return interfaceC1615I.c(i5);
        }
        long S02 = S0(J2.a.t(i5, 0, 13));
        return Math.max(T0.a.i(S02), interfaceC1615I.c(i5));
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (!P0()) {
            return interfaceC1615I.e0(i5);
        }
        long S02 = S0(J2.a.t(0, i5, 7));
        return Math.max(T0.a.j(S02), interfaceC1615I.e0(i5));
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(S0(j5));
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new P0(b5, 4));
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (!P0()) {
            return interfaceC1615I.g0(i5);
        }
        long S02 = S0(J2.a.t(i5, 0, 13));
        return Math.max(T0.a.i(S02), interfaceC1615I.g0(i5));
    }

    @Override // y0.InterfaceC1762o
    public final void g(F f5) {
        long j5;
        float f6;
        float f7;
        long h5 = this.f9157A.h();
        long i5 = AbstractC0691c.i(R0(h5) ? C0702f.d(h5) : C0702f.d(f5.f16988n.d()), Q0(h5) ? C0702f.b(h5) : C0702f.b(f5.f16988n.d()));
        try {
            if (C0702f.d(f5.f16988n.d()) != 0.0f) {
                C0809b c0809b = f5.f16988n;
                if (C0702f.b(c0809b.d()) != 0.0f) {
                    j5 = AbstractC1629X.i(i5, this.f9160D.a(i5, c0809b.d()));
                    long j6 = j5;
                    Z.c cVar = this.f9159C;
                    long d5 = q0.c.d(Math.round(C0702f.d(j6)), Math.round(C0702f.b(j6)));
                    C0809b c0809b2 = f5.f16988n;
                    long a5 = cVar.a(d5, q0.c.d(Math.round(C0702f.d(c0809b2.d())), Math.round(C0702f.b(c0809b2.d()))), f5.getLayoutDirection());
                    f6 = (int) (a5 >> 32);
                    f7 = (int) (a5 & 4294967295L);
                    ((C0792h) f5.f16988n.f9974o.f450o).y(f6, f7);
                    this.f9157A.g(f5, j6, this.f9161E, this.f9162F);
                    ((C0792h) f5.f16988n.f9974o.f450o).y(-f6, -f7);
                    f5.b();
                    return;
                }
            }
            this.f9157A.g(f5, j6, this.f9161E, this.f9162F);
            ((C0792h) f5.f16988n.f9974o.f450o).y(-f6, -f7);
            f5.b();
            return;
        } catch (Throwable th) {
            ((C0792h) f5.f16988n.f9974o.f450o).y(-f6, -f7);
            throw th;
        }
        j5 = 0;
        long j62 = j5;
        Z.c cVar2 = this.f9159C;
        long d52 = q0.c.d(Math.round(C0702f.d(j62)), Math.round(C0702f.b(j62)));
        C0809b c0809b22 = f5.f16988n;
        long a52 = cVar2.a(d52, q0.c.d(Math.round(C0702f.d(c0809b22.d())), Math.round(C0702f.b(c0809b22.d()))), f5.getLayoutDirection());
        f6 = (int) (a52 >> 32);
        f7 = (int) (a52 & 4294967295L);
        ((C0792h) f5.f16988n.f9974o.f450o).y(f6, f7);
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (!P0()) {
            return interfaceC1615I.a0(i5);
        }
        long S02 = S0(J2.a.t(0, i5, 7));
        return Math.max(T0.a.j(S02), interfaceC1615I.a0(i5));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f9157A + ", sizeToIntrinsics=" + this.f9158B + ", alignment=" + this.f9159C + ", alpha=" + this.f9161E + ", colorFilter=" + this.f9162F + ')';
    }
}
