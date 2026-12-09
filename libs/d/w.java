package d;

import K.Q;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f9133a = new Object();

    public final OnBackInvokedCallback a(B3.a aVar) {
        C3.l.f(aVar, "onBackInvoked");
        return new Q(aVar, 2);
    }

    public final void b(Object obj, int i5, Object obj2) {
        C3.l.f(obj, "dispatcher");
        C3.l.f(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i5, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        C3.l.f(obj, "dispatcher");
        C3.l.f(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
