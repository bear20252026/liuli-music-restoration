package c3;

import b3.InterfaceC0546e;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: c3.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0592V extends AbstractSequentialList implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final List f8828n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0546e f8829o;

    public C0592V(InterfaceC0546e interfaceC0546e, List list) {
        list.getClass();
        this.f8828n = list;
        this.f8829o = interfaceC0546e;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        return new C0590T(this, this.f8828n.listIterator(i5), 1);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        this.f8828n.subList(i5, i6).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8828n.size();
    }
}
