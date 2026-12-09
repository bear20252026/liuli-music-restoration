package q3;

import C3.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p3.AbstractC1300h;

/* renamed from: q3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1366f extends AbstractC1300h {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f13995n;

    /* renamed from: o, reason: collision with root package name */
    public final C1365e f13996o;

    public C1366f(C1365e c1365e, int i5) {
        this.f13995n = i5;
        switch (i5) {
            case 1:
                l.f(c1365e, "backing");
                this.f13996o = c1365e;
                return;
            default:
                l.f(c1365e, "backing");
                this.f13996o = c1365e;
                return;
        }
    }

    @Override // p3.AbstractC1300h
    public final int a() {
        switch (this.f13995n) {
            case 0:
                return this.f13996o.f13990v;
            default:
                return this.f13996o.f13990v;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f13995n) {
            case 0:
                l.f((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f13995n) {
            case 0:
                l.f(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                l.f(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f13995n) {
            case 0:
                this.f13996o.clear();
                return;
            default:
                this.f13996o.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f13995n) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                l.f(entry, "element");
                return this.f13996o.g(entry);
            default:
                return this.f13996o.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f13995n) {
            case 0:
                l.f(collection, "elements");
                return this.f13996o.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f13995n) {
            case 0:
                return this.f13996o.isEmpty();
            default:
                return this.f13996o.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f13995n) {
            case 0:
                C1365e c1365e = this.f13996o;
                c1365e.getClass();
                return new C1363c(c1365e, 0);
            default:
                C1365e c1365e2 = this.f13996o;
                c1365e2.getClass();
                return new C1363c(c1365e2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f13995n) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                l.f(entry, "element");
                C1365e c1365e = this.f13996o;
                c1365e.getClass();
                c1365e.b();
                int i5 = c1365e.i(entry.getKey());
                if (i5 < 0) {
                    return false;
                }
                Object[] objArr = c1365e.f13983o;
                l.c(objArr);
                if (!l.a(objArr[i5], entry.getValue())) {
                    return false;
                }
                c1365e.m(i5);
                return true;
            default:
                C1365e c1365e2 = this.f13996o;
                c1365e2.b();
                int i6 = c1365e2.i(obj);
                if (i6 < 0) {
                    return false;
                }
                c1365e2.m(i6);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f13995n) {
            case 0:
                l.f(collection, "elements");
                this.f13996o.b();
                return super.removeAll(collection);
            default:
                l.f(collection, "elements");
                this.f13996o.b();
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f13995n) {
            case 0:
                l.f(collection, "elements");
                this.f13996o.b();
                return super.retainAll(collection);
            default:
                l.f(collection, "elements");
                this.f13996o.b();
                return super.retainAll(collection);
        }
    }
}
