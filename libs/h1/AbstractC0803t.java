package h1;

import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.liuli.music.R;
import java.util.WeakHashMap;
import v.RunnableC1551C;

/* renamed from: h1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0803t {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9936a = 0;

    static {
        new WeakHashMap();
    }

    public static void a(View view, RunnableC1551C runnableC1551C) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(runnableC1551C != null ? new C0778B(runnableC1551C) : null);
            return;
        }
        PathInterpolator pathInterpolator = C0777A.f9871d;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (runnableC1551C == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener zVar = new z(view, runnableC1551C);
        view.setTag(R.id.tag_window_insets_animation_callback, zVar);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(zVar);
        }
    }
}
