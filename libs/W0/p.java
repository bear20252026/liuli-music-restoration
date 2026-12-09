package W0;

import C.S;
import N.C0346d;
import N.C0357i0;
import N.C0372q;
import N.C0374r0;
import N.V;
import android.content.Context;
import android.view.View;
import android.view.Window;
import z0.AbstractC1806a;

/* loaded from: classes.dex */
public final class p extends AbstractC1806a {

    /* renamed from: v, reason: collision with root package name */
    public final Window f7590v;

    /* renamed from: w, reason: collision with root package name */
    public final C0357i0 f7591w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f7592x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f7593y;

    public p(Context context, Window window) {
        super(context);
        this.f7590v = window;
        this.f7591w = C0346d.Q(n.f7588a, V.f5595s);
    }

    @Override // z0.AbstractC1806a
    public final void a(int i5, C0372q c0372q) {
        int i6;
        c0372q.Z(1735448596);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(this) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            ((B3.e) this.f7591w.getValue()).invoke(c0372q, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new S(i5, 4, this);
        }
    }

    @Override // z0.AbstractC1806a
    public final void f(boolean z4, int i5, int i6, int i7, int i8) {
        View childAt;
        super.f(z4, i5, i6, i7, i8);
        if (this.f7592x || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.f7590v.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // z0.AbstractC1806a
    public final void g(int i5, int i6) {
        if (this.f7592x) {
            super.g(i5, i6);
            return;
        }
        super.g(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // z0.AbstractC1806a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f7593y;
    }
}
