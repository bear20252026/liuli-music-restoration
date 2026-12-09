package l4;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public int f11398a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f11399b = new int[10];

    public final int a() {
        if ((this.f11398a & 128) != 0) {
            return this.f11399b[7];
        }
        return 65535;
    }

    public final void b(B b5) {
        C3.l.f(b5, "other");
        for (int i5 = 0; i5 < 10; i5++) {
            if (((1 << i5) & b5.f11398a) != 0) {
                c(i5, b5.f11399b[i5]);
            }
        }
    }

    public final void c(int i5, int i6) {
        if (i5 >= 0) {
            int[] iArr = this.f11399b;
            if (i5 >= iArr.length) {
                return;
            }
            this.f11398a = (1 << i5) | this.f11398a;
            iArr[i5] = i6;
        }
    }
}
