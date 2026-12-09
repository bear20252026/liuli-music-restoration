package e4;

import java.util.concurrent.TimeUnit;

/* renamed from: e4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0692d {

    /* renamed from: n, reason: collision with root package name */
    public static final C0692d f9359n = new C0692d(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* renamed from: o, reason: collision with root package name */
    public static final C0692d f9360o;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9361a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9362b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9363c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9364d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9365e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9366f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9367g;

    /* renamed from: h, reason: collision with root package name */
    public final int f9368h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9369i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f9370j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f9371k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f9372l;

    /* renamed from: m, reason: collision with root package name */
    public String f9373m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C3.l.f(timeUnit, "timeUnit");
        long seconds = timeUnit.toSeconds(Integer.MAX_VALUE);
        f9360o = new C0692d(false, false, -1, -1, false, false, false, seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE, -1, true, false, false, null);
    }

    public C0692d(boolean z4, boolean z5, int i5, int i6, boolean z6, boolean z7, boolean z8, int i7, int i8, boolean z9, boolean z10, boolean z11, String str) {
        this.f9361a = z4;
        this.f9362b = z5;
        this.f9363c = i5;
        this.f9364d = i6;
        this.f9365e = z6;
        this.f9366f = z7;
        this.f9367g = z8;
        this.f9368h = i7;
        this.f9369i = i8;
        this.f9370j = z9;
        this.f9371k = z10;
        this.f9372l = z11;
        this.f9373m = str;
    }

    public final String toString() {
        String str = this.f9373m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f9361a) {
            sb.append("no-cache, ");
        }
        if (this.f9362b) {
            sb.append("no-store, ");
        }
        int i5 = this.f9363c;
        if (i5 != -1) {
            sb.append("max-age=");
            sb.append(i5);
            sb.append(", ");
        }
        int i6 = this.f9364d;
        if (i6 != -1) {
            sb.append("s-maxage=");
            sb.append(i6);
            sb.append(", ");
        }
        if (this.f9365e) {
            sb.append("private, ");
        }
        if (this.f9366f) {
            sb.append("public, ");
        }
        if (this.f9367g) {
            sb.append("must-revalidate, ");
        }
        int i7 = this.f9368h;
        if (i7 != -1) {
            sb.append("max-stale=");
            sb.append(i7);
            sb.append(", ");
        }
        int i8 = this.f9369i;
        if (i8 != -1) {
            sb.append("min-fresh=");
            sb.append(i8);
            sb.append(", ");
        }
        if (this.f9370j) {
            sb.append("only-if-cached, ");
        }
        if (this.f9371k) {
            sb.append("no-transform, ");
        }
        if (this.f9372l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        this.f9373m = sb2;
        return sb2;
    }
}
