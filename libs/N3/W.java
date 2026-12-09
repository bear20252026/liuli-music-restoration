package N3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class W extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6040n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f6041o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(L2.j jVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6041o = jVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        W w4 = new W((L2.j) this.f6041o, interfaceC1488d);
        w4.f6040n = obj;
        return w4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((W) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i5;
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC1493i o5 = ((InterfaceC0417w) this.f6040n).o();
        B3.a aVar2 = this.f6041o;
        try {
            q0 q0Var = new q0();
            q0Var.f6091s = AbstractC0419y.o(AbstractC0419y.l(o5), true, q0Var);
            try {
                do {
                    atomicIntegerFieldUpdater = q0.f6089t;
                    i5 = atomicIntegerFieldUpdater.get(q0Var);
                    if (i5 != 0) {
                        if (i5 != 2 && i5 != 3) {
                            q0.n(i5);
                            throw null;
                        }
                    }
                    return aVar2.a();
                } while (!atomicIntegerFieldUpdater.compareAndSet(q0Var, i5, 0));
                return aVar2.a();
            } finally {
                q0Var.m();
            }
        } catch (InterruptedException e5) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e5);
        }
    }
}
