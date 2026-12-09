package K;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p.C1242c;

/* loaded from: classes.dex */
public final class W implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f3833a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1242c f3834b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B3.a f3835c;

    public W(B3.a aVar, C1242c c1242c, InterfaceC0417w interfaceC0417w) {
        this.f3833a = interfaceC0417w;
        this.f3834b = c1242c;
        this.f3835c = aVar;
    }

    public final void onBackCancelled() {
        AbstractC0419y.s(this.f3833a, null, null, new T(this.f3834b, null), 3);
    }

    public final void onBackInvoked() {
        this.f3835c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC0419y.s(this.f3833a, null, null, new U(this.f3834b, backEvent, null), 3);
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC0419y.s(this.f3833a, null, null, new V(this.f3834b, backEvent, null), 3);
    }
}
