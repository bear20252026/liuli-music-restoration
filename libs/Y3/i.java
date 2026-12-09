package Y3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class i implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7893n;

    /* renamed from: o, reason: collision with root package name */
    public int f7894o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f7895p;

    public i(g gVar, int i5) {
        this.f7893n = i5;
        switch (i5) {
            case 1:
                this.f7895p = gVar;
                this.f7894o = gVar.e();
                return;
            default:
                this.f7895p = gVar;
                this.f7894o = gVar.e();
                return;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7893n) {
            case 0:
                return this.f7894o > 0;
            default:
                return this.f7894o > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7893n) {
            case 0:
                g gVar = this.f7895p;
                int e5 = gVar.e();
                int i5 = this.f7894o;
                this.f7894o = i5 - 1;
                return gVar.k(e5 - i5);
            default:
                g gVar2 = this.f7895p;
                int e6 = gVar2.e();
                int i6 = this.f7894o;
                this.f7894o = i6 - 1;
                return gVar2.f(e6 - i6);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7893n) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
