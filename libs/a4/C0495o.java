package a4;

import java.util.Arrays;

/* renamed from: a4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0495o extends V {

    /* renamed from: a, reason: collision with root package name */
    public double[] f8146a;

    /* renamed from: b, reason: collision with root package name */
    public int f8147b;

    @Override // a4.V
    public final Object a() {
        double[] copyOf = Arrays.copyOf(this.f8146a, this.f8147b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        double[] dArr = this.f8146a;
        if (dArr.length < i5) {
            int length = dArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            double[] copyOf = Arrays.copyOf(dArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8146a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8147b;
    }
}
