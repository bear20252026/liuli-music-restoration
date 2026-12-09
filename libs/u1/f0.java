package u1;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: A, reason: collision with root package name */
    public static final String f15190A;

    /* renamed from: B, reason: collision with root package name */
    public static final String f15191B;

    /* renamed from: C, reason: collision with root package name */
    public static final String f15192C;

    /* renamed from: D, reason: collision with root package name */
    public static final String f15193D;

    /* renamed from: E, reason: collision with root package name */
    public static final String f15194E;

    /* renamed from: F, reason: collision with root package name */
    public static final String f15195F;

    /* renamed from: q, reason: collision with root package name */
    public static final Object f15196q = new Object();

    /* renamed from: r, reason: collision with root package name */
    public static final Object f15197r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public static final G f15198s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f15199t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f15200u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f15201v;

    /* renamed from: w, reason: collision with root package name */
    public static final String f15202w;

    /* renamed from: x, reason: collision with root package name */
    public static final String f15203x;

    /* renamed from: y, reason: collision with root package name */
    public static final String f15204y;

    /* renamed from: z, reason: collision with root package name */
    public static final String f15205z;

    /* renamed from: b, reason: collision with root package name */
    public Object f15207b;

    /* renamed from: d, reason: collision with root package name */
    public Object f15209d;

    /* renamed from: e, reason: collision with root package name */
    public long f15210e;

    /* renamed from: f, reason: collision with root package name */
    public long f15211f;

    /* renamed from: g, reason: collision with root package name */
    public long f15212g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15213h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15214i;

    /* renamed from: j, reason: collision with root package name */
    public C1513A f15215j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15216k;

    /* renamed from: l, reason: collision with root package name */
    public long f15217l;

    /* renamed from: m, reason: collision with root package name */
    public long f15218m;

    /* renamed from: n, reason: collision with root package name */
    public int f15219n;

    /* renamed from: o, reason: collision with root package name */
    public int f15220o;

    /* renamed from: p, reason: collision with root package name */
    public long f15221p;

    /* renamed from: a, reason: collision with root package name */
    public Object f15206a = f15196q;

    /* renamed from: c, reason: collision with root package name */
    public G f15208c = f15198s;

    /* JADX WARN: Type inference failed for: r2v5, types: [u1.w, u1.x] */
    static {
        B b5;
        C1534v c1534v = new C1534v();
        F1.L l5 = new F1.L();
        List emptyList = Collections.emptyList();
        c3.f0 f0Var = c3.f0.f8859r;
        C1538z c1538z = new C1538z();
        C c5 = C.f14928d;
        Uri uri = Uri.EMPTY;
        x1.c.i(((Uri) l5.f2283e) == null || ((UUID) l5.f2282d) != null);
        if (uri != null) {
            b5 = new B(uri, null, ((UUID) l5.f2282d) != null ? new C1537y(l5) : null, null, emptyList, null, f0Var, null, -9223372036854775807L);
        } else {
            b5 = null;
        }
        f15198s = new G("androidx.media3.common.Timeline", new C1535w(c1534v), b5, new C1513A(c1538z), J.f15004J, c5);
        f15199t = Integer.toString(1, 36);
        f15200u = Integer.toString(2, 36);
        f15201v = Integer.toString(3, 36);
        f15202w = Integer.toString(4, 36);
        f15203x = Integer.toString(5, 36);
        f15204y = Integer.toString(6, 36);
        f15205z = Integer.toString(7, 36);
        f15190A = Integer.toString(8, 36);
        f15191B = Integer.toString(9, 36);
        f15192C = Integer.toString(10, 36);
        f15193D = Integer.toString(11, 36);
        f15194E = Integer.toString(12, 36);
        f15195F = Integer.toString(13, 36);
    }

    public final boolean a() {
        return this.f15215j != null;
    }

    public final void b(Object obj, G g5, Object obj2, long j5, long j6, long j7, boolean z4, boolean z5, C1513A c1513a, long j8, long j9, int i5, int i6, long j10) {
        B b5;
        this.f15206a = obj;
        this.f15208c = g5 != null ? g5 : f15198s;
        this.f15207b = (g5 == null || (b5 = g5.f14964b) == null) ? null : b5.f14926h;
        this.f15209d = obj2;
        this.f15210e = j5;
        this.f15211f = j6;
        this.f15212g = j7;
        this.f15213h = z4;
        this.f15214i = z5;
        this.f15215j = c1513a;
        this.f15217l = j8;
        this.f15218m = j9;
        this.f15219n = i5;
        this.f15220o = i6;
        this.f15221p = j10;
        this.f15216k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.class.equals(obj.getClass())) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return x1.y.a(this.f15206a, f0Var.f15206a) && x1.y.a(this.f15208c, f0Var.f15208c) && x1.y.a(this.f15209d, f0Var.f15209d) && x1.y.a(this.f15215j, f0Var.f15215j) && this.f15210e == f0Var.f15210e && this.f15211f == f0Var.f15211f && this.f15212g == f0Var.f15212g && this.f15213h == f0Var.f15213h && this.f15214i == f0Var.f15214i && this.f15216k == f0Var.f15216k && this.f15217l == f0Var.f15217l && this.f15218m == f0Var.f15218m && this.f15219n == f0Var.f15219n && this.f15220o == f0Var.f15220o && this.f15221p == f0Var.f15221p;
    }

    public final int hashCode() {
        int hashCode = (this.f15208c.hashCode() + ((this.f15206a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f15209d;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C1513A c1513a = this.f15215j;
        int hashCode3 = (hashCode2 + (c1513a != null ? c1513a.hashCode() : 0)) * 31;
        long j5 = this.f15210e;
        int i5 = (hashCode3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f15211f;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f15212g;
        int i7 = (((((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f15213h ? 1 : 0)) * 31) + (this.f15214i ? 1 : 0)) * 31) + (this.f15216k ? 1 : 0)) * 31;
        long j8 = this.f15217l;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f15218m;
        int i9 = (((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f15219n) * 31) + this.f15220o) * 31;
        long j10 = this.f15221p;
        return i9 + ((int) (j10 ^ (j10 >>> 32)));
    }
}
