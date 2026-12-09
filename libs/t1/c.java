package t1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final d f14797a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f14798b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f14799c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f14800d;

    public static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }
}
