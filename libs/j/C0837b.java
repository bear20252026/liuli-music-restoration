package j;

import a1.AbstractC0475a;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import com.liuli.music.R;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import m.AbstractC1008m;
import m.C1007l;
import n.AbstractC1140a;

/* renamed from: j.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0837b {

    /* renamed from: d, reason: collision with root package name */
    public static C0837b f10216d;

    /* renamed from: a, reason: collision with root package name */
    public final WeakHashMap f10217a = new WeakHashMap(0);

    /* renamed from: b, reason: collision with root package name */
    public TypedValue f10218b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10219c;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        new LinkedHashMap(0, 0.75f, true);
    }

    public static synchronized C0837b a() {
        C0837b c0837b;
        synchronized (C0837b.class) {
            try {
                if (f10216d == null) {
                    f10216d = new C0837b();
                }
                c0837b = f10216d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0837b;
    }

    public final synchronized Drawable b(Context context, long j5) {
        Object obj;
        C1007l c1007l = (C1007l) this.f10217a.get(context);
        if (c1007l == null) {
            return null;
        }
        int b5 = AbstractC1140a.b(c1007l.f11574o, c1007l.f11576q, j5);
        if (b5 < 0 || (obj = c1007l.f11575p[b5]) == AbstractC1008m.f11577a) {
            obj = null;
        }
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c1007l.d(j5);
        }
        return null;
    }

    public final synchronized Drawable c(Context context, int i5) {
        return d(context, i5);
    }

    public final synchronized Drawable d(Context context, int i5) {
        Drawable b5;
        if (!this.f10219c) {
            this.f10219c = true;
            Drawable c5 = c(context, R.drawable.abc_vector_test);
            if (c5 == null || (!(c5 instanceof I2.a) && !"android.graphics.drawable.VectorDrawable".equals(c5.getClass().getName()))) {
                this.f10219c = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        if (this.f10218b == null) {
            this.f10218b = new TypedValue();
        }
        context.getResources().getValue(i5, this.f10218b, true);
        b5 = b(context, (r0.assetCookie << 32) | r0.data);
        if (b5 == null) {
            b5 = null;
        }
        if (b5 == null) {
            b5 = AbstractC0475a.b(context, i5);
        }
        if (b5 != null) {
            synchronized (this) {
            }
        }
        if (b5 != null) {
            int[] iArr = AbstractC0836a.f10214a;
            String name = b5.getClass().getName();
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29 && i6 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                int[] state = b5.getState();
                if (state != null && state.length != 0) {
                    b5.setState(AbstractC0836a.f10215b);
                    b5.setState(state);
                }
                b5.setState(AbstractC0836a.f10214a);
                b5.setState(state);
            }
        }
        return b5;
    }
}
