package s;

import N3.AbstractC0419y;
import N3.EnumC0418x;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0700d;
import f0.C0702f;
import w0.InterfaceC1650t;
import y0.AbstractC1753f;
import y0.InterfaceC1758k;
import y0.InterfaceC1768v;

/* renamed from: s.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435l extends Z.n implements InterfaceC1768v, InterfaceC1758k {

    /* renamed from: A, reason: collision with root package name */
    public EnumC1418c0 f14486A;

    /* renamed from: B, reason: collision with root package name */
    public final F0 f14487B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f14488C;

    /* renamed from: D, reason: collision with root package name */
    public InterfaceC1421e f14489D;

    /* renamed from: F, reason: collision with root package name */
    public InterfaceC1650t f14491F;

    /* renamed from: G, reason: collision with root package name */
    public C0700d f14492G;
    public boolean H;

    /* renamed from: J, reason: collision with root package name */
    public boolean f14493J;

    /* renamed from: E, reason: collision with root package name */
    public final C1415b f14490E = new C1415b(0);
    public long I = 0;

    public C1435l(EnumC1418c0 enumC1418c0, F0 f02, boolean z4, InterfaceC1421e interfaceC1421e) {
        this.f14486A = enumC1418c0;
        this.f14487B = f02;
        this.f14488C = z4;
        this.f14489D = interfaceC1421e;
    }

    public static final float P0(C1435l c1435l, InterfaceC1421e interfaceC1421e) {
        C0700d c0700d;
        float a5;
        int compare;
        if (T0.j.a(c1435l.I, 0L)) {
            return 0.0f;
        }
        P.d dVar = c1435l.f14490E.f14401a;
        int i5 = dVar.f6367p;
        if (i5 > 0) {
            int i6 = i5 - 1;
            Object[] objArr = dVar.f6365n;
            c0700d = null;
            while (true) {
                C0700d c0700d2 = (C0700d) ((C1429i) objArr[i6]).f14473a.a();
                if (c0700d2 != null) {
                    long i7 = AbstractC0691c.i(c0700d2.d(), c0700d2.c());
                    long U4 = q0.c.U(c1435l.I);
                    int ordinal = c1435l.f14486A.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(C0702f.b(i7), C0702f.b(U4));
                    } else {
                        if (ordinal != 1) {
                            throw new RuntimeException();
                        }
                        compare = Float.compare(C0702f.d(i7), C0702f.d(U4));
                    }
                    if (compare <= 0) {
                        c0700d = c0700d2;
                    } else if (c0700d == null) {
                        c0700d = c0700d2;
                    }
                }
                i6--;
                if (i6 < 0) {
                    break;
                }
            }
        } else {
            c0700d = null;
        }
        if (c0700d == null) {
            C0700d Q02 = c1435l.H ? c1435l.Q0() : null;
            if (Q02 == null) {
                return 0.0f;
            }
            c0700d = Q02;
        }
        long U5 = q0.c.U(c1435l.I);
        int ordinal2 = c1435l.f14486A.ordinal();
        if (ordinal2 == 0) {
            float f5 = c0700d.f9520d;
            float f6 = c0700d.f9518b;
            a5 = interfaceC1421e.a(f6, f5 - f6, C0702f.b(U5));
        } else {
            if (ordinal2 != 1) {
                throw new RuntimeException();
            }
            float f7 = c0700d.f9519c;
            float f8 = c0700d.f9517a;
            a5 = interfaceC1421e.a(f8, f7 - f8, C0702f.d(U5));
        }
        return a5;
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    public final C0700d Q0() {
        if (!this.f7945z) {
            return null;
        }
        y0.Y s5 = AbstractC1753f.s(this);
        InterfaceC1650t interfaceC1650t = this.f14491F;
        if (interfaceC1650t != null) {
            if (!interfaceC1650t.J()) {
                interfaceC1650t = null;
            }
            if (interfaceC1650t != null) {
                return s5.N(interfaceC1650t, false);
            }
        }
        return null;
    }

    public final boolean R0(C0700d c0700d, long j5) {
        long T02 = T0(c0700d, j5);
        return Math.abs(C0699c.d(T02)) <= 0.5f && Math.abs(C0699c.e(T02)) <= 0.5f;
    }

    public final void S0() {
        InterfaceC1421e interfaceC1421e = this.f14489D;
        if (interfaceC1421e == null) {
            interfaceC1421e = (InterfaceC1421e) AbstractC1753f.i(this, AbstractC1427h.f14469a);
        }
        if (!(!this.f14493J)) {
            throw new IllegalStateException("launchAnimation called when previous animation was running".toString());
        }
        AbstractC0419y.s(D0(), null, EnumC0418x.f6109q, new C1433k(this, new g1(interfaceC1421e.b()), interfaceC1421e, null), 1);
    }

    public final long T0(C0700d c0700d, long j5) {
        long U4 = q0.c.U(j5);
        int ordinal = this.f14486A.ordinal();
        if (ordinal == 0) {
            InterfaceC1421e interfaceC1421e = this.f14489D;
            if (interfaceC1421e == null) {
                interfaceC1421e = (InterfaceC1421e) AbstractC1753f.i(this, AbstractC1427h.f14469a);
            }
            float f5 = c0700d.f9520d;
            float f6 = c0700d.f9518b;
            return e3.d.r(0.0f, interfaceC1421e.a(f6, f5 - f6, C0702f.b(U4)));
        }
        if (ordinal != 1) {
            throw new RuntimeException();
        }
        InterfaceC1421e interfaceC1421e2 = this.f14489D;
        if (interfaceC1421e2 == null) {
            interfaceC1421e2 = (InterfaceC1421e) AbstractC1753f.i(this, AbstractC1427h.f14469a);
        }
        float f7 = c0700d.f9519c;
        float f8 = c0700d.f9517a;
        return e3.d.r(interfaceC1421e2.a(f8, f7 - f8, C0702f.d(U4)), 0.0f);
    }

    @Override // y0.InterfaceC1768v
    public final void w(long j5) {
        int g5;
        C0700d Q02;
        long j6 = this.I;
        this.I = j5;
        int ordinal = this.f14486A.ordinal();
        if (ordinal == 0) {
            g5 = C3.l.g((int) (j5 & 4294967295L), (int) (4294967295L & j6));
        } else {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            g5 = C3.l.g((int) (j5 >> 32), (int) (j6 >> 32));
        }
        if (g5 < 0 && (Q02 = Q0()) != null) {
            C0700d c0700d = this.f14492G;
            if (c0700d == null) {
                c0700d = Q02;
            }
            if (!this.f14493J && !this.H && R0(c0700d, j6) && !R0(Q02, j5)) {
                this.H = true;
                S0();
            }
            this.f14492G = Q02;
        }
    }
}
