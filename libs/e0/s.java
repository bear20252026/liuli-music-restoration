package e0;

import B2.C0042f;
import C.C0074g;
import N.C0379u;
import m.x;
import x0.InterfaceC1729d;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.D;
import y0.InterfaceC1758k;
import y0.Y;
import y0.a0;
import y0.e0;
import y0.m0;
import z0.C1842s;

/* loaded from: classes.dex */
public final class s extends Z.n implements InterfaceC1758k, a0, InterfaceC1729d {

    /* renamed from: A, reason: collision with root package name */
    public boolean f9238A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f9239B;

    /* renamed from: C, reason: collision with root package name */
    public r f9240C;

    public static final boolean R0(s sVar) {
        Z.n nVar = sVar.f7933n;
        if (!nVar.f7945z) {
            e3.d.Y("visitSubtreeIf called on an unattached node");
            throw null;
        }
        P.d dVar = new P.d(new Z.n[16]);
        Z.n nVar2 = nVar.f7938s;
        if (nVar2 == null) {
            AbstractC1753f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.l()) {
            Z.n nVar3 = (Z.n) dVar.n(dVar.f6367p - 1);
            if ((nVar3.f7936q & 1024) != 0) {
                for (Z.n nVar4 = nVar3; nVar4 != null; nVar4 = nVar4.f7938s) {
                    if ((nVar4.f7935p & 1024) != 0) {
                        P.d dVar2 = null;
                        Z.n nVar5 = nVar4;
                        while (nVar5 != null) {
                            if (nVar5 instanceof s) {
                                s sVar2 = (s) nVar5;
                                if (sVar2.f9240C != null) {
                                    int ordinal = sVar2.Q0().ordinal();
                                    if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                        return true;
                                    }
                                    if (ordinal == 3) {
                                        return false;
                                    }
                                    throw new RuntimeException();
                                }
                            } else if ((nVar5.f7935p & 1024) != 0 && (nVar5 instanceof AbstractC1760m)) {
                                int i5 = 0;
                                for (Z.n nVar6 = ((AbstractC1760m) nVar5).f17180B; nVar6 != null; nVar6 = nVar6.f7938s) {
                                    if ((nVar6.f7935p & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nVar5 = nVar6;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new P.d(new Z.n[16]);
                                            }
                                            if (nVar5 != null) {
                                                dVar2.b(nVar5);
                                                nVar5 = null;
                                            }
                                            dVar2.b(nVar6);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            nVar5 = AbstractC1753f.f(dVar2);
                        }
                    }
                }
            }
            AbstractC1753f.b(dVar, nVar3);
        }
        return false;
    }

    public static final boolean S0(s sVar) {
        C0379u c0379u;
        Z.n nVar = sVar.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar2 = nVar.f7937r;
        D t4 = AbstractC1753f.t(sVar);
        while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f7935p & 1024) != 0) {
                        Z.n nVar3 = nVar2;
                        P.d dVar = null;
                        while (nVar3 != null) {
                            if (nVar3 instanceof s) {
                                s sVar2 = (s) nVar3;
                                if (sVar2.f9240C != null) {
                                    int ordinal = sVar2.Q0().ordinal();
                                    if (ordinal == 0) {
                                        return false;
                                    }
                                    if (ordinal == 1) {
                                        return true;
                                    }
                                    if (ordinal == 2 || ordinal == 3) {
                                        return false;
                                    }
                                    throw new RuntimeException();
                                }
                            } else if ((nVar3.f7935p & 1024) != 0 && (nVar3 instanceof AbstractC1760m)) {
                                int i5 = 0;
                                for (Z.n nVar4 = ((AbstractC1760m) nVar3).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nVar3 = nVar4;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new P.d(new Z.n[16]);
                                            }
                                            if (nVar3 != null) {
                                                dVar.b(nVar3);
                                                nVar3 = null;
                                            }
                                            dVar.b(nVar4);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            nVar3 = AbstractC1753f.f(dVar);
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
        return false;
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        if (r0 != 2) goto L19;
     */
    @Override // Z.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0() {
        /*
            r4 = this;
            e0.r r0 = r4.Q0()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 == r1) goto L11
            r2 = 2
            if (r0 == r2) goto L2e
            goto L43
        L11:
            B2.f r0 = e0.AbstractC0661d.F(r4)
            boolean r2 = r0.f581o     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L1f
            B2.C0042f.a(r0)     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r1 = move-exception
            goto L2a
        L1f:
            r0.f581o = r1     // Catch: java.lang.Throwable -> L1d
            e0.r r1 = e0.r.f9236p     // Catch: java.lang.Throwable -> L1d
            r4.U0(r1)     // Catch: java.lang.Throwable -> L1d
            B2.C0042f.b(r0)
            goto L43
        L2a:
            B2.C0042f.b(r0)
            throw r1
        L2e:
            y0.e0 r0 = y0.AbstractC1753f.u(r4)
            z0.s r0 = (z0.C1842s) r0
            e0.g r0 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r2 = 0
            r3 = 8
            r0.b(r3, r1, r2)
            e0.AbstractC0661d.q(r4)
        L43:
            r0 = 0
            r4.f9240C = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.s.I0():void");
    }

    @Override // y0.a0
    public final void M() {
        r Q02 = Q0();
        T0();
        if (Q02 != Q0()) {
            AbstractC0661d.A(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [e0.k, e0.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v9, types: [e0.m] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [P.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [P.d] */
    public final C0668k P0() {
        C0379u c0379u;
        ?? obj = new Object();
        obj.f9217a = true;
        o oVar = o.f9230b;
        obj.f9218b = oVar;
        obj.f9219c = oVar;
        obj.f9220d = oVar;
        obj.f9221e = oVar;
        obj.f9222f = oVar;
        obj.f9223g = oVar;
        obj.f9224h = oVar;
        obj.f9225i = oVar;
        obj.f9226j = C0665h.f9210q;
        obj.f9227k = C0665h.f9211r;
        Z.n nVar = this.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        D t4 = AbstractC1753f.t(this);
        Z.n nVar2 = nVar;
        loop0: while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 3072) != 0) {
                while (nVar2 != null) {
                    int i5 = nVar2.f7935p;
                    if ((i5 & 3072) != 0) {
                        if (nVar2 != nVar && (i5 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i5 & 2048) != 0) {
                            AbstractC1760m abstractC1760m = nVar2;
                            ?? r7 = 0;
                            while (abstractC1760m != 0) {
                                if (abstractC1760m instanceof m) {
                                    ((m) abstractC1760m).b0(obj);
                                } else if ((abstractC1760m.f7935p & 2048) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                    Z.n nVar3 = abstractC1760m.f17180B;
                                    int i6 = 0;
                                    abstractC1760m = abstractC1760m;
                                    r7 = r7;
                                    while (nVar3 != null) {
                                        if ((nVar3.f7935p & 2048) != 0) {
                                            i6++;
                                            r7 = r7;
                                            if (i6 == 1) {
                                                abstractC1760m = nVar3;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new P.d(new Z.n[16]);
                                                }
                                                if (abstractC1760m != 0) {
                                                    r7.b(abstractC1760m);
                                                    abstractC1760m = 0;
                                                }
                                                r7.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f7938s;
                                        abstractC1760m = abstractC1760m;
                                        r7 = r7;
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                abstractC1760m = AbstractC1753f.f(r7);
                            }
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
        return obj;
    }

    public final r Q0() {
        r rVar;
        D d5;
        e0 e0Var;
        InterfaceC0664g focusOwner;
        Y y2 = this.f7933n.f7940u;
        C0042f c0042f = (y2 == null || (d5 = y2.f17128y) == null || (e0Var = d5.f16973v) == null || (focusOwner = ((C1842s) e0Var).getFocusOwner()) == null) ? null : ((androidx.compose.ui.focus.b) focusOwner).f8453h;
        if (c0042f != null && (rVar = (r) ((x) c0042f.f582p).e(this)) != null) {
            return rVar;
        }
        r rVar2 = this.f9240C;
        return rVar2 == null ? r.f9236p : rVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [C3.w, java.lang.Object] */
    public final void T0() {
        r rVar = this.f9240C;
        if (rVar == null) {
            if (!(!(rVar != null))) {
                throw new IllegalStateException("Re-initializing focus target node.".toString());
            }
            C0042f F4 = AbstractC0661d.F(this);
            try {
                if (F4.f581o) {
                    C0042f.a(F4);
                }
                F4.f581o = true;
                U0((S0(this) && R0(this)) ? r.f9235o : r.f9236p);
                C0042f.b(F4);
            } catch (Throwable th) {
                C0042f.b(F4);
                throw th;
            }
        }
        int ordinal = Q0().ordinal();
        if (ordinal == 0 || ordinal == 2) {
            ?? obj = new Object();
            AbstractC1753f.q(this, new C0074g(obj, 7, this));
            Object obj2 = obj.f1301n;
            if (obj2 == null) {
                C3.l.j("focusProperties");
                throw null;
            }
            if (((InterfaceC0667j) obj2).a()) {
                return;
            }
            ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(this)).getFocusOwner()).b(8, true, true);
        }
    }

    public final void U0(r rVar) {
        ((x) AbstractC0661d.F(this).f582p).i(this, rVar);
    }
}
