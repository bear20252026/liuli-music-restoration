package z0;

import android.os.Build;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class X implements O0 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f17467a;

    public X(ViewConfiguration viewConfiguration) {
        this.f17467a = viewConfiguration;
    }

    @Override // z0.O0
    public final float a() {
        return this.f17467a.getScaledMaximumFlingVelocity();
    }

    @Override // z0.O0
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // z0.O0
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // z0.O0
    public final float d() {
        return this.f17467a.getScaledTouchSlop();
    }

    @Override // z0.O0
    public final float e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Y.f17471a.b(this.f17467a);
        }
        return 2.0f;
    }

    @Override // z0.O0
    public final float f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Y.f17471a.a(this.f17467a);
        }
        return 16.0f;
    }
}
