package s;

import p.InterfaceC1260l;

/* renamed from: s.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1421e {

    /* renamed from: a, reason: collision with root package name */
    public static final C1419d f14439a = C1419d.f14428a;

    default float a(float f5, float f6, float f7) {
        f14439a.getClass();
        float f8 = f6 + f5;
        if ((f5 >= 0.0f && f8 <= f7) || (f5 < 0.0f && f8 > f7)) {
            return 0.0f;
        }
        float f9 = f8 - f7;
        return Math.abs(f5) < Math.abs(f9) ? f5 : f9;
    }

    default InterfaceC1260l b() {
        f14439a.getClass();
        return C1419d.f14429b;
    }
}
