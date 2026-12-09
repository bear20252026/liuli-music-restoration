package A2;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class V {

    /* renamed from: c, reason: collision with root package name */
    public boolean f183c;

    /* renamed from: e, reason: collision with root package name */
    public B f185e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f181a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final U f182b = new U(this);

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f184d = new WeakReference(null);

    public void A(long j5) {
    }

    public void B() {
    }

    public final void C(X x4, Handler handler) {
        synchronized (this.f181a) {
            try {
                this.f184d = new WeakReference(x4);
                B b5 = this.f185e;
                B b6 = null;
                if (b5 != null) {
                    b5.removeCallbacksAndMessages(null);
                }
                if (x4 != null && handler != null) {
                    b6 = new B(this, handler.getLooper(), 1);
                }
                this.f185e = b6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(X x4, Handler handler) {
        if (this.f183c) {
            this.f183c = false;
            handler.removeMessages(1);
            r0 e5 = x4.e();
            long j5 = e5 == null ? 0L : e5.f296r;
            boolean z4 = e5 != null && e5.f292n == 3;
            boolean z5 = (516 & j5) != 0;
            boolean z6 = (j5 & 514) != 0;
            if (z4 && z6) {
                h();
            } else {
                if (z4 || !z5) {
                    return;
                }
                i();
            }
        }
    }

    public void b(Q q5) {
    }

    public void c(Q q5, int i5) {
    }

    public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }

    public void e(String str, Bundle bundle) {
    }

    public void f() {
    }

    public boolean g(Intent intent) {
        X x4;
        B b5;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT >= 27) {
            return false;
        }
        synchronized (this.f181a) {
            x4 = (X) this.f184d.get();
            b5 = this.f185e;
        }
        if (x4 == null || b5 == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
            return false;
        }
        k0 d5 = x4.d();
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 79 && keyCode != 85) {
            a(x4, b5);
            return false;
        }
        if (keyEvent.getRepeatCount() != 0) {
            a(x4, b5);
        } else if (this.f183c) {
            b5.removeMessages(1);
            this.f183c = false;
            r0 e5 = x4.e();
            if (((e5 == null ? 0L : e5.f296r) & 32) != 0) {
                y();
            }
        } else {
            this.f183c = true;
            b5.sendMessageDelayed(b5.obtainMessage(1, d5), ViewConfiguration.getDoubleTapTimeout());
        }
        return true;
    }

    public void h() {
    }

    public void i() {
    }

    public void j(String str, Bundle bundle) {
    }

    public void k(String str, Bundle bundle) {
    }

    public void l(Uri uri, Bundle bundle) {
    }

    public void m() {
    }

    public void n(String str, Bundle bundle) {
    }

    public void o(String str, Bundle bundle) {
    }

    public void p(Uri uri, Bundle bundle) {
    }

    public void q(Q q5) {
    }

    public void r() {
    }

    public void s(long j5) {
    }

    public void t(float f5) {
    }

    public void u(s0 s0Var) {
    }

    public void v(s0 s0Var) {
    }

    public void w(int i5) {
    }

    public void x(int i5) {
    }

    public void y() {
    }

    public void z() {
    }
}
