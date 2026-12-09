package x;

import android.os.Build;
import java.util.Locale;

/* renamed from: x.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1698T {

    /* renamed from: a, reason: collision with root package name */
    public static final C1705f f16573a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        C3.l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f16573a = lowerCase.equals("robolectric") ? new Object() : null;
    }
}
