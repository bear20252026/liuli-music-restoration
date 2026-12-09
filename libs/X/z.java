package X;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public final class z implements Map.Entry, D3.d {

    /* renamed from: n, reason: collision with root package name */
    public final Object f7803n;

    /* renamed from: o, reason: collision with root package name */
    public Object f7804o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ A f7805p;

    public z(A a5) {
        this.f7805p = a5;
        Map.Entry entry = a5.f7681q;
        C3.l.c(entry);
        this.f7803n = entry.getKey();
        Map.Entry entry2 = a5.f7681q;
        C3.l.c(entry2);
        this.f7804o = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7803n;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7804o;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        A a5 = this.f7805p;
        if (a5.f7678n.b().f7771d != a5.f7680p) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.f7804o;
        a5.f7678n.put(this.f7803n, obj);
        this.f7804o = obj;
        return obj2;
    }
}
