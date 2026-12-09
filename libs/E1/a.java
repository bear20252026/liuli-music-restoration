package E1;

import K1.A;
import java.util.Arrays;
import u1.g0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f1903a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f1904b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1905c;

    /* renamed from: d, reason: collision with root package name */
    public final A f1906d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1907e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f1908f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1909g;

    /* renamed from: h, reason: collision with root package name */
    public final A f1910h;

    /* renamed from: i, reason: collision with root package name */
    public final long f1911i;

    /* renamed from: j, reason: collision with root package name */
    public final long f1912j;

    public a(long j5, g0 g0Var, int i5, A a5, long j6, g0 g0Var2, int i6, A a6, long j7, long j8) {
        this.f1903a = j5;
        this.f1904b = g0Var;
        this.f1905c = i5;
        this.f1906d = a5;
        this.f1907e = j6;
        this.f1908f = g0Var2;
        this.f1909g = i6;
        this.f1910h = a6;
        this.f1911i = j7;
        this.f1912j = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1903a == aVar.f1903a && this.f1905c == aVar.f1905c && this.f1907e == aVar.f1907e && this.f1909g == aVar.f1909g && this.f1911i == aVar.f1911i && this.f1912j == aVar.f1912j && m4.d.y(this.f1904b, aVar.f1904b) && m4.d.y(this.f1906d, aVar.f1906d) && m4.d.y(this.f1908f, aVar.f1908f) && m4.d.y(this.f1910h, aVar.f1910h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f1903a), this.f1904b, Integer.valueOf(this.f1905c), this.f1906d, Long.valueOf(this.f1907e), this.f1908f, Integer.valueOf(this.f1909g), this.f1910h, Long.valueOf(this.f1911i), Long.valueOf(this.f1912j)});
    }
}
