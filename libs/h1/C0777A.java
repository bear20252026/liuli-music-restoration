package h1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.liuli.music.R;
import p1.InterpolatorC1278a;
import v.RunnableC1551C;
import v.Y;

/* renamed from: h1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0777A extends AbstractC0780D {

    /* renamed from: d, reason: collision with root package name */
    public static final PathInterpolator f9871d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: e, reason: collision with root package name */
    public static final InterpolatorC1278a f9872e = new InterpolatorC1278a();

    /* renamed from: f, reason: collision with root package name */
    public static final DecelerateInterpolator f9873f = new DecelerateInterpolator();

    public static void d(View view, C0781E c0781e) {
        RunnableC1551C i5 = i(view);
        if (i5 != null) {
            i5.b(c0781e);
            if (i5.f15571o == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                d(viewGroup.getChildAt(i6), c0781e);
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z4) {
        RunnableC1551C i5 = i(view);
        if (i5 != null) {
            i5.f15570n = windowInsets;
            if (!z4) {
                z4 = true;
                i5.f15573q = true;
                i5.f15574r = true;
                if (i5.f15571o != 0) {
                    z4 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                e(viewGroup.getChildAt(i6), windowInsets, z4);
            }
        }
    }

    public static void f(View view, U u4) {
        RunnableC1551C i5 = i(view);
        if (i5 != null) {
            Y y2 = i5.f15572p;
            Y.a(y2, u4);
            if (y2.f15641s) {
                u4 = U.f9912b;
            }
            if (i5.f15571o == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                f(viewGroup.getChildAt(i6), u4);
            }
        }
    }

    public static void g(View view) {
        RunnableC1551C i5 = i(view);
        if (i5 != null) {
            i5.f15573q = false;
            if (i5.f15571o == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                g(viewGroup.getChildAt(i6));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static RunnableC1551C i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof z) {
            return ((z) tag).f9945a;
        }
        return null;
    }
}
