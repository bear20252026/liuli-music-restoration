package w3;

import C3.l;
import java.lang.reflect.Method;

/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1679a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f16521a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        l.c(methods);
        int length = methods.length;
        int i5 = 0;
        while (true) {
            method = null;
            if (i5 >= length) {
                break;
            }
            Method method2 = methods[i5];
            if (l.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                l.e(parameterTypes, "getParameterTypes(...)");
                if (l.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i5++;
        }
        f16521a = method;
        int length2 = methods.length;
        for (int i6 = 0; i6 < length2 && !l.a(methods[i6].getName(), "getSuppressed"); i6++) {
        }
    }
}
