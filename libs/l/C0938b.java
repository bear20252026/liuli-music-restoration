package l;

import java.util.Iterator;

/* renamed from: l.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0938b extends AbstractC0941e implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public C0939c f11000n;

    /* renamed from: o, reason: collision with root package name */
    public C0939c f11001o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f11002p;

    public C0938b(C0939c c0939c, C0939c c0939c2, int i5) {
        this.f11002p = i5;
        this.f11000n = c0939c2;
        this.f11001o = c0939c;
    }

    @Override // l.AbstractC0941e
    public final void a(C0939c c0939c) {
        C0939c c0939c2 = null;
        if (this.f11000n == c0939c && c0939c == this.f11001o) {
            this.f11001o = null;
            this.f11000n = null;
        }
        C0939c c0939c3 = this.f11000n;
        if (c0939c3 == c0939c) {
            this.f11000n = b(c0939c3);
        }
        C0939c c0939c4 = this.f11001o;
        if (c0939c4 == c0939c) {
            C0939c c0939c5 = this.f11000n;
            if (c0939c4 != c0939c5 && c0939c5 != null) {
                c0939c2 = c(c0939c4);
            }
            this.f11001o = c0939c2;
        }
    }

    public final C0939c b(C0939c c0939c) {
        switch (this.f11002p) {
            case 0:
                return c0939c.f11006q;
            default:
                return c0939c.f11005p;
        }
    }

    public final C0939c c(C0939c c0939c) {
        switch (this.f11002p) {
            case 0:
                return c0939c.f11005p;
            default:
                return c0939c.f11006q;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11001o != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0939c c0939c = this.f11001o;
        C0939c c0939c2 = this.f11000n;
        this.f11001o = (c0939c == c0939c2 || c0939c2 == null) ? null : c(c0939c);
        return c0939c;
    }
}
