package N3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;

/* renamed from: N3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0405j extends b0 {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f6076r;

    /* renamed from: s, reason: collision with root package name */
    public final C0403h f6077s;

    public /* synthetic */ C0405j(C0403h c0403h, int i5) {
        this.f6076r = i5;
        this.f6077s = c0403h;
    }

    @Override // N3.b0
    public final boolean k() {
        switch (this.f6076r) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // N3.b0
    public final void l(Throwable th) {
        switch (this.f6076r) {
            case 0:
                f0 j5 = j();
                C0403h c0403h = this.f6077s;
                Throwable r5 = c0403h.r(j5);
                if (c0403h.y()) {
                    InterfaceC1488d interfaceC1488d = c0403h.f6072q;
                    C3.l.d(interfaceC1488d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
                    S3.f fVar = (S3.f) interfaceC1488d;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S3.f.f7144u;
                        Object obj = atomicReferenceFieldUpdater.get(fVar);
                        Q1.n nVar = S3.a.f7134c;
                        if (C3.l.a(obj, nVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, nVar, r5)) {
                                if (atomicReferenceFieldUpdater.get(fVar) != nVar) {
                                    break;
                                }
                            }
                            return;
                        } else {
                            if (obj instanceof Throwable) {
                                return;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                c0403h.m(r5);
                if (c0403h.y()) {
                    return;
                }
                c0403h.p();
                return;
            default:
                Object obj2 = f0.f6064n.get(j());
                boolean z4 = obj2 instanceof C0411p;
                C0403h c0403h2 = this.f6077s;
                if (z4) {
                    c0403h2.resumeWith(e3.d.J(((C0411p) obj2).f6086a));
                    return;
                } else {
                    c0403h2.resumeWith(AbstractC0419y.z(obj2));
                    return;
                }
        }
    }
}
