package w2;

import Q1.C0439k;
import Q1.K;

/* renamed from: w2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1673d implements Q1.o {

    /* renamed from: d, reason: collision with root package name */
    public final x1.r f16244d;

    /* renamed from: e, reason: collision with root package name */
    public final K f16245e;

    /* renamed from: f, reason: collision with root package name */
    public Q1.q f16246f;

    /* renamed from: g, reason: collision with root package name */
    public long f16247g;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16250j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16251k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16252l;

    /* renamed from: a, reason: collision with root package name */
    public final int f16241a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C1674e f16242b = new C1674e(true, null, 0);

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f16243c = new x1.r(2048);

    /* renamed from: i, reason: collision with root package name */
    public int f16249i = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f16248h = -1;

    public C1673d() {
        x1.r rVar = new x1.r(10);
        this.f16244d = rVar;
        byte[] bArr = rVar.f16706a;
        this.f16245e = new K(bArr, bArr.length);
    }

    @Override // Q1.o
    public final void a() {
    }

    public final int c(C0439k c0439k) {
        int i5 = 0;
        while (true) {
            x1.r rVar = this.f16244d;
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
        if (this.f16248h == -1) {
            this.f16248h = i5;
        }
        return i5;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f16251k = false;
        this.f16242b.a();
        this.f16247g = j6;
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        C0439k c0439k = (C0439k) pVar;
        int c5 = c(c0439k);
        int i5 = c5;
        int i6 = 0;
        int i7 = 0;
        do {
            x1.r rVar = this.f16244d;
            c0439k.i(rVar.f16706a, 0, 2, false);
            rVar.G(0);
            if ((rVar.A() & 65526) == 65520) {
                i6++;
                if (i6 >= 4 && i7 > 188) {
                    return true;
                }
                c0439k.i(rVar.f16706a, 0, 4, false);
                K k5 = this.f16245e;
                k5.q(14);
                int i8 = k5.i(13);
                if (i8 <= 6) {
                    i5++;
                    c0439k.f6624s = 0;
                    c0439k.k(i5, false);
                } else {
                    c0439k.k(i8 - 6, false);
                    i7 += i8;
                }
            } else {
                i5++;
                c0439k.f6624s = 0;
                c0439k.k(i5, false);
            }
            i6 = 0;
            i7 = 0;
        } while (i5 - c5 < 8192);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0095, code lost:
    
        r18.f16250j = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x009f, code lost:
    
        throw u1.N.a(null, "Malformed ADTS stream");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0120 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r19, Q1.s r20) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C1673d.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        this.f16246f = qVar;
        this.f16242b.e(qVar, new C1668G(0, 1));
        qVar.k();
    }
}
