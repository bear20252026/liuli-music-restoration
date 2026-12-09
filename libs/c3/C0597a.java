package c3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0597a implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public final Iterator f8832n;

    /* renamed from: o, reason: collision with root package name */
    public Object f8833o = null;

    /* renamed from: p, reason: collision with root package name */
    public Collection f8834p = null;

    /* renamed from: q, reason: collision with root package name */
    public Iterator f8835q = EnumC0588Q.f8820n;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ a0 f8836r;

    public C0597a(a0 a0Var) {
        this.f8836r = a0Var;
        this.f8832n = a0Var.f8837q.entrySet().iterator();
    }

    public final Object a(Object obj, Object obj2) {
        return obj2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8832n.hasNext() || this.f8835q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f8835q.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f8832n.next();
            this.f8833o = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f8834p = collection;
            this.f8835q = collection.iterator();
        }
        return this.f8835q.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f8835q.remove();
        Collection collection = this.f8834p;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f8832n.remove();
        }
        a0 a0Var = this.f8836r;
        a0Var.f8838r--;
    }
}
