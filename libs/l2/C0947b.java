package l2;

import Q1.C;
import x1.y;

/* renamed from: l2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0947b implements InterfaceC0951f {

    /* renamed from: n, reason: collision with root package name */
    public final C0950e f11027n;

    /* renamed from: o, reason: collision with root package name */
    public final long f11028o;

    /* renamed from: p, reason: collision with root package name */
    public final long f11029p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0953h f11030q;

    /* renamed from: r, reason: collision with root package name */
    public int f11031r;

    /* renamed from: s, reason: collision with root package name */
    public long f11032s;

    /* renamed from: t, reason: collision with root package name */
    public long f11033t;

    /* renamed from: u, reason: collision with root package name */
    public long f11034u;

    /* renamed from: v, reason: collision with root package name */
    public long f11035v;

    /* renamed from: w, reason: collision with root package name */
    public long f11036w;

    /* renamed from: x, reason: collision with root package name */
    public long f11037x;

    /* renamed from: y, reason: collision with root package name */
    public long f11038y;

    public C0947b(AbstractC0953h abstractC0953h, long j5, long j6, long j7, long j8, boolean z4) {
        x1.c.d(j5 >= 0 && j6 > j5);
        this.f11030q = abstractC0953h;
        this.f11028o = j5;
        this.f11029p = j6;
        if (j7 == j6 - j5 || z4) {
            this.f11032s = j8;
            this.f11031r = 4;
        } else {
            this.f11031r = 0;
        }
        this.f11027n = new C0950e();
    }

    @Override // l2.InterfaceC0951f
    public final C c() {
        if (this.f11032s != 0) {
            return new C0946a(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // l2.InterfaceC0951f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long h(Q1.C0439k r25) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.C0947b.h(Q1.k):long");
    }

    @Override // l2.InterfaceC0951f
    public final void j(long j5) {
        this.f11034u = y.j(j5, 0L, this.f11032s - 1);
        this.f11031r = 2;
        this.f11035v = this.f11028o;
        this.f11036w = this.f11029p;
        this.f11037x = 0L;
        this.f11038y = this.f11032s;
    }
}
