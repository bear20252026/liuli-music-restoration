package u1;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: j, reason: collision with root package name */
    public static final String f15101j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15102k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15103l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f15104m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f15105n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f15106o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f15107p;

    /* renamed from: a, reason: collision with root package name */
    public final Object f15108a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15109b;

    /* renamed from: c, reason: collision with root package name */
    public final G f15110c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15111d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15112e;

    /* renamed from: f, reason: collision with root package name */
    public final long f15113f;

    /* renamed from: g, reason: collision with root package name */
    public final long f15114g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15115h;

    /* renamed from: i, reason: collision with root package name */
    public final int f15116i;

    static {
        int i5 = x1.y.f16720a;
        f15101j = Integer.toString(0, 36);
        f15102k = Integer.toString(1, 36);
        f15103l = Integer.toString(2, 36);
        f15104m = Integer.toString(3, 36);
        f15105n = Integer.toString(4, 36);
        f15106o = Integer.toString(5, 36);
        f15107p = Integer.toString(6, 36);
    }

    public W(Object obj, int i5, G g5, Object obj2, int i6, long j5, long j6, int i7, int i8) {
        this.f15108a = obj;
        this.f15109b = i5;
        this.f15110c = g5;
        this.f15111d = obj2;
        this.f15112e = i6;
        this.f15113f = j5;
        this.f15114g = j6;
        this.f15115h = i7;
        this.f15116i = i8;
    }

    public static W c(Bundle bundle) {
        int i5 = bundle.getInt(f15101j, 0);
        Bundle bundle2 = bundle.getBundle(f15102k);
        return new W(null, i5, bundle2 == null ? null : G.a(bundle2), null, bundle.getInt(f15103l, 0), bundle.getLong(f15104m, 0L), bundle.getLong(f15105n, 0L), bundle.getInt(f15106o, -1), bundle.getInt(f15107p, -1));
    }

    public final boolean a(W w4) {
        return this.f15109b == w4.f15109b && this.f15112e == w4.f15112e && this.f15113f == w4.f15113f && this.f15114g == w4.f15114g && this.f15115h == w4.f15115h && this.f15116i == w4.f15116i && m4.d.y(this.f15110c, w4.f15110c);
    }

    public final W b(boolean z4, boolean z5) {
        if (z4 && z5) {
            return this;
        }
        return new W(this.f15108a, z5 ? this.f15109b : 0, z4 ? this.f15110c : null, this.f15111d, z5 ? this.f15112e : 0, z4 ? this.f15113f : 0L, z4 ? this.f15114g : 0L, z4 ? this.f15115h : -1, z4 ? this.f15116i : -1);
    }

    public final Bundle d(int i5) {
        Bundle bundle = new Bundle();
        int i6 = this.f15109b;
        if (i5 < 3 || i6 != 0) {
            bundle.putInt(f15101j, i6);
        }
        G g5 = this.f15110c;
        if (g5 != null) {
            bundle.putBundle(f15102k, g5.b(false));
        }
        int i7 = this.f15112e;
        if (i5 < 3 || i7 != 0) {
            bundle.putInt(f15103l, i7);
        }
        long j5 = this.f15113f;
        if (i5 < 3 || j5 != 0) {
            bundle.putLong(f15104m, j5);
        }
        long j6 = this.f15114g;
        if (i5 < 3 || j6 != 0) {
            bundle.putLong(f15105n, j6);
        }
        int i8 = this.f15115h;
        if (i8 != -1) {
            bundle.putInt(f15106o, i8);
        }
        int i9 = this.f15116i;
        if (i9 != -1) {
            bundle.putInt(f15107p, i9);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || W.class != obj.getClass()) {
            return false;
        }
        W w4 = (W) obj;
        return a(w4) && m4.d.y(this.f15108a, w4.f15108a) && m4.d.y(this.f15111d, w4.f15111d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15108a, Integer.valueOf(this.f15109b), this.f15110c, this.f15111d, Integer.valueOf(this.f15112e), Long.valueOf(this.f15113f), Long.valueOf(this.f15114g), Integer.valueOf(this.f15115h), Integer.valueOf(this.f15116i)});
    }
}
