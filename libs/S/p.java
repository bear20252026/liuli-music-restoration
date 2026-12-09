package S;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f7056q;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7056q) {
            case 0:
                int i5 = this.f7055p;
                this.f7055p = i5 + 2;
                Object[] objArr = this.f7053n;
                return new a(objArr[i5], objArr[i5 + 1]);
            case 1:
                int i6 = this.f7055p;
                this.f7055p = i6 + 2;
                return this.f7053n[i6];
            default:
                int i7 = this.f7055p;
                this.f7055p = i7 + 2;
                return this.f7053n[i7 + 1];
        }
    }
}
