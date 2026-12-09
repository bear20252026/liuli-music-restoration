package S3;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final O3.e f7169a;

    /* JADX WARN: Type inference failed for: r0v4, types: [O3.a, java.lang.Object] */
    static {
        String str;
        int i5 = t.f7178a;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            List x02 = J3.m.x0(J3.m.t0(Arrays.asList(new Object()).iterator()));
            Iterator it = x02.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    int b5 = ((O3.a) obj).b();
                    do {
                        Object next = it.next();
                        int b6 = ((O3.a) next).b();
                        if (b5 < b6) {
                            obj = next;
                            b5 = b6;
                        }
                    } while (it.hasNext());
                }
            }
            O3.a aVar = (O3.a) obj;
            if (aVar != null) {
                try {
                    O3.e a5 = aVar.a(x02);
                    if (a5 != null) {
                        f7169a = a5;
                        return;
                    }
                } catch (Throwable th) {
                    aVar.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
