package X0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class d extends J2.a {

    /* renamed from: j, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7813j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7814k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7815l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7816m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7817n;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f7813j = atomicReferenceFieldUpdater;
        this.f7814k = atomicReferenceFieldUpdater2;
        this.f7815l = atomicReferenceFieldUpdater3;
        this.f7816m = atomicReferenceFieldUpdater4;
        this.f7817n = atomicReferenceFieldUpdater5;
    }

    @Override // J2.a
    public final boolean F(g gVar, c cVar, c cVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7816m;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, cVar, cVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == cVar);
        return false;
    }

    @Override // J2.a
    public final boolean G(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7817n;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // J2.a
    public final boolean H(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7815l;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }

    @Override // J2.a
    public final void q0(f fVar, f fVar2) {
        this.f7814k.lazySet(fVar, fVar2);
    }

    @Override // J2.a
    public final void r0(f fVar, Thread thread) {
        this.f7813j.lazySet(fVar, thread);
    }
}
