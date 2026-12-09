package u1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String f15373f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f15374g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f15375h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f15376i;

    /* renamed from: a, reason: collision with root package name */
    public final int f15377a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f15378b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15379c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f15380d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f15381e;

    static {
        int i5 = x1.y.f16720a;
        f15373f = Integer.toString(0, 36);
        f15374g = Integer.toString(1, 36);
        f15375h = Integer.toString(3, 36);
        f15376i = Integer.toString(4, 36);
    }

    public n0(h0 h0Var, boolean z4, int[] iArr, boolean[] zArr) {
        int i5 = h0Var.f15235a;
        this.f15377a = i5;
        boolean z5 = false;
        x1.c.d(i5 == iArr.length && i5 == zArr.length);
        this.f15378b = h0Var;
        if (z4 && i5 > 1) {
            z5 = true;
        }
        this.f15379c = z5;
        this.f15380d = (int[]) iArr.clone();
        this.f15381e = (boolean[]) zArr.clone();
    }

    public final n0 a(String str) {
        return new n0(this.f15378b.a(str), this.f15379c, this.f15380d, this.f15381e);
    }

    public final h0 b() {
        return this.f15378b;
    }

    public final int c() {
        return this.f15378b.f15237c;
    }

    public final boolean d() {
        for (boolean z4 : this.f15381e) {
            if (z4) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f15379c == n0Var.f15379c && this.f15378b.equals(n0Var.f15378b) && Arrays.equals(this.f15380d, n0Var.f15380d) && Arrays.equals(this.f15381e, n0Var.f15381e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15381e) + ((Arrays.hashCode(this.f15380d) + (((this.f15378b.hashCode() * 31) + (this.f15379c ? 1 : 0)) * 31)) * 31);
    }
}
