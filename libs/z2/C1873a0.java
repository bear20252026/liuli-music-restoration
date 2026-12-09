package z2;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import c3.AbstractC0582K;
import java.util.List;

/* renamed from: z2.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1873a0 implements IBinder.DeathRecipient {

    /* renamed from: a, reason: collision with root package name */
    public final A2.E f17974a = new A2.E(this);

    /* renamed from: b, reason: collision with root package name */
    public A2.F f17975b;

    /* renamed from: c, reason: collision with root package name */
    public A2.H f17976c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f17977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1879c0 f17978e;

    public C1873a0(C1879c0 c1879c0, Looper looper) {
        this.f17978e = c1879c0;
        this.f17977d = new Handler(looper, new x1.j(2, this));
    }

    public final void a(A2.K k5) {
        C1879c0 c1879c0 = this.f17978e;
        C1876b0 c1876b0 = c1879c0.f18022l;
        int i5 = c1876b0.f18003g;
        c1879c0.f18022l = new C1876b0(k5, c1876b0.f17998b, c1876b0.f17999c, c1876b0.f18000d, c1876b0.f18001e, c1876b0.f18002f, i5, c1876b0.f18004h);
        k();
    }

    public final void b(boolean z4) {
        C1925z c1925z = this.f17978e.f18012b;
        c1925z.getClass();
        x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
        new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z4);
        new v1("androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED", Bundle.EMPTY);
        c1925z.f18317d.getClass();
        InterfaceC1921x.e();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        i(8, null, null);
    }

    public final void c(Bundle bundle) {
        C1879c0 c1879c0 = this.f17978e;
        B0.b bVar = c1879c0.f18023m;
        c1879c0.f18023m = new B0.b((n1) bVar.f340a, (w1) bVar.f341b, (u1.T) bVar.f342c, (AbstractC0582K) bVar.f343d, bundle, null);
        C1925z c1925z = c1879c0.f18012b;
        c1925z.getClass();
        x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
        C1925z c1925z2 = c1879c0.f18012b;
        c1925z.f18317d.getClass();
    }

    public final void d(A2.S s5) {
        C1879c0 c1879c0 = this.f17978e;
        C1876b0 c1876b0 = c1879c0.f18022l;
        int i5 = c1876b0.f18003g;
        c1879c0.f18022l = new C1876b0(c1876b0.f17997a, c1876b0.f17998b, s5, c1876b0.f18000d, c1876b0.f18001e, c1876b0.f18002f, i5, c1876b0.f18004h);
        k();
    }

    public final void e(A2.r0 r0Var) {
        C1879c0 c1879c0 = this.f17978e;
        C1876b0 c1876b0 = c1879c0.f18022l;
        A2.r0 R02 = C1879c0.R0(r0Var);
        int i5 = c1876b0.f18003g;
        c1879c0.f18022l = new C1876b0(c1876b0.f17997a, R02, c1876b0.f17999c, c1876b0.f18000d, c1876b0.f18001e, c1876b0.f18002f, i5, c1876b0.f18004h);
        k();
    }

    public final void f(List list) {
        C1879c0 c1879c0 = this.f17978e;
        C1876b0 c1876b0 = c1879c0.f18022l;
        List Q02 = C1879c0.Q0(list);
        int i5 = c1876b0.f18003g;
        c1879c0.f18022l = new C1876b0(c1876b0.f17997a, c1876b0.f17998b, c1876b0.f17999c, Q02, c1876b0.f18001e, c1876b0.f18002f, i5, c1876b0.f18004h);
        k();
    }

    public final void g(CharSequence charSequence) {
        C1879c0 c1879c0 = this.f17978e;
        C1876b0 c1876b0 = c1879c0.f18022l;
        int i5 = c1876b0.f18003g;
        c1879c0.f18022l = new C1876b0(c1876b0.f17997a, c1876b0.f17998b, c1876b0.f17999c, c1876b0.f18000d, charSequence, c1876b0.f18002f, i5, c1876b0.f18004h);
        k();
    }

    public final void h(String str, Bundle bundle) {
        if (str == null) {
            return;
        }
        C1925z c1925z = this.f17978e.f18012b;
        c1925z.getClass();
        x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
        new v1(str, Bundle.EMPTY);
        c1925z.f18317d.getClass();
        InterfaceC1921x.e();
    }

    public final void i(int i5, Object obj, Bundle bundle) {
        A2.F f5 = this.f17975b;
        if (f5 != null) {
            Message obtainMessage = f5.obtainMessage(i5, obj);
            if (bundle != null) {
                obtainMessage.setData(bundle);
            }
            obtainMessage.sendToTarget();
        }
    }

    public final void j(Handler handler) {
        if (handler != null) {
            A2.F f5 = new A2.F(this, handler.getLooper());
            this.f17975b = f5;
            f5.f150b = true;
        } else {
            A2.F f6 = this.f17975b;
            if (f6 != null) {
                f6.f150b = false;
                f6.removeCallbacksAndMessages(null);
                this.f17975b = null;
            }
        }
    }

    public final void k() {
        Handler handler = this.f17977d;
        if (handler.hasMessages(1)) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, 500L);
    }
}
