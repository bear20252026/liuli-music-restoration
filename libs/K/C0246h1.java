package K;

import f1.AbstractC0703a;
import g0.C0743u;

/* renamed from: K.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0246h1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f3972a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3973b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3974c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3975d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3976e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3977f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3978g;

    /* renamed from: h, reason: collision with root package name */
    public final long f3979h;

    /* renamed from: i, reason: collision with root package name */
    public final long f3980i;

    /* renamed from: j, reason: collision with root package name */
    public final long f3981j;

    public C0246h1(long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.f3972a = j5;
        this.f3973b = j6;
        this.f3974c = j7;
        this.f3975d = j8;
        this.f3976e = j9;
        this.f3977f = j10;
        this.f3978g = j11;
        this.f3979h = j12;
        this.f3980i = j13;
        this.f3981j = j14;
    }

    public final long a(boolean z4, boolean z5) {
        return z4 ? z5 ? this.f3973b : this.f3975d : z5 ? this.f3978g : this.f3980i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0246h1)) {
            return false;
        }
        C0246h1 c0246h1 = (C0246h1) obj;
        return C0743u.d(this.f3972a, c0246h1.f3972a) && C0743u.d(this.f3973b, c0246h1.f3973b) && C0743u.d(this.f3974c, c0246h1.f3974c) && C0743u.d(this.f3975d, c0246h1.f3975d) && C0743u.d(this.f3976e, c0246h1.f3976e) && C0743u.d(this.f3977f, c0246h1.f3977f) && C0743u.d(this.f3978g, c0246h1.f3978g) && C0743u.d(this.f3979h, c0246h1.f3979h) && C0743u.d(this.f3980i, c0246h1.f3980i) && C0743u.d(this.f3981j, c0246h1.f3981j);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f3981j) + AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(Long.hashCode(this.f3972a) * 31, 31, this.f3973b), 31, this.f3974c), 31, this.f3975d), 31, this.f3976e), 31, this.f3977f), 31, this.f3978g), 31, this.f3979h), 31, this.f3980i);
    }
}
