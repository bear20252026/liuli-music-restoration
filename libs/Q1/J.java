package Q1;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6535a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    public boolean f6536b;

    /* renamed from: c, reason: collision with root package name */
    public int f6537c;

    /* renamed from: d, reason: collision with root package name */
    public long f6538d;

    /* renamed from: e, reason: collision with root package name */
    public int f6539e;

    /* renamed from: f, reason: collision with root package name */
    public int f6540f;

    /* renamed from: g, reason: collision with root package name */
    public int f6541g;

    public final void a(I i5, H h5) {
        if (this.f6537c > 0) {
            i5.b(this.f6538d, this.f6539e, this.f6540f, this.f6541g, h5);
            this.f6537c = 0;
        }
    }

    public final void b(I i5, long j5, int i6, int i7, int i8, H h5) {
        x1.c.h("TrueHD chunk samples must be contiguous in the sample queue.", this.f6541g <= i7 + i8);
        if (this.f6536b) {
            int i9 = this.f6537c;
            int i10 = i9 + 1;
            this.f6537c = i10;
            if (i9 == 0) {
                this.f6538d = j5;
                this.f6539e = i6;
                this.f6540f = 0;
            }
            this.f6540f += i7;
            this.f6541g = i8;
            if (i10 >= 16) {
                a(i5, h5);
            }
        }
    }

    public final void c(p pVar) {
        if (this.f6536b) {
            return;
        }
        byte[] bArr = this.f6535a;
        int i5 = 0;
        pVar.l(bArr, 0, 10);
        pVar.e();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b5 = bArr[7];
            if ((b5 & 254) == 186) {
                i5 = 40 << ((bArr[(b5 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i5 == 0) {
            return;
        }
        this.f6536b = true;
    }
}
