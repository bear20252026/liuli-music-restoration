package w2;

import Q1.C0439k;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: c, reason: collision with root package name */
    public boolean f16497c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16498d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16499e;

    /* renamed from: a, reason: collision with root package name */
    public final x1.w f16495a = new x1.w(0);

    /* renamed from: f, reason: collision with root package name */
    public long f16500f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f16501g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f16502h = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final x1.r f16496b = new x1.r();

    public static int b(byte[] bArr, int i5) {
        return (bArr[i5 + 3] & 255) | ((bArr[i5] & 255) << 24) | ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5 + 2] & 255) << 8);
    }

    public static long c(x1.r rVar) {
        int i5 = rVar.f16707b;
        if (rVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        rVar.e(bArr, 0, 9);
        rVar.G(i5);
        byte b5 = bArr[0];
        if ((b5 & 196) == 68) {
            byte b6 = bArr[2];
            if ((b6 & 4) == 4) {
                byte b7 = bArr[4];
                if ((b7 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j5 = b5;
                    long j6 = b6;
                    return ((j6 & 3) << 13) | ((j5 & 3) << 28) | (((56 & j5) >> 3) << 30) | ((bArr[1] & 255) << 20) | (((j6 & 248) >> 3) << 15) | ((bArr[3] & 255) << 5) | ((b7 & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(C0439k c0439k) {
        byte[] bArr = x1.y.f16725f;
        x1.r rVar = this.f16496b;
        rVar.getClass();
        rVar.E(bArr, bArr.length);
        this.f16497c = true;
        c0439k.f6624s = 0;
    }
}
