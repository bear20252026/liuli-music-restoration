package m0;

import g0.C0735l;
import g0.C0743u;
import g0.L;

/* renamed from: m0.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1017F {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11676a = 0;

    static {
        int i5 = C0743u.f9688h;
    }

    public static final boolean a(C0735l c0735l) {
        if (c0735l instanceof C0735l) {
            if (L.p(c0735l.f9673c, 5) || L.p(c0735l.f9673c, 3)) {
                return true;
            }
        } else if (c0735l == null) {
            return true;
        }
        return false;
    }
}
