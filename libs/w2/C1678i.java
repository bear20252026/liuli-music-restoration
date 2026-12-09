package w2;

import java.util.Arrays;

/* renamed from: w2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1678i {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f16299e = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f16300a;

    /* renamed from: b, reason: collision with root package name */
    public int f16301b;

    /* renamed from: c, reason: collision with root package name */
    public int f16302c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f16303d;

    public final void a(byte[] bArr, int i5, int i6) {
        if (this.f16300a) {
            int i7 = i6 - i5;
            byte[] bArr2 = this.f16303d;
            int length = bArr2.length;
            int i8 = this.f16301b;
            if (length < i8 + i7) {
                this.f16303d = Arrays.copyOf(bArr2, (i8 + i7) * 2);
            }
            System.arraycopy(bArr, i5, this.f16303d, this.f16301b, i7);
            this.f16301b += i7;
        }
    }
}
