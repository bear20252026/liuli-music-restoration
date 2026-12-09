package F1;

import Q1.C0439k;
import android.os.SystemClock;
import f0.C0699c;
import r4.InterfaceC1394j;
import s.EnumC1418c0;

/* loaded from: classes.dex */
public final class Q implements Q1.p, Q1.q {

    /* renamed from: n, reason: collision with root package name */
    public long f2306n;

    /* renamed from: o, reason: collision with root package name */
    public Object f2307o;

    public /* synthetic */ Q(long j5, Object obj) {
        this.f2306n = j5;
        this.f2307o = obj;
    }

    @Override // Q1.q
    public void K(Q1.C c5) {
        ((Q1.q) this.f2307o).K(new Y1.c(this, c5, c5));
    }

    @Override // Q1.p
    public boolean a(byte[] bArr, int i5, int i6, boolean z4) {
        return ((Q1.p) this.f2307o).a(bArr, i5, i6, z4);
    }

    @Override // Q1.p
    public long b() {
        return ((Q1.p) this.f2307o).b() - this.f2306n;
    }

    @Override // Q1.p
    public void e() {
        ((Q1.p) this.f2307o).e();
    }

    @Override // Q1.p
    public void f(int i5) {
        ((Q1.p) this.f2307o).f(i5);
    }

    @Override // Q1.p
    public boolean i(byte[] bArr, int i5, int i6, boolean z4) {
        return ((Q1.p) this.f2307o).i(bArr, i5, i6, z4);
    }

    @Override // Q1.p
    public long j() {
        return ((Q1.p) this.f2307o).j() - this.f2306n;
    }

    @Override // Q1.q
    public void k() {
        ((Q1.q) this.f2307o).k();
    }

    @Override // Q1.p
    public void l(byte[] bArr, int i5, int i6) {
        ((Q1.p) this.f2307o).l(bArr, i5, i6);
    }

    @Override // Q1.p
    public void m(int i5) {
        ((Q1.p) this.f2307o).m(i5);
    }

    @Override // u1.InterfaceC1523j
    public int n(byte[] bArr, int i5, int i6) {
        return ((Q1.p) this.f2307o).n(bArr, i5, i6);
    }

    @Override // Q1.p
    public long o() {
        return ((Q1.p) this.f2307o).o() - this.f2306n;
    }

    public C0699c p(s0.q qVar, float f5) {
        float abs;
        long r5;
        long h5 = C0699c.h(this.f2306n, C0699c.g(qVar.f14640c, qVar.f14644g));
        this.f2306n = h5;
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        EnumC1418c0 enumC1418c02 = (EnumC1418c0) this.f2307o;
        if (enumC1418c02 == null) {
            abs = C0699c.c(h5);
        } else {
            abs = Math.abs(enumC1418c02 == enumC1418c0 ? C0699c.d(h5) : C0699c.e(h5));
        }
        if (abs < f5) {
            return null;
        }
        if (enumC1418c02 == null) {
            long j5 = this.f2306n;
            float intBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) / C0699c.c(j5);
            r5 = C0699c.g(this.f2306n, C0699c.i(f5, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j5 & 4294967295L)) / r9) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)));
        } else {
            long j6 = this.f2306n;
            float d5 = enumC1418c02 == enumC1418c0 ? C0699c.d(j6) : C0699c.e(j6);
            long j7 = this.f2306n;
            float signum = d5 - (Math.signum(enumC1418c02 == enumC1418c0 ? C0699c.d(j7) : C0699c.e(j7)) * f5);
            long j8 = this.f2306n;
            float e5 = enumC1418c02 == enumC1418c0 ? C0699c.e(j8) : C0699c.d(j8);
            r5 = enumC1418c02 == enumC1418c0 ? e3.d.r(signum, e5) : e3.d.r(e5, signum);
        }
        return new C0699c(r5);
    }

    public e4.q q() {
        L1.c cVar = new L1.c(2);
        while (true) {
            String E4 = ((InterfaceC1394j) this.f2307o).E(this.f2306n);
            this.f2306n -= E4.length();
            if (E4.length() == 0) {
                return cVar.i();
            }
            int r02 = K3.o.r0(E4, ':', 1, false, 4);
            if (r02 != -1) {
                String substring = E4.substring(0, r02);
                C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = E4.substring(r02 + 1);
                C3.l.e(substring2, "this as java.lang.String).substring(startIndex)");
                cVar.f(substring, substring2);
            } else if (E4.charAt(0) == ':') {
                String substring3 = E4.substring(1);
                C3.l.e(substring3, "this as java.lang.String).substring(startIndex)");
                cVar.f("", substring3);
            } else {
                cVar.f("", E4);
            }
        }
    }

    public void r(Exception exc) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f2307o) == null) {
            this.f2307o = exc;
            this.f2306n = 100 + elapsedRealtime;
        }
        if (elapsedRealtime >= this.f2306n) {
            Exception exc2 = (Exception) this.f2307o;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.f2307o;
            this.f2307o = null;
            throw exc3;
        }
    }

    @Override // Q1.p
    public void readFully(byte[] bArr, int i5, int i6) {
        ((Q1.p) this.f2307o).readFully(bArr, i5, i6);
    }

    @Override // Q1.q
    public Q1.I z(int i5, int i6) {
        return ((Q1.q) this.f2307o).z(i5, i6);
    }

    public Q(C0439k c0439k, long j5) {
        this.f2307o = c0439k;
        x1.c.d(c0439k.f6622q >= j5);
        this.f2306n = j5;
    }

    public Q(EnumC1418c0 enumC1418c0) {
        this.f2307o = enumC1418c0;
        this.f2306n = 0L;
    }
}
