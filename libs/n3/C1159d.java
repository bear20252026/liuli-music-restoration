package n3;

import B1.s;
import f1.AbstractC0703a;
import g0.C0743u;

/* renamed from: n3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1159d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12768a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12769b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12770c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12771d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12772e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12773f;

    /* renamed from: g, reason: collision with root package name */
    public final long f12774g;

    /* renamed from: h, reason: collision with root package name */
    public final long f12775h;

    /* renamed from: i, reason: collision with root package name */
    public final long f12776i;

    /* renamed from: j, reason: collision with root package name */
    public final long f12777j;

    /* renamed from: k, reason: collision with root package name */
    public final long f12778k;

    public C1159d(boolean z4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.f12768a = z4;
        this.f12769b = j5;
        this.f12770c = j6;
        this.f12771d = j7;
        this.f12772e = j8;
        this.f12773f = j9;
        this.f12774g = j10;
        this.f12775h = j11;
        this.f12776i = j12;
        this.f12777j = j13;
        this.f12778k = j14;
    }

    public final long a() {
        return this.f12769b;
    }

    public final long b() {
        return this.f12777j;
    }

    public final long c() {
        return this.f12776i;
    }

    public final boolean d() {
        return this.f12768a;
    }

    public final long e() {
        return this.f12775h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1159d)) {
            return false;
        }
        C1159d c1159d = (C1159d) obj;
        return this.f12768a == c1159d.f12768a && C0743u.d(this.f12769b, c1159d.f12769b) && C0743u.d(this.f12770c, c1159d.f12770c) && C0743u.d(this.f12771d, c1159d.f12771d) && C0743u.d(this.f12772e, c1159d.f12772e) && C0743u.d(this.f12773f, c1159d.f12773f) && C0743u.d(this.f12774g, c1159d.f12774g) && C0743u.d(this.f12775h, c1159d.f12775h) && C0743u.d(this.f12776i, c1159d.f12776i) && C0743u.d(this.f12777j, c1159d.f12777j) && C0743u.d(this.f12778k, c1159d.f12778k);
    }

    public final long f() {
        return this.f12771d;
    }

    public final long g() {
        return this.f12773f;
    }

    public final long h() {
        return this.f12772e;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f12768a) * 31;
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f12778k) + AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(AbstractC0703a.b(hashCode, 31, this.f12769b), 31, this.f12770c), 31, this.f12771d), 31, this.f12772e), 31, this.f12773f), 31, this.f12774g), 31, this.f12775h), 31, this.f12776i), 31, this.f12777j);
    }

    public final String toString() {
        String j5 = C0743u.j(this.f12769b);
        String j6 = C0743u.j(this.f12770c);
        String j7 = C0743u.j(this.f12771d);
        String j8 = C0743u.j(this.f12772e);
        String j9 = C0743u.j(this.f12773f);
        String j10 = C0743u.j(this.f12774g);
        String j11 = C0743u.j(this.f12775h);
        String j12 = C0743u.j(this.f12776i);
        String j13 = C0743u.j(this.f12777j);
        String j14 = C0743u.j(this.f12778k);
        StringBuilder sb = new StringBuilder("GlassColors(dark=");
        sb.append(this.f12768a);
        sb.append(", accent=");
        sb.append(j5);
        sb.append(", accentSoft=");
        sb.append(j6);
        sb.append(", text=");
        sb.append(j7);
        sb.append(", textSub=");
        sb.append(j8);
        sb.append(", textHint=");
        sb.append(j9);
        sb.append(", glass=");
        sb.append(j10);
        sb.append(", glassStrong=");
        sb.append(j11);
        sb.append(", border=");
        sb.append(j12);
        sb.append(", base=");
        sb.append(j13);
        sb.append(", scrim=");
        return s.l(sb, j14, ")");
    }
}
