package s3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o3.l;
import u3.InterfaceC1543d;

/* renamed from: s3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1495k implements InterfaceC1488d, InterfaceC1543d {

    /* renamed from: o, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f14698o = AtomicReferenceFieldUpdater.newUpdater(C1495k.class, Object.class, "result");

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1488d f14699n;
    private volatile Object result;

    public C1495k(Object obj, InterfaceC1488d interfaceC1488d) {
        this.f14699n = interfaceC1488d;
        this.result = obj;
    }

    public final Object a() {
        Object obj = this.result;
        t3.a aVar = t3.a.f14865o;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14698o;
            t3.a aVar2 = t3.a.f14864n;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return t3.a.f14864n;
        }
        if (obj == t3.a.f14866p) {
            return t3.a.f14864n;
        }
        if (obj instanceof l) {
            throw ((l) obj).f13147n;
        }
        return obj;
    }

    @Override // u3.InterfaceC1543d
    public final InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.f14699n;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return this.f14699n.getContext();
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            t3.a aVar = t3.a.f14865o;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14698o;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                        break;
                    }
                }
                return;
            }
            t3.a aVar2 = t3.a.f14864n;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f14698o;
            t3.a aVar3 = t3.a.f14866p;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                if (atomicReferenceFieldUpdater2.get(this) != aVar2) {
                    break;
                }
            }
            this.f14699n.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f14699n;
    }
}
