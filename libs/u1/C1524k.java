package u1;

import G.C0185n;

/* renamed from: u1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1524k {

    /* renamed from: e, reason: collision with root package name */
    public static final C1524k f15261e = new C0185n(0).c();

    /* renamed from: f, reason: collision with root package name */
    public static final String f15262f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f15263g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f15264h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f15265i;

    /* renamed from: a, reason: collision with root package name */
    public final int f15266a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15267b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15268c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15269d;

    static {
        int i5 = x1.y.f16720a;
        f15262f = Integer.toString(0, 36);
        f15263g = Integer.toString(1, 36);
        f15264h = Integer.toString(2, 36);
        f15265i = Integer.toString(3, 36);
    }

    public C1524k(C0185n c0185n) {
        this.f15266a = c0185n.f2637b;
        this.f15267b = c0185n.f2638c;
        this.f15268c = c0185n.f2639d;
        this.f15269d = (String) c0185n.f2640e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524k)) {
            return false;
        }
        C1524k c1524k = (C1524k) obj;
        return this.f15266a == c1524k.f15266a && this.f15267b == c1524k.f15267b && this.f15268c == c1524k.f15268c && x1.y.a(this.f15269d, c1524k.f15269d);
    }

    public final int hashCode() {
        int i5 = (((((527 + this.f15266a) * 31) + this.f15267b) * 31) + this.f15268c) * 31;
        String str = this.f15269d;
        return i5 + (str == null ? 0 : str.hashCode());
    }
}
