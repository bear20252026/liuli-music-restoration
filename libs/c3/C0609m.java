package c3;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: c3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0609m extends AbstractC0607k implements List {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ a0 f8893s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0609m(a0 a0Var, Object obj, List list, AbstractC0607k abstractC0607k) {
        super(a0Var, obj, list, abstractC0607k);
        this.f8893s = a0Var;
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        c();
        boolean isEmpty = this.f8877o.isEmpty();
        ((List) this.f8877o).add(i5, obj);
        this.f8893s.f8838r++;
        if (isEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f8877o).addAll(i5, collection);
        if (addAll) {
            this.f8893s.f8838r += this.f8877o.size() - size;
            if (size == 0) {
                a();
            }
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        c();
        return ((List) this.f8877o).get(i5);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        c();
        return ((List) this.f8877o).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        c();
        return ((List) this.f8877o).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        c();
        return new C0608l(this);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        c();
        Object remove = ((List) this.f8877o).remove(i5);
        a0 a0Var = this.f8893s;
        a0Var.f8838r--;
        d();
        return remove;
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        c();
        return ((List) this.f8877o).set(i5, obj);
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        c();
        List subList = ((List) this.f8877o).subList(i5, i6);
        AbstractC0607k abstractC0607k = this.f8878p;
        if (abstractC0607k == null) {
            abstractC0607k = this;
        }
        a0 a0Var = this.f8893s;
        a0Var.getClass();
        boolean z4 = subList instanceof RandomAccess;
        Object obj = this.f8876n;
        return z4 ? new C0609m(a0Var, obj, subList, abstractC0607k) : new C0609m(a0Var, obj, subList, abstractC0607k);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        c();
        return new C0608l(this, i5);
    }
}
