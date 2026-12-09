package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class c0 extends V {

    /* renamed from: a, reason: collision with root package name */
    public short[] f8110a;

    /* renamed from: b, reason: collision with root package name */
    public int f8111b;

    @Override // a4.V
    public final Object a() {
        short[] copyOf = Arrays.copyOf(this.f8110a, this.f8111b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        short[] sArr = this.f8110a;
        if (sArr.length < i5) {
            int length = sArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8110a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8111b;
    }
}
