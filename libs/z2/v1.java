package z2;

import android.os.Bundle;
import android.text.TextUtils;
import c3.AbstractC0582K;
import c3.AbstractC0614r;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: d, reason: collision with root package name */
    public static final c3.f0 f18268d = AbstractC0582K.p(40010);

    /* renamed from: e, reason: collision with root package name */
    public static final c3.f0 f18269e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f18270f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f18271g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f18272h;

    /* renamed from: a, reason: collision with root package name */
    public final int f18273a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18274b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f18275c;

    static {
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        AbstractC0614r.d(7, objArr);
        f18269e = AbstractC0582K.i(7, objArr);
        int i5 = x1.y.f16720a;
        f18270f = Integer.toString(0, 36);
        f18271g = Integer.toString(1, 36);
        f18272h = Integer.toString(2, 36);
    }

    public v1(int i5) {
        x1.c.c("commandCode shouldn't be COMMAND_CODE_CUSTOM", i5 != 0);
        this.f18273a = i5;
        this.f18274b = "";
        this.f18275c = Bundle.EMPTY;
    }

    public static v1 a(Bundle bundle) {
        int i5 = bundle.getInt(f18270f, 0);
        if (i5 != 0) {
            return new v1(i5);
        }
        String string = bundle.getString(f18271g);
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f18272h);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new v1(string, bundle2);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18270f, this.f18273a);
        bundle.putString(f18271g, this.f18274b);
        bundle.putBundle(f18272h, this.f18275c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f18273a == v1Var.f18273a && TextUtils.equals(this.f18274b, v1Var.f18274b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18274b, Integer.valueOf(this.f18273a)});
    }

    public v1(String str, Bundle bundle) {
        this.f18273a = 0;
        str.getClass();
        this.f18274b = str;
        bundle.getClass();
        this.f18275c = new Bundle(bundle);
    }
}
