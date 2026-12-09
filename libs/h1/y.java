package h1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class y extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0781E f9943a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9944b;

    public y(View view, C0781E c0781e) {
        this.f9943a = c0781e;
        this.f9944b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C0781E c0781e = this.f9943a;
        c0781e.f9881a.c(1.0f);
        C0777A.d(this.f9944b, c0781e);
    }
}
