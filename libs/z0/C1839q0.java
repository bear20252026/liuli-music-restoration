package z0;

import java.lang.reflect.Method;
import s3.InterfaceC1492h;

/* renamed from: z0.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1839q0 implements InterfaceC1492h, M0.c {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ C1839q0 f17617n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public static final W0 f17618o = new Object();

    public static final boolean a() {
        Class cls = C1842s.f17627L0;
        try {
            if (C1842s.f17627L0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C1842s.f17627L0 = cls2;
                C1842s.f17628M0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C1842s.f17628M0;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = invoke instanceof Boolean ? (Boolean) invoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
