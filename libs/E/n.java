package E;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import N3.Y;
import N3.m0;
import java.util.concurrent.atomic.AtomicReference;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class n extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f1824n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o f1825o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1825o = oVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        n nVar = new n(this.f1825o, interfaceC1488d);
        nVar.f1824n = obj;
        return nVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        boolean z4;
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f1824n;
        o oVar = this.f1825o;
        Y y2 = (Y) oVar.f1826a.getAndSet(null);
        AtomicReference atomicReference = oVar.f1826a;
        m0 s5 = AbstractC0419y.s(interfaceC0417w, null, null, new m(y2, oVar, null), 3);
        while (true) {
            if (atomicReference.compareAndSet(null, s5)) {
                z4 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z4 = false;
                break;
            }
        }
        return Boolean.valueOf(z4);
    }
}
