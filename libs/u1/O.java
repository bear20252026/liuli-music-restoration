package u1;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class O extends Y {

    /* renamed from: c, reason: collision with root package name */
    public static final String f15078c;

    /* renamed from: b, reason: collision with root package name */
    public final float f15079b;

    static {
        int i5 = x1.y.f16720a;
        f15078c = Integer.toString(1, 36);
    }

    public O() {
        this.f15079b = -1.0f;
    }

    @Override // u1.Y
    public final boolean b() {
        return this.f15079b != -1.0f;
    }

    @Override // u1.Y
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Y.f15117a, 1);
        bundle.putFloat(f15078c, this.f15079b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O) {
            return this.f15079b == ((O) obj).f15079b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f15079b)});
    }

    public O(float f5) {
        x1.c.c("percent must be in the range of [0, 100]", f5 >= 0.0f && f5 <= 100.0f);
        this.f15079b = f5;
    }
}
