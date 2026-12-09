package d;

import android.app.Activity;
import android.window.OnBackInvokedDispatcher;

/* renamed from: d.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634g {

    /* renamed from: a, reason: collision with root package name */
    public static final C0634g f9082a = new Object();

    public final OnBackInvokedDispatcher a(Activity activity) {
        C3.l.f(activity, "activity");
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        C3.l.e(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
        return onBackInvokedDispatcher;
    }
}
