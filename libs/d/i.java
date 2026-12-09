package d;

import F1.I;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: n, reason: collision with root package name */
    public final long f9084n = SystemClock.uptimeMillis() + 10000;

    /* renamed from: o, reason: collision with root package name */
    public Runnable f9085o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9086p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ l f9087q;

    public i(l lVar) {
        this.f9087q = lVar;
    }

    public final void a(View view) {
        if (this.f9086p) {
            return;
        }
        this.f9086p = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C3.l.f(runnable, "runnable");
        this.f9085o = runnable;
        View decorView = this.f9087q.getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        if (!this.f9086p) {
            decorView.postOnAnimation(new I(9, this));
        } else if (C3.l.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z4;
        Runnable runnable = this.f9085o;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f9084n) {
                this.f9086p = false;
                this.f9087q.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f9085o = null;
        s sVar = (s) this.f9087q.f9111t.getValue();
        synchronized (sVar.f9123a) {
            z4 = sVar.f9124b;
        }
        if (z4) {
            this.f9086p = false;
            this.f9087q.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9087q.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
