package d;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* loaded from: classes.dex */
public final class x implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B3.c f9134a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B3.c f9135b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B3.a f9136c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B3.a f9137d;

    public x(B3.c cVar, B3.c cVar2, B3.a aVar, B3.a aVar2) {
        this.f9134a = cVar;
        this.f9135b = cVar2;
        this.f9136c = aVar;
        this.f9137d = aVar2;
    }

    public final void onBackCancelled() {
        this.f9137d.a();
    }

    public final void onBackInvoked() {
        this.f9136c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        C3.l.f(backEvent, "backEvent");
        this.f9135b.invoke(new C0629b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        C3.l.f(backEvent, "backEvent");
        this.f9134a.invoke(new C0629b(backEvent));
    }
}
