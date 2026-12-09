package y0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class r implements List, D3.a {

    /* renamed from: q, reason: collision with root package name */
    public int f17198q;

    /* renamed from: n, reason: collision with root package name */
    public Object[] f17195n = new Object[16];

    /* renamed from: o, reason: collision with root package name */
    public long[] f17196o = new long[16];

    /* renamed from: p, reason: collision with root package name */
    public int f17197p = -1;

    /* renamed from: r, reason: collision with root package name */
    public boolean f17199r = true;

    public final long a() {
        long a5 = AbstractC1753f.a(Float.POSITIVE_INFINITY, false);
        int i5 = this.f17197p + 1;
        int V4 = AbstractC1307o.V(this);
        if (i5 <= V4) {
            while (true) {
                long j5 = this.f17196o[i5];
                if (AbstractC1753f.h(j5, a5) < 0) {
                    a5 = j5;
                }
                if (Float.intBitsToFloat((int) (a5 >> 32)) < 0.0f && ((int) (4294967295L & a5)) != 0) {
                    return a5;
                }
                if (i5 == V4) {
                    break;
                }
                i5++;
            }
        }
        return a5;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i5, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f17197p = -1;
        e();
        this.f17199r = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof Z.n) && indexOf((Z.n) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((Z.n) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d(Z.n nVar, float f5, boolean z4, B3.a aVar) {
        int i5 = this.f17197p;
        int i6 = i5 + 1;
        this.f17197p = i6;
        Object[] objArr = this.f17195n;
        if (i6 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] copyOf = Arrays.copyOf(objArr, length);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f17195n = copyOf;
            long[] copyOf2 = Arrays.copyOf(this.f17196o, length);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            this.f17196o = copyOf2;
        }
        Object[] objArr2 = this.f17195n;
        int i7 = this.f17197p;
        objArr2[i7] = nVar;
        this.f17196o[i7] = AbstractC1753f.a(f5, z4);
        e();
        aVar.a();
        this.f17197p = i5;
    }

    public final void e() {
        int i5 = this.f17197p + 1;
        int V4 = AbstractC1307o.V(this);
        if (i5 <= V4) {
            while (true) {
                this.f17195n[i5] = null;
                if (i5 == V4) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        this.f17198q = this.f17197p + 1;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Object obj = this.f17195n[i5];
        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (Z.n) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Z.n)) {
            return -1;
        }
        Z.n nVar = (Z.n) obj;
        int V4 = AbstractC1307o.V(this);
        if (V4 < 0) {
            return -1;
        }
        int i5 = 0;
        while (!C3.l.a(this.f17195n[i5], nVar)) {
            if (i5 == V4) {
                return -1;
            }
            i5++;
        }
        return i5;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f17198q == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new X.y(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Z.n)) {
            return -1;
        }
        Z.n nVar = (Z.n) obj;
        for (int V4 = AbstractC1307o.V(this); -1 < V4; V4--) {
            if (C3.l.a(this.f17195n[V4], nVar)) {
                return V4;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new X.y(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f17198q;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        return new C1764q(this, i5, i6);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        return new X.y(this, i5, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return C3.k.b(this, objArr);
    }
}
