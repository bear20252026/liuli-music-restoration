package w2;

import Q1.I;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final I f16327a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16328b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16329c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16330d;

    /* renamed from: e, reason: collision with root package name */
    public int f16331e;

    /* renamed from: f, reason: collision with root package name */
    public int f16332f;

    /* renamed from: g, reason: collision with root package name */
    public long f16333g;

    /* renamed from: h, reason: collision with root package name */
    public long f16334h;

    public l(I i5) {
        this.f16327a = i5;
    }

    public final void a(byte[] bArr, int i5, int i6) {
        if (this.f16329c) {
            int i7 = this.f16332f;
            int i8 = (i5 + 1) - i7;
            if (i8 >= i6) {
                this.f16332f = (i6 - i5) + i7;
            } else {
                this.f16330d = ((bArr[i8] & 192) >> 6) == 0;
                this.f16329c = false;
            }
        }
    }

    public final void b(int i5, long j5, boolean z4) {
        x1.c.i(this.f16334h != -9223372036854775807L);
        if (this.f16331e == 182 && z4 && this.f16328b) {
            this.f16327a.b(this.f16334h, this.f16330d ? 1 : 0, (int) (j5 - this.f16333g), i5, null);
        }
        if (this.f16331e != 179) {
            this.f16333g = j5;
        }
    }
}
