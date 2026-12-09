package a4;

import java.util.Arrays;

/* renamed from: a4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0484d extends V {

    /* renamed from: a, reason: collision with root package name */
    public boolean[] f8112a;

    /* renamed from: b, reason: collision with root package name */
    public int f8113b;

    @Override // a4.V
    public final Object a() {
        boolean[] copyOf = Arrays.copyOf(this.f8112a, this.f8113b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        boolean[] zArr = this.f8112a;
        if (zArr.length < i5) {
            int length = zArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            boolean[] copyOf = Arrays.copyOf(zArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8112a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8113b;
    }
}
