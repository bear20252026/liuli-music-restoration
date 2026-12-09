package R3;

import N3.AbstractC0419y;
import N3.C0412q;
import Q3.InterfaceC0445f;
import k3.C0932v;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1542c;
import u3.InterfaceC1543d;

/* loaded from: classes.dex */
public final class y extends AbstractC1542c implements InterfaceC0445f {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0445f f7013n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC1493i f7014o;

    /* renamed from: p, reason: collision with root package name */
    public final int f7015p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1493i f7016q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC1488d f7017r;

    public y(InterfaceC0445f interfaceC0445f, InterfaceC1493i interfaceC1493i) {
        super(w.f7011n, C1494j.f14697n);
        this.f7013n = interfaceC0445f;
        this.f7014o = interfaceC1493i;
        this.f7015p = ((Number) interfaceC1493i.f(0, new C0412q(4))).intValue();
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        try {
            Object j5 = j(interfaceC1488d, obj);
            return j5 == t3.a.f14864n ? j5 : o3.z.f13166a;
        } catch (Throwable th) {
            this.f7016q = new t(th, interfaceC1488d.getContext());
            throw th;
        }
    }

    @Override // u3.AbstractC1540a, u3.InterfaceC1543d
    public final InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.f7017r;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    @Override // u3.AbstractC1542c, s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        InterfaceC1493i interfaceC1493i = this.f7016q;
        return interfaceC1493i == null ? C1494j.f14697n : interfaceC1493i;
    }

    @Override // u3.AbstractC1540a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Throwable a5 = o3.m.a(obj);
        if (a5 != null) {
            this.f7016q = new t(a5, getContext());
        }
        InterfaceC1488d interfaceC1488d = this.f7017r;
        if (interfaceC1488d != null) {
            interfaceC1488d.resumeWith(obj);
        }
        return t3.a.f14864n;
    }

    public final Object j(InterfaceC1488d interfaceC1488d, Object obj) {
        InterfaceC1493i context = interfaceC1488d.getContext();
        AbstractC0419y.h(context);
        InterfaceC1493i interfaceC1493i = this.f7016q;
        if (interfaceC1493i != context) {
            if (interfaceC1493i instanceof t) {
                throw new IllegalStateException(K3.p.V("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((t) interfaceC1493i).f7010o + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.f(0, new C0932v(2, this))).intValue() != this.f7015p) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f7014o + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f7016q = context;
        }
        this.f7017r = interfaceC1488d;
        B3.f fVar = A.f6946a;
        InterfaceC0445f interfaceC0445f = this.f7013n;
        C3.l.d(interfaceC0445f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object c5 = fVar.c(interfaceC0445f, obj, this);
        if (!C3.l.a(c5, t3.a.f14864n)) {
            this.f7017r = null;
        }
        return c5;
    }
}
