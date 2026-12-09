package w2;

import Q1.C0439k;

/* renamed from: w2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1672c implements Q1.o {

    /* renamed from: a, reason: collision with root package name */
    public final C1671b f16238a = new C1671b(0, 1, null);

    /* renamed from: b, reason: collision with root package name */
    public final x1.r f16239b = new x1.r(16384);

    /* renamed from: c, reason: collision with root package name */
    public boolean f16240c;

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f16240c = false;
        this.f16238a.a();
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        C0439k c0439k;
        int i5;
        x1.r rVar = new x1.r(10);
        int i6 = 0;
        while (true) {
            c0439k = (C0439k) pVar;
            c0439k.i(rVar.f16706a, 0, 10, false);
            rVar.G(0);
            if (rVar.x() != 4801587) {
                break;
            }
            rVar.H(3);
            int t4 = rVar.t();
            i6 += t4 + 10;
            c0439k.k(t4, false);
        }
        c0439k.f6624s = 0;
        c0439k.k(i6, false);
        int i7 = 0;
        int i8 = i6;
        while (true) {
            int i9 = 7;
            c0439k.i(rVar.f16706a, 0, 7, false);
            rVar.G(0);
            int A4 = rVar.A();
            if (A4 == 44096 || A4 == 44097) {
                i7++;
                if (i7 >= 4) {
                    return true;
                }
                byte[] bArr = rVar.f16706a;
                if (bArr.length < 7) {
                    i5 = -1;
                } else {
                    int i10 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i10 == 65535) {
                        i10 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i9 = 4;
                    }
                    if (A4 == 44097) {
                        i9 += 2;
                    }
                    i5 = i10 + i9;
                }
                if (i5 == -1) {
                    return false;
                }
                c0439k.k(i5 - 7, false);
            } else {
                c0439k.f6624s = 0;
                i8++;
                if (i8 - i6 >= 8192) {
                    return false;
                }
                c0439k.k(i8, false);
                i7 = 0;
            }
        }
    }

    @Override // Q1.o
    public final int i(Q1.p pVar, Q1.s sVar) {
        x1.r rVar = this.f16239b;
        int n5 = ((C0439k) pVar).n(rVar.f16706a, 0, 16384);
        if (n5 == -1) {
            return -1;
        }
        rVar.G(0);
        rVar.F(n5);
        boolean z4 = this.f16240c;
        C1671b c1671b = this.f16238a;
        if (!z4) {
            c1671b.f16237n = 0L;
            this.f16240c = true;
        }
        c1671b.c(rVar);
        return 0;
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        this.f16238a.e(qVar, new C1668G(0, 1));
        qVar.k();
        qVar.K(new Q1.t(-9223372036854775807L));
    }
}
