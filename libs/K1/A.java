package K1;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4332a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4333b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4334c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4335d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4336e;

    public A(Object obj) {
        this(-1L, obj);
    }

    public final A a(Object obj) {
        if (this.f4332a.equals(obj)) {
            return this;
        }
        return new A(obj, this.f4333b, this.f4334c, this.f4335d, this.f4336e);
    }

    public final boolean b() {
        return this.f4333b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a5 = (A) obj;
        return this.f4332a.equals(a5.f4332a) && this.f4333b == a5.f4333b && this.f4334c == a5.f4334c && this.f4335d == a5.f4335d && this.f4336e == a5.f4336e;
    }

    public final int hashCode() {
        return ((((((((this.f4332a.hashCode() + 527) * 31) + this.f4333b) * 31) + this.f4334c) * 31) + ((int) this.f4335d)) * 31) + this.f4336e;
    }

    public A(long j5, Object obj) {
        this(obj, -1, -1, j5, -1);
    }

    public A(int i5, long j5, Object obj) {
        this(obj, -1, -1, j5, i5);
    }

    public A(Object obj, int i5, int i6, long j5, int i7) {
        this.f4332a = obj;
        this.f4333b = i5;
        this.f4334c = i6;
        this.f4335d = j5;
        this.f4336e = i7;
    }
}
