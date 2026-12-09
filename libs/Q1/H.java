package Q1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final int f6531a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f6532b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6533c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6534d;

    public H(int i5, int i6, int i7, byte[] bArr) {
        this.f6531a = i5;
        this.f6532b = bArr;
        this.f6533c = i6;
        this.f6534d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || H.class != obj.getClass()) {
            return false;
        }
        H h5 = (H) obj;
        return this.f6531a == h5.f6531a && this.f6533c == h5.f6533c && this.f6534d == h5.f6534d && Arrays.equals(this.f6532b, h5.f6532b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f6532b) + (this.f6531a * 31)) * 31) + this.f6533c) * 31) + this.f6534d;
    }
}
