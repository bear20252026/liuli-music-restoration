package R;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: p, reason: collision with root package name */
    public final g f6911p;

    /* renamed from: q, reason: collision with root package name */
    public int f6912q;

    /* renamed from: r, reason: collision with root package name */
    public k f6913r;

    /* renamed from: s, reason: collision with root package name */
    public int f6914s;

    public i(g gVar, int i5) {
        super(i5, gVar.a());
        this.f6911p = gVar;
        this.f6912q = gVar.h();
        this.f6914s = -1;
        b();
    }

    public final void a() {
        if (this.f6912q != this.f6911p.h()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // R.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i5 = this.f6890n;
        g gVar = this.f6911p;
        gVar.add(i5, obj);
        this.f6890n++;
        this.f6891o = gVar.a();
        this.f6912q = gVar.h();
        this.f6914s = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        g gVar = this.f6911p;
        Object[] objArr = gVar.f6906s;
        if (objArr == null) {
            this.f6913r = null;
            return;
        }
        int i5 = (gVar.f6908u - 1) & (-32);
        int i6 = this.f6890n;
        if (i6 > i5) {
            i6 = i5;
        }
        int i7 = (gVar.f6904q / 5) + 1;
        k kVar = this.f6913r;
        if (kVar == null) {
            this.f6913r = new k(objArr, i6, i5, i7);
            return;
        }
        kVar.f6890n = i6;
        kVar.f6891o = i5;
        kVar.f6917p = i7;
        if (kVar.f6918q.length < i7) {
            kVar.f6918q = new Object[i7];
        }
        kVar.f6918q[0] = objArr;
        ?? r6 = i6 == i5 ? 1 : 0;
        kVar.f6919r = r6;
        kVar.b(i6 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f6890n;
        this.f6914s = i5;
        k kVar = this.f6913r;
        g gVar = this.f6911p;
        if (kVar == null) {
            Object[] objArr = gVar.f6907t;
            this.f6890n = i5 + 1;
            return objArr[i5];
        }
        if (kVar.hasNext()) {
            this.f6890n++;
            return kVar.next();
        }
        Object[] objArr2 = gVar.f6907t;
        int i6 = this.f6890n;
        this.f6890n = i6 + 1;
        return objArr2[i6 - kVar.f6891o];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f6890n;
        this.f6914s = i5 - 1;
        k kVar = this.f6913r;
        g gVar = this.f6911p;
        if (kVar == null) {
            Object[] objArr = gVar.f6907t;
            int i6 = i5 - 1;
            this.f6890n = i6;
            return objArr[i6];
        }
        int i7 = kVar.f6891o;
        if (i5 <= i7) {
            this.f6890n = i5 - 1;
            return kVar.previous();
        }
        Object[] objArr2 = gVar.f6907t;
        int i8 = i5 - 1;
        this.f6890n = i8;
        return objArr2[i8 - i7];
    }

    @Override // R.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i5 = this.f6914s;
        if (i5 == -1) {
            throw new IllegalStateException();
        }
        g gVar = this.f6911p;
        gVar.d(i5);
        int i6 = this.f6914s;
        if (i6 < this.f6890n) {
            this.f6890n = i6;
        }
        this.f6891o = gVar.a();
        this.f6912q = gVar.h();
        this.f6914s = -1;
        b();
    }

    @Override // R.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i5 = this.f6914s;
        if (i5 == -1) {
            throw new IllegalStateException();
        }
        g gVar = this.f6911p;
        gVar.set(i5, obj);
        this.f6912q = gVar.h();
        b();
    }
}
