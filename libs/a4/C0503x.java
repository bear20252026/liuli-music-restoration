package a4;

import java.util.Arrays;

/* renamed from: a4.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0503x extends V {

    /* renamed from: a, reason: collision with root package name */
    public float[] f8180a;

    /* renamed from: b, reason: collision with root package name */
    public int f8181b;

    @Override // a4.V
    public final Object a() {
        float[] copyOf = Arrays.copyOf(this.f8180a, this.f8181b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        float[] fArr = this.f8180a;
        if (fArr.length < i5) {
            int length = fArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            float[] copyOf = Arrays.copyOf(fArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8180a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8181b;
    }
}
