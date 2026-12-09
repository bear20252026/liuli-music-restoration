package c3;

import java.util.List;
import java.util.ListIterator;

/* renamed from: c3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0608l extends C0599c implements ListIterator {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0609m f8885r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0608l(C0609m c0609m) {
        super(c0609m);
        this.f8885r = c0609m;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C0609m c0609m = this.f8885r;
        boolean isEmpty = c0609m.isEmpty();
        b().add(obj);
        c0609m.f8893s.f8838r++;
        if (isEmpty) {
            c0609m.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f8842o;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0608l(C0609m c0609m, int i5) {
        super(c0609m, ((List) c0609m.f8877o).listIterator(i5));
        this.f8885r = c0609m;
    }
}
