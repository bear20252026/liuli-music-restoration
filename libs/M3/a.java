package M3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class a implements Serializable {

    /* renamed from: p, reason: collision with root package name */
    public static final a f5455p = new a(0, 0);

    /* renamed from: n, reason: collision with root package name */
    public final long f5456n;

    /* renamed from: o, reason: collision with root package name */
    public final long f5457o;

    public a(long j5, long j6) {
        this.f5456n = j5;
        this.f5457o = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5456n == aVar.f5456n && this.f5457o == aVar.f5457o;
    }

    public final int hashCode() {
        long j5 = this.f5456n ^ this.f5457o;
        return ((int) j5) ^ ((int) (j5 >> 32));
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        long j5 = this.f5457o;
        J2.a.z(j5, bArr, 24, 6);
        bArr[23] = 45;
        J2.a.z(j5 >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        long j6 = this.f5456n;
        J2.a.z(j6, bArr, 14, 2);
        bArr[13] = 45;
        J2.a.z(j6 >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        J2.a.z(j6 >>> 32, bArr, 0, 4);
        return new String(bArr, K3.a.f4666a);
    }
}
