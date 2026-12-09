package E2;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2006n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f2007o;

    public /* synthetic */ f(Context context, int i5) {
        this.f2006n = i5;
        this.f2007o = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2006n) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(this.f2007o, 1));
                return;
            default:
                e.s(this.f2007o, new c(0), e.f1996a, false);
                return;
        }
    }
}
