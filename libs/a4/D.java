package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class D extends V {

    /* renamed from: a, reason: collision with root package name */
    public int[] f8063a;

    /* renamed from: b, reason: collision with root package name */
    public int f8064b;

    @Override // a4.V
    public final Object a() {
        int[] copyOf = Arrays.copyOf(this.f8063a, this.f8064b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        int[] iArr = this.f8063a;
        if (iArr.length < i5) {
            int length = iArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8063a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8064b;
    }
}
