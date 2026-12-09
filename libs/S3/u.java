package S3;

import N3.M;
import N3.N;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class u {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7179b = AtomicIntegerFieldUpdater.newUpdater(u.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public M[] f7180a;

    public final void a(M m2) {
        m2.e((N) this);
        M[] mArr = this.f7180a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7179b;
        if (mArr == null) {
            mArr = new M[4];
            this.f7180a = mArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= mArr.length) {
            Object[] copyOf = Arrays.copyOf(mArr, atomicIntegerFieldUpdater.get(this) * 2);
            C3.l.e(copyOf, "copyOf(...)");
            mArr = (M[]) copyOf;
            this.f7180a = mArr;
        }
        int i5 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i5 + 1);
        mArr[i5] = m2;
        m2.f6028o = i5;
        c(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final N3.M b(int r9) {
        /*
            r8 = this;
            N3.M[] r0 = r8.f7180a
            C3.l.c(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = S3.u.f7179b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            C3.l.c(r4)
            r5 = r0[r2]
            C3.l.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.d(r9, r2)
            r8.c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            N3.M[] r5 = r8.f7180a
            C3.l.c(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            C3.l.c(r6)
            r7 = r5[r4]
            C3.l.c(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            C3.l.c(r4)
            r5 = r5[r2]
            C3.l.c(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            C3.l.c(r9)
            r2 = 0
            r9.e(r2)
            r9.f6028o = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: S3.u.b(int):N3.M");
    }

    public final void c(int i5) {
        while (i5 > 0) {
            M[] mArr = this.f7180a;
            C3.l.c(mArr);
            int i6 = (i5 - 1) / 2;
            M m2 = mArr[i6];
            C3.l.c(m2);
            M m5 = mArr[i5];
            C3.l.c(m5);
            if (m2.compareTo(m5) <= 0) {
                return;
            }
            d(i5, i6);
            i5 = i6;
        }
    }

    public final void d(int i5, int i6) {
        M[] mArr = this.f7180a;
        C3.l.c(mArr);
        M m2 = mArr[i6];
        C3.l.c(m2);
        M m5 = mArr[i5];
        C3.l.c(m5);
        mArr[i5] = m2;
        mArr[i6] = m5;
        m2.f6028o = i5;
        m5.f6028o = i6;
    }
}
