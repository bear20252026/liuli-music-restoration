package V1;

import D1.G;
import G.C0182k;
import Q1.AbstractC0430b;
import Q1.C;
import Q1.C0439k;
import Q1.I;
import Q1.K;
import Q1.o;
import Q1.p;
import Q1.q;
import Q1.s;
import Q1.t;
import Q1.u;
import Q1.y;
import c2.C0570a;
import c3.AbstractC0582K;
import e2.C0682h;
import java.util.Arrays;
import u1.L;
import u1.N;
import x1.r;

/* loaded from: classes.dex */
public final class b implements o {

    /* renamed from: e, reason: collision with root package name */
    public q f7339e;

    /* renamed from: f, reason: collision with root package name */
    public I f7340f;

    /* renamed from: h, reason: collision with root package name */
    public L f7342h;

    /* renamed from: i, reason: collision with root package name */
    public u f7343i;

    /* renamed from: j, reason: collision with root package name */
    public int f7344j;

    /* renamed from: k, reason: collision with root package name */
    public int f7345k;

    /* renamed from: l, reason: collision with root package name */
    public a f7346l;

    /* renamed from: m, reason: collision with root package name */
    public int f7347m;

    /* renamed from: n, reason: collision with root package name */
    public long f7348n;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f7335a = new byte[42];

    /* renamed from: b, reason: collision with root package name */
    public final r f7336b = new r(new byte[32768], 0);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7337c = false;

    /* renamed from: d, reason: collision with root package name */
    public final s f7338d = new Object();

    /* renamed from: g, reason: collision with root package name */
    public int f7341g = 0;

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        if (j5 == 0) {
            this.f7341g = 0;
        } else {
            a aVar = this.f7346l;
            if (aVar != null) {
                aVar.d(j6);
            }
        }
        this.f7348n = j6 != 0 ? -1L : 0L;
        this.f7347m = 0;
        this.f7336b.D(0);
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        C0439k c0439k = (C0439k) pVar;
        L b5 = new y(0).b(c0439k, C0682h.f9271k);
        if (b5 != null) {
            int length = b5.f15072n.length;
        }
        r rVar = new r(4);
        c0439k.i(rVar.f16706a, 0, 4, false);
        return rVar.w() == 1716281667;
    }

    @Override // Q1.o
    public final int i(p pVar, s sVar) {
        u uVar;
        C tVar;
        long j5;
        long j6;
        boolean z4;
        long j7;
        boolean z5;
        boolean z6 = true;
        int i5 = this.f7341g;
        L l5 = null;
        if (i5 == 0) {
            boolean z7 = !this.f7337c;
            ((C0439k) pVar).f6624s = 0;
            C0439k c0439k = (C0439k) pVar;
            long j8 = c0439k.j();
            L b5 = new y(0).b(c0439k, z7 ? null : C0682h.f9271k);
            if (b5 != null && b5.f15072n.length != 0) {
                l5 = b5;
            }
            c0439k.f((int) (c0439k.j() - j8));
            this.f7342h = l5;
            this.f7341g = 1;
            return 0;
        }
        byte[] bArr = this.f7335a;
        if (i5 == 1) {
            ((C0439k) pVar).i(bArr, 0, bArr.length, false);
            ((C0439k) pVar).f6624s = 0;
            this.f7341g = 2;
            return 0;
        }
        int i6 = 3;
        if (i5 == 2) {
            r rVar = new r(4);
            ((C0439k) pVar).a(rVar.f16706a, 0, 4, false);
            if (rVar.w() != 1716281667) {
                throw N.a(null, "Failed to read FLAC stream marker.");
            }
            this.f7341g = 3;
            return 0;
        }
        if (i5 == 3) {
            u uVar2 = this.f7343i;
            boolean z8 = false;
            while (!z8) {
                ((C0439k) pVar).f6624s = 0;
                byte[] bArr2 = new byte[4];
                K k5 = new K(bArr2, 4);
                C0439k c0439k2 = (C0439k) pVar;
                c0439k2.i(bArr2, 0, 4, false);
                boolean h5 = k5.h();
                int i7 = k5.i(r9);
                int i8 = k5.i(24) + 4;
                if (i7 == 0) {
                    byte[] bArr3 = new byte[38];
                    c0439k2.a(bArr3, 0, 38, false);
                    uVar2 = new u(bArr3, 4);
                } else {
                    if (uVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (i7 == i6) {
                        r rVar2 = new r(i8);
                        c0439k2.a(rVar2.f16706a, 0, i8, false);
                        uVar = new u(uVar2.f6641a, uVar2.f6642b, uVar2.f6643c, uVar2.f6644d, uVar2.f6645e, uVar2.f6647g, uVar2.f6648h, uVar2.f6650j, AbstractC0430b.r(rVar2), uVar2.f6652l);
                    } else {
                        L l6 = uVar2.f6652l;
                        if (i7 == 4) {
                            r rVar3 = new r(i8);
                            c0439k2.a(rVar3.f16706a, 0, i8, false);
                            rVar3.H(4);
                            L p4 = AbstractC0430b.p(Arrays.asList((String[]) AbstractC0430b.s(rVar3, false, false).f311n));
                            if (l6 != null) {
                                p4 = l6.d(p4);
                            }
                            uVar = new u(uVar2.f6641a, uVar2.f6642b, uVar2.f6643c, uVar2.f6644d, uVar2.f6645e, uVar2.f6647g, uVar2.f6648h, uVar2.f6650j, uVar2.f6651k, p4);
                        } else if (i7 == 6) {
                            r rVar4 = new r(i8);
                            c0439k2.a(rVar4.f16706a, 0, i8, false);
                            rVar4.H(4);
                            L l7 = new L(AbstractC0582K.p(C0570a.a(rVar4)));
                            if (l6 != null) {
                                l7 = l6.d(l7);
                            }
                            uVar = new u(uVar2.f6641a, uVar2.f6642b, uVar2.f6643c, uVar2.f6644d, uVar2.f6645e, uVar2.f6647g, uVar2.f6648h, uVar2.f6650j, uVar2.f6651k, l7);
                        } else {
                            c0439k2.f(i8);
                        }
                    }
                    uVar2 = uVar;
                }
                int i9 = x1.y.f16720a;
                this.f7343i = uVar2;
                z8 = h5;
                i6 = 3;
                r9 = 7;
            }
            this.f7343i.getClass();
            this.f7344j = Math.max(this.f7343i.f6643c, 6);
            I i10 = this.f7340f;
            int i11 = x1.y.f16720a;
            i10.d(this.f7343i.c(bArr, this.f7342h));
            this.f7341g = 4;
            return 0;
        }
        long j9 = 0;
        if (i5 == 4) {
            ((C0439k) pVar).f6624s = 0;
            r rVar5 = new r(2);
            C0439k c0439k3 = (C0439k) pVar;
            c0439k3.i(rVar5.f16706a, 0, 2, false);
            int A4 = rVar5.A();
            if ((A4 >> 2) != 16382) {
                c0439k3.f6624s = 0;
                throw N.a(null, "First frame does not start with sync code.");
            }
            c0439k3.f6624s = 0;
            this.f7345k = A4;
            q qVar = this.f7339e;
            int i12 = x1.y.f16720a;
            long j10 = c0439k3.f6622q;
            this.f7343i.getClass();
            u uVar3 = this.f7343i;
            if (uVar3.f6651k != null) {
                tVar = new t(0, j10, uVar3);
            } else {
                long j11 = c0439k3.f6621p;
                if (j11 == -1 || uVar3.f6650j <= 0) {
                    tVar = new t(uVar3.b());
                } else {
                    int i13 = this.f7345k;
                    G g5 = new G(11, uVar3);
                    C0182k c0182k = new C0182k(uVar3, i13);
                    long b6 = uVar3.b();
                    int i14 = uVar3.f6643c;
                    int i15 = uVar3.f6644d;
                    if (i15 > 0) {
                        j5 = j11;
                        j6 = ((i15 + i14) / 2) + 1;
                    } else {
                        j5 = j11;
                        int i16 = uVar3.f6642b;
                        int i17 = uVar3.f6641a;
                        j6 = (((((i17 != i16 || i17 <= 0) ? 4096L : i17) * uVar3.f6647g) * uVar3.f6648h) / 8) + 64;
                    }
                    a aVar = new a(g5, c0182k, b6, uVar3.f6650j, j10, j5, j6, Math.max(6, i14));
                    this.f7346l = aVar;
                    tVar = aVar.f7331a;
                }
            }
            qVar.K(tVar);
            this.f7341g = 5;
            return 0;
        }
        if (i5 != 5) {
            throw new IllegalStateException();
        }
        this.f7340f.getClass();
        this.f7343i.getClass();
        a aVar2 = this.f7346l;
        if (aVar2 != null && aVar2.f7333c != null) {
            return aVar2.b((C0439k) pVar, sVar);
        }
        if (this.f7348n == -1) {
            u uVar4 = this.f7343i;
            ((C0439k) pVar).f6624s = 0;
            C0439k c0439k4 = (C0439k) pVar;
            c0439k4.k(1, false);
            byte[] bArr4 = new byte[1];
            c0439k4.i(bArr4, 0, 1, false);
            boolean z9 = (bArr4[0] & 1) == 1;
            c0439k4.k(2, false);
            r9 = z9 ? 7 : 6;
            r rVar6 = new r(r9);
            byte[] bArr5 = rVar6.f16706a;
            int i18 = 0;
            while (i18 < r9) {
                int q5 = c0439k4.q(bArr5, i18, r9 - i18);
                if (q5 == -1) {
                    break;
                }
                i18 += q5;
            }
            rVar6.F(i18);
            c0439k4.f6624s = 0;
            try {
                long B4 = rVar6.B();
                if (!z9) {
                    B4 *= uVar4.f6642b;
                }
                j9 = B4;
            } catch (NumberFormatException unused) {
                z6 = false;
            }
            if (!z6) {
                throw N.a(null, null);
            }
            this.f7348n = j9;
            return 0;
        }
        r rVar7 = this.f7336b;
        int i19 = rVar7.f16708c;
        if (i19 < 32768) {
            int n5 = ((C0439k) pVar).n(rVar7.f16706a, i19, 32768 - i19);
            z4 = n5 == -1;
            if (!z4) {
                rVar7.F(i19 + n5);
            } else if (rVar7.a() == 0) {
                long j12 = this.f7348n * 1000000;
                u uVar5 = this.f7343i;
                int i20 = x1.y.f16720a;
                this.f7340f.b(j12 / uVar5.f6645e, 1, this.f7347m, 0, null);
                return -1;
            }
        } else {
            z4 = false;
        }
        int i21 = rVar7.f16707b;
        int i22 = this.f7347m;
        int i23 = this.f7344j;
        if (i22 < i23) {
            rVar7.H(Math.min(i23 - i22, rVar7.a()));
        }
        this.f7343i.getClass();
        int i24 = rVar7.f16707b;
        while (true) {
            int i25 = rVar7.f16708c - 16;
            s sVar2 = this.f7338d;
            if (i24 <= i25) {
                rVar7.G(i24);
                if (AbstractC0430b.b(rVar7, this.f7343i, this.f7345k, sVar2)) {
                    rVar7.G(i24);
                    j7 = sVar2.f6637a;
                    break;
                }
                i24++;
            } else {
                if (z4) {
                    while (true) {
                        int i26 = rVar7.f16708c;
                        if (i24 > i26 - this.f7344j) {
                            rVar7.G(i26);
                            break;
                        }
                        rVar7.G(i24);
                        try {
                            z5 = AbstractC0430b.b(rVar7, this.f7343i, this.f7345k, sVar2);
                        } catch (IndexOutOfBoundsException unused2) {
                            z5 = false;
                        }
                        if (rVar7.f16707b > rVar7.f16708c) {
                            z5 = false;
                        }
                        if (z5) {
                            rVar7.G(i24);
                            j7 = sVar2.f6637a;
                            break;
                        }
                        i24++;
                    }
                } else {
                    rVar7.G(i24);
                }
                j7 = -1;
            }
        }
        int i27 = rVar7.f16707b - i21;
        rVar7.G(i21);
        this.f7340f.c(rVar7, i27, 0);
        int i28 = i27 + this.f7347m;
        this.f7347m = i28;
        if (j7 != -1) {
            long j13 = this.f7348n * 1000000;
            u uVar6 = this.f7343i;
            int i29 = x1.y.f16720a;
            this.f7340f.b(j13 / uVar6.f6645e, 1, i28, 0, null);
            this.f7347m = 0;
            this.f7348n = j7;
        }
        if (rVar7.a() >= 16) {
            return 0;
        }
        int a5 = rVar7.a();
        byte[] bArr6 = rVar7.f16706a;
        System.arraycopy(bArr6, rVar7.f16707b, bArr6, 0, a5);
        rVar7.G(0);
        rVar7.F(a5);
        return 0;
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f7339e = qVar;
        this.f7340f = qVar.z(0, 1);
        qVar.k();
    }
}
