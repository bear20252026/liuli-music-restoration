package h1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import c1.C0563c;
import java.util.Objects;
import v.RunnableC1551C;

/* loaded from: classes.dex */
public final class z implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final RunnableC1551C f9945a;

    /* renamed from: b, reason: collision with root package name */
    public U f9946b;

    public z(View view, RunnableC1551C runnableC1551C) {
        U u4;
        this.f9945a = runnableC1551C;
        int i5 = AbstractC0803t.f9936a;
        U a5 = AbstractC0798n.a(view);
        if (a5 != null) {
            int i6 = Build.VERSION.SDK_INT;
            u4 = (i6 >= 30 ? new I(a5) : i6 >= 29 ? new C0784H(a5) : new C0783G(a5)).b();
        } else {
            u4 = null;
        }
        this.f9946b = u4;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Q q5;
        if (!view.isLaidOut()) {
            this.f9946b = U.b(view, windowInsets);
            return C0777A.h(view, windowInsets);
        }
        U b5 = U.b(view, windowInsets);
        if (this.f9946b == null) {
            int i5 = AbstractC0803t.f9936a;
            this.f9946b = AbstractC0798n.a(view);
        }
        if (this.f9946b == null) {
            this.f9946b = b5;
            return C0777A.h(view, windowInsets);
        }
        RunnableC1551C i6 = C0777A.i(view);
        if (i6 != null && Objects.equals(i6.f15570n, windowInsets)) {
            return C0777A.h(view, windowInsets);
        }
        U u4 = this.f9946b;
        int i7 = 1;
        int i8 = 0;
        while (true) {
            q5 = b5.f9913a;
            if (i7 > 256) {
                break;
            }
            if (!q5.f(i7).equals(u4.f9913a.f(i7))) {
                i8 |= i7;
            }
            i7 <<= 1;
        }
        if (i8 == 0) {
            return C0777A.h(view, windowInsets);
        }
        U u5 = this.f9946b;
        C0781E c0781e = new C0781E(i8, (i8 & 8) != 0 ? q5.f(8).f8770d > u5.f9913a.f(8).f8770d ? C0777A.f9871d : C0777A.f9872e : C0777A.f9873f, 160L);
        c0781e.f9881a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0781e.f9881a.a());
        C0563c f5 = q5.f(i8);
        C0563c f6 = u5.f9913a.f(i8);
        int min = Math.min(f5.f8767a, f6.f8767a);
        int i9 = f5.f8768b;
        int i10 = f6.f8768b;
        int min2 = Math.min(i9, i10);
        int i11 = f5.f8769c;
        int i12 = f6.f8769c;
        int min3 = Math.min(i11, i12);
        int i13 = f5.f8770d;
        int i14 = i8;
        int i15 = f6.f8770d;
        E.v vVar = new E.v(C0563c.b(min, min2, min3, Math.min(i13, i15)), 29, C0563c.b(Math.max(f5.f8767a, f6.f8767a), Math.max(i9, i10), Math.max(i11, i12), Math.max(i13, i15)));
        C0777A.e(view, windowInsets, false);
        duration.addUpdateListener(new x(c0781e, b5, u5, i14, view));
        duration.addListener(new y(view, c0781e));
        ViewTreeObserverOnPreDrawListenerC0791g viewTreeObserverOnPreDrawListenerC0791g = new ViewTreeObserverOnPreDrawListenerC0791g(view, new g3.r(view, c0781e, vVar, duration));
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0791g);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0791g);
        this.f9946b = b5;
        return C0777A.h(view, windowInsets);
    }
}
