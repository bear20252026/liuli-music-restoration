package u1;

import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class H {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f14969a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static String f14970b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (H.class) {
            if (f14969a.add(str)) {
                f14970b += ", " + str;
            }
        }
    }
}
