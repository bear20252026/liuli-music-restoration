package K1;

import java.io.IOException;
import u1.C1530q;

/* loaded from: classes.dex */
public final class L implements X {

    /* renamed from: n, reason: collision with root package name */
    public final int f4379n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ N f4380o;

    public L(N n5, int i5) {
        this.f4380o = n5;
        this.f4379n = i5;
    }

    @Override // K1.X
    public final void D() {
        N n5 = this.f4380o;
        W w4 = n5.f4391G[this.f4379n];
        G1.i iVar = w4.f4461h;
        if (iVar != null && iVar.e() == 1) {
            G1.h g5 = w4.f4461h.g();
            g5.getClass();
            throw g5;
        }
        int U4 = n5.f4413q.U(n5.f4399Q);
        N1.n nVar = n5.f4421y;
        IOException iOException = nVar.f5959c;
        if (iOException != null) {
            throw iOException;
        }
        N1.j jVar = nVar.f5958b;
        if (jVar != null) {
            if (U4 == Integer.MIN_VALUE) {
                U4 = jVar.f5946n;
            }
            IOException iOException2 = jVar.f5949q;
            if (iOException2 != null && jVar.f5950r > U4) {
                throw iOException2;
            }
        }
    }

    @Override // K1.X
    public final int E(long j5) {
        int i5;
        N n5 = this.f4380o;
        int i6 = this.f4379n;
        boolean z4 = false;
        if (n5.B()) {
            return 0;
        }
        n5.w(i6);
        W w4 = n5.f4391G[i6];
        boolean z5 = n5.f4408Z;
        synchronized (w4) {
            int i7 = w4.i(w4.f4472s);
            int i8 = w4.f4472s;
            int i9 = w4.f4469p;
            if ((i8 != i9) && j5 >= w4.f4467n[i7]) {
                if (j5 <= w4.f4475v || !z5) {
                    i5 = w4.g(i7, i9 - i8, j5, true);
                    if (i5 == -1) {
                        i5 = 0;
                    }
                } else {
                    i5 = i9 - i8;
                }
            }
            i5 = 0;
        }
        synchronized (w4) {
            if (i5 >= 0) {
                try {
                    if (w4.f4472s + i5 <= w4.f4469p) {
                        z4 = true;
                    }
                } finally {
                }
            }
            x1.c.d(z4);
            w4.f4472s += i5;
        }
        if (i5 == 0) {
            n5.x(i6);
        }
        return i5;
    }

    @Override // K1.X
    public final int G(E.v vVar, C1.g gVar, int i5) {
        int i6;
        N n5 = this.f4380o;
        int i7 = this.f4379n;
        if (n5.B()) {
            return -3;
        }
        n5.w(i7);
        W w4 = n5.f4391G[i7];
        boolean z4 = n5.f4408Z;
        w4.getClass();
        boolean z5 = (i5 & 2) != 0;
        H1.g gVar2 = w4.f4455b;
        synchronized (w4) {
            try {
                gVar.f1143s = false;
                int i8 = w4.f4472s;
                if (i8 != w4.f4469p) {
                    C1530q c1530q = ((U) w4.f4456c.k(w4.f4470q + i8)).f4450a;
                    if (!z5 && c1530q == w4.f4460g) {
                        int i9 = w4.i(w4.f4472s);
                        if (w4.k(i9)) {
                            gVar.f1129o = w4.f4466m[i9];
                            if (w4.f4472s == w4.f4469p - 1 && (z4 || w4.f4476w)) {
                                gVar.a(536870912);
                            }
                            gVar.f1144t = w4.f4467n[i9];
                            gVar2.f3002a = w4.f4465l[i9];
                            gVar2.f3003b = w4.f4464k[i9];
                            gVar2.f3004c = w4.f4468o[i9];
                            i6 = -4;
                        } else {
                            gVar.f1143s = true;
                            i6 = -3;
                        }
                    }
                    w4.l(c1530q, vVar);
                    i6 = -5;
                } else {
                    if (!z4 && !w4.f4476w) {
                        C1530q c1530q2 = w4.f4479z;
                        if (c1530q2 == null || (!z5 && c1530q2 == w4.f4460g)) {
                            i6 = -3;
                        }
                        w4.l(c1530q2, vVar);
                        i6 = -5;
                    }
                    gVar.f1129o = 4;
                    gVar.f1144t = Long.MIN_VALUE;
                    i6 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i6 == -4 && !gVar.c(4)) {
            boolean z6 = (i5 & 1) != 0;
            if ((i5 & 4) == 0) {
                if (z6) {
                    T t4 = w4.f4454a;
                    T.e(t4.f4447e, gVar, w4.f4455b, t4.f4445c);
                } else {
                    T t5 = w4.f4454a;
                    t5.f4447e = T.e(t5.f4447e, gVar, w4.f4455b, t5.f4445c);
                }
            }
            if (!z6) {
                w4.f4472s++;
            }
        }
        if (i6 == -3) {
            n5.x(i7);
        }
        return i6;
    }

    @Override // K1.X
    public final boolean u() {
        N n5 = this.f4380o;
        return !n5.B() && n5.f4391G[this.f4379n].j(n5.f4408Z);
    }
}
