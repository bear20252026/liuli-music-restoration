package c3;

import b3.InterfaceC0546e;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: c3.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0591U extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final List f8826n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0546e f8827o;

    public C0591U(InterfaceC0546e interfaceC0546e, List list) {
        list.getClass();
        this.f8826n = list;
        this.f8827o = interfaceC0546e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return this.f8827o.apply(this.f8826n.get(i5));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f8826n.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        return new C0590T(this, this.f8826n.listIterator(i5), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        return this.f8827o.apply(this.f8826n.remove(i5));
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        this.f8826n.subList(i5, i6).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8826n.size();
    }
}
