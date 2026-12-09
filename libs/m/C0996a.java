package m;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0996a implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public int f11551n;

    /* renamed from: o, reason: collision with root package name */
    public int f11552o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11553p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11554q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11555r;

    public C0996a(int i5) {
        this.f11551n = i5;
    }

    public final Object a(int i5) {
        switch (this.f11554q) {
            case 0:
                return ((C1000e) this.f11555r).g(i5);
            case 1:
                return ((C1000e) this.f11555r).j(i5);
            default:
                return ((C1001f) this.f11555r).f11566o[i5];
        }
    }

    public final void b(int i5) {
        switch (this.f11554q) {
            case 0:
                ((C1000e) this.f11555r).h(i5);
                return;
            case 1:
                ((C1000e) this.f11555r).h(i5);
                return;
            default:
                ((C1001f) this.f11555r).a(i5);
                return;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11552o < this.f11551n;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a5 = a(this.f11552o);
        this.f11552o++;
        this.f11553p = true;
        return a5;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11553p) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i5 = this.f11552o - 1;
        this.f11552o = i5;
        b(i5);
        this.f11551n--;
        this.f11553p = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0996a(C1001f c1001f) {
        this(c1001f.f11567p);
        this.f11554q = 2;
        this.f11555r = c1001f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0996a(C1000e c1000e, int i5) {
        this(c1000e.f11544p);
        this.f11554q = i5;
        switch (i5) {
            case 1:
                this.f11555r = c1000e;
                this(c1000e.f11544p);
                return;
            default:
                this.f11555r = c1000e;
                return;
        }
    }
}
