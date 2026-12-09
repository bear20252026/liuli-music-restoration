package R;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d extends a {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f6894p = 1;

    /* renamed from: q, reason: collision with root package name */
    public final Object f6895q;

    public d(Object[] objArr, int i5, int i6) {
        super(i5, i6);
        this.f6895q = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f6894p) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i5 = this.f6890n;
                this.f6890n = i5 + 1;
                return ((Object[]) this.f6895q)[i5];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f6890n++;
                return this.f6895q;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f6894p) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i5 = this.f6890n - 1;
                this.f6890n = i5;
                return ((Object[]) this.f6895q)[i5];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f6890n--;
                return this.f6895q;
        }
    }

    public d(int i5, Object obj) {
        super(i5, 1);
        this.f6895q = obj;
    }
}
