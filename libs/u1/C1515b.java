package u1;

import java.util.Arrays;

/* renamed from: u1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1515b {

    /* renamed from: g, reason: collision with root package name */
    public static final C1515b f15146g = new C1515b(new C1514a[0], 0, -9223372036854775807L, 0);

    /* renamed from: h, reason: collision with root package name */
    public static final C1514a f15147h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f15148i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f15149j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15150k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15151l;

    /* renamed from: a, reason: collision with root package name */
    public final Object f15152a = null;

    /* renamed from: b, reason: collision with root package name */
    public final int f15153b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15154c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15155d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15156e;

    /* renamed from: f, reason: collision with root package name */
    public final C1514a[] f15157f;

    static {
        C1514a c1514a = new C1514a(0L, -1, -1, new int[0], new G[0], new long[0], 0L, false);
        int[] iArr = c1514a.f15136f;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = c1514a.f15137g;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        f15147h = new C1514a(c1514a.f15131a, 0, c1514a.f15133c, copyOf, (G[]) Arrays.copyOf(c1514a.f15135e, 0), copyOf2, c1514a.f15138h, c1514a.f15139i);
        int i5 = x1.y.f16720a;
        f15148i = Integer.toString(1, 36);
        f15149j = Integer.toString(2, 36);
        f15150k = Integer.toString(3, 36);
        f15151l = Integer.toString(4, 36);
    }

    public C1515b(C1514a[] c1514aArr, long j5, long j6, int i5) {
        this.f15154c = j5;
        this.f15155d = j6;
        this.f15153b = c1514aArr.length + i5;
        this.f15157f = c1514aArr;
        this.f15156e = i5;
    }

    public final C1514a a(int i5) {
        int i6 = this.f15156e;
        return i5 < i6 ? f15147h : this.f15157f[i5 - i6];
    }

    public final boolean b(int i5) {
        if (i5 == this.f15153b - 1) {
            C1514a a5 = a(i5);
            if (a5.f15139i && a5.f15131a == Long.MIN_VALUE && a5.f15132b == -1) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1515b.class != obj.getClass()) {
            return false;
        }
        C1515b c1515b = (C1515b) obj;
        return x1.y.a(this.f15152a, c1515b.f15152a) && this.f15153b == c1515b.f15153b && this.f15154c == c1515b.f15154c && this.f15155d == c1515b.f15155d && this.f15156e == c1515b.f15156e && Arrays.equals(this.f15157f, c1515b.f15157f);
    }

    public final int hashCode() {
        int i5 = this.f15153b * 31;
        Object obj = this.f15152a;
        return Arrays.hashCode(this.f15157f) + ((((((((i5 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f15154c)) * 31) + ((int) this.f15155d)) * 31) + this.f15156e) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.f15152a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f15154c);
        sb.append(", adGroups=[");
        int i5 = 0;
        while (true) {
            C1514a[] c1514aArr = this.f15157f;
            if (i5 >= c1514aArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(c1514aArr[i5].f15131a);
            sb.append(", ads=[");
            for (int i6 = 0; i6 < c1514aArr[i5].f15136f.length; i6++) {
                sb.append("ad(state=");
                int i7 = c1514aArr[i5].f15136f[i6];
                if (i7 == 0) {
                    sb.append('_');
                } else if (i7 == 1) {
                    sb.append('R');
                } else if (i7 == 2) {
                    sb.append('S');
                } else if (i7 == 3) {
                    sb.append('P');
                } else if (i7 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c1514aArr[i5].f15137g[i6]);
                sb.append(')');
                if (i6 < c1514aArr[i5].f15136f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i5 < c1514aArr.length - 1) {
                sb.append(", ");
            }
            i5++;
        }
    }
}
