package J3;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements k {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f3386a;

    public a(k kVar) {
        this.f3386a = new AtomicReference(kVar);
    }

    @Override // J3.k
    public final Iterator iterator() {
        k kVar = (k) this.f3386a.getAndSet(null);
        if (kVar != null) {
            return kVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
