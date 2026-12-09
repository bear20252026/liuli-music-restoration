package D1;

import u1.C1527n;

/* renamed from: D1.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0138x implements x1.l, x1.k {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1748n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ M f1749o;

    public /* synthetic */ C0138x(M m2, int i5) {
        this.f1748n = i5;
        this.f1749o = m2;
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f1748n) {
            case 2:
                v4.P(this.f1749o.f1357L);
                return;
            default:
                v4.R(this.f1749o.f1355J);
                return;
        }
    }

    @Override // x1.l
    public void k(Object obj, C1527n c1527n) {
        this.f1749o.getClass();
        ((u1.V) obj).Q(new u1.U(c1527n));
    }
}
