package u1;

import android.os.Bundle;
import java.util.Arrays;

/* renamed from: u1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531s extends Y {

    /* renamed from: d, reason: collision with root package name */
    public static final String f15502d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f15503e;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15504b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15505c;

    static {
        int i5 = x1.y.f16720a;
        f15502d = Integer.toString(1, 36);
        f15503e = Integer.toString(2, 36);
    }

    public C1531s() {
        this.f15504b = false;
        this.f15505c = false;
    }

    @Override // u1.Y
    public final boolean b() {
        return this.f15504b;
    }

    @Override // u1.Y
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(Y.f15117a, 0);
        bundle.putBoolean(f15502d, this.f15504b);
        bundle.putBoolean(f15503e, this.f15505c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1531s)) {
            return false;
        }
        C1531s c1531s = (C1531s) obj;
        return this.f15505c == c1531s.f15505c && this.f15504b == c1531s.f15504b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15504b), Boolean.valueOf(this.f15505c)});
    }

    public C1531s(boolean z4) {
        this.f15504b = true;
        this.f15505c = z4;
    }
}
