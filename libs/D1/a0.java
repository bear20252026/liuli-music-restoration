package D1;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final K1.A f1495a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1496b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1497c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1498d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1499e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f1500f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1501g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f1502h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f1503i;

    public a0(K1.A a5, long j5, long j6, long j7, long j8, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8 = true;
        x1.c.d(!z7 || z5);
        x1.c.d(!z6 || z5);
        if (z4 && (z5 || z6 || z7)) {
            z8 = false;
        }
        x1.c.d(z8);
        this.f1495a = a5;
        this.f1496b = j5;
        this.f1497c = j6;
        this.f1498d = j7;
        this.f1499e = j8;
        this.f1500f = z4;
        this.f1501g = z5;
        this.f1502h = z6;
        this.f1503i = z7;
    }

    public final a0 a(long j5) {
        if (j5 == this.f1497c) {
            return this;
        }
        return new a0(this.f1495a, this.f1496b, j5, this.f1498d, this.f1499e, this.f1500f, this.f1501g, this.f1502h, this.f1503i);
    }

    public final a0 b(long j5) {
        if (j5 == this.f1496b) {
            return this;
        }
        return new a0(this.f1495a, j5, this.f1497c, this.f1498d, this.f1499e, this.f1500f, this.f1501g, this.f1502h, this.f1503i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f1496b == a0Var.f1496b && this.f1497c == a0Var.f1497c && this.f1498d == a0Var.f1498d && this.f1499e == a0Var.f1499e && this.f1500f == a0Var.f1500f && this.f1501g == a0Var.f1501g && this.f1502h == a0Var.f1502h && this.f1503i == a0Var.f1503i && x1.y.a(this.f1495a, a0Var.f1495a);
    }

    public final int hashCode() {
        return ((((((((((((((((this.f1495a.hashCode() + 527) * 31) + ((int) this.f1496b)) * 31) + ((int) this.f1497c)) * 31) + ((int) this.f1498d)) * 31) + ((int) this.f1499e)) * 31) + (this.f1500f ? 1 : 0)) * 31) + (this.f1501g ? 1 : 0)) * 31) + (this.f1502h ? 1 : 0)) * 31) + (this.f1503i ? 1 : 0);
    }
}
