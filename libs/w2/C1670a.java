package w2;

import Q1.AbstractC0430b;
import Q1.C0439k;

/* renamed from: w2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1670a implements Q1.o {

    /* renamed from: a, reason: collision with root package name */
    public final C1671b f16221a = new C1671b();

    /* renamed from: b, reason: collision with root package name */
    public final x1.r f16222b = new x1.r(2786);

    /* renamed from: c, reason: collision with root package name */
    public boolean f16223c;

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f16223c = false;
        this.f16221a.a();
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        C0439k c0439k;
        int f5;
        x1.r rVar = new x1.r(10);
        int i5 = 0;
        while (true) {
            c0439k = (C0439k) pVar;
            c0439k.i(rVar.f16706a, 0, 10, false);
            rVar.G(0);
            if (rVar.x() != 4801587) {
                break;
            }
            rVar.H(3);
            int t4 = rVar.t();
            i5 += t4 + 10;
            c0439k.k(t4, false);
        }
        c0439k.f6624s = 0;
        c0439k.k(i5, false);
        int i6 = 0;
        int i7 = i5;
        while (true) {
            c0439k.i(rVar.f16706a, 0, 6, false);
            rVar.G(0);
            if (rVar.A() != 2935) {
                c0439k.f6624s = 0;
                i7++;
                if (i7 - i5 >= 8192) {
                    return false;
                }
                c0439k.k(i7, false);
                i6 = 0;
            } else {
                i6++;
                if (i6 >= 4) {
                    return true;
                }
                byte[] bArr = rVar.f16706a;
                if (bArr.length < 6) {
                    f5 = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    f5 = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b5 = bArr[4];
                    f5 = AbstractC0430b.f((b5 & 192) >> 6, b5 & 63);
                }
                if (f5 == -1) {
                    return false;
                }
                c0439k.k(f5 - 6, false);
            }
        }
    }

    @Override // Q1.o
    public final int i(Q1.p pVar, Q1.s sVar) {
        x1.r rVar = this.f16222b;
        int n5 = ((C0439k) pVar).n(rVar.f16706a, 0, 2786);
        if (n5 == -1) {
            return -1;
        }
        rVar.G(0);
        rVar.F(n5);
        boolean z4 = this.f16223c;
        C1671b c1671b = this.f16221a;
        if (!z4) {
            c1671b.f16237n = 0L;
            this.f16223c = true;
        }
        c1671b.c(rVar);
        return 0;
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        this.f16221a.e(qVar, new C1668G(0, 1));
        qVar.k();
        qVar.K(new Q1.t(-9223372036854775807L));
    }
}
