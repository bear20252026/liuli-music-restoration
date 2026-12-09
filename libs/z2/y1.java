package z2;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: k, reason: collision with root package name */
    public static final u1.W f18292k;

    /* renamed from: l, reason: collision with root package name */
    public static final y1 f18293l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f18294m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f18295n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f18296o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f18297p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f18298q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f18299r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f18300s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f18301t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f18302u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f18303v;

    /* renamed from: a, reason: collision with root package name */
    public final u1.W f18304a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18305b;

    /* renamed from: c, reason: collision with root package name */
    public final long f18306c;

    /* renamed from: d, reason: collision with root package name */
    public final long f18307d;

    /* renamed from: e, reason: collision with root package name */
    public final long f18308e;

    /* renamed from: f, reason: collision with root package name */
    public final int f18309f;

    /* renamed from: g, reason: collision with root package name */
    public final long f18310g;

    /* renamed from: h, reason: collision with root package name */
    public final long f18311h;

    /* renamed from: i, reason: collision with root package name */
    public final long f18312i;

    /* renamed from: j, reason: collision with root package name */
    public final long f18313j;

    static {
        u1.W w4 = new u1.W(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f18292k = w4;
        f18293l = new y1(w4, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        int i5 = x1.y.f16720a;
        f18294m = Integer.toString(0, 36);
        f18295n = Integer.toString(1, 36);
        f18296o = Integer.toString(2, 36);
        f18297p = Integer.toString(3, 36);
        f18298q = Integer.toString(4, 36);
        f18299r = Integer.toString(5, 36);
        f18300s = Integer.toString(6, 36);
        f18301t = Integer.toString(7, 36);
        f18302u = Integer.toString(8, 36);
        f18303v = Integer.toString(9, 36);
    }

    public y1(u1.W w4, boolean z4, long j5, long j6, long j7, int i5, long j8, long j9, long j10, long j11) {
        x1.c.d(z4 == (w4.f15115h != -1));
        this.f18304a = w4;
        this.f18305b = z4;
        this.f18306c = j5;
        this.f18307d = j6;
        this.f18308e = j7;
        this.f18309f = i5;
        this.f18310g = j8;
        this.f18311h = j9;
        this.f18312i = j10;
        this.f18313j = j11;
    }

    public static y1 b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f18294m);
        return new y1(bundle2 == null ? f18292k : u1.W.c(bundle2), bundle.getBoolean(f18295n, false), bundle.getLong(f18296o, -9223372036854775807L), bundle.getLong(f18297p, -9223372036854775807L), bundle.getLong(f18298q, 0L), bundle.getInt(f18299r, 0), bundle.getLong(f18300s, 0L), bundle.getLong(f18301t, -9223372036854775807L), bundle.getLong(f18302u, -9223372036854775807L), bundle.getLong(f18303v, 0L));
    }

    public final y1 a(boolean z4, boolean z5) {
        if (z4 && z5) {
            return this;
        }
        return new y1(this.f18304a.b(z4, z5), z4 && this.f18305b, this.f18306c, z4 ? this.f18307d : -9223372036854775807L, z4 ? this.f18308e : 0L, z4 ? this.f18309f : 0, z4 ? this.f18310g : 0L, z4 ? this.f18311h : -9223372036854775807L, z4 ? this.f18312i : -9223372036854775807L, z4 ? this.f18313j : 0L);
    }

    public final Bundle c(int i5) {
        Bundle bundle = new Bundle();
        u1.W w4 = this.f18304a;
        if (i5 < 3 || !f18292k.a(w4)) {
            bundle.putBundle(f18294m, w4.d(i5));
        }
        boolean z4 = this.f18305b;
        if (z4) {
            bundle.putBoolean(f18295n, z4);
        }
        long j5 = this.f18306c;
        if (j5 != -9223372036854775807L) {
            bundle.putLong(f18296o, j5);
        }
        long j6 = this.f18307d;
        if (j6 != -9223372036854775807L) {
            bundle.putLong(f18297p, j6);
        }
        long j7 = this.f18308e;
        if (i5 < 3 || j7 != 0) {
            bundle.putLong(f18298q, j7);
        }
        int i6 = this.f18309f;
        if (i6 != 0) {
            bundle.putInt(f18299r, i6);
        }
        long j8 = this.f18310g;
        if (j8 != 0) {
            bundle.putLong(f18300s, j8);
        }
        long j9 = this.f18311h;
        if (j9 != -9223372036854775807L) {
            bundle.putLong(f18301t, j9);
        }
        long j10 = this.f18312i;
        if (j10 != -9223372036854775807L) {
            bundle.putLong(f18302u, j10);
        }
        long j11 = this.f18313j;
        if (i5 < 3 || j11 != 0) {
            bundle.putLong(f18303v, j11);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y1.class != obj.getClass()) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.f18306c == y1Var.f18306c && this.f18304a.equals(y1Var.f18304a) && this.f18305b == y1Var.f18305b && this.f18307d == y1Var.f18307d && this.f18308e == y1Var.f18308e && this.f18309f == y1Var.f18309f && this.f18310g == y1Var.f18310g && this.f18311h == y1Var.f18311h && this.f18312i == y1Var.f18312i && this.f18313j == y1Var.f18313j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18304a, Boolean.valueOf(this.f18305b)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        u1.W w4 = this.f18304a;
        sb.append(w4.f15109b);
        sb.append(", periodIndex=");
        sb.append(w4.f15112e);
        sb.append(", positionMs=");
        sb.append(w4.f15113f);
        sb.append(", contentPositionMs=");
        sb.append(w4.f15114g);
        sb.append(", adGroupIndex=");
        sb.append(w4.f15115h);
        sb.append(", adIndexInAdGroup=");
        sb.append(w4.f15116i);
        sb.append("}, isPlayingAd=");
        sb.append(this.f18305b);
        sb.append(", eventTimeMs=");
        sb.append(this.f18306c);
        sb.append(", durationMs=");
        sb.append(this.f18307d);
        sb.append(", bufferedPositionMs=");
        sb.append(this.f18308e);
        sb.append(", bufferedPercentage=");
        sb.append(this.f18309f);
        sb.append(", totalBufferedDurationMs=");
        sb.append(this.f18310g);
        sb.append(", currentLiveOffsetMs=");
        sb.append(this.f18311h);
        sb.append(", contentDurationMs=");
        sb.append(this.f18312i);
        sb.append(", contentBufferedPositionMs=");
        return B1.s.f(this.f18313j, "}", sb);
    }
}
