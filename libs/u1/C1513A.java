package u1;

import android.os.Bundle;

/* renamed from: u1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1513A {

    /* renamed from: f, reason: collision with root package name */
    public static final C1513A f14900f = new C1538z().a();

    /* renamed from: g, reason: collision with root package name */
    public static final String f14901g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f14902h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f14903i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f14904j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f14905k;

    /* renamed from: a, reason: collision with root package name */
    public final long f14906a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14907b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14908c;

    /* renamed from: d, reason: collision with root package name */
    public final float f14909d;

    /* renamed from: e, reason: collision with root package name */
    public final float f14910e;

    static {
        int i5 = x1.y.f16720a;
        f14901g = Integer.toString(0, 36);
        f14902h = Integer.toString(1, 36);
        f14903i = Integer.toString(2, 36);
        f14904j = Integer.toString(3, 36);
        f14905k = Integer.toString(4, 36);
    }

    public C1513A(C1538z c1538z) {
        long j5 = c1538z.f15549a;
        long j6 = c1538z.f15550b;
        long j7 = c1538z.f15551c;
        float f5 = c1538z.f15552d;
        float f6 = c1538z.f15553e;
        this.f14906a = j5;
        this.f14907b = j6;
        this.f14908c = j7;
        this.f14909d = f5;
        this.f14910e = f6;
    }

    public static C1513A b(Bundle bundle) {
        C1538z c1538z = new C1538z();
        C1513A c1513a = f14900f;
        c1538z.f15549a = bundle.getLong(f14901g, c1513a.f14906a);
        c1538z.f15550b = bundle.getLong(f14902h, c1513a.f14907b);
        c1538z.f15551c = bundle.getLong(f14903i, c1513a.f14908c);
        c1538z.f15552d = bundle.getFloat(f14904j, c1513a.f14909d);
        c1538z.f15553e = bundle.getFloat(f14905k, c1513a.f14910e);
        return new C1513A(c1538z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, u1.z] */
    public final C1538z a() {
        ?? obj = new Object();
        obj.f15549a = this.f14906a;
        obj.f15550b = this.f14907b;
        obj.f15551c = this.f14908c;
        obj.f15552d = this.f14909d;
        obj.f15553e = this.f14910e;
        return obj;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        C1513A c1513a = f14900f;
        long j5 = c1513a.f14906a;
        long j6 = this.f14906a;
        if (j6 != j5) {
            bundle.putLong(f14901g, j6);
        }
        long j7 = c1513a.f14907b;
        long j8 = this.f14907b;
        if (j8 != j7) {
            bundle.putLong(f14902h, j8);
        }
        long j9 = c1513a.f14908c;
        long j10 = this.f14908c;
        if (j10 != j9) {
            bundle.putLong(f14903i, j10);
        }
        float f5 = c1513a.f14909d;
        float f6 = this.f14909d;
        if (f6 != f5) {
            bundle.putFloat(f14904j, f6);
        }
        float f7 = c1513a.f14910e;
        float f8 = this.f14910e;
        if (f8 != f7) {
            bundle.putFloat(f14905k, f8);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1513A)) {
            return false;
        }
        C1513A c1513a = (C1513A) obj;
        return this.f14906a == c1513a.f14906a && this.f14907b == c1513a.f14907b && this.f14908c == c1513a.f14908c && this.f14909d == c1513a.f14909d && this.f14910e == c1513a.f14910e;
    }

    public final int hashCode() {
        long j5 = this.f14906a;
        long j6 = this.f14907b;
        int i5 = ((((int) (j5 ^ (j5 >>> 32))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f14908c;
        int i6 = (i5 + ((int) ((j7 >>> 32) ^ j7))) * 31;
        float f5 = this.f14909d;
        int floatToIntBits = (i6 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f6 = this.f14910e;
        return floatToIntBits + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0);
    }
}
