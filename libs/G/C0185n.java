package G;

import java.util.NoSuchElementException;
import p3.AbstractC1304l;
import u1.C1524k;

/* renamed from: G.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0185n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2636a;

    /* renamed from: b, reason: collision with root package name */
    public int f2637b;

    /* renamed from: c, reason: collision with root package name */
    public int f2638c;

    /* renamed from: d, reason: collision with root package name */
    public int f2639d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2640e;

    public /* synthetic */ C0185n(int i5, byte b5) {
        this.f2636a = i5;
    }

    public void a(int i5) {
        int[] iArr = (int[]) this.f2640e;
        int i6 = this.f2638c;
        iArr[i6] = i5;
        int i7 = this.f2639d & (i6 + 1);
        this.f2638c = i7;
        int i8 = this.f2637b;
        if (i7 == i8) {
            int length = iArr.length;
            int i9 = length - i8;
            int i10 = length << 1;
            if (i10 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i10];
            AbstractC1304l.H(0, i8, length, iArr, iArr2);
            AbstractC1304l.H(i9, 0, this.f2637b, (int[]) this.f2640e, iArr2);
            this.f2640e = iArr2;
            this.f2637b = 0;
            this.f2638c = length;
            this.f2639d = i10 - 1;
        }
    }

    public C0186o b(int i5) {
        return new C0186o(q0.c.L((H0.G) this.f2640e, i5), i5, 1L);
    }

    public C1524k c() {
        x1.c.d(this.f2638c <= this.f2639d);
        return new C1524k(this);
    }

    public int d() {
        return this.f2639d - this.f2638c;
    }

    public int e(int i5) {
        return ((O.H) this.f2640e).f6135q[this.f2638c + i5];
    }

    public Object f(int i5) {
        return ((O.H) this.f2640e).f6137s[this.f2639d + i5];
    }

    public long g() {
        int i5 = this.f2638c;
        if (i5 == 0) {
            throw new NoSuchElementException();
        }
        int i6 = this.f2637b;
        long j5 = ((long[]) this.f2640e)[i6];
        this.f2637b = (i6 + 1) & this.f2639d;
        this.f2638c = i5 - 1;
        return j5;
    }

    public String toString() {
        switch (this.f2636a) {
            case 0:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i5 = this.f2637b;
                sb.append(i5);
                sb.append('-');
                H0.G g5 = (H0.G) this.f2640e;
                sb.append(q0.c.L(g5, i5));
                sb.append(',');
                int i6 = this.f2638c;
                sb.append(i6);
                sb.append('-');
                sb.append(q0.c.L(g5, i6));
                sb.append("), prevOffset=");
                return B1.s.j(sb, this.f2639d, ')');
            case 1:
                return "";
            default:
                return super.toString();
        }
    }

    public C0185n() {
        this.f2636a = 3;
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f2639d = highestOneBit - 1;
        this.f2640e = new int[highestOneBit];
    }

    public C0185n(int i5) {
        this.f2636a = 4;
        this.f2637b = i5;
    }

    public C0185n(O.H h5) {
        this.f2636a = 2;
        this.f2640e = h5;
    }

    public C0185n(int i5, int i6, int i7, H0.G g5) {
        this.f2636a = 0;
        this.f2637b = i5;
        this.f2638c = i6;
        this.f2639d = i7;
        this.f2640e = g5;
    }
}
