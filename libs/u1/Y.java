package u1;

import android.os.Bundle;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public static final String f15117a;

    static {
        int i5 = x1.y.f16720a;
        f15117a = Integer.toString(0, 36);
    }

    public static Y a(Bundle bundle) {
        String str = f15117a;
        int i5 = bundle.getInt(str, -1);
        if (i5 == 0) {
            String str2 = C1531s.f15502d;
            x1.c.d(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(C1531s.f15502d, false) ? new C1531s(bundle.getBoolean(C1531s.f15503e, false)) : new C1531s();
        }
        if (i5 == 1) {
            String str3 = O.f15078c;
            x1.c.d(bundle.getInt(str, -1) == 1);
            float f5 = bundle.getFloat(O.f15078c, -1.0f);
            return f5 == -1.0f ? new O() : new O(f5);
        }
        if (i5 != 2) {
            if (i5 != 3) {
                throw new IllegalArgumentException(AbstractC0703a.g("Unknown RatingType: ", i5));
            }
            String str4 = b0.f15158d;
            x1.c.d(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(b0.f15158d, false) ? new b0(bundle.getBoolean(b0.f15159e, false)) : new b0();
        }
        String str5 = Z.f15118d;
        x1.c.d(bundle.getInt(str, -1) == 2);
        int i6 = bundle.getInt(Z.f15118d, 5);
        float f6 = bundle.getFloat(Z.f15119e, -1.0f);
        return f6 == -1.0f ? new Z(i6) : new Z(f6, i6);
    }

    public abstract boolean b();

    public abstract Bundle c();
}
