package x1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class f implements Iterable {

    /* renamed from: n, reason: collision with root package name */
    public final Object f16671n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f16672o = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public Set f16673p = Collections.emptySet();

    /* renamed from: q, reason: collision with root package name */
    public List f16674q = Collections.emptyList();

    public final int a(Object obj) {
        int intValue;
        synchronized (this.f16671n) {
            try {
                intValue = this.f16672o.containsKey(obj) ? ((Integer) this.f16672o.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.f16671n) {
            it = this.f16674q.iterator();
        }
        return it;
    }
}
