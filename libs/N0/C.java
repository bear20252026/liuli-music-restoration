package N0;

import android.view.Choreographer;
import java.util.concurrent.Executor;
import z2.B0;
import z2.C1859A;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements Executor {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5835n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f5836o;

    public /* synthetic */ C(int i5, Object obj) {
        this.f5835n = i5;
        this.f5836o = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5835n) {
            case 0:
                ((Choreographer) this.f5836o).postFrameCallback(new E2.g(runnable, 1));
                return;
            case 1:
                x1.y.I(((C1859A) this.f5836o).f17734u, runnable);
                return;
            default:
                x1.y.I(((B0) this.f5836o).f17752l, runnable);
                return;
        }
    }
}
