package R;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: p, reason: collision with root package name */
    public final Object[] f6909p;

    /* renamed from: q, reason: collision with root package name */
    public final k f6910q;

    public h(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        super(i5, i6);
        this.f6909p = objArr2;
        int i8 = (i6 - 1) & (-32);
        this.f6910q = new k(objArr, i5 > i8 ? i8 : i5, i8, i7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        k kVar = this.f6910q;
        if (kVar.hasNext()) {
            this.f6890n++;
            return kVar.next();
        }
        int i5 = this.f6890n;
        this.f6890n = i5 + 1;
        return this.f6909p[i5 - kVar.f6891o];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f6890n;
        k kVar = this.f6910q;
        int i6 = kVar.f6891o;
        if (i5 <= i6) {
            this.f6890n = i5 - 1;
            return kVar.previous();
        }
        int i7 = i5 - 1;
        this.f6890n = i7;
        return this.f6909p[i7 - i6];
    }
}
