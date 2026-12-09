package E2;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Executor {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1995n;

    private final void a(Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1995n) {
            case 0:
                runnable.run();
                return;
            default:
                return;
        }
    }
}
