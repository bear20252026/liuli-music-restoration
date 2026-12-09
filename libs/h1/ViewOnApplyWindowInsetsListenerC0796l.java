package h1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import v.RunnableC1551C;

/* renamed from: h1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0796l implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public U f9929a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0790f f9931c;

    public ViewOnApplyWindowInsetsListenerC0796l(View view, InterfaceC0790f interfaceC0790f) {
        this.f9930b = view;
        this.f9931c = interfaceC0790f;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        U b5 = U.b(view, windowInsets);
        int i5 = Build.VERSION.SDK_INT;
        InterfaceC0790f interfaceC0790f = this.f9931c;
        if (i5 < 30) {
            AbstractC0797m.a(windowInsets, this.f9930b);
            if (b5.equals(this.f9929a)) {
                return ((RunnableC1551C) interfaceC0790f).a(view, b5).a();
            }
        }
        this.f9929a = b5;
        U a5 = ((RunnableC1551C) interfaceC0790f).a(view, b5);
        if (i5 >= 30) {
            return a5.a();
        }
        int i6 = AbstractC0803t.f9936a;
        AbstractC0795k.c(view);
        return a5.a();
    }
}
