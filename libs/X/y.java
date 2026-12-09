package X;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import q3.C1361a;
import q3.C1362b;

/* loaded from: classes.dex */
public final class y implements ListIterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7798n;

    /* renamed from: o, reason: collision with root package name */
    public int f7799o;

    /* renamed from: p, reason: collision with root package name */
    public int f7800p;

    /* renamed from: q, reason: collision with root package name */
    public int f7801q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f7802r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(y0.r rVar, int i5, int i6) {
        this(rVar, (i6 & 1) != 0 ? 0 : i5, 0, rVar.f17198q);
        this.f7798n = 3;
    }

    public void a() {
        if (C1362b.e(((C1361a) this.f7802r).f13973r) != this.f7801q) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f7798n) {
            case 0:
                d();
                int i5 = this.f7799o + 1;
                s sVar = (s) this.f7802r;
                sVar.add(i5, obj);
                this.f7800p = -1;
                this.f7799o++;
                this.f7801q = sVar.h();
                return;
            case 1:
                a();
                int i6 = this.f7799o;
                this.f7799o = i6 + 1;
                C1361a c1361a = (C1361a) this.f7802r;
                c1361a.add(i6, obj);
                this.f7800p = -1;
                this.f7801q = C1361a.e(c1361a);
                return;
            case 2:
                b();
                int i7 = this.f7799o;
                this.f7799o = i7 + 1;
                C1362b c1362b = (C1362b) this.f7802r;
                c1362b.add(i7, obj);
                this.f7800p = -1;
                this.f7801q = C1362b.e(c1362b);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public void b() {
        if (C1362b.e((C1362b) this.f7802r) != this.f7801q) {
            throw new ConcurrentModificationException();
        }
    }

    public void d() {
        if (((s) this.f7802r).h() != this.f7801q) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7798n) {
            case 0:
                return this.f7799o < ((s) this.f7802r).size() - 1;
            case 1:
                return this.f7799o < ((C1361a) this.f7802r).f13971p;
            case 2:
                return this.f7799o < ((C1362b) this.f7802r).f13976o;
            default:
                return this.f7799o < this.f7801q;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f7798n) {
            case 0:
                return this.f7799o >= 0;
            case 1:
                return this.f7799o > 0;
            case 2:
                return this.f7799o > 0;
            default:
                return this.f7799o > this.f7800p;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f7798n) {
            case 0:
                d();
                int i5 = this.f7799o + 1;
                this.f7800p = i5;
                s sVar = (s) this.f7802r;
                t.a(i5, sVar.size());
                Object obj = sVar.get(i5);
                this.f7799o = i5;
                return obj;
            case 1:
                a();
                int i6 = this.f7799o;
                C1361a c1361a = (C1361a) this.f7802r;
                if (i6 >= c1361a.f13971p) {
                    throw new NoSuchElementException();
                }
                this.f7799o = i6 + 1;
                this.f7800p = i6;
                return c1361a.f13969n[c1361a.f13970o + i6];
            case 2:
                b();
                int i7 = this.f7799o;
                C1362b c1362b = (C1362b) this.f7802r;
                if (i7 >= c1362b.f13976o) {
                    throw new NoSuchElementException();
                }
                this.f7799o = i7 + 1;
                this.f7800p = i7;
                return c1362b.f13975n[i7];
            default:
                Object[] objArr = ((y0.r) this.f7802r).f17195n;
                int i8 = this.f7799o;
                this.f7799o = i8 + 1;
                Object obj2 = objArr[i8];
                C3.l.d(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (Z.n) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f7798n) {
            case 0:
                return this.f7799o + 1;
            case 1:
                return this.f7799o;
            case 2:
                return this.f7799o;
            default:
                return this.f7799o - this.f7800p;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f7798n) {
            case 0:
                d();
                int i5 = this.f7799o;
                s sVar = (s) this.f7802r;
                t.a(i5, sVar.size());
                int i6 = this.f7799o;
                this.f7800p = i6;
                this.f7799o--;
                return sVar.get(i6);
            case 1:
                a();
                int i7 = this.f7799o;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f7799o = i8;
                this.f7800p = i8;
                C1361a c1361a = (C1361a) this.f7802r;
                return c1361a.f13969n[c1361a.f13970o + i8];
            case 2:
                b();
                int i9 = this.f7799o;
                if (i9 <= 0) {
                    throw new NoSuchElementException();
                }
                int i10 = i9 - 1;
                this.f7799o = i10;
                this.f7800p = i10;
                return ((C1362b) this.f7802r).f13975n[i10];
            default:
                Object[] objArr = ((y0.r) this.f7802r).f17195n;
                int i11 = this.f7799o - 1;
                this.f7799o = i11;
                Object obj = objArr[i11];
                C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (Z.n) obj;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f7798n) {
            case 0:
                return this.f7799o;
            case 1:
                return this.f7799o - 1;
            case 2:
                return this.f7799o - 1;
            default:
                return (this.f7799o - this.f7800p) - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f7798n) {
            case 0:
                d();
                int i5 = this.f7799o;
                s sVar = (s) this.f7802r;
                sVar.remove(i5);
                this.f7799o--;
                this.f7800p = -1;
                this.f7801q = sVar.h();
                return;
            case 1:
                a();
                int i6 = this.f7800p;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                C1361a c1361a = (C1361a) this.f7802r;
                c1361a.d(i6);
                this.f7799o = this.f7800p;
                this.f7800p = -1;
                this.f7801q = C1361a.e(c1361a);
                return;
            case 2:
                b();
                int i7 = this.f7800p;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                C1362b c1362b = (C1362b) this.f7802r;
                c1362b.d(i7);
                this.f7799o = this.f7800p;
                this.f7800p = -1;
                this.f7801q = C1362b.e(c1362b);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f7798n) {
            case 0:
                d();
                int i5 = this.f7800p;
                if (i5 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
                }
                s sVar = (s) this.f7802r;
                sVar.set(i5, obj);
                this.f7801q = sVar.h();
                return;
            case 1:
                a();
                int i6 = this.f7800p;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((C1361a) this.f7802r).set(i6, obj);
                return;
            case 2:
                b();
                int i7 = this.f7800p;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((C1362b) this.f7802r).set(i7, obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public y(y0.r rVar, int i5, int i6, int i7) {
        this.f7798n = 3;
        this.f7802r = rVar;
        this.f7799o = i5;
        this.f7800p = i6;
        this.f7801q = i7;
    }

    public y(C1362b c1362b, int i5) {
        this.f7798n = 2;
        C3.l.f(c1362b, "list");
        this.f7802r = c1362b;
        this.f7799o = i5;
        this.f7800p = -1;
        this.f7801q = C1362b.e(c1362b);
    }

    public y(s sVar, int i5) {
        this.f7798n = 0;
        this.f7802r = sVar;
        this.f7799o = i5 - 1;
        this.f7800p = -1;
        this.f7801q = sVar.h();
    }

    public y(C1361a c1361a, int i5) {
        this.f7798n = 1;
        C3.l.f(c1361a, "list");
        this.f7802r = c1361a;
        this.f7799o = i5;
        this.f7800p = -1;
        this.f7801q = C1361a.e(c1361a);
    }
}
