package K;

/* loaded from: classes.dex */
public final class T1 {

    /* renamed from: a, reason: collision with root package name */
    public final H0.J f3797a;

    /* renamed from: b, reason: collision with root package name */
    public final H0.J f3798b;

    /* renamed from: c, reason: collision with root package name */
    public final H0.J f3799c;

    /* renamed from: d, reason: collision with root package name */
    public final H0.J f3800d;

    /* renamed from: e, reason: collision with root package name */
    public final H0.J f3801e;

    /* renamed from: f, reason: collision with root package name */
    public final H0.J f3802f;

    /* renamed from: g, reason: collision with root package name */
    public final H0.J f3803g;

    /* renamed from: h, reason: collision with root package name */
    public final H0.J f3804h;

    /* renamed from: i, reason: collision with root package name */
    public final H0.J f3805i;

    /* renamed from: j, reason: collision with root package name */
    public final H0.J f3806j;

    /* renamed from: k, reason: collision with root package name */
    public final H0.J f3807k;

    /* renamed from: l, reason: collision with root package name */
    public final H0.J f3808l;

    /* renamed from: m, reason: collision with root package name */
    public final H0.J f3809m;

    /* renamed from: n, reason: collision with root package name */
    public final H0.J f3810n;

    /* renamed from: o, reason: collision with root package name */
    public final H0.J f3811o;

    public T1(H0.J j5, H0.J j6, H0.J j7, H0.J j8, H0.J j9, int i5) {
        H0.J j10 = M.o.f5234d;
        H0.J j11 = M.o.f5235e;
        H0.J j12 = M.o.f5236f;
        H0.J j13 = M.o.f5237g;
        H0.J j14 = M.o.f5238h;
        H0.J j15 = M.o.f5239i;
        H0.J j16 = (i5 & 64) != 0 ? M.o.f5243m : j5;
        H0.J j17 = (i5 & 128) != 0 ? M.o.f5244n : j6;
        H0.J j18 = M.o.f5245o;
        H0.J j19 = (i5 & 512) != 0 ? M.o.f5231a : j7;
        H0.J j20 = (i5 & 1024) != 0 ? M.o.f5232b : j8;
        H0.J j21 = M.o.f5233c;
        H0.J j22 = M.o.f5240j;
        H0.J j23 = M.o.f5241k;
        H0.J j24 = (i5 & 16384) != 0 ? M.o.f5242l : j9;
        this.f3797a = j10;
        this.f3798b = j11;
        this.f3799c = j12;
        this.f3800d = j13;
        this.f3801e = j14;
        this.f3802f = j15;
        this.f3803g = j16;
        this.f3804h = j17;
        this.f3805i = j18;
        this.f3806j = j19;
        this.f3807k = j20;
        this.f3808l = j21;
        this.f3809m = j22;
        this.f3810n = j23;
        this.f3811o = j24;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T1)) {
            return false;
        }
        T1 t12 = (T1) obj;
        return C3.l.a(this.f3797a, t12.f3797a) && C3.l.a(this.f3798b, t12.f3798b) && C3.l.a(this.f3799c, t12.f3799c) && C3.l.a(this.f3800d, t12.f3800d) && C3.l.a(this.f3801e, t12.f3801e) && C3.l.a(this.f3802f, t12.f3802f) && C3.l.a(this.f3803g, t12.f3803g) && C3.l.a(this.f3804h, t12.f3804h) && C3.l.a(this.f3805i, t12.f3805i) && C3.l.a(this.f3806j, t12.f3806j) && C3.l.a(this.f3807k, t12.f3807k) && C3.l.a(this.f3808l, t12.f3808l) && C3.l.a(this.f3809m, t12.f3809m) && C3.l.a(this.f3810n, t12.f3810n) && C3.l.a(this.f3811o, t12.f3811o);
    }

    public final int hashCode() {
        return this.f3811o.hashCode() + ((this.f3810n.hashCode() + ((this.f3809m.hashCode() + ((this.f3808l.hashCode() + ((this.f3807k.hashCode() + ((this.f3806j.hashCode() + ((this.f3805i.hashCode() + ((this.f3804h.hashCode() + ((this.f3803g.hashCode() + ((this.f3802f.hashCode() + ((this.f3801e.hashCode() + ((this.f3800d.hashCode() + ((this.f3799c.hashCode() + ((this.f3798b.hashCode() + (this.f3797a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Typography(displayLarge=" + this.f3797a + ", displayMedium=" + this.f3798b + ",displaySmall=" + this.f3799c + ", headlineLarge=" + this.f3800d + ", headlineMedium=" + this.f3801e + ", headlineSmall=" + this.f3802f + ", titleLarge=" + this.f3803g + ", titleMedium=" + this.f3804h + ", titleSmall=" + this.f3805i + ", bodyLarge=" + this.f3806j + ", bodyMedium=" + this.f3807k + ", bodySmall=" + this.f3808l + ", labelLarge=" + this.f3809m + ", labelMedium=" + this.f3810n + ", labelSmall=" + this.f3811o + ')';
    }
}
