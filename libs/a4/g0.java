package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class g0 extends V {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f8124a;

    /* renamed from: b, reason: collision with root package name */
    public int f8125b;

    @Override // a4.V
    public final Object a() {
        byte[] copyOf = Arrays.copyOf(this.f8124a, this.f8125b);
        C3.l.e(copyOf, "copyOf(...)");
        return new o3.r(copyOf);
    }

    @Override // a4.V
    public final void b(int i5) {
        byte[] bArr = this.f8124a;
        if (bArr.length < i5) {
            int length = bArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8124a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8125b;
    }
}
