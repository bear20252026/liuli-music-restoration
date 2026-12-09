package q3;

import C3.l;
import java.util.Iterator;
import java.util.NoSuchElementException;
import n1.AbstractC1145c;

/* renamed from: q3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1363c extends AbstractC1145c implements Iterator, D3.a {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f13978r;

    public C1363c(C1365e c1365e, int i5) {
        this.f13978r = i5;
        l.f(c1365e, "map");
        this.f12717q = c1365e;
        this.f12715o = -1;
        this.f12716p = c1365e.f13989u;
        d();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f13978r) {
            case 0:
                b();
                int i5 = this.f12714n;
                C1365e c1365e = (C1365e) this.f12717q;
                if (i5 >= c1365e.f13987s) {
                    throw new NoSuchElementException();
                }
                this.f12714n = i5 + 1;
                this.f12715o = i5;
                C1364d c1364d = new C1364d(c1365e, i5);
                d();
                return c1364d;
            case 1:
                b();
                int i6 = this.f12714n;
                C1365e c1365e2 = (C1365e) this.f12717q;
                if (i6 >= c1365e2.f13987s) {
                    throw new NoSuchElementException();
                }
                this.f12714n = i6 + 1;
                this.f12715o = i6;
                Object obj = c1365e2.f13982n[i6];
                d();
                return obj;
            default:
                b();
                int i7 = this.f12714n;
                C1365e c1365e3 = (C1365e) this.f12717q;
                if (i7 >= c1365e3.f13987s) {
                    throw new NoSuchElementException();
                }
                this.f12714n = i7 + 1;
                this.f12715o = i7;
                Object[] objArr = c1365e3.f13983o;
                l.c(objArr);
                Object obj2 = objArr[this.f12715o];
                d();
                return obj2;
        }
    }
}
