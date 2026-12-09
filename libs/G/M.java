package G;

import C.AbstractC0073f0;
import C.R0;
import H0.C0205f;
import N0.C0390a;
import java.util.List;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f2541a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2542b;

    /* renamed from: c, reason: collision with root package name */
    public final H0.G f2543c;

    /* renamed from: d, reason: collision with root package name */
    public final N0.s f2544d;

    /* renamed from: e, reason: collision with root package name */
    public final W f2545e;

    /* renamed from: f, reason: collision with root package name */
    public long f2546f;

    /* renamed from: g, reason: collision with root package name */
    public final C0205f f2547g;

    /* renamed from: h, reason: collision with root package name */
    public final N0.y f2548h;

    /* renamed from: i, reason: collision with root package name */
    public final R0 f2549i;

    public M(N0.y yVar, N0.s sVar, R0 r02, W w4) {
        C0205f c0205f = yVar.f5906a;
        H0.G g5 = r02 != null ? r02.f800a : null;
        long j5 = yVar.f5907b;
        this.f2541a = c0205f;
        this.f2542b = j5;
        this.f2543c = g5;
        this.f2544d = sVar;
        this.f2545e = w4;
        this.f2546f = j5;
        this.f2547g = c0205f;
        this.f2548h = yVar;
        this.f2549i = r02;
    }

    public final List a(B3.c cVar) {
        if (!H0.I.b(this.f2546f)) {
            return AbstractC1307o.W(new C0390a("", 0), new N0.x(H0.I.e(this.f2546f), H0.I.e(this.f2546f)));
        }
        N0.i iVar = (N0.i) cVar.invoke(this);
        if (iVar != null) {
            return e4.l.G(iVar);
        }
        return null;
    }

    public final Integer b() {
        H0.G g5 = this.f2543c;
        if (g5 == null) {
            return null;
        }
        int d5 = H0.I.d(this.f2546f);
        N0.s sVar = this.f2544d;
        return Integer.valueOf(sVar.a(g5.d(g5.e(sVar.b(d5)), true)));
    }

    public final Integer c() {
        H0.G g5 = this.f2543c;
        if (g5 == null) {
            return null;
        }
        int e5 = H0.I.e(this.f2546f);
        N0.s sVar = this.f2544d;
        return Integer.valueOf(sVar.a(g5.h(g5.e(sVar.b(e5)))));
    }

    public final Integer d() {
        int length;
        H0.G g5 = this.f2543c;
        if (g5 == null) {
            return null;
        }
        int q5 = q();
        while (true) {
            C0205f c0205f = this.f2541a;
            if (q5 < c0205f.f2873a.length()) {
                int length2 = this.f2547g.f2873a.length() - 1;
                if (q5 <= length2) {
                    length2 = q5;
                }
                long k5 = g5.k(length2);
                int i5 = H0.I.f2847c;
                int i6 = (int) (k5 & 4294967295L);
                if (i6 > q5) {
                    length = this.f2544d.a(i6);
                    break;
                }
                q5++;
            } else {
                length = c0205f.f2873a.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int i5;
        H0.G g5 = this.f2543c;
        if (g5 == null) {
            return null;
        }
        int q5 = q();
        while (true) {
            if (q5 <= 0) {
                i5 = 0;
                break;
            }
            int length = this.f2547g.f2873a.length() - 1;
            if (q5 <= length) {
                length = q5;
            }
            long k5 = g5.k(length);
            int i6 = H0.I.f2847c;
            int i7 = (int) (k5 >> 32);
            if (i7 < q5) {
                i5 = this.f2544d.a(i7);
                break;
            }
            q5--;
        }
        return Integer.valueOf(i5);
    }

    public final boolean f() {
        H0.G g5 = this.f2543c;
        return (g5 != null ? g5.i(q()) : null) != S0.h.f7072o;
    }

    public final int g(H0.G g5, int i5) {
        int q5 = q();
        W w4 = this.f2545e;
        if (w4.f2588a == null) {
            w4.f2588a = Float.valueOf(g5.c(q5).f9517a);
        }
        int e5 = g5.e(q5) + i5;
        if (e5 < 0) {
            return 0;
        }
        H0.n nVar = g5.f2837b;
        if (e5 >= nVar.f2901f) {
            return this.f2547g.f2873a.length();
        }
        float b5 = nVar.b(e5) - 1;
        Float f5 = w4.f2588a;
        C3.l.c(f5);
        float floatValue = f5.floatValue();
        if ((f() && floatValue >= g5.g(e5)) || (!f() && floatValue <= g5.f(e5))) {
            return g5.d(e5, true);
        }
        return this.f2544d.a(nVar.e(e3.d.r(f5.floatValue(), b5)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(C.R0 r6, int r7) {
        /*
            r5 = this;
            w0.t r0 = r6.f801b
            if (r0 == 0) goto L11
            w0.t r1 = r6.f802c
            if (r1 == 0) goto Le
            r2 = 1
            f0.d r0 = r1.N(r0, r2)
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 != 0) goto L13
        L11:
            f0.d r0 = f0.C0700d.f9516e
        L13:
            N0.y r1 = r5.f2548h
            long r1 = r1.f5907b
            int r3 = H0.I.f2847c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            N0.s r2 = r5.f2544d
            int r1 = r2.b(r1)
            H0.G r6 = r6.f800a
            f0.d r1 = r6.c(r1)
            float r3 = r0.d()
            float r0 = r0.c()
            long r3 = e4.AbstractC0691c.i(r3, r0)
            float r0 = f0.C0702f.b(r3)
            float r7 = (float) r7
            float r0 = r0 * r7
            float r7 = r1.f9518b
            float r0 = r0 + r7
            float r7 = r1.f9517a
            long r0 = e3.d.r(r7, r0)
            H0.n r6 = r6.f2837b
            int r6 = r6.e(r0)
            int r6 = r2.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: G.M.h(C.R0, int):int");
    }

    public final void i() {
        C0205f c0205f = this.f2547g;
        W w4 = this.f2545e;
        w4.f2588a = null;
        if (c0205f.f2873a.length() > 0) {
            if (f()) {
                w4.f2588a = null;
                if (c0205f.f2873a.length() > 0) {
                    String str = c0205f.f2873a;
                    long j5 = this.f2546f;
                    int i5 = H0.I.f2847c;
                    int p4 = AbstractC0073f0.p((int) (j5 & 4294967295L), str);
                    if (p4 != -1) {
                        p(p4, p4);
                        return;
                    }
                    return;
                }
                return;
            }
            w4.f2588a = null;
            if (c0205f.f2873a.length() > 0) {
                String str2 = c0205f.f2873a;
                long j6 = this.f2546f;
                int i6 = H0.I.f2847c;
                int m2 = AbstractC0073f0.m((int) (j6 & 4294967295L), str2);
                if (m2 != -1) {
                    p(m2, m2);
                }
            }
        }
    }

    public final void j() {
        this.f2545e.f2588a = null;
        C0205f c0205f = this.f2547g;
        if (c0205f.f2873a.length() > 0) {
            int d5 = H0.I.d(this.f2546f);
            String str = c0205f.f2873a;
            int n5 = AbstractC0073f0.n(str, d5);
            if (n5 == H0.I.d(this.f2546f) && n5 != str.length()) {
                n5 = AbstractC0073f0.n(str, n5 + 1);
            }
            p(n5, n5);
        }
    }

    public final void k() {
        this.f2545e.f2588a = null;
        C0205f c0205f = this.f2547g;
        if (c0205f.f2873a.length() > 0) {
            int e5 = H0.I.e(this.f2546f);
            String str = c0205f.f2873a;
            int o5 = AbstractC0073f0.o(str, e5);
            if (o5 == H0.I.e(this.f2546f) && o5 != 0) {
                o5 = AbstractC0073f0.o(str, o5 - 1);
            }
            p(o5, o5);
        }
    }

    public final void l() {
        C0205f c0205f = this.f2547g;
        W w4 = this.f2545e;
        w4.f2588a = null;
        if (c0205f.f2873a.length() > 0) {
            if (f()) {
                w4.f2588a = null;
                if (c0205f.f2873a.length() > 0) {
                    String str = c0205f.f2873a;
                    long j5 = this.f2546f;
                    int i5 = H0.I.f2847c;
                    int m2 = AbstractC0073f0.m((int) (j5 & 4294967295L), str);
                    if (m2 != -1) {
                        p(m2, m2);
                        return;
                    }
                    return;
                }
                return;
            }
            w4.f2588a = null;
            if (c0205f.f2873a.length() > 0) {
                String str2 = c0205f.f2873a;
                long j6 = this.f2546f;
                int i6 = H0.I.f2847c;
                int p4 = AbstractC0073f0.p((int) (j6 & 4294967295L), str2);
                if (p4 != -1) {
                    p(p4, p4);
                }
            }
        }
    }

    public final void m() {
        Integer b5;
        this.f2545e.f2588a = null;
        if (this.f2547g.f2873a.length() <= 0 || (b5 = b()) == null) {
            return;
        }
        int intValue = b5.intValue();
        p(intValue, intValue);
    }

    public final void n() {
        Integer c5;
        this.f2545e.f2588a = null;
        if (this.f2547g.f2873a.length() <= 0 || (c5 = c()) == null) {
            return;
        }
        int intValue = c5.intValue();
        p(intValue, intValue);
    }

    public final void o() {
        if (this.f2547g.f2873a.length() > 0) {
            int i5 = H0.I.f2847c;
            this.f2546f = J2.a.w((int) (this.f2542b >> 32), (int) (this.f2546f & 4294967295L));
        }
    }

    public final void p(int i5, int i6) {
        this.f2546f = J2.a.w(i5, i6);
    }

    public final int q() {
        long j5 = this.f2546f;
        int i5 = H0.I.f2847c;
        return this.f2544d.b((int) (j5 & 4294967295L));
    }
}
