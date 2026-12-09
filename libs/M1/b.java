package M1;

import c3.C0579H;
import java.util.ArrayList;
import java.util.Arrays;
import u1.C1530q;
import u1.h0;

/* loaded from: classes.dex */
public final class b implements r {

    /* renamed from: a, reason: collision with root package name */
    public final h0 f5284a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5285b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f5286c;

    /* renamed from: d, reason: collision with root package name */
    public final C1530q[] f5287d;

    /* renamed from: e, reason: collision with root package name */
    public int f5288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5289f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(h0 h0Var, int[] iArr) {
        this(h0Var, iArr, (byte) 0);
        this.f5289f = 0;
    }

    public static void m(ArrayList arrayList, long[] jArr) {
        long j5 = 0;
        for (long j6 : jArr) {
            j5 += j6;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            C0579H c0579h = (C0579H) arrayList.get(i5);
            if (c0579h != null) {
                c0579h.a(new a(j5, jArr[i5]));
            }
        }
    }

    private final void n() {
    }

    private final void p() {
    }

    private final void r(float f5) {
    }

    @Override // M1.r
    public final C1530q b(int i5) {
        return this.f5287d[i5];
    }

    @Override // M1.r
    public void c() {
        int i5 = this.f5289f;
    }

    @Override // M1.r
    public final int d(int i5) {
        return this.f5286c[i5];
    }

    @Override // M1.r
    public void e() {
        int i5 = this.f5289f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5284a.equals(bVar.f5284a) && Arrays.equals(this.f5286c, bVar.f5286c);
    }

    @Override // M1.r
    public final int f() {
        return this.f5286c[0];
    }

    @Override // M1.r
    public final h0 g() {
        return this.f5284a;
    }

    @Override // M1.r
    public final C1530q h() {
        return this.f5287d[0];
    }

    public final int hashCode() {
        if (this.f5288e == 0) {
            this.f5288e = Arrays.hashCode(this.f5286c) + (System.identityHashCode(this.f5284a) * 31);
        }
        return this.f5288e;
    }

    @Override // M1.r
    public void i(float f5) {
        int i5 = this.f5289f;
    }

    @Override // M1.r
    public final int l(int i5) {
        for (int i6 = 0; i6 < this.f5285b; i6++) {
            if (this.f5286c[i6] == i5) {
                return i6;
            }
        }
        return -1;
    }

    @Override // M1.r
    public final int length() {
        return this.f5286c.length;
    }

    public final void o() {
    }

    public final void q() {
    }

    public final void s(float f5) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(h0 h0Var, int i5) {
        this(h0Var, new int[]{i5}, (byte) 0);
        this.f5289f = 1;
    }

    public b(h0 h0Var, int[] iArr, byte b5) {
        C1530q[] c1530qArr;
        x1.c.i(iArr.length > 0);
        h0Var.getClass();
        this.f5284a = h0Var;
        int length = iArr.length;
        this.f5285b = length;
        this.f5287d = new C1530q[length];
        int i5 = 0;
        while (true) {
            int length2 = iArr.length;
            c1530qArr = h0Var.f15238d;
            if (i5 >= length2) {
                break;
            }
            this.f5287d[i5] = c1530qArr[iArr[i5]];
            i5++;
        }
        Arrays.sort(this.f5287d, new I0.o(1));
        this.f5286c = new int[this.f5285b];
        int i6 = 0;
        while (true) {
            int i7 = this.f5285b;
            if (i6 < i7) {
                int[] iArr2 = this.f5286c;
                C1530q c1530q = this.f5287d[i6];
                int i8 = 0;
                while (true) {
                    if (i8 >= c1530qArr.length) {
                        i8 = -1;
                        break;
                    } else if (c1530q == c1530qArr[i8]) {
                        break;
                    } else {
                        i8++;
                    }
                }
                iArr2[i6] = i8;
                i6++;
            } else {
                long[] jArr = new long[i7];
                return;
            }
        }
    }
}
