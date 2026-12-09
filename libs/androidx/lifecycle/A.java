package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes.dex */
public final class A extends AbstractC0513h {
    final /* synthetic */ B this$0;

    public A(B b5) {
        this.this$0 = b5;
    }

    @Override // androidx.lifecycle.AbstractC0513h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C3.l.f(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i5 = E.f8525o;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            C3.l.d(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((E) findFragmentByTag).f8526n = this.this$0.f8524u;
        }
    }

    @Override // androidx.lifecycle.AbstractC0513h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C3.l.f(activity, "activity");
        B b5 = this.this$0;
        int i5 = b5.f8518o - 1;
        b5.f8518o = i5;
        if (i5 == 0) {
            Handler handler = b5.f8521r;
            C3.l.c(handler);
            handler.postDelayed(b5.f8523t, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        C3.l.f(activity, "activity");
        y.a(activity, new z(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0513h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C3.l.f(activity, "activity");
        B b5 = this.this$0;
        int i5 = b5.f8517n - 1;
        b5.f8517n = i5;
        if (i5 == 0 && b5.f8519p) {
            b5.f8522s.t(EnumC0519n.ON_STOP);
            b5.f8520q = true;
        }
    }
}
