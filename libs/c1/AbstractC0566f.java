package c1;

import V2.n;
import android.os.Build;

/* renamed from: c1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0566f {

    /* renamed from: a, reason: collision with root package name */
    public static final m4.d f8772a;

    static {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            f8772a = new m4.d();
        } else if (i5 >= 28) {
            f8772a = new C0567g();
        } else {
            f8772a = new C0567g();
        }
        new n(1);
    }
}
