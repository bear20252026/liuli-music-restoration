package w2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f16321f = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f16322a;

    /* renamed from: b, reason: collision with root package name */
    public int f16323b;

    /* renamed from: c, reason: collision with root package name */
    public int f16324c;

    /* renamed from: d, reason: collision with root package name */
    public int f16325d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f16326e;

    public final void a(byte[] bArr, int i5, int i6) {
        if (this.f16322a) {
            int i7 = i6 - i5;
            byte[] bArr2 = this.f16326e;
            int length = bArr2.length;
            int i8 = this.f16324c;
            if (length < i8 + i7) {
                this.f16326e = Arrays.copyOf(bArr2, (i8 + i7) * 2);
            }
            System.arraycopy(bArr, i5, this.f16326e, this.f16324c, i7);
            this.f16324c += i7;
        }
    }
}
