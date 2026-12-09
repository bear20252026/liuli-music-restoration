package u1;

import android.net.Uri;
import c3.AbstractC0582K;
import c3.C0579H;
import java.util.List;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: j, reason: collision with root package name */
    public static final String f14911j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f14912k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f14913l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f14914m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f14915n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f14916o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f14917p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f14918q;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f14919a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14920b;

    /* renamed from: c, reason: collision with root package name */
    public final C1537y f14921c;

    /* renamed from: d, reason: collision with root package name */
    public final C1533u f14922d;

    /* renamed from: e, reason: collision with root package name */
    public final List f14923e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14924f;

    /* renamed from: g, reason: collision with root package name */
    public final AbstractC0582K f14925g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f14926h;

    /* renamed from: i, reason: collision with root package name */
    public final long f14927i;

    static {
        int i5 = x1.y.f16720a;
        f14911j = Integer.toString(0, 36);
        f14912k = Integer.toString(1, 36);
        f14913l = Integer.toString(2, 36);
        f14914m = Integer.toString(3, 36);
        f14915n = Integer.toString(4, 36);
        f14916o = Integer.toString(5, 36);
        f14917p = Integer.toString(6, 36);
        f14918q = Integer.toString(7, 36);
    }

    public B(Uri uri, String str, C1537y c1537y, C1533u c1533u, List list, String str2, AbstractC0582K abstractC0582K, Object obj, long j5) {
        this.f14919a = uri;
        this.f14920b = M.i(str);
        this.f14921c = c1537y;
        this.f14922d = c1533u;
        this.f14923e = list;
        this.f14924f = str2;
        this.f14925g = abstractC0582K;
        C0579H j6 = AbstractC0582K.j();
        for (int i5 = 0; i5 < abstractC0582K.size(); i5++) {
            j6.c(new F(((F) abstractC0582K.get(i5)).a()));
        }
        j6.h();
        this.f14926h = obj;
        this.f14927i = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b5 = (B) obj;
        return this.f14919a.equals(b5.f14919a) && x1.y.a(this.f14920b, b5.f14920b) && x1.y.a(this.f14921c, b5.f14921c) && x1.y.a(this.f14922d, b5.f14922d) && this.f14923e.equals(b5.f14923e) && x1.y.a(this.f14924f, b5.f14924f) && this.f14925g.equals(b5.f14925g) && x1.y.a(this.f14926h, b5.f14926h) && Long.valueOf(this.f14927i).equals(Long.valueOf(b5.f14927i));
    }

    public final int hashCode() {
        int hashCode = this.f14919a.hashCode() * 31;
        String str = this.f14920b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        C1537y c1537y = this.f14921c;
        int hashCode3 = (hashCode2 + (c1537y == null ? 0 : c1537y.hashCode())) * 31;
        C1533u c1533u = this.f14922d;
        int hashCode4 = (this.f14923e.hashCode() + ((hashCode3 + (c1533u == null ? 0 : c1533u.hashCode())) * 31)) * 31;
        String str2 = this.f14924f;
        int hashCode5 = (this.f14925g.hashCode() + ((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        return (int) (((hashCode5 + (this.f14926h != null ? r2.hashCode() : 0)) * 31) + this.f14927i);
    }
}
