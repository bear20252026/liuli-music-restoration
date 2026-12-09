package S3;

import N3.AbstractC0396a;
import N3.AbstractC0419y;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.InterfaceC1543d;

/* loaded from: classes.dex */
public class q extends AbstractC0396a implements InterfaceC1543d {

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1488d f7174q;

    public q(InterfaceC1488d interfaceC1488d, InterfaceC1493i interfaceC1493i) {
        super(interfaceC1493i, true);
        this.f7174q = interfaceC1488d;
    }

    @Override // N3.f0
    public final boolean U() {
        return true;
    }

    @Override // u3.InterfaceC1543d
    public final InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.f7174q;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    @Override // N3.f0
    public void s(Object obj) {
        a.j(AbstractC0419y.u(obj), e4.l.F(this.f7174q));
    }

    @Override // N3.f0
    public void t(Object obj) {
        this.f7174q.resumeWith(AbstractC0419y.u(obj));
    }
}
