package a4;

import java.util.Arrays;

/* renamed from: a4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0487g extends V {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f8122a;

    /* renamed from: b, reason: collision with root package name */
    public int f8123b;

    @Override // a4.V
    public final Object a() {
        byte[] copyOf = Arrays.copyOf(this.f8122a, this.f8123b);
        C3.l.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // a4.V
    public final void b(int i5) {
        byte[] bArr = this.f8122a;
        if (bArr.length < i5) {
            int length = bArr.length * 2;
            if (i5 < length) {
                i5 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i5);
            C3.l.e(copyOf, "copyOf(...)");
            this.f8122a = copyOf;
        }
    }

    @Override // a4.V
    public final int d() {
        return this.f8123b;
    }
}
