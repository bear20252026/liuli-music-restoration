package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class p0 extends V {

    /* renamed from: a, reason: collision with root package name */
    public short[] f8151a;

    /* renamed from: b, reason: collision with root package name */
    public int f8152b;

    @Override // a4.V
    public final Object a() {
        short[] copyOf = Arrays.copyOf(this.f8151a, this.f8152b);
        C3.l.e(copyOf, "copyOf(...)");
        return new o3.y(copyOf);
    }

    @Override // a4.V
    public final void b(int i5) {
        short[] sArr = this.f8151a;
        if (sArr.length < i5) {
            int length = sArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8151a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8152b;
    }
}
