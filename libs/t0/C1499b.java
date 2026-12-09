package t0;

import C3.l;
import f1.AbstractC0703a;
import java.util.Arrays;

/* renamed from: t0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1499b {

    /* renamed from: a, reason: collision with root package name */
    public int f14790a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f14791b = new long[32];

    public void a(long j5) {
        int i5 = this.f14790a;
        long[] jArr = this.f14791b;
        if (i5 == jArr.length) {
            this.f14791b = Arrays.copyOf(jArr, i5 * 2);
        }
        long[] jArr2 = this.f14791b;
        int i6 = this.f14790a;
        this.f14790a = i6 + 1;
        jArr2[i6] = j5;
    }

    public void b(long j5) {
        if (c(j5)) {
            return;
        }
        int i5 = this.f14790a;
        long[] jArr = this.f14791b;
        if (i5 >= jArr.length) {
            long[] copyOf = Arrays.copyOf(jArr, Math.max(i5 + 1, jArr.length * 2));
            l.e(copyOf, "copyOf(this, newSize)");
            this.f14791b = copyOf;
        }
        this.f14791b[i5] = j5;
        if (i5 >= this.f14790a) {
            this.f14790a = i5 + 1;
        }
    }

    public boolean c(long j5) {
        int i5 = this.f14790a;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f14791b[i6] == j5) {
                return true;
            }
        }
        return false;
    }

    public long d(int i5) {
        if (i5 >= 0 && i5 < this.f14790a) {
            return this.f14791b[i5];
        }
        StringBuilder j5 = AbstractC0703a.j("Invalid index ", i5, ", size is ");
        j5.append(this.f14790a);
        throw new IndexOutOfBoundsException(j5.toString());
    }

    public void e(int i5) {
        int i6 = this.f14790a;
        if (i5 < i6) {
            int i7 = i6 - 1;
            while (i5 < i7) {
                long[] jArr = this.f14791b;
                int i8 = i5 + 1;
                jArr[i5] = jArr[i8];
                i5 = i8;
            }
            this.f14790a--;
        }
    }
}
