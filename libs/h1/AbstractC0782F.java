package h1;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* renamed from: h1.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0782F {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f9882a;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f9883b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f9884c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f9885d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f9882a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f9883b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f9884c = declaredField3;
            declaredField3.setAccessible(true);
            f9885d = true;
        } catch (ReflectiveOperationException e5) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e5.getMessage(), e5);
        }
    }
}
