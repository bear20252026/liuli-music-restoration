package l4;

import d.F;
import r4.C1395k;

/* renamed from: l4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0985b {

    /* renamed from: d, reason: collision with root package name */
    public static final C1395k f11401d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1395k f11402e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1395k f11403f;

    /* renamed from: g, reason: collision with root package name */
    public static final C1395k f11404g;

    /* renamed from: h, reason: collision with root package name */
    public static final C1395k f11405h;

    /* renamed from: i, reason: collision with root package name */
    public static final C1395k f11406i;

    /* renamed from: a, reason: collision with root package name */
    public final C1395k f11407a;

    /* renamed from: b, reason: collision with root package name */
    public final C1395k f11408b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11409c;

    static {
        C1395k c1395k = C1395k.f14155q;
        f11401d = F.t(":");
        f11402e = F.t(":status");
        f11403f = F.t(":method");
        f11404g = F.t(":path");
        f11405h = F.t(":scheme");
        f11406i = F.t(":authority");
    }

    public C0985b(C1395k c1395k, C1395k c1395k2) {
        C3.l.f(c1395k, "name");
        C3.l.f(c1395k2, "value");
        this.f11407a = c1395k;
        this.f11408b = c1395k2;
        this.f11409c = c1395k2.d() + c1395k.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0985b)) {
            return false;
        }
        C0985b c0985b = (C0985b) obj;
        return C3.l.a(this.f11407a, c0985b.f11407a) && C3.l.a(this.f11408b, c0985b.f11408b);
    }

    public final int hashCode() {
        return this.f11408b.hashCode() + (this.f11407a.hashCode() * 31);
    }

    public final String toString() {
        return this.f11407a.q() + ": " + this.f11408b.q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0985b(String str, String str2) {
        this(F.t(str), F.t(str2));
        C3.l.f(str, "name");
        C3.l.f(str2, "value");
        C1395k c1395k = C1395k.f14155q;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0985b(C1395k c1395k, String str) {
        this(c1395k, F.t(str));
        C3.l.f(c1395k, "name");
        C3.l.f(str, "value");
        C1395k c1395k2 = C1395k.f14155q;
    }
}
