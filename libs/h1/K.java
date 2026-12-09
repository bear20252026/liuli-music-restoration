package h1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import c1.C0563c;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class K extends Q {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f9895h = false;

    /* renamed from: i, reason: collision with root package name */
    public static Method f9896i;

    /* renamed from: j, reason: collision with root package name */
    public static Class f9897j;

    /* renamed from: k, reason: collision with root package name */
    public static Field f9898k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f9899l;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f9900c;

    /* renamed from: d, reason: collision with root package name */
    public C0563c[] f9901d;

    /* renamed from: e, reason: collision with root package name */
    public C0563c f9902e;

    /* renamed from: f, reason: collision with root package name */
    public U f9903f;

    /* renamed from: g, reason: collision with root package name */
    public C0563c f9904g;

    public K(U u4, WindowInsets windowInsets) {
        super(u4);
        this.f9902e = null;
        this.f9900c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private C0563c s(int i5, boolean z4) {
        C0563c c0563c = C0563c.f8766e;
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if ((i5 & i6) != 0) {
                c0563c = C0563c.a(c0563c, t(i6, z4));
            }
        }
        return c0563c;
    }

    private C0563c u() {
        U u4 = this.f9903f;
        return u4 != null ? u4.f9913a.i() : C0563c.f8766e;
    }

    private C0563c v(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f9895h) {
            x();
        }
        Method method = f9896i;
        if (method != null && f9897j != null && f9898k != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f9898k.get(f9899l.get(invoke));
                if (rect != null) {
                    return C0563c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e5) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void x() {
        try {
            f9896i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f9897j = cls;
            f9898k = cls.getDeclaredField("mVisibleInsets");
            f9899l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f9898k.setAccessible(true);
            f9899l.setAccessible(true);
        } catch (ReflectiveOperationException e5) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
        }
        f9895h = true;
    }

    @Override // h1.Q
    public void d(View view) {
        C0563c v4 = v(view);
        if (v4 == null) {
            v4 = C0563c.f8766e;
        }
        y(v4);
    }

    @Override // h1.Q
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f9904g, ((K) obj).f9904g);
        }
        return false;
    }

    @Override // h1.Q
    public C0563c f(int i5) {
        return s(i5, false);
    }

    @Override // h1.Q
    public C0563c g(int i5) {
        return s(i5, true);
    }

    @Override // h1.Q
    public final C0563c k() {
        if (this.f9902e == null) {
            WindowInsets windowInsets = this.f9900c;
            this.f9902e = C0563c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f9902e;
    }

    @Override // h1.Q
    public boolean n() {
        return this.f9900c.isRound();
    }

    @Override // h1.Q
    @SuppressLint({"WrongConstant"})
    public boolean o(int i5) {
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if ((i5 & i6) != 0 && !w(i6)) {
                return false;
            }
        }
        return true;
    }

    @Override // h1.Q
    public void p(C0563c[] c0563cArr) {
        this.f9901d = c0563cArr;
    }

    @Override // h1.Q
    public void q(U u4) {
        this.f9903f = u4;
    }

    public C0563c t(int i5, boolean z4) {
        C0563c i6;
        int i7;
        if (i5 == 1) {
            return z4 ? C0563c.b(0, Math.max(u().f8768b, k().f8768b), 0, 0) : C0563c.b(0, k().f8768b, 0, 0);
        }
        if (i5 == 2) {
            if (z4) {
                C0563c u4 = u();
                C0563c i8 = i();
                return C0563c.b(Math.max(u4.f8767a, i8.f8767a), 0, Math.max(u4.f8769c, i8.f8769c), Math.max(u4.f8770d, i8.f8770d));
            }
            C0563c k5 = k();
            U u5 = this.f9903f;
            i6 = u5 != null ? u5.f9913a.i() : null;
            int i9 = k5.f8770d;
            if (i6 != null) {
                i9 = Math.min(i9, i6.f8770d);
            }
            return C0563c.b(k5.f8767a, 0, k5.f8769c, i9);
        }
        C0563c c0563c = C0563c.f8766e;
        if (i5 == 8) {
            C0563c[] c0563cArr = this.f9901d;
            i6 = c0563cArr != null ? c0563cArr[3] : null;
            if (i6 != null) {
                return i6;
            }
            C0563c k6 = k();
            C0563c u6 = u();
            int i10 = k6.f8770d;
            if (i10 > u6.f8770d) {
                return C0563c.b(0, 0, 0, i10);
            }
            C0563c c0563c2 = this.f9904g;
            return (c0563c2 == null || c0563c2.equals(c0563c) || (i7 = this.f9904g.f8770d) <= u6.f8770d) ? c0563c : C0563c.b(0, 0, 0, i7);
        }
        if (i5 == 16) {
            return j();
        }
        if (i5 == 32) {
            return h();
        }
        if (i5 == 64) {
            return l();
        }
        if (i5 != 128) {
            return c0563c;
        }
        U u7 = this.f9903f;
        C0789e e5 = u7 != null ? u7.f9913a.e() : e();
        if (e5 == null) {
            return c0563c;
        }
        int i11 = Build.VERSION.SDK_INT;
        return C0563c.b(i11 >= 28 ? AbstractC0787c.d(e5.f9921a) : 0, i11 >= 28 ? AbstractC0787c.f(e5.f9921a) : 0, i11 >= 28 ? AbstractC0787c.e(e5.f9921a) : 0, i11 >= 28 ? AbstractC0787c.c(e5.f9921a) : 0);
    }

    public boolean w(int i5) {
        if (i5 != 1 && i5 != 2) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 8 && i5 != 128) {
                return true;
            }
        }
        return !t(i5, false).equals(C0563c.f8766e);
    }

    public void y(C0563c c0563c) {
        this.f9904g = c0563c;
    }
}
