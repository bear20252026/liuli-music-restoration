package o3;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class n implements g, Serializable {

    /* renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f13148p = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "o");

    /* renamed from: n, reason: collision with root package name */
    public volatile B3.a f13149n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Object f13150o;

    @Override // o3.g
    public final Object getValue() {
        Object obj = this.f13150o;
        w wVar = w.f13163a;
        if (obj != wVar) {
            return obj;
        }
        B3.a aVar = this.f13149n;
        if (aVar != null) {
            Object a5 = aVar.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13148p;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, wVar, a5)) {
                if (atomicReferenceFieldUpdater.get(this) != wVar) {
                }
            }
            this.f13149n = null;
            return a5;
        }
        return this.f13150o;
    }

    public final String toString() {
        return this.f13150o != w.f13163a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
