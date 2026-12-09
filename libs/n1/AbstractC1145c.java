package n1;

import d.F;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import q3.C1365e;

/* renamed from: n1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1145c {

    /* renamed from: n, reason: collision with root package name */
    public int f12714n;

    /* renamed from: o, reason: collision with root package name */
    public int f12715o;

    /* renamed from: p, reason: collision with root package name */
    public int f12716p;

    /* renamed from: q, reason: collision with root package name */
    public Object f12717q;

    public AbstractC1145c() {
        if (F.f9068o == null) {
            F.f9068o = new F(14);
        }
    }

    public int a(int i5) {
        if (i5 < this.f12716p) {
            return ((ByteBuffer) this.f12717q).getShort(this.f12715o + i5);
        }
        return 0;
    }

    public void b() {
        if (((C1365e) this.f12717q).f13989u != this.f12716p) {
            throw new ConcurrentModificationException();
        }
    }

    public void d() {
        while (true) {
            int i5 = this.f12714n;
            C1365e c1365e = (C1365e) this.f12717q;
            if (i5 >= c1365e.f13987s || c1365e.f13984p[i5] >= 0) {
                return;
            } else {
                this.f12714n = i5 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f12714n < ((C1365e) this.f12717q).f13987s;
    }

    public void remove() {
        b();
        if (this.f12715o == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        C1365e c1365e = (C1365e) this.f12717q;
        c1365e.b();
        c1365e.m(this.f12715o);
        this.f12715o = -1;
        this.f12716p = c1365e.f13989u;
    }
}
