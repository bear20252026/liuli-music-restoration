package u1;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b0 extends Y {

    /* renamed from: d, reason: collision with root package name */
    public static final String f15158d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f15159e;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15160b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15161c;

    static {
        int i5 = x1.y.f16720a;
        f15158d = Integer.toString(1, 36);
        f15159e = Integer.toString(2, 36);
    }

    public b0() {
        this.f15160b = false;
        this.f15161c = false;
    }

    @Override // u1.Y
    public final boolean b() {
        return this.f15160b;
    }

    @Override // u1.Y
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Y.f15117a, 3);
        bundle.putBoolean(f15158d, this.f15160b);
        bundle.putBoolean(f15159e, this.f15161c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f15161c == b0Var.f15161c && this.f15160b == b0Var.f15160b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15160b), Boolean.valueOf(this.f15161c)});
    }

    public b0(boolean z4) {
        this.f15160b = true;
        this.f15161c = z4;
    }
}
