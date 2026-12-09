package h1;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import c1.C0563c;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* renamed from: h1.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783G extends J {

    /* renamed from: e, reason: collision with root package name */
    public static Field f9886e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f9887f = false;

    /* renamed from: g, reason: collision with root package name */
    public static Constructor f9888g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f9889h = false;

    /* renamed from: c, reason: collision with root package name */
    public WindowInsets f9890c;

    /* renamed from: d, reason: collision with root package name */
    public C0563c f9891d;

    public C0783G() {
        this.f9890c = i();
    }

    private static WindowInsets i() {
        if (!f9887f) {
            try {
                f9886e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
            }
            f9887f = true;
        }
        Field field = f9886e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
            }
        }
        if (!f9889h) {
            try {
                f9888g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
            }
            f9889h = true;
        }
        Constructor constructor = f9888g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
            }
        }
        return null;
    }

    @Override // h1.J
    public U b() {
        a();
        U b5 = U.b(null, this.f9890c);
        C0563c[] c0563cArr = this.f9894b;
        Q q5 = b5.f9913a;
        q5.p(c0563cArr);
        q5.r(this.f9891d);
        return b5;
    }

    @Override // h1.J
    public void e(C0563c c0563c) {
        this.f9891d = c0563c;
    }

    @Override // h1.J
    public void g(C0563c c0563c) {
        WindowInsets windowInsets = this.f9890c;
        if (windowInsets != null) {
            this.f9890c = windowInsets.replaceSystemWindowInsets(c0563c.f8767a, c0563c.f8768b, c0563c.f8769c, c0563c.f8770d);
        }
    }

    public C0783G(U u4) {
        super(u4);
        this.f9890c = u4.a();
    }
}
