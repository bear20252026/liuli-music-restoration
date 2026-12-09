package J;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import g0.C0743u;

/* loaded from: classes.dex */
public final class G extends RippleDrawable {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3258n;

    /* renamed from: o, reason: collision with root package name */
    public C0743u f3259o;

    /* renamed from: p, reason: collision with root package name */
    public Integer f3260p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3261q;

    public G(boolean z4) {
        super(ColorStateList.valueOf(-16777216), null, z4 ? new ColorDrawable(-1) : null);
        this.f3258n = z4;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f3258n) {
            this.f3261q = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f3261q = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f3261q;
    }
}
