package E1;

import u1.P;
import u1.V;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements x1.k {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1916n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ P f1917o;

    public /* synthetic */ c(int i5, P p4) {
        this.f1916n = i5;
        this.f1917o = p4;
    }

    @Override // x1.k
    public final void invoke(Object obj) {
        switch (this.f1916n) {
            case 0:
                ((j) obj).f1960n = this.f1917o;
                return;
            case 1:
                ((V) obj).k(this.f1917o);
                return;
            case 2:
                ((V) obj).x(this.f1917o);
                return;
            case 3:
                ((V) obj).k(this.f1917o);
                return;
            default:
                ((V) obj).x(this.f1917o);
                return;
        }
    }

    public /* synthetic */ c(a aVar, P p4) {
        this.f1916n = 0;
        this.f1917o = p4;
    }
}
