package m0;

import f1.AbstractC0703a;
import g0.C0743u;
import g0.L;
import p.AbstractC1254i;

/* renamed from: m0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1025e {

    /* renamed from: k, reason: collision with root package name */
    public static final d.F f11739k = new d.F(7);

    /* renamed from: l, reason: collision with root package name */
    public static int f11740l;

    /* renamed from: a, reason: collision with root package name */
    public final String f11741a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11742b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11743c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11744d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11745e;

    /* renamed from: f, reason: collision with root package name */
    public final C1016E f11746f;

    /* renamed from: g, reason: collision with root package name */
    public final long f11747g;

    /* renamed from: h, reason: collision with root package name */
    public final int f11748h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f11749i;

    /* renamed from: j, reason: collision with root package name */
    public final int f11750j;

    public C1025e(String str, float f5, float f6, float f7, float f8, C1016E c1016e, long j5, int i5, boolean z4) {
        int i6;
        synchronized (f11739k) {
            i6 = f11740l;
            f11740l = i6 + 1;
        }
        this.f11741a = str;
        this.f11742b = f5;
        this.f11743c = f6;
        this.f11744d = f7;
        this.f11745e = f8;
        this.f11746f = c1016e;
        this.f11747g = j5;
        this.f11748h = i5;
        this.f11749i = z4;
        this.f11750j = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1025e)) {
            return false;
        }
        C1025e c1025e = (C1025e) obj;
        return C3.l.a(this.f11741a, c1025e.f11741a) && T0.e.a(this.f11742b, c1025e.f11742b) && T0.e.a(this.f11743c, c1025e.f11743c) && this.f11744d == c1025e.f11744d && this.f11745e == c1025e.f11745e && C3.l.a(this.f11746f, c1025e.f11746f) && C0743u.d(this.f11747g, c1025e.f11747g) && L.p(this.f11748h, c1025e.f11748h) && this.f11749i == c1025e.f11749i;
    }

    public final int hashCode() {
        int hashCode = (this.f11746f.hashCode() + AbstractC0703a.a(this.f11745e, AbstractC0703a.a(this.f11744d, AbstractC0703a.a(this.f11743c, AbstractC0703a.a(this.f11742b, this.f11741a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i5 = C0743u.f9688h;
        return Boolean.hashCode(this.f11749i) + AbstractC1254i.a(this.f11748h, AbstractC0703a.b(hashCode, 31, this.f11747g), 31);
    }
}
