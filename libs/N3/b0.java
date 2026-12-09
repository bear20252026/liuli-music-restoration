package N3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class b0 extends S3.i implements H, U {

    /* renamed from: q, reason: collision with root package name */
    public f0 f6049q;

    @Override // N3.H
    public final void a() {
        f0 j5 = j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f0.f6064n;
            Object obj = atomicReferenceFieldUpdater.get(j5);
            if (obj instanceof b0) {
                if (obj != this) {
                    return;
                }
                J j6 = AbstractC0419y.f6120j;
                while (!atomicReferenceFieldUpdater.compareAndSet(j5, obj, j6)) {
                    if (atomicReferenceFieldUpdater.get(j5) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof U) || ((U) obj).d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = S3.i.f7157n;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof S3.o) {
                    S3.i iVar = ((S3.o) obj2).f7173a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                C3.l.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                S3.i iVar2 = (S3.i) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = S3.i.f7159p;
                S3.o oVar = (S3.o) atomicReferenceFieldUpdater3.get(iVar2);
                if (oVar == null) {
                    oVar = new S3.o(iVar2);
                    atomicReferenceFieldUpdater3.set(iVar2, oVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, oVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                iVar2.f();
                return;
            }
        }
    }

    @Override // N3.U
    public final boolean b() {
        return true;
    }

    @Override // N3.U
    public final h0 d() {
        return null;
    }

    public Y getParent() {
        return j();
    }

    public final f0 j() {
        f0 f0Var = this.f6049q;
        if (f0Var != null) {
            return f0Var;
        }
        C3.l.j("job");
        throw null;
    }

    public abstract boolean k();

    public abstract void l(Throwable th);

    @Override // S3.i
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0419y.k(this) + "[job@" + AbstractC0419y.k(j()) + ']';
    }
}
