package D1;

import z2.r1;

/* renamed from: D1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0137w implements x1.k, x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1741n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f1742o;

    public /* synthetic */ C0137w(int i5, boolean z4) {
        this.f1741n = i5;
        this.f1742o = z4;
    }

    @Override // x1.e
    public void b(Object obj) {
        r1 r1Var = (r1) obj;
        switch (this.f1741n) {
            case 3:
                r1Var.p(this.f1742o);
                return;
            case 4:
                r1Var.e0(this.f1742o);
                return;
            default:
                r1Var.F(this.f1742o);
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f1741n) {
            case 0:
                v4.J(this.f1742o);
                return;
            case 1:
                v4.p(this.f1742o);
                return;
            default:
                v4.J(this.f1742o);
                return;
        }
    }
}
