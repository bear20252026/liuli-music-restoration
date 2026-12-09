package u1;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Z extends Y {

    /* renamed from: d, reason: collision with root package name */
    public static final String f15118d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f15119e;

    /* renamed from: b, reason: collision with root package name */
    public final int f15120b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15121c;

    static {
        int i5 = x1.y.f16720a;
        f15118d = Integer.toString(1, 36);
        f15119e = Integer.toString(2, 36);
    }

    public Z(float f5, int i5) {
        boolean z4 = false;
        x1.c.c("maxStars must be a positive integer", i5 > 0);
        if (f5 >= 0.0f && f5 <= i5) {
            z4 = true;
        }
        x1.c.c("starRating is out of range [0, maxStars]", z4);
        this.f15120b = i5;
        this.f15121c = f5;
    }

    @Override // u1.Y
    public final boolean b() {
        return this.f15121c != -1.0f;
    }

    @Override // u1.Y
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Y.f15117a, 2);
        bundle.putInt(f15118d, this.f15120b);
        bundle.putFloat(f15119e, this.f15121c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z4 = (Z) obj;
        return this.f15120b == z4.f15120b && this.f15121c == z4.f15121c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15120b), Float.valueOf(this.f15121c)});
    }

    public Z(int i5) {
        x1.c.c("maxStars must be a positive integer", i5 > 0);
        this.f15120b = i5;
        this.f15121c = -1.0f;
    }
}
