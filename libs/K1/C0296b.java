package K1;

import u1.C1529p;
import u1.C1530q;

/* renamed from: K1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0296b implements X {

    /* renamed from: n, reason: collision with root package name */
    public final X f4496n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4497o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0297c f4498p;

    public C0296b(C0297c c0297c, X x4) {
        this.f4498p = c0297c;
        this.f4496n = x4;
    }

    @Override // K1.X
    public final void D() {
        this.f4496n.D();
    }

    @Override // K1.X
    public final int E(long j5) {
        if (this.f4498p.k()) {
            return -3;
        }
        return this.f4496n.E(j5);
    }

    @Override // K1.X
    public final int G(E.v vVar, C1.g gVar, int i5) {
        C0297c c0297c = this.f4498p;
        if (c0297c.k()) {
            return -3;
        }
        if (this.f4497o) {
            gVar.f1129o = 4;
            return -4;
        }
        long l5 = c0297c.l();
        int G4 = this.f4496n.G(vVar, gVar, i5);
        if (G4 != -5) {
            long j5 = c0297c.f4507s;
            if (j5 == Long.MIN_VALUE || ((G4 != -4 || gVar.f1144t < j5) && !(G4 == -3 && l5 == Long.MIN_VALUE && !gVar.f1143s))) {
                return G4;
            }
            gVar.e();
            gVar.f1129o = 4;
            this.f4497o = true;
            return -4;
        }
        C1530q c1530q = (C1530q) vVar.f1835p;
        c1530q.getClass();
        int i6 = c1530q.f15460F;
        int i7 = c1530q.f15459E;
        if (i7 != 0 || i6 != 0) {
            if (c0297c.f4506r != 0) {
                i7 = 0;
            }
            if (c0297c.f4507s != Long.MIN_VALUE) {
                i6 = 0;
            }
            C1529p a5 = c1530q.a();
            a5.f15389D = i7;
            a5.f15390E = i6;
            vVar.f1835p = a5.a();
        }
        return -5;
    }

    @Override // K1.X
    public final boolean u() {
        return !this.f4498p.k() && this.f4496n.u();
    }
}
