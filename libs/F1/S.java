package F1;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class S implements Executor {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2308n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Handler f2309o;

    public /* synthetic */ S(Handler handler, int i5) {
        this.f2308n = i5;
        this.f2309o = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2308n) {
            case 0:
                this.f2309o.post(runnable);
                return;
            default:
                x1.y.I(this.f2309o, runnable);
                return;
        }
    }
}
