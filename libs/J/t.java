package J;

import F1.I;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import f0.C0699c;
import f0.C0702f;
import g0.C0743u;
import g0.L;

/* loaded from: classes.dex */
public final class t extends View {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f3325s = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f3326t = new int[0];

    /* renamed from: n, reason: collision with root package name */
    public G f3327n;

    /* renamed from: o, reason: collision with root package name */
    public Boolean f3328o;

    /* renamed from: p, reason: collision with root package name */
    public Long f3329p;

    /* renamed from: q, reason: collision with root package name */
    public I f3330q;

    /* renamed from: r, reason: collision with root package name */
    public B3.a f3331r;

    private final void setRippleState(boolean z4) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f3330q;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l5 = this.f3329p;
        long longValue = currentAnimationTimeMillis - (l5 != null ? l5.longValue() : 0L);
        if (z4 || longValue >= 5) {
            int[] iArr = z4 ? f3325s : f3326t;
            G g5 = this.f3327n;
            if (g5 != null) {
                g5.setState(iArr);
            }
        } else {
            I i5 = new I(4, this);
            this.f3330q = i5;
            postDelayed(i5, 50L);
        }
        this.f3329p = Long.valueOf(currentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(t tVar) {
        G g5 = tVar.f3327n;
        if (g5 != null) {
            g5.setState(f3326t);
        }
        tVar.f3330q = null;
    }

    public final void b(u.n nVar, boolean z4, long j5, int i5, long j6, float f5, B3.a aVar) {
        if (this.f3327n == null || !Boolean.valueOf(z4).equals(this.f3328o)) {
            G g5 = new G(z4);
            setBackground(g5);
            this.f3327n = g5;
            this.f3328o = Boolean.valueOf(z4);
        }
        G g6 = this.f3327n;
        C3.l.c(g6);
        this.f3331r = aVar;
        Integer num = g6.f3260p;
        if (num == null || num.intValue() != i5) {
            g6.f3260p = Integer.valueOf(i5);
            F.f3257a.a(g6, i5);
        }
        e(j5, j6, f5);
        if (z4) {
            g6.setHotspot(C0699c.d(nVar.f14889a), C0699c.e(nVar.f14889a));
        } else {
            g6.setHotspot(g6.getBounds().centerX(), g6.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f3331r = null;
        I i5 = this.f3330q;
        if (i5 != null) {
            removeCallbacks(i5);
            I i6 = this.f3330q;
            C3.l.c(i6);
            i6.run();
        } else {
            G g5 = this.f3327n;
            if (g5 != null) {
                g5.setState(f3326t);
            }
        }
        G g6 = this.f3327n;
        if (g6 == null) {
            return;
        }
        g6.setVisible(false, false);
        unscheduleDrawable(g6);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j5, long j6, float f5) {
        G g5 = this.f3327n;
        if (g5 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f5 *= 2;
        }
        long c5 = C0743u.c(m4.d.n(f5, 1.0f), j6);
        C0743u c0743u = g5.f3259o;
        if (!(c0743u == null ? false : C0743u.d(c0743u.f9689a, c5))) {
            g5.f3259o = new C0743u(c5);
            g5.setColor(ColorStateList.valueOf(L.G(c5)));
        }
        Rect rect = new Rect(0, 0, E3.a.g0(C0702f.d(j5)), E3.a.g0(C0702f.b(j5)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        g5.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        B3.a aVar = this.f3331r;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
