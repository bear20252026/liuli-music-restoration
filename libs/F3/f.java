package F3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class f extends e implements Serializable {

    /* renamed from: p, reason: collision with root package name */
    public int f2499p;

    /* renamed from: q, reason: collision with root package name */
    public int f2500q;

    /* renamed from: r, reason: collision with root package name */
    public int f2501r;

    /* renamed from: s, reason: collision with root package name */
    public int f2502s;

    /* renamed from: t, reason: collision with root package name */
    public int f2503t;

    /* renamed from: u, reason: collision with root package name */
    public int f2504u;

    @Override // F3.e
    public final int a(int i5) {
        return ((-i5) >> 31) & (b() >>> (32 - i5));
    }

    @Override // F3.e
    public final int b() {
        int i5 = this.f2499p;
        int i6 = i5 ^ (i5 >>> 2);
        this.f2499p = this.f2500q;
        this.f2500q = this.f2501r;
        this.f2501r = this.f2502s;
        int i7 = this.f2503t;
        this.f2502s = i7;
        int i8 = ((i6 ^ (i6 << 1)) ^ i7) ^ (i7 << 4);
        this.f2503t = i8;
        int i9 = this.f2504u + 362437;
        this.f2504u = i9;
        return i8 + i9;
    }
}
