package m;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: m.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0998c implements Iterator, Map.Entry {

    /* renamed from: n, reason: collision with root package name */
    public int f11557n;

    /* renamed from: o, reason: collision with root package name */
    public int f11558o = -1;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11559p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1000e f11560q;

    public C0998c(C1000e c1000e) {
        this.f11560q = c1000e;
        this.f11557n = c1000e.f11544p - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f11559p) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i5 = this.f11558o;
        C1000e c1000e = this.f11560q;
        return C3.l.a(key, c1000e.g(i5)) && C3.l.a(entry.getValue(), c1000e.j(this.f11558o));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f11559p) {
            return this.f11560q.g(this.f11558o);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f11559p) {
            return this.f11560q.j(this.f11558o);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11558o < this.f11557n;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f11559p) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i5 = this.f11558o;
        C1000e c1000e = this.f11560q;
        Object g5 = c1000e.g(i5);
        Object j5 = c1000e.j(this.f11558o);
        return (g5 == null ? 0 : g5.hashCode()) ^ (j5 != null ? j5.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f11558o++;
        this.f11559p = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11559p) {
            throw new IllegalStateException();
        }
        this.f11560q.h(this.f11558o);
        this.f11558o--;
        this.f11557n--;
        this.f11559p = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f11559p) {
            return this.f11560q.i(this.f11558o, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
