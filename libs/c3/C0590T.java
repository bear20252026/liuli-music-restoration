package c3;

import java.util.AbstractList;
import java.util.ListIterator;

/* renamed from: c3.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0590T extends t0 implements ListIterator {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f8824o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractList f8825p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0590T(AbstractList abstractList, ListIterator listIterator, int i5) {
        super(listIterator);
        this.f8824o = i5;
        this.f8825p = abstractList;
    }

    @Override // c3.t0
    public final Object a(Object obj) {
        switch (this.f8824o) {
            case 0:
                return ((C0591U) this.f8825p).f8827o.apply(obj);
            default:
                return ((C0592V) this.f8825p).f8829o.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f8913n).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f8913n).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f8913n).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f8913n).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
