package r4;

import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f14115a;

    /* renamed from: b, reason: collision with root package name */
    public int f14116b;

    /* renamed from: c, reason: collision with root package name */
    public int f14117c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14118d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14119e;

    /* renamed from: f, reason: collision with root package name */
    public C f14120f;

    /* renamed from: g, reason: collision with root package name */
    public C f14121g;

    public C() {
        this.f14115a = new byte[8192];
        this.f14119e = true;
        this.f14118d = false;
    }

    public final C a() {
        C c5 = this.f14120f;
        if (c5 == this) {
            c5 = null;
        }
        C c6 = this.f14121g;
        C3.l.c(c6);
        c6.f14120f = this.f14120f;
        C c7 = this.f14120f;
        C3.l.c(c7);
        c7.f14121g = this.f14121g;
        this.f14120f = null;
        this.f14121g = null;
        return c5;
    }

    public final void b(C c5) {
        C3.l.f(c5, "segment");
        c5.f14121g = this;
        c5.f14120f = this.f14120f;
        C c6 = this.f14120f;
        C3.l.c(c6);
        c6.f14121g = c5;
        this.f14120f = c5;
    }

    public final C c() {
        this.f14118d = true;
        return new C(this.f14115a, this.f14116b, this.f14117c, true);
    }

    public final void d(C c5, int i5) {
        C3.l.f(c5, "sink");
        if (!c5.f14119e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i6 = c5.f14117c;
        int i7 = i6 + i5;
        byte[] bArr = c5.f14115a;
        if (i7 > 8192) {
            if (c5.f14118d) {
                throw new IllegalArgumentException();
            }
            int i8 = c5.f14116b;
            if (i7 - i8 > 8192) {
                throw new IllegalArgumentException();
            }
            AbstractC1304l.G(0, i8, i6, bArr, bArr);
            c5.f14117c -= c5.f14116b;
            c5.f14116b = 0;
        }
        int i9 = c5.f14117c;
        int i10 = this.f14116b;
        AbstractC1304l.G(i9, i10, i10 + i5, this.f14115a, bArr);
        c5.f14117c += i5;
        this.f14116b += i5;
    }

    public C(byte[] bArr, int i5, int i6, boolean z4) {
        C3.l.f(bArr, "data");
        this.f14115a = bArr;
        this.f14116b = i5;
        this.f14117c = i6;
        this.f14118d = z4;
        this.f14119e = false;
    }
}
