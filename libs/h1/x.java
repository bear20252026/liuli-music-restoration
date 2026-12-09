package h1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import c1.C0563c;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0781E f9938a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U f9939b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U f9940c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f9942e;

    public x(C0781E c0781e, U u4, U u5, int i5, View view) {
        this.f9938a = c0781e;
        this.f9939b = u4;
        this.f9940c = u5;
        this.f9941d = i5;
        this.f9942e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f5;
        C0781E c0781e;
        U u4;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C0781E c0781e2 = this.f9938a;
        c0781e2.f9881a.c(animatedFraction);
        float b5 = c0781e2.f9881a.b();
        PathInterpolator pathInterpolator = C0777A.f9871d;
        int i5 = Build.VERSION.SDK_INT;
        U u5 = this.f9939b;
        J i6 = i5 >= 30 ? new I(u5) : i5 >= 29 ? new C0784H(u5) : new C0783G(u5);
        int i7 = 1;
        while (i7 <= 256) {
            if ((this.f9941d & i7) == 0) {
                i6.c(i7, u5.f9913a.f(i7));
                f5 = b5;
                c0781e = c0781e2;
                u4 = u5;
            } else {
                C0563c f6 = u5.f9913a.f(i7);
                C0563c f7 = this.f9940c.f9913a.f(i7);
                int i8 = f6.f8767a;
                float f8 = 1.0f - b5;
                int i9 = (int) (((i8 - f7.f8767a) * f8) + 0.5d);
                int i10 = f7.f8768b;
                int i11 = f6.f8768b;
                f5 = b5;
                int i12 = (int) (((i11 - i10) * f8) + 0.5d);
                int i13 = f7.f8769c;
                int i14 = f6.f8769c;
                c0781e = c0781e2;
                int i15 = (int) (((i14 - i13) * f8) + 0.5d);
                int i16 = f7.f8770d;
                int i17 = f6.f8770d;
                float f9 = (i17 - i16) * f8;
                u4 = u5;
                int i18 = (int) (f9 + 0.5d);
                int max = Math.max(0, i8 - i9);
                int max2 = Math.max(0, i11 - i12);
                int max3 = Math.max(0, i14 - i15);
                int max4 = Math.max(0, i17 - i18);
                i6.c(i7, (max == i9 && max2 == i12 && max3 == i15 && max4 == i18) ? f6 : C0563c.b(max, max2, max3, max4));
            }
            i7 <<= 1;
            b5 = f5;
            u5 = u4;
            c0781e2 = c0781e;
        }
        U b6 = i6.b();
        Collections.singletonList(c0781e2);
        C0777A.f(this.f9942e, b6);
    }
}
