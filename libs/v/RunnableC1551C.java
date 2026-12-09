package v;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import h1.C0781E;
import h1.InterfaceC0790f;

/* renamed from: v.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1551C implements Runnable, InterfaceC0790f, View.OnAttachStateChangeListener {

    /* renamed from: n, reason: collision with root package name */
    public WindowInsets f15570n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15571o;

    /* renamed from: p, reason: collision with root package name */
    public final Y f15572p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f15573q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f15574r;

    /* renamed from: s, reason: collision with root package name */
    public h1.U f15575s;

    public RunnableC1551C(Y y2) {
        this.f15571o = !y2.f15641s ? 1 : 0;
        this.f15572p = y2;
    }

    public final h1.U a(View view, h1.U u4) {
        this.f15575s = u4;
        Y y2 = this.f15572p;
        y2.getClass();
        h1.Q q5 = u4.f9913a;
        y2.f15639q.f(AbstractC1557c.g(q5.f(8)));
        if (this.f15573q) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f15574r) {
            y2.f15640r.f(AbstractC1557c.g(q5.f(8)));
            Y.a(y2, u4);
        }
        return y2.f15641s ? h1.U.f9912b : u4;
    }

    public final void b(C0781E c0781e) {
        this.f15573q = false;
        this.f15574r = false;
        h1.U u4 = this.f15575s;
        if (c0781e.f9881a.a() != 0 && u4 != null) {
            Y y2 = this.f15572p;
            y2.getClass();
            h1.Q q5 = u4.f9913a;
            y2.f15640r.f(AbstractC1557c.g(q5.f(8)));
            y2.f15639q.f(AbstractC1557c.g(q5.f(8)));
            Y.a(y2, u4);
        }
        this.f15575s = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f15573q) {
            this.f15573q = false;
            this.f15574r = false;
            h1.U u4 = this.f15575s;
            if (u4 != null) {
                Y y2 = this.f15572p;
                y2.getClass();
                y2.f15640r.f(AbstractC1557c.g(u4.f9913a.f(8)));
                Y.a(y2, u4);
                this.f15575s = null;
            }
        }
    }
}
