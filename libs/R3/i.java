package R3;

import L.C0328i;
import N3.AbstractC0419y;
import N3.C0412q;
import Q3.InterfaceC0444e;
import Q3.InterfaceC0445f;
import s3.C1489e;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public abstract class i extends g {

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC0444e f6974q;

    public i(InterfaceC0444e interfaceC0444e, InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        super(interfaceC1493i, i5, aVar);
        this.f6974q = interfaceC0444e;
    }

    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        Object f5;
        o3.z zVar = o3.z.f13166a;
        if (this.f6969o == -3) {
            InterfaceC1493i context = interfaceC1488d.getContext();
            Boolean bool = Boolean.FALSE;
            C0412q c0412q = new C0412q(0);
            InterfaceC1493i interfaceC1493i = this.f6968n;
            InterfaceC1493i g5 = !((Boolean) interfaceC1493i.f(bool, c0412q)).booleanValue() ? context.g(interfaceC1493i) : AbstractC0419y.i(context, interfaceC1493i, false);
            if (C3.l.a(g5, context)) {
                f5 = j(interfaceC0445f, interfaceC1488d);
                if (f5 != t3.a.f14864n) {
                    return zVar;
                }
            } else {
                C1489e c1489e = C1489e.f14695n;
                if (C3.l.a(g5.i(c1489e), context.i(c1489e))) {
                    InterfaceC1493i context2 = interfaceC1488d.getContext();
                    if (!(interfaceC0445f instanceof B) && !(interfaceC0445f instanceof x)) {
                        interfaceC0445f = new C0328i(interfaceC0445f, context2);
                    }
                    f5 = AbstractC0463c.a(g5, interfaceC0445f, S3.a.m(g5), new h(this, null), interfaceC1488d);
                    if (f5 != t3.a.f14864n) {
                        return zVar;
                    }
                }
            }
            return f5;
        }
        f5 = AbstractC0419y.f(new C0465e(interfaceC0445f, this, null), interfaceC1488d);
        t3.a aVar = t3.a.f14864n;
        if (f5 != aVar) {
            f5 = zVar;
        }
        if (f5 != aVar) {
            return zVar;
        }
        return f5;
    }

    @Override // R3.g
    public final Object e(P3.t tVar, InterfaceC1488d interfaceC1488d) {
        Object j5 = j(new B(tVar), interfaceC1488d);
        return j5 == t3.a.f14864n ? j5 : o3.z.f13166a;
    }

    public abstract Object j(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d);

    @Override // R3.g
    public final String toString() {
        return this.f6974q + " -> " + super.toString();
    }
}
