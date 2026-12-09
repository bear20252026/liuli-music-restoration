package g3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: g3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0757e extends e3.g {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f9752a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f9753b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f9754c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f9755d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f9756e;

    public C0757e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f9752a = atomicReferenceFieldUpdater;
        this.f9753b = atomicReferenceFieldUpdater2;
        this.f9754c = atomicReferenceFieldUpdater3;
        this.f9755d = atomicReferenceFieldUpdater4;
        this.f9756e = atomicReferenceFieldUpdater5;
    }

    @Override // e3.g
    public final C0756d A(n nVar) {
        return (C0756d) this.f9755d.getAndSet(nVar, C0756d.f9748d);
    }

    @Override // e3.g
    public final m B(n nVar) {
        return (m) this.f9754c.getAndSet(nVar, m.f9765c);
    }

    @Override // e3.g
    public final void G(m mVar, m mVar2) {
        this.f9753b.lazySet(mVar, mVar2);
    }

    @Override // e3.g
    public final void H(m mVar, Thread thread) {
        this.f9752a.lazySet(mVar, thread);
    }

    @Override // e3.g
    public final boolean q(n nVar, C0756d c0756d, C0756d c0756d2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f9755d;
            if (atomicReferenceFieldUpdater.compareAndSet(nVar, c0756d, c0756d2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(nVar) == c0756d);
        return false;
    }

    @Override // e3.g
    public final boolean r(n nVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f9756e;
            if (atomicReferenceFieldUpdater.compareAndSet(nVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(nVar) == obj);
        return false;
    }

    @Override // e3.g
    public final boolean s(n nVar, m mVar, m mVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f9754c;
            if (atomicReferenceFieldUpdater.compareAndSet(nVar, mVar, mVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(nVar) == mVar);
        return false;
    }
}
