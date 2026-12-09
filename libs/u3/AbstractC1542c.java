package u3;

import C3.l;
import N3.AbstractC0413s;
import N3.C0403h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.C1489e;
import s3.InterfaceC1488d;
import s3.InterfaceC1490f;
import s3.InterfaceC1491g;
import s3.InterfaceC1493i;

/* renamed from: u3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1542c extends AbstractC1540a {
    private final InterfaceC1493i _context;
    private transient InterfaceC1488d intercepted;

    public AbstractC1542c(InterfaceC1488d interfaceC1488d, InterfaceC1493i interfaceC1493i) {
        super(interfaceC1488d);
        this._context = interfaceC1493i;
    }

    @Override // s3.InterfaceC1488d
    public InterfaceC1493i getContext() {
        InterfaceC1493i interfaceC1493i = this._context;
        l.c(interfaceC1493i);
        return interfaceC1493i;
    }

    public final InterfaceC1488d intercepted() {
        InterfaceC1488d interfaceC1488d = this.intercepted;
        if (interfaceC1488d == null) {
            InterfaceC1490f interfaceC1490f = (InterfaceC1490f) getContext().i(C1489e.f14695n);
            interfaceC1488d = interfaceC1490f != null ? new S3.f((AbstractC0413s) interfaceC1490f, this) : this;
            this.intercepted = interfaceC1488d;
        }
        return interfaceC1488d;
    }

    @Override // u3.AbstractC1540a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1488d interfaceC1488d = this.intercepted;
        if (interfaceC1488d != null && interfaceC1488d != this) {
            InterfaceC1491g i5 = getContext().i(C1489e.f14695n);
            l.c(i5);
            S3.f fVar = (S3.f) interfaceC1488d;
            do {
                atomicReferenceFieldUpdater = S3.f.f7144u;
            } while (atomicReferenceFieldUpdater.get(fVar) == S3.a.f7134c);
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            C0403h c0403h = obj instanceof C0403h ? (C0403h) obj : null;
            if (c0403h != null) {
                c0403h.p();
            }
        }
        this.intercepted = C1541b.f15561n;
    }

    public AbstractC1542c(InterfaceC1488d interfaceC1488d) {
        this(interfaceC1488d, interfaceC1488d != null ? interfaceC1488d.getContext() : null);
    }
}
