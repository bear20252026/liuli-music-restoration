package c4;

import I1.A;
import android.util.SparseBooleanArray;
import u1.C1527n;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8939a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8940b;

    public e(A a5) {
        this.f8940b = a5;
        this.f8939a = true;
    }

    public void a(int i5) {
        x1.c.i(!this.f8939a);
        ((SparseBooleanArray) this.f8940b).append(i5, true);
    }

    public void b(C1527n c1527n) {
        for (int i5 = 0; i5 < c1527n.f15372a.size(); i5++) {
            a(c1527n.b(i5));
        }
    }

    public void c(int... iArr) {
        for (int i5 : iArr) {
            a(i5);
        }
    }

    public C1527n d() {
        x1.c.i(!this.f8939a);
        this.f8939a = true;
        return new C1527n((SparseBooleanArray) this.f8940b);
    }

    public void e() {
        this.f8939a = true;
    }

    public void f() {
        this.f8939a = false;
    }

    public void g() {
        this.f8939a = false;
    }

    public void h(byte b5) {
        long j5 = b5;
        A a5 = (A) this.f8940b;
        a5.getClass();
        a5.s(String.valueOf(j5));
    }

    public void i(char c5) {
        A a5 = (A) this.f8940b;
        a5.m(a5.f3100o, 1);
        char[] cArr = (char[]) a5.f3101p;
        int i5 = a5.f3100o;
        a5.f3100o = i5 + 1;
        cArr[i5] = c5;
    }

    public void j(int i5) {
        long j5 = i5;
        A a5 = (A) this.f8940b;
        a5.getClass();
        a5.s(String.valueOf(j5));
    }

    public void k(long j5) {
        A a5 = (A) this.f8940b;
        a5.getClass();
        a5.s(String.valueOf(j5));
    }

    public void l(String str) {
        C3.l.f(str, "v");
        ((A) this.f8940b).s(str);
    }

    public void m(short s5) {
        long j5 = s5;
        A a5 = (A) this.f8940b;
        a5.getClass();
        a5.s(String.valueOf(j5));
    }

    public void n(String str) {
        int i5;
        C3.l.f(str, "value");
        A a5 = (A) this.f8940b;
        a5.getClass();
        a5.m(a5.f3100o, str.length() + 2);
        char[] cArr = (char[]) a5.f3101p;
        int i6 = a5.f3100o;
        int i7 = i6 + 1;
        cArr[i6] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i7);
        int i8 = length + i7;
        int i9 = i7;
        while (i9 < i8) {
            char c5 = cArr[i9];
            byte[] bArr = w.f8990b;
            if (c5 < bArr.length && bArr[c5] != 0) {
                int length2 = str.length();
                for (int i10 = i9 - i7; i10 < length2; i10++) {
                    a5.m(i9, 2);
                    char charAt = str.charAt(i10);
                    byte[] bArr2 = w.f8990b;
                    if (charAt < bArr2.length) {
                        byte b5 = bArr2[charAt];
                        if (b5 == 0) {
                            i5 = i9 + 1;
                            ((char[]) a5.f3101p)[i9] = charAt;
                        } else {
                            if (b5 == 1) {
                                String str2 = w.f8989a[charAt];
                                C3.l.c(str2);
                                a5.m(i9, str2.length());
                                str2.getChars(0, str2.length(), (char[]) a5.f3101p, i9);
                                int length3 = str2.length() + i9;
                                a5.f3100o = length3;
                                i9 = length3;
                            } else {
                                char[] cArr2 = (char[]) a5.f3101p;
                                cArr2[i9] = '\\';
                                cArr2[i9 + 1] = (char) b5;
                                i9 += 2;
                                a5.f3100o = i9;
                            }
                        }
                    } else {
                        i5 = i9 + 1;
                        ((char[]) a5.f3101p)[i9] = charAt;
                    }
                    i9 = i5;
                }
                a5.m(i9, 1);
                ((char[]) a5.f3101p)[i9] = '\"';
                a5.f3100o = i9 + 1;
                return;
            }
            i9++;
        }
        cArr[i8] = '\"';
        a5.f3100o = i8 + 1;
    }

    public void o() {
    }

    public void p() {
    }

    public e() {
        this.f8940b = new SparseBooleanArray();
    }
}
