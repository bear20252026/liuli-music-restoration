package N3;

import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class F extends U3.i {

    /* renamed from: p, reason: collision with root package name */
    public int f6019p;

    public F(int i5) {
        super(0L, false);
        this.f6019p = i5;
    }

    public void c(CancellationException cancellationException) {
    }

    public abstract InterfaceC1488d d();

    public Throwable f(Object obj) {
        C0411p c0411p = obj instanceof C0411p ? (C0411p) obj : null;
        if (c0411p != null) {
            return c0411p.f6086a;
        }
        return null;
    }

    public Object g(Object obj) {
        return obj;
    }

    public final void i(Throwable th) {
        AbstractC0419y.n(new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), d().getContext());
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC1488d d5 = d();
            C3.l.d(d5, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            S3.f fVar = (S3.f) d5;
            InterfaceC1488d interfaceC1488d = fVar.f7146r;
            Object obj = fVar.f7148t;
            InterfaceC1493i context = interfaceC1488d.getContext();
            Object n5 = S3.a.n(context, obj);
            Y y2 = null;
            v0 A4 = n5 != S3.a.f7135d ? AbstractC0419y.A(interfaceC1488d, context, n5) : null;
            try {
                InterfaceC1493i context2 = interfaceC1488d.getContext();
                Object j5 = j();
                Throwable f5 = f(j5);
                if (f5 == null && AbstractC0419y.r(this.f6019p)) {
                    y2 = (Y) context2.i(C0414t.f6098o);
                }
                if (y2 != null && !y2.b()) {
                    CancellationException C4 = y2.C();
                    c(C4);
                    interfaceC1488d.resumeWith(e3.d.J(C4));
                } else if (f5 != null) {
                    interfaceC1488d.resumeWith(e3.d.J(f5));
                } else {
                    interfaceC1488d.resumeWith(g(j5));
                }
                if (A4 == null || A4.l0()) {
                    S3.a.i(context, n5);
                }
            } catch (Throwable th) {
                if (A4 == null || A4.l0()) {
                    S3.a.i(context, n5);
                }
                throw th;
            }
        } catch (Throwable th2) {
            i(th2);
        }
    }
}
