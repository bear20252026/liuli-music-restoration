package S3;

import N3.AbstractC0413s;
import N3.AbstractC0419y;
import N3.C0411p;
import N3.F;
import N3.P;
import N3.p0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.InterfaceC1543d;

/* loaded from: classes.dex */
public final class f extends F implements InterfaceC1543d, InterfaceC1488d {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7144u = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0413s f7145q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC1488d f7146r;

    /* renamed from: s, reason: collision with root package name */
    public Object f7147s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f7148t;

    public f(AbstractC0413s abstractC0413s, InterfaceC1488d interfaceC1488d) {
        super(-1);
        this.f7145q = abstractC0413s;
        this.f7146r = interfaceC1488d;
        this.f7147s = a.f7133b;
        this.f7148t = a.m(interfaceC1488d.getContext());
    }

    @Override // N3.F
    public final InterfaceC1488d d() {
        return this;
    }

    @Override // u3.InterfaceC1543d
    public final InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.f7146r;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return this.f7146r.getContext();
    }

    @Override // N3.F
    public final Object j() {
        Object obj = this.f7147s;
        this.f7147s = a.f7133b;
        return obj;
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        Throwable a5 = o3.m.a(obj);
        Object c0411p = a5 == null ? obj : new C0411p(a5, false);
        InterfaceC1488d interfaceC1488d = this.f7146r;
        InterfaceC1493i context = interfaceC1488d.getContext();
        AbstractC0413s abstractC0413s = this.f7145q;
        if (abstractC0413s.U(context)) {
            this.f7147s = c0411p;
            this.f6019p = 0;
            abstractC0413s.S(interfaceC1488d.getContext(), this);
            return;
        }
        P a6 = p0.a();
        if (a6.a0()) {
            this.f7147s = c0411p;
            this.f6019p = 0;
            a6.X(this);
            return;
        }
        a6.Z(true);
        try {
            InterfaceC1493i context2 = interfaceC1488d.getContext();
            Object n5 = a.n(context2, this.f7148t);
            try {
                interfaceC1488d.resumeWith(obj);
                do {
                } while (a6.c0());
            } finally {
                a.i(context2, n5);
            }
        } catch (Throwable th) {
            try {
                i(th);
            } finally {
                a6.W(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f7145q + ", " + AbstractC0419y.y(this.f7146r) + ']';
    }
}
