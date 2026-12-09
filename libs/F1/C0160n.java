package F1;

/* renamed from: F1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160n {

    /* renamed from: d, reason: collision with root package name */
    public static final C0160n f2448d = new Object().a();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2449a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2450b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2451c;

    public C0160n(C0159m c0159m) {
        this.f2449a = c0159m.f2445a;
        this.f2450b = c0159m.f2446b;
        this.f2451c = c0159m.f2447c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0160n.class != obj.getClass()) {
            return false;
        }
        C0160n c0160n = (C0160n) obj;
        return this.f2449a == c0160n.f2449a && this.f2450b == c0160n.f2450b && this.f2451c == c0160n.f2451c;
    }

    public final int hashCode() {
        return ((this.f2449a ? 1 : 0) << 2) + ((this.f2450b ? 1 : 0) << 1) + (this.f2451c ? 1 : 0);
    }
}
