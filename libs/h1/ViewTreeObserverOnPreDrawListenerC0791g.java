package h1;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: h1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0791g implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: n, reason: collision with root package name */
    public final View f9922n;

    /* renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f9923o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f9924p;

    public ViewTreeObserverOnPreDrawListenerC0791g(View view, g3.r rVar) {
        this.f9922n = view;
        this.f9923o = view.getViewTreeObserver();
        this.f9924p = rVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f9923o.isAlive();
        View view = this.f9922n;
        if (isAlive) {
            this.f9923o.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f9924p.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f9923o = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f9923o.isAlive();
        View view2 = this.f9922n;
        if (isAlive) {
            this.f9923o.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
