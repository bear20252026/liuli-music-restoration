package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class j0 extends V {

    /* renamed from: a, reason: collision with root package name */
    public int[] f8132a;

    /* renamed from: b, reason: collision with root package name */
    public int f8133b;

    @Override // a4.V
    public final Object a() {
        int[] copyOf = Arrays.copyOf(this.f8132a, this.f8133b);
        C3.l.e(copyOf, "copyOf(...)");
        return new o3.t(copyOf);
    }

    @Override // a4.V
    public final void b(int i5) {
        int[] iArr = this.f8132a;
        if (iArr.length < i5) {
            int length = iArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8132a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8133b;
    }
}
