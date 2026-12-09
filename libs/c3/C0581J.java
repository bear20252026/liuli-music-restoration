package c3;

import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: c3.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0581J extends AbstractC0582K {

    /* renamed from: p, reason: collision with root package name */
    public final transient int f8803p;

    /* renamed from: q, reason: collision with root package name */
    public final transient int f8804q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ AbstractC0582K f8805r;

    public C0581J(AbstractC0582K abstractC0582K, int i5, int i6) {
        this.f8805r = abstractC0582K;
        this.f8803p = i5;
        this.f8804q = i6;
    }

    @Override // c3.AbstractC0577F
    public final Object[] d() {
        return this.f8805r.d();
    }

    @Override // c3.AbstractC0577F
    public final int e() {
        return this.f8805r.f() + this.f8803p + this.f8804q;
    }

    @Override // c3.AbstractC0577F
    public final int f() {
        return this.f8805r.f() + this.f8803p;
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        m4.l.l(i5, this.f8804q);
        return this.f8805r.get(i5 + this.f8803p);
    }

    @Override // c3.AbstractC0582K, c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // c3.AbstractC0582K, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // c3.AbstractC0582K, java.util.List
    /* renamed from: s */
    public final AbstractC0582K subList(int i5, int i6) {
        m4.l.o(i5, i6, this.f8804q);
        int i7 = this.f8803p;
        return this.f8805r.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8804q;
    }

    @Override // c3.AbstractC0582K, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i5) {
        return listIterator(i5);
    }
}
