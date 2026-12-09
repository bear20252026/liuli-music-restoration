package y0;

import N.C0379u;
import x0.C1732g;
import x0.InterfaceC1731f;

/* renamed from: y0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1751d implements InterfaceC1731f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17139n;

    public /* synthetic */ C1751d(int i5) {
        this.f17139n = i5;
    }

    public void a(D d5, long j5, r rVar, boolean z4, boolean z5) {
        switch (this.f17139n) {
            case 1:
                d5.w(j5, rVar, z4, z5);
                return;
            default:
                C0379u c0379u = d5.I;
                Y y2 = (Y) c0379u.f5731d;
                g0.O o5 = Y.f17106T;
                ((Y) c0379u.f5731d).b1(Y.f17110X, y2.U0(j5, true), rVar, true, z5);
                return;
        }
    }

    public int b() {
        switch (this.f17139n) {
            case 1:
                return 16;
            default:
                return 8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public boolean c(Z.n nVar) {
        switch (this.f17139n) {
            case 1:
                ?? r12 = 0;
                while (true) {
                    int i5 = 0;
                    if (nVar == 0) {
                        return false;
                    }
                    if (nVar instanceof j0) {
                        if (((j0) nVar).x0()) {
                            return true;
                        }
                    } else if ((nVar.f7935p & 16) != 0 && (nVar instanceof AbstractC1760m)) {
                        Z.n nVar2 = nVar.f17180B;
                        r12 = r12;
                        nVar = nVar;
                        while (nVar2 != null) {
                            if ((nVar2.f7935p & 16) != 0) {
                                i5++;
                                r12 = r12;
                                if (i5 == 1) {
                                    nVar = nVar2;
                                } else {
                                    if (r12 == 0) {
                                        r12 = new P.d(new Z.n[16]);
                                    }
                                    if (nVar != 0) {
                                        r12.b(nVar);
                                        nVar = 0;
                                    }
                                    r12.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f7938s;
                            r12 = r12;
                            nVar = nVar;
                        }
                        if (i5 == 1) {
                        }
                    }
                    nVar = AbstractC1753f.f(r12);
                }
                break;
            default:
                return false;
        }
    }

    public boolean d(D d5) {
        switch (this.f17139n) {
            case 1:
                return true;
            default:
                F0.i o5 = d5.o();
                boolean z4 = false;
                if (o5 != null && o5.f2155p) {
                    z4 = true;
                }
                return !z4;
        }
    }

    @Override // x0.InterfaceC1731f
    public Object i(C1732g c1732g) {
        return c1732g.f16661a.a();
    }
}
