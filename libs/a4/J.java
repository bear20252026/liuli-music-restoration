package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class J extends V {

    /* renamed from: a, reason: collision with root package name */
    public long[] f8075a;

    /* renamed from: b, reason: collision with root package name */
    public int f8076b;

    @Override // a4.V
    public final Object a() {
        long[] copyOf = Arrays.copyOf(this.f8075a, this.f8076b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        long[] jArr = this.f8075a;
        if (jArr.length < i5) {
            int length = jArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8075a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8076b;
    }
}
