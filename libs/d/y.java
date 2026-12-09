package d;

import android.window.OnBackInvokedCallback;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public static final y f9138a = new Object();

    public final OnBackInvokedCallback a(B3.c cVar, B3.c cVar2, B3.a aVar, B3.a aVar2) {
        C3.l.f(cVar, "onBackStarted");
        C3.l.f(cVar2, "onBackProgressed");
        C3.l.f(aVar, "onBackInvoked");
        C3.l.f(aVar2, "onBackCancelled");
        return new x(cVar, cVar2, aVar, aVar2);
    }
}
