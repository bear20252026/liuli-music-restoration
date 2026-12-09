package u1;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: u1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1514a {

    /* renamed from: j, reason: collision with root package name */
    public static final String f15122j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15123k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15124l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f15125m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f15126n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f15127o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f15128p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f15129q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f15130r;

    /* renamed from: a, reason: collision with root package name */
    public final long f15131a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15132b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15133c;

    /* renamed from: d, reason: collision with root package name */
    public final Uri[] f15134d;

    /* renamed from: e, reason: collision with root package name */
    public final G[] f15135e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f15136f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f15137g;

    /* renamed from: h, reason: collision with root package name */
    public final long f15138h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f15139i;

    static {
        int i5 = x1.y.f16720a;
        f15122j = Integer.toString(0, 36);
        f15123k = Integer.toString(1, 36);
        f15124l = Integer.toString(2, 36);
        f15125m = Integer.toString(3, 36);
        f15126n = Integer.toString(4, 36);
        f15127o = Integer.toString(5, 36);
        f15128p = Integer.toString(6, 36);
        f15129q = Integer.toString(7, 36);
        f15130r = Integer.toString(8, 36);
    }

    public C1514a(long j5, int i5, int i6, int[] iArr, G[] gArr, long[] jArr, long j6, boolean z4) {
        Uri uri;
        int i7 = 0;
        x1.c.d(iArr.length == gArr.length);
        this.f15131a = j5;
        this.f15132b = i5;
        this.f15133c = i6;
        this.f15136f = iArr;
        this.f15135e = gArr;
        this.f15137g = jArr;
        this.f15138h = j6;
        this.f15139i = z4;
        this.f15134d = new Uri[gArr.length];
        while (true) {
            Uri[] uriArr = this.f15134d;
            if (i7 >= uriArr.length) {
                return;
            }
            G g5 = gArr[i7];
            if (g5 == null) {
                uri = null;
            } else {
                B b5 = g5.f14964b;
                b5.getClass();
                uri = b5.f14919a;
            }
            uriArr[i7] = uri;
            i7++;
        }
    }

    public final int a(int i5) {
        int i6;
        int i7 = i5 + 1;
        while (true) {
            int[] iArr = this.f15136f;
            if (i7 >= iArr.length || this.f15139i || (i6 = iArr[i7]) == 0 || i6 == 1) {
                break;
            }
            i7++;
        }
        return i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1514a.class != obj.getClass()) {
            return false;
        }
        C1514a c1514a = (C1514a) obj;
        return this.f15131a == c1514a.f15131a && this.f15132b == c1514a.f15132b && this.f15133c == c1514a.f15133c && Arrays.equals(this.f15135e, c1514a.f15135e) && Arrays.equals(this.f15136f, c1514a.f15136f) && Arrays.equals(this.f15137g, c1514a.f15137g) && this.f15138h == c1514a.f15138h && this.f15139i == c1514a.f15139i;
    }

    public final int hashCode() {
        int i5 = ((this.f15132b * 31) + this.f15133c) * 31;
        long j5 = this.f15131a;
        int hashCode = (Arrays.hashCode(this.f15137g) + ((Arrays.hashCode(this.f15136f) + ((Arrays.hashCode(this.f15135e) + ((i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31)) * 31)) * 31;
        long j6 = this.f15138h;
        return ((hashCode + ((int) ((j6 >>> 32) ^ j6))) * 31) + (this.f15139i ? 1 : 0);
    }
}
