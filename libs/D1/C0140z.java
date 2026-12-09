package D1;

import z2.r1;

/* renamed from: D1.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0140z implements x1.k, x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1756n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1757o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f1758p;

    public /* synthetic */ C0140z(int i5, int i6, int i7) {
        this.f1756n = i7;
        this.f1757o = i5;
        this.f1758p = i6;
    }

    @Override // x1.e
    public void b(Object obj) {
        r1 r1Var = (r1) obj;
        switch (this.f1756n) {
            case 2:
                r1Var.d0(this.f1757o, this.f1758p);
                return;
            default:
                r1Var.j0(this.f1757o, this.f1758p);
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f1756n) {
            case 0:
                v4.K(this.f1757o, this.f1758p);
                return;
            default:
                v4.K(this.f1757o, this.f1758p);
                return;
        }
    }
}
