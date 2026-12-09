package E2;

import android.view.Choreographer;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Choreographer.FrameCallback {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2008n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Runnable f2009o;

    public /* synthetic */ g(Runnable runnable, int i5) {
        this.f2008n = i5;
        this.f2009o = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        switch (this.f2008n) {
            case 0:
                this.f2009o.run();
                return;
            default:
                this.f2009o.run();
                return;
        }
    }
}
