package z0;

import N.C0388y0;
import android.view.View;

/* loaded from: classes.dex */
public final class Z0 implements View.OnAttachStateChangeListener {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f17475n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f17476o;

    public Z0(View view, C0388y0 c0388y0) {
        this.f17475n = view;
        this.f17476o = c0388y0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f17475n.removeOnAttachStateChangeListener(this);
        this.f17476o.t();
    }
}
