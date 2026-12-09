package O2;

import W2.f;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import f1.AbstractC0703a;
import java.util.ArrayList;
import m4.d;
import q0.c;

/* loaded from: classes.dex */
public final class a extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: n, reason: collision with root package name */
    public final f f6337n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6338o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f6339p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f6340q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f6341r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final int f6342s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6343t;

    /* renamed from: u, reason: collision with root package name */
    public long f6344u;

    /* renamed from: v, reason: collision with root package name */
    public int f6345v;

    /* renamed from: w, reason: collision with root package name */
    public int f6346w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f6347x;

    /* renamed from: y, reason: collision with root package name */
    public final Drawable f6348y;

    public a(Drawable drawable, f fVar, int i5, boolean z4, boolean z5) {
        this.f6337n = fVar;
        this.f6338o = i5;
        this.f6339p = z4;
        this.f6340q = z5;
        this.f6342s = a(null, drawable != null ? Integer.valueOf(drawable.getIntrinsicWidth()) : null);
        this.f6343t = a(null, drawable != null ? Integer.valueOf(drawable.getIntrinsicHeight()) : null);
        this.f6345v = 255;
        this.f6347x = null;
        Drawable mutate = drawable != null ? drawable.mutate() : null;
        this.f6348y = mutate;
        if (i5 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
        Drawable drawable2 = this.f6347x;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        if (mutate != null) {
            mutate.setCallback(this);
        }
    }

    public final int a(Integer num, Integer num2) {
        if (this.f6340q || ((num == null || num.intValue() != -1) && (num2 == null || num2.intValue() != -1))) {
            return Math.max(num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        }
        return -1;
    }

    public final void b(Drawable drawable, Rect rect) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(rect);
            return;
        }
        int width = rect.width();
        int height = rect.height();
        double n5 = c.n(intrinsicWidth, intrinsicHeight, width, height, this.f6337n);
        double d5 = 2;
        int f02 = E3.a.f0((width - (intrinsicWidth * n5)) / d5);
        int f03 = E3.a.f0((height - (n5 * intrinsicHeight)) / d5);
        drawable.setBounds(rect.left + f02, rect.top + f03, rect.right - f02, rect.bottom - f03);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int save;
        Drawable drawable;
        int i5 = this.f6346w;
        if (i5 == 0) {
            Drawable drawable2 = this.f6347x;
            if (drawable2 != null) {
                drawable2.setAlpha(this.f6345v);
                save = canvas.save();
                try {
                    drawable2.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        Drawable drawable3 = this.f6348y;
        if (i5 == 2) {
            if (drawable3 != null) {
                drawable3.setAlpha(this.f6345v);
                save = canvas.save();
                try {
                    drawable3.draw(canvas);
                    return;
                } finally {
                }
            }
            return;
        }
        double uptimeMillis = (SystemClock.uptimeMillis() - this.f6344u) / this.f6338o;
        double o5 = d.o(uptimeMillis, 0.0d, 1.0d);
        int i6 = this.f6345v;
        int i7 = (int) (o5 * i6);
        if (this.f6339p) {
            i6 -= i7;
        }
        boolean z4 = uptimeMillis >= 1.0d;
        if (!z4 && (drawable = this.f6347x) != null) {
            drawable.setAlpha(i6);
            save = canvas.save();
            try {
                drawable.draw(canvas);
            } finally {
            }
        }
        if (drawable3 != null) {
            drawable3.setAlpha(i7);
            save = canvas.save();
            try {
                drawable3.draw(canvas);
            } finally {
            }
        }
        if (!z4) {
            invalidateSelf();
            return;
        }
        this.f6346w = 2;
        this.f6347x = null;
        ArrayList arrayList = this.f6341r;
        if (arrayList.size() <= 0) {
            return;
        }
        AbstractC0703a.p(arrayList.get(0));
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f6345v;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        int i5 = this.f6346w;
        if (i5 == 0) {
            Drawable drawable = this.f6347x;
            if (drawable != null) {
                return drawable.getColorFilter();
            }
            return null;
        }
        Drawable drawable2 = this.f6348y;
        if (i5 != 1) {
            if (i5 == 2 && drawable2 != null) {
                return drawable2.getColorFilter();
            }
            return null;
        }
        if (drawable2 != null && (colorFilter = drawable2.getColorFilter()) != null) {
            return colorFilter;
        }
        Drawable drawable3 = this.f6347x;
        if (drawable3 != null) {
            return drawable3.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f6343t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f6342s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f6347x;
        int i5 = this.f6346w;
        if (i5 == 0) {
            if (drawable != null) {
                return drawable.getOpacity();
            }
            return -2;
        }
        Drawable drawable2 = this.f6348y;
        if (i5 == 2) {
            if (drawable2 != null) {
                return drawable2.getOpacity();
            }
            return -2;
        }
        if (drawable != null && drawable2 != null) {
            return Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity());
        }
        if (drawable != null) {
            return drawable.getOpacity();
        }
        if (drawable2 != null) {
            return drawable2.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f6346w == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6347x;
        if (drawable != null) {
            b(drawable, rect);
        }
        Drawable drawable2 = this.f6348y;
        if (drawable2 != null) {
            b(drawable2, rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i5) {
        Drawable drawable = this.f6347x;
        boolean level = drawable != null ? drawable.setLevel(i5) : false;
        Drawable drawable2 = this.f6348y;
        return level || (drawable2 != null ? drawable2.setLevel(i5) : false);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6347x;
        boolean state = drawable != null ? drawable.setState(iArr) : false;
        Drawable drawable2 = this.f6348y;
        return state || (drawable2 != null ? drawable2.setState(iArr) : false);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        scheduleSelf(runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        if (i5 < 0 || i5 >= 256) {
            throw new IllegalArgumentException(AbstractC0703a.g("Invalid alpha: ", i5).toString());
        }
        this.f6345v = i5;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f6347x;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.f6348y;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i5) {
        Drawable drawable = this.f6347x;
        if (drawable != null) {
            drawable.setTint(i5);
        }
        Drawable drawable2 = this.f6348y;
        if (drawable2 != null) {
            drawable2.setTint(i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintBlendMode(BlendMode blendMode) {
        Drawable drawable = this.f6347x;
        if (drawable != null) {
            drawable.setTintBlendMode(blendMode);
        }
        Drawable drawable2 = this.f6348y;
        if (drawable2 != null) {
            drawable2.setTintBlendMode(blendMode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f6347x;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.f6348y;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f6347x;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.f6348y;
        if (drawable2 != null) {
            drawable2.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Object obj = this.f6347x;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
        Object obj2 = this.f6348y;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.f6346w != 0) {
            return;
        }
        this.f6346w = 1;
        this.f6344u = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f6341r;
        if (arrayList.size() <= 0) {
            invalidateSelf();
        } else {
            AbstractC0703a.p(arrayList.get(0));
            throw null;
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Object obj = this.f6347x;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
        Object obj2 = this.f6348y;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.f6346w != 2) {
            this.f6346w = 2;
            this.f6347x = null;
            ArrayList arrayList = this.f6341r;
            if (arrayList.size() <= 0) {
                return;
            }
            AbstractC0703a.p(arrayList.get(0));
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
