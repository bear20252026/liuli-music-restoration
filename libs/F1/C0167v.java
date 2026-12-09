package F1;

import D1.C0121f;
import android.os.Handler;
import u1.r0;

/* renamed from: F1.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0167v {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f2475a;

    /* renamed from: b, reason: collision with root package name */
    public final D1.J f2476b;

    public /* synthetic */ C0167v(Handler handler, D1.J j5) {
        this.f2475a = handler;
        this.f2476b = j5;
    }

    public void a(C0121f c0121f) {
        synchronized (c0121f) {
        }
        Handler handler = this.f2475a;
        if (handler != null) {
            handler.post(new RunnableC0161o(this, c0121f, 1));
        }
    }

    public void b(r0 r0Var) {
        Handler handler = this.f2475a;
        if (handler != null) {
            handler.post(new D1.A(this, 7, r0Var));
        }
    }
}
