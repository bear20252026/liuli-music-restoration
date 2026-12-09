package u1;

import f1.AbstractC0703a;
import java.util.Arrays;

/* renamed from: u1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1522i {

    /* renamed from: h, reason: collision with root package name */
    public static final C1522i f15240h = new C1522i(1, 2, 3, -1, -1, null);

    /* renamed from: i, reason: collision with root package name */
    public static final String f15241i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f15242j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15243k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15244l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f15245m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f15246n;

    /* renamed from: a, reason: collision with root package name */
    public final int f15247a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15248b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15249c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15250d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15251e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15252f;

    /* renamed from: g, reason: collision with root package name */
    public int f15253g;

    static {
        int i5 = x1.y.f16720a;
        f15241i = Integer.toString(0, 36);
        f15242j = Integer.toString(1, 36);
        f15243k = Integer.toString(2, 36);
        f15244l = Integer.toString(3, 36);
        f15245m = Integer.toString(4, 36);
        f15246n = Integer.toString(5, 36);
    }

    public C1522i(int i5, int i6, int i7, int i8, int i9, byte[] bArr) {
        this.f15247a = i5;
        this.f15248b = i6;
        this.f15249c = i7;
        this.f15250d = bArr;
        this.f15251e = i8;
        this.f15252f = i9;
    }

    public static String a(int i5) {
        return i5 != -1 ? i5 != 1 ? i5 != 2 ? AbstractC0703a.g("Undefined color range ", i5) : "Limited range" : "Full range" : "Unset color range";
    }

    public static String b(int i5) {
        return i5 != -1 ? i5 != 6 ? i5 != 1 ? i5 != 2 ? AbstractC0703a.g("Undefined color space ", i5) : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static String c(int i5) {
        return i5 != -1 ? i5 != 10 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 6 ? i5 != 7 ? AbstractC0703a.g("Undefined color transfer ", i5) : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public static boolean e(C1522i c1522i) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (c1522i == null) {
            return true;
        }
        int i9 = c1522i.f15247a;
        return (i9 == -1 || i9 == 1 || i9 == 2) && ((i5 = c1522i.f15248b) == -1 || i5 == 2) && (((i6 = c1522i.f15249c) == -1 || i6 == 3) && c1522i.f15250d == null && (((i7 = c1522i.f15252f) == -1 || i7 == 8) && ((i8 = c1522i.f15251e) == -1 || i8 == 8)));
    }

    public static int f(int i5) {
        if (i5 == 1) {
            return 1;
        }
        if (i5 != 9) {
            return (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i5) {
        if (i5 == 1) {
            return 3;
        }
        if (i5 == 4) {
            return 10;
        }
        if (i5 == 13) {
            return 2;
        }
        if (i5 == 16) {
            return 6;
        }
        if (i5 != 18) {
            return (i5 == 6 || i5 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean d() {
        return (this.f15247a == -1 || this.f15248b == -1 || this.f15249c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1522i.class != obj.getClass()) {
            return false;
        }
        C1522i c1522i = (C1522i) obj;
        return this.f15247a == c1522i.f15247a && this.f15248b == c1522i.f15248b && this.f15249c == c1522i.f15249c && Arrays.equals(this.f15250d, c1522i.f15250d) && this.f15251e == c1522i.f15251e && this.f15252f == c1522i.f15252f;
    }

    public final int hashCode() {
        if (this.f15253g == 0) {
            this.f15253g = ((((Arrays.hashCode(this.f15250d) + ((((((527 + this.f15247a) * 31) + this.f15248b) * 31) + this.f15249c) * 31)) * 31) + this.f15251e) * 31) + this.f15252f;
        }
        return this.f15253g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(b(this.f15247a));
        sb.append(", ");
        sb.append(a(this.f15248b));
        sb.append(", ");
        sb.append(c(this.f15249c));
        sb.append(", ");
        sb.append(this.f15250d != null);
        sb.append(", ");
        int i5 = this.f15251e;
        sb.append(i5 != -1 ? AbstractC0703a.e(i5, "bit Luma") : "NA");
        sb.append(", ");
        int i6 = this.f15252f;
        return B1.s.l(sb, i6 != -1 ? AbstractC0703a.e(i6, "bit Chroma") : "NA", ")");
    }
}
