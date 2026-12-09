package z2;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes.dex */
public final class x1 {

    /* renamed from: d, reason: collision with root package name */
    public static final String f18283d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f18284e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f18285f;

    /* renamed from: a, reason: collision with root package name */
    public final int f18286a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18287b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f18288c;

    static {
        int i5 = x1.y.f16720a;
        f18283d = Integer.toString(0, 36);
        f18284e = Integer.toString(1, 36);
        f18285f = Integer.toString(2, 36);
    }

    public x1(int i5) {
        this("no error message provided", i5, Bundle.EMPTY);
    }

    public static x1 a(Bundle bundle) {
        int i5 = bundle.getInt(f18283d, 1000);
        String string = bundle.getString(f18284e, "");
        Bundle bundle2 = bundle.getBundle(f18285f);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new x1(string, i5, bundle2);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18283d, this.f18286a);
        bundle.putString(f18284e, this.f18287b);
        Bundle bundle2 = this.f18288c;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f18285f, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.f18286a == x1Var.f18286a && Objects.equals(this.f18287b, x1Var.f18287b);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18286a), this.f18287b);
    }

    public x1(String str, int i5, Bundle bundle) {
        boolean z4 = true;
        if (i5 >= 0 && i5 != 1) {
            z4 = false;
        }
        x1.c.d(z4);
        this.f18286a = i5;
        this.f18287b = str;
        this.f18288c = bundle;
    }
}
