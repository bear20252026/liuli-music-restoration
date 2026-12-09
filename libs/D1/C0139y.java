package D1;

import z2.r1;

/* renamed from: D1.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0139y implements x1.k, x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1754n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f1755o;

    public /* synthetic */ C0139y() {
        this.f1754n = 1;
        this.f1755o = 0.33333334f;
    }

    @Override // x1.e
    public void b(Object obj) {
        r1 r1Var = (r1) obj;
        switch (this.f1754n) {
            case 3:
                r1Var.l(this.f1755o);
                return;
            default:
                r1Var.E0(this.f1755o);
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f1754n) {
            case 0:
                v4.v(this.f1755o);
                return;
            default:
                v4.v(this.f1755o);
                return;
        }
    }

    public /* synthetic */ C0139y(float f5, int i5) {
        this.f1754n = i5;
        this.f1755o = f5;
    }
}
