package S;

/* loaded from: classes.dex */
public final class q extends o {

    /* renamed from: q, reason: collision with root package name */
    public final h f7057q;

    public q(h hVar) {
        this.f7057q = hVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i5 = this.f7055p;
        this.f7055p = i5 + 2;
        Object[] objArr = this.f7053n;
        return new b(this.f7057q, objArr[i5], objArr[i5 + 1]);
    }
}
