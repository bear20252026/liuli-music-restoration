package S;

import java.util.Iterator;
import java.util.Map;
import m0.AbstractC1018G;
import m0.C1016E;

/* loaded from: classes.dex */
public final class h implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7041n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Iterator f7042o;

    public h(e eVar) {
        o[] oVarArr = new o[8];
        for (int i5 = 0; i5 < 8; i5++) {
            oVarArr[i5] = new q(this);
        }
        this.f7042o = new f(eVar, oVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7041n) {
            case 0:
                return ((f) this.f7042o).f7028p;
            default:
                return this.f7042o.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7041n) {
            case 0:
                return (Map.Entry) ((f) this.f7042o).next();
            default:
                return (AbstractC1018G) this.f7042o.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7041n) {
            case 0:
                ((f) this.f7042o).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(C1016E c1016e) {
        this.f7042o = c1016e.f11675w.iterator();
    }
}
