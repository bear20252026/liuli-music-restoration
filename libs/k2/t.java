package k2;

import x1.y;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final q f10685a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10686b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f10687c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f10688d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10689e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f10690f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f10691g;

    /* renamed from: h, reason: collision with root package name */
    public final long f10692h;

    public t(q qVar, long[] jArr, int[] iArr, int i5, long[] jArr2, int[] iArr2, long j5) {
        x1.c.d(iArr.length == jArr2.length);
        x1.c.d(jArr.length == jArr2.length);
        x1.c.d(iArr2.length == jArr2.length);
        this.f10685a = qVar;
        this.f10687c = jArr;
        this.f10688d = iArr;
        this.f10689e = i5;
        this.f10690f = jArr2;
        this.f10691g = iArr2;
        this.f10692h = j5;
        this.f10686b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j5) {
        long[] jArr = this.f10690f;
        for (int b5 = y.b(jArr, j5, true); b5 < jArr.length; b5++) {
            if ((this.f10691g[b5] & 1) != 0) {
                return b5;
            }
        }
        return -1;
    }
}
