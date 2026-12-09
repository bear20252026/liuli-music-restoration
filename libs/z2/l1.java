package z2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: c, reason: collision with root package name */
    public static final l1 f18118c = new l1(false, false);

    /* renamed from: d, reason: collision with root package name */
    public static final String f18119d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f18120e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f18121a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18122b;

    static {
        int i5 = x1.y.f16720a;
        f18119d = Integer.toString(0, 36);
        f18120e = Integer.toString(1, 36);
    }

    public l1(boolean z4, boolean z5) {
        this.f18121a = z4;
        this.f18122b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return this.f18121a == l1Var.f18121a && this.f18122b == l1Var.f18122b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f18121a), Boolean.valueOf(this.f18122b)});
    }
}
