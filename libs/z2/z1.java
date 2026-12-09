package z2;

import android.os.Bundle;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class z1 {

    /* renamed from: e, reason: collision with root package name */
    public static final String f18324e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f18325f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f18326g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f18327h;

    /* renamed from: a, reason: collision with root package name */
    public final int f18328a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f18329b;

    /* renamed from: c, reason: collision with root package name */
    public final long f18330c;

    /* renamed from: d, reason: collision with root package name */
    public final x1 f18331d;

    static {
        int i5 = x1.y.f16720a;
        f18324e = Integer.toString(0, 36);
        f18325f = Integer.toString(1, 36);
        f18326g = Integer.toString(2, 36);
        f18327h = Integer.toString(3, 36);
    }

    public z1(int i5) {
        this(i5, Bundle.EMPTY);
    }

    public static z1 a(Bundle bundle) {
        int i5 = bundle.getInt(f18324e, -1);
        Bundle bundle2 = bundle.getBundle(f18325f);
        long j5 = bundle.getLong(f18326g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f18327h);
        x1 a5 = bundle3 != null ? x1.a(bundle3) : i5 != 0 ? new x1(i5) : null;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new z1(i5, bundle2, j5, a5);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18324e, this.f18328a);
        bundle.putBundle(f18325f, this.f18329b);
        bundle.putLong(f18326g, this.f18330c);
        x1 x1Var = this.f18331d;
        if (x1Var != null) {
            bundle.putBundle(f18327h, x1Var.b());
        }
        return bundle;
    }

    public z1(int i5, Bundle bundle) {
        this(i5, bundle, SystemClock.elapsedRealtime(), null);
    }

    public z1(int i5, Bundle bundle, long j5, x1 x1Var) {
        x1.c.d(x1Var == null || i5 < 0);
        this.f18328a = i5;
        this.f18329b = new Bundle(bundle);
        this.f18330c = j5;
        if (x1Var == null && i5 < 0) {
            x1Var = new x1(i5);
        }
        this.f18331d = x1Var;
    }
}
