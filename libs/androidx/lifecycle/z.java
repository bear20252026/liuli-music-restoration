package androidx.lifecycle;

import android.app.Activity;

/* loaded from: classes.dex */
public final class z extends AbstractC0513h {
    final /* synthetic */ B this$0;

    public z(B b5) {
        this.this$0 = b5;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        C3.l.f(activity, "activity");
        this.this$0.c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        C3.l.f(activity, "activity");
        B b5 = this.this$0;
        int i5 = b5.f8517n + 1;
        b5.f8517n = i5;
        if (i5 == 1 && b5.f8520q) {
            b5.f8522s.t(EnumC0519n.ON_START);
            b5.f8520q = false;
        }
    }
}
