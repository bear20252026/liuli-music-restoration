package a4;

import java.util.Arrays;

/* renamed from: a4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491k extends V {

    /* renamed from: a, reason: collision with root package name */
    public char[] f8134a;

    /* renamed from: b, reason: collision with root package name */
    public int f8135b;

    @Override // a4.V
    public final Object a() {
        char[] copyOf = Arrays.copyOf(this.f8134a, this.f8135b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        char[] cArr = this.f8134a;
        if (cArr.length < i5) {
            int length = cArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            char[] copyOf = Arrays.copyOf(cArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8134a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8135b;
    }
}
