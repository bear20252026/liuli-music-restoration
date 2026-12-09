package N0;

import G.C0185n;
import H0.C0205f;
import H0.I;
import f1.AbstractC0703a;
import k2.C0879b;
import k2.InterfaceC0881d;

/* loaded from: classes.dex */
public final class j implements InterfaceC0881d {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5873n = 2;

    /* renamed from: o, reason: collision with root package name */
    public int f5874o;

    /* renamed from: p, reason: collision with root package name */
    public int f5875p;

    /* renamed from: q, reason: collision with root package name */
    public int f5876q;

    /* renamed from: r, reason: collision with root package name */
    public int f5877r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f5878s;

    public j(C0205f c0205f, long j5) {
        String str = c0205f.f2873a;
        J0.g gVar = new J0.g(1, (byte) 0);
        gVar.f3355q = str;
        gVar.f3353o = -1;
        gVar.f3354p = -1;
        this.f5878s = gVar;
        this.f5874o = I.e(j5);
        this.f5875p = I.d(j5);
        this.f5876q = -1;
        this.f5877r = -1;
        int e5 = I.e(j5);
        int d5 = I.d(j5);
        String str2 = c0205f.f2873a;
        if (e5 >= 0 && e5 <= str2.length()) {
            if (d5 < 0 || d5 > str2.length()) {
                StringBuilder j6 = AbstractC0703a.j("end (", d5, ") offset is outside of text region ");
                j6.append(str2.length());
                throw new IndexOutOfBoundsException(j6.toString());
            }
            if (e5 > d5) {
                throw new IllegalArgumentException(B1.s.e(e5, d5, "Do not set reversed range: ", " > "));
            }
            return;
        }
        StringBuilder j7 = AbstractC0703a.j("start (", e5, ") offset is outside of text region ");
        j7.append(str2.length());
        throw new IndexOutOfBoundsException(j7.toString());
    }

    @Override // k2.InterfaceC0881d
    public int a() {
        return -1;
    }

    public void b(int i5, int i6) {
        long w4 = J2.a.w(i5, i6);
        ((J0.g) this.f5878s).n(i5, i6, "");
        long G4 = android.support.v4.media.session.b.G(J2.a.w(this.f5874o, this.f5875p), w4);
        k(I.e(G4));
        j(I.d(G4));
        int i7 = this.f5876q;
        if (i7 != -1) {
            long G5 = android.support.v4.media.session.b.G(J2.a.w(i7, this.f5877r), w4);
            if (I.b(G5)) {
                this.f5876q = -1;
                this.f5877r = -1;
            } else {
                this.f5876q = I.e(G5);
                this.f5877r = I.d(G5);
            }
        }
    }

    public char c(int i5) {
        J0.g gVar = (J0.g) this.f5878s;
        C0185n c0185n = (C0185n) gVar.f3356r;
        if (c0185n != null && i5 >= gVar.f3353o) {
            int d5 = c0185n.f2637b - c0185n.d();
            int i6 = gVar.f3353o;
            if (i5 >= d5 + i6) {
                return ((String) gVar.f3355q).charAt(i5 - ((d5 - gVar.f3354p) + i6));
            }
            int i7 = i5 - i6;
            int i8 = c0185n.f2638c;
            return i7 < i8 ? ((char[]) c0185n.f2640e)[i7] : ((char[]) c0185n.f2640e)[(i7 - i8) + c0185n.f2639d];
        }
        return ((String) gVar.f3355q).charAt(i5);
    }

    @Override // k2.InterfaceC0881d
    public int d() {
        return this.f5874o;
    }

    public I e() {
        int i5 = this.f5876q;
        if (i5 != -1) {
            return new I(J2.a.w(i5, this.f5877r));
        }
        return null;
    }

    public void f(int i5, int i6, String str) {
        J0.g gVar = (J0.g) this.f5878s;
        if (i5 < 0 || i5 > gVar.e()) {
            StringBuilder j5 = AbstractC0703a.j("start (", i5, ") offset is outside of text region ");
            j5.append(gVar.e());
            throw new IndexOutOfBoundsException(j5.toString());
        }
        if (i6 < 0 || i6 > gVar.e()) {
            StringBuilder j6 = AbstractC0703a.j("end (", i6, ") offset is outside of text region ");
            j6.append(gVar.e());
            throw new IndexOutOfBoundsException(j6.toString());
        }
        if (i5 > i6) {
            throw new IllegalArgumentException(B1.s.e(i5, i6, "Do not set reversed range: ", " > "));
        }
        gVar.n(i5, i6, str);
        k(str.length() + i5);
        j(str.length() + i5);
        this.f5876q = -1;
        this.f5877r = -1;
    }

    public void g(int i5, int i6) {
        J0.g gVar = (J0.g) this.f5878s;
        if (i5 < 0 || i5 > gVar.e()) {
            StringBuilder j5 = AbstractC0703a.j("start (", i5, ") offset is outside of text region ");
            j5.append(gVar.e());
            throw new IndexOutOfBoundsException(j5.toString());
        }
        if (i6 < 0 || i6 > gVar.e()) {
            StringBuilder j6 = AbstractC0703a.j("end (", i6, ") offset is outside of text region ");
            j6.append(gVar.e());
            throw new IndexOutOfBoundsException(j6.toString());
        }
        if (i5 >= i6) {
            throw new IllegalArgumentException(B1.s.e(i5, i6, "Do not set reversed or empty range: ", " > "));
        }
        this.f5876q = i5;
        this.f5877r = i6;
    }

    @Override // k2.InterfaceC0881d
    public int h() {
        x1.r rVar = (x1.r) this.f5878s;
        int i5 = this.f5875p;
        if (i5 == 8) {
            return rVar.u();
        }
        if (i5 == 16) {
            return rVar.A();
        }
        int i6 = this.f5876q;
        this.f5876q = i6 + 1;
        if (i6 % 2 != 0) {
            return this.f5877r & 15;
        }
        int u4 = rVar.u();
        this.f5877r = u4;
        return (u4 & 240) >> 4;
    }

    public void i(int i5, int i6) {
        J0.g gVar = (J0.g) this.f5878s;
        if (i5 < 0 || i5 > gVar.e()) {
            StringBuilder j5 = AbstractC0703a.j("start (", i5, ") offset is outside of text region ");
            j5.append(gVar.e());
            throw new IndexOutOfBoundsException(j5.toString());
        }
        if (i6 < 0 || i6 > gVar.e()) {
            StringBuilder j6 = AbstractC0703a.j("end (", i6, ") offset is outside of text region ");
            j6.append(gVar.e());
            throw new IndexOutOfBoundsException(j6.toString());
        }
        if (i5 > i6) {
            throw new IllegalArgumentException(B1.s.e(i5, i6, "Do not set reversed range: ", " > "));
        }
        k(i5);
        j(i6);
    }

    public void j(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("Cannot set selectionEnd to a negative value: ", i5).toString());
        }
        this.f5875p = i5;
    }

    public void k(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("Cannot set selectionStart to a negative value: ", i5).toString());
        }
        this.f5874o = i5;
    }

    public String toString() {
        switch (this.f5873n) {
            case 0:
                return ((J0.g) this.f5878s).toString();
            default:
                return super.toString();
        }
    }

    public j(int i5, int i6, int i7, int i8, int i9, byte[] bArr) {
        this.f5874o = i6;
        this.f5875p = i7;
        this.f5876q = i8;
        this.f5877r = i9;
        this.f5878s = bArr;
    }

    public j(C0879b c0879b) {
        x1.r rVar = c0879b.f10543p;
        this.f5878s = rVar;
        rVar.G(12);
        this.f5875p = rVar.y() & 255;
        this.f5874o = rVar.y();
    }
}
