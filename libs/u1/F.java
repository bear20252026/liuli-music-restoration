package u1;

import android.net.Uri;

/* loaded from: classes.dex */
public class F {

    /* renamed from: h, reason: collision with root package name */
    public static final String f14942h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f14943i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f14944j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f14945k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f14946l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f14947m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f14948n;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f14949a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14950b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14951c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14952d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14953e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14954f;

    /* renamed from: g, reason: collision with root package name */
    public final String f14955g;

    static {
        int i5 = x1.y.f16720a;
        f14942h = Integer.toString(0, 36);
        f14943i = Integer.toString(1, 36);
        f14944j = Integer.toString(2, 36);
        f14945k = Integer.toString(3, 36);
        f14946l = Integer.toString(4, 36);
        f14947m = Integer.toString(5, 36);
        f14948n = Integer.toString(6, 36);
    }

    public F(E e5) {
        this.f14949a = e5.f14935a;
        this.f14950b = e5.f14936b;
        this.f14951c = e5.f14937c;
        this.f14952d = e5.f14938d;
        this.f14953e = e5.f14939e;
        this.f14954f = e5.f14940f;
        this.f14955g = e5.f14941g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [u1.E, java.lang.Object] */
    public final E a() {
        ?? obj = new Object();
        obj.f14935a = this.f14949a;
        obj.f14936b = this.f14950b;
        obj.f14937c = this.f14951c;
        obj.f14938d = this.f14952d;
        obj.f14939e = this.f14953e;
        obj.f14940f = this.f14954f;
        obj.f14941g = this.f14955g;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f5 = (F) obj;
        return this.f14949a.equals(f5.f14949a) && x1.y.a(this.f14950b, f5.f14950b) && x1.y.a(this.f14951c, f5.f14951c) && this.f14952d == f5.f14952d && this.f14953e == f5.f14953e && x1.y.a(this.f14954f, f5.f14954f) && x1.y.a(this.f14955g, f5.f14955g);
    }

    public final int hashCode() {
        int hashCode = this.f14949a.hashCode() * 31;
        String str = this.f14950b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f14951c;
        int hashCode3 = (((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f14952d) * 31) + this.f14953e) * 31;
        String str3 = this.f14954f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f14955g;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
