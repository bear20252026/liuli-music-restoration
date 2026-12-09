package J0;

import B1.s;
import C3.l;
import G.C0185n;
import I0.k;
import Q1.C0435g;
import Q1.C0439k;
import Q1.InterfaceC0436h;
import f1.AbstractC0703a;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;
import p3.AbstractC1291E;
import p3.AbstractC1304l;
import x1.r;
import x1.w;
import x1.y;

/* loaded from: classes.dex */
public final class g implements InterfaceC0436h {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3352n;

    /* renamed from: o, reason: collision with root package name */
    public int f3353o;

    /* renamed from: p, reason: collision with root package name */
    public int f3354p;

    /* renamed from: q, reason: collision with root package name */
    public Object f3355q;

    /* renamed from: r, reason: collision with root package name */
    public Object f3356r;

    public g(CharSequence charSequence, int i5, Locale locale) {
        this.f3352n = 0;
        this.f3355q = charSequence;
        if (charSequence.length() >= 0) {
            if (i5 >= 0 && i5 <= charSequence.length()) {
                BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
                this.f3356r = wordInstance;
                this.f3353o = Math.max(0, -50);
                this.f3354p = Math.min(charSequence.length(), i5 + 50);
                wordInstance.setText(new k(charSequence, i5));
                return;
            }
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
    }

    public synchronized void a(long j5, Object obj) {
        if (this.f3354p > 0) {
            if (j5 <= ((long[]) this.f3355q)[((this.f3353o + r0) - 1) % ((Object[]) this.f3356r).length]) {
                c();
            }
        }
        d();
        int i5 = this.f3353o;
        int i6 = this.f3354p;
        Object[] objArr = (Object[]) this.f3356r;
        int length = (i5 + i6) % objArr.length;
        ((long[]) this.f3355q)[length] = j5;
        objArr[length] = obj;
        this.f3354p = i6 + 1;
    }

    public void b(int i5) {
        int i6 = this.f3353o;
        int i7 = this.f3354p;
        if (i5 > i7 || i6 > i5) {
            StringBuilder sb = new StringBuilder("Invalid offset: ");
            sb.append(i5);
            sb.append(". Valid range is [");
            sb.append(i6);
            sb.append(" , ");
            throw new IllegalArgumentException(s.j(sb, i7, ']').toString());
        }
    }

    public synchronized void c() {
        this.f3353o = 0;
        this.f3354p = 0;
        Arrays.fill((Object[]) this.f3356r, (Object) null);
    }

    public void d() {
        int length = ((Object[]) this.f3356r).length;
        if (this.f3354p < length) {
            return;
        }
        int i5 = length * 2;
        long[] jArr = new long[i5];
        Object[] objArr = new Object[i5];
        int i6 = this.f3353o;
        int i7 = length - i6;
        System.arraycopy((long[]) this.f3355q, i6, jArr, 0, i7);
        System.arraycopy((Object[]) this.f3356r, this.f3353o, objArr, 0, i7);
        int i8 = this.f3353o;
        if (i8 > 0) {
            System.arraycopy((long[]) this.f3355q, 0, jArr, i7, i8);
            System.arraycopy((Object[]) this.f3356r, 0, objArr, i7, this.f3353o);
        }
        this.f3355q = jArr;
        this.f3356r = objArr;
        this.f3353o = 0;
    }

    public int e() {
        C0185n c0185n = (C0185n) this.f3356r;
        if (c0185n == null) {
            return ((String) this.f3355q).length();
        }
        return (c0185n.f2637b - c0185n.d()) + (((String) this.f3355q).length() - (this.f3354p - this.f3353o));
    }

    @Override // Q1.InterfaceC0436h
    public C0435g f(C0439k c0439k, long j5) {
        long j6 = c0439k.f6622q;
        int min = (int) Math.min(this.f3354p, c0439k.f6621p - j6);
        r rVar = (r) this.f3356r;
        rVar.D(min);
        c0439k.i(rVar.f16706a, 0, min, false);
        int i5 = rVar.f16708c;
        long j7 = -1;
        long j8 = -1;
        long j9 = -9223372036854775807L;
        while (rVar.a() >= 188) {
            byte[] bArr = rVar.f16706a;
            int i6 = rVar.f16707b;
            while (i6 < i5 && bArr[i6] != 71) {
                i6++;
            }
            int i7 = i6 + 188;
            if (i7 > i5) {
                break;
            }
            long z4 = AbstractC1291E.z(rVar, i6, this.f3353o);
            if (z4 != -9223372036854775807L) {
                long b5 = ((w) this.f3355q).b(z4);
                if (b5 > j5) {
                    return j9 == -9223372036854775807L ? new C0435g(-1, b5, j6) : new C0435g(0, -9223372036854775807L, j6 + j8);
                }
                if (100000 + b5 > j5) {
                    return new C0435g(0, -9223372036854775807L, j6 + i6);
                }
                j8 = i6;
                j9 = b5;
            }
            rVar.G(i7);
            j7 = i7;
        }
        return j9 != -9223372036854775807L ? new C0435g(-2, j9, j6 + j7) : C0435g.f6602d;
    }

    public boolean g(int i5) {
        return i5 <= this.f3354p && this.f3353o + 1 <= i5 && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f3355q, i5));
    }

    public boolean h(int i5) {
        int i6 = this.f3353o + 1;
        if (i5 > this.f3354p || i6 > i5) {
            return false;
        }
        return E3.a.X(Character.codePointBefore((CharSequence) this.f3355q, i5));
    }

    public boolean i(int i5) {
        return i5 < this.f3354p && this.f3353o <= i5 && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f3355q, i5));
    }

    public boolean j(int i5) {
        if (i5 >= this.f3354p || this.f3353o > i5) {
            return false;
        }
        return E3.a.X(Character.codePointAt((CharSequence) this.f3355q, i5));
    }

    public synchronized Object k() {
        return this.f3354p == 0 ? null : m();
    }

    public synchronized Object l(long j5) {
        Object obj;
        obj = null;
        while (this.f3354p > 0 && j5 - ((long[]) this.f3355q)[this.f3353o] >= 0) {
            obj = m();
        }
        return obj;
    }

    public Object m() {
        x1.c.i(this.f3354p > 0);
        Object[] objArr = (Object[]) this.f3356r;
        int i5 = this.f3353o;
        Object obj = objArr[i5];
        objArr[i5] = null;
        this.f3353o = (i5 + 1) % objArr.length;
        this.f3354p--;
        return obj;
    }

    public void n(int i5, int i6, String str) {
        if (i5 > i6) {
            throw new IllegalArgumentException(s.e(i5, i6, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("start must be non-negative, but was ", i5).toString());
        }
        C0185n c0185n = (C0185n) this.f3356r;
        if (c0185n == null) {
            int max = Math.max(255, str.length() + 128);
            char[] cArr = new char[max];
            int min = Math.min(i5, 64);
            int min2 = Math.min(((String) this.f3355q).length() - i6, 64);
            String str2 = (String) this.f3355q;
            int i7 = i5 - min;
            l.d(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i7, i5, cArr, 0);
            String str3 = (String) this.f3355q;
            int i8 = max - min2;
            int i9 = min2 + i6;
            l.d(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i6, i9, cArr, i8);
            str.getChars(0, str.length(), cArr, min);
            int length = str.length() + min;
            C0185n c0185n2 = new C0185n(1, (byte) 0);
            c0185n2.f2637b = max;
            c0185n2.f2640e = cArr;
            c0185n2.f2638c = length;
            c0185n2.f2639d = i8;
            this.f3356r = c0185n2;
            this.f3353o = i7;
            this.f3354p = i9;
            return;
        }
        int i10 = this.f3353o;
        int i11 = i5 - i10;
        int i12 = i6 - i10;
        if (i11 < 0 || i12 > c0185n.f2637b - c0185n.d()) {
            this.f3355q = toString();
            this.f3356r = null;
            this.f3353o = -1;
            this.f3354p = -1;
            n(i5, i6, str);
            return;
        }
        int length2 = str.length() - (i12 - i11);
        if (length2 > c0185n.d()) {
            int d5 = length2 - c0185n.d();
            int i13 = c0185n.f2637b;
            do {
                i13 *= 2;
            } while (i13 - c0185n.f2637b < d5);
            char[] cArr2 = new char[i13];
            AbstractC1304l.J((char[]) c0185n.f2640e, cArr2, 0, 0, c0185n.f2638c);
            int i14 = c0185n.f2637b;
            int i15 = c0185n.f2639d;
            int i16 = i14 - i15;
            int i17 = i13 - i16;
            AbstractC1304l.J((char[]) c0185n.f2640e, cArr2, i17, i15, i16 + i15);
            c0185n.f2640e = cArr2;
            c0185n.f2637b = i13;
            c0185n.f2639d = i17;
        }
        int i18 = c0185n.f2638c;
        if (i11 < i18 && i12 <= i18) {
            int i19 = i18 - i12;
            char[] cArr3 = (char[]) c0185n.f2640e;
            AbstractC1304l.J(cArr3, cArr3, c0185n.f2639d - i19, i12, i18);
            c0185n.f2638c = i11;
            c0185n.f2639d -= i19;
        } else if (i11 >= i18 || i12 < i18) {
            int d6 = c0185n.d() + i11;
            int d7 = c0185n.d() + i12;
            int i20 = c0185n.f2639d;
            char[] cArr4 = (char[]) c0185n.f2640e;
            AbstractC1304l.J(cArr4, cArr4, c0185n.f2638c, i20, d6);
            c0185n.f2638c += d6 - i20;
            c0185n.f2639d = d7;
        } else {
            c0185n.f2639d = c0185n.d() + i12;
            c0185n.f2638c = i11;
        }
        str.getChars(0, str.length(), (char[]) c0185n.f2640e, c0185n.f2638c);
        c0185n.f2638c = str.length() + c0185n.f2638c;
    }

    @Override // Q1.InterfaceC0436h
    public void o() {
        byte[] bArr = y.f16725f;
        r rVar = (r) this.f3356r;
        rVar.getClass();
        rVar.E(bArr, bArr.length);
    }

    public synchronized int p() {
        return this.f3354p;
    }

    public String toString() {
        switch (this.f3352n) {
            case 1:
                C0185n c0185n = (C0185n) this.f3356r;
                if (c0185n == null) {
                    return (String) this.f3355q;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.f3355q, 0, this.f3353o);
                sb.append((char[]) c0185n.f2640e, 0, c0185n.f2638c);
                char[] cArr = (char[]) c0185n.f2640e;
                int i5 = c0185n.f2639d;
                sb.append(cArr, i5, c0185n.f2637b - i5);
                String str = (String) this.f3355q;
                sb.append((CharSequence) str, this.f3354p, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public g(int i5, byte b5) {
        this.f3352n = i5;
        switch (i5) {
            case 4:
                this.f3355q = new long[10];
                this.f3356r = new Object[10];
                return;
            default:
                return;
        }
    }

    public g(int i5, w wVar) {
        this.f3352n = 3;
        this.f3353o = i5;
        this.f3355q = wVar;
        this.f3354p = 112800;
        this.f3356r = new r();
    }

    public g(int i5) {
        this.f3352n = 2;
        this.f3355q = new k2.r[i5];
        this.f3354p = 0;
    }
}
