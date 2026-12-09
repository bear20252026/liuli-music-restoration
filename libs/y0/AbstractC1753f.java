package y0;

import N.AbstractC0371p0;
import N.C0346d;
import N.C0379u;
import android.view.View;
import w0.C1646p;
import z0.C1842s;

/* renamed from: y0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1753f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17154a = 0;

    public static final long a(float f5, boolean z4) {
        return ((z4 ? 1L : 0L) & 4294967295L) | (Float.floatToIntBits(f5) << 32);
    }

    public static final void b(P.d dVar, Z.n nVar) {
        P.d v4 = t(nVar).v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            int i6 = i5 - 1;
            Object[] objArr = v4.f6365n;
            do {
                dVar.b((Z.n) ((D) objArr[i6]).I.f5733f);
                i6--;
            } while (i6 >= 0);
        }
    }

    public static final int c(M m2, C1646p c1646p) {
        M x02 = m2.x0();
        if (x02 == null) {
            e3.d.Y("Child of " + m2 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (m2.G0().m().containsKey(c1646p)) {
            Integer num = (Integer) m2.G0().m().get(c1646p);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int v0 = x02.v0(c1646p);
        if (v0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        x02.f17060t = true;
        m2.f17061u = true;
        m2.K0();
        x02.f17060t = false;
        m2.f17061u = false;
        return v0 + ((int) (c1646p instanceof C1646p ? x02.I0() & 4294967295L : x02.I0() >> 32));
    }

    public static final boolean d(C1750c c1750c) {
        m0 m0Var = (m0) t(c1750c).I.f5732e;
        C3.l.d(m0Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return m0Var.f17181A;
    }

    public static final Z.n e(InterfaceC1759l interfaceC1759l, int i5) {
        Z.n nVar = ((Z.n) interfaceC1759l).f7933n.f7938s;
        if (nVar == null || (nVar.f7936q & i5) == 0) {
            return null;
        }
        while (nVar != null) {
            int i6 = nVar.f7935p;
            if ((i6 & 2) != 0) {
                return null;
            }
            if ((i6 & i5) != 0) {
                return nVar;
            }
            nVar = nVar.f7938s;
        }
        return null;
    }

    public static final Z.n f(P.d dVar) {
        if (dVar == null || dVar.k()) {
            return null;
        }
        return (Z.n) dVar.n(dVar.f6367p - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC1769w g(Z.n nVar) {
        if ((nVar.f7935p & 2) != 0) {
            if (nVar instanceof InterfaceC1769w) {
                return (InterfaceC1769w) nVar;
            }
            if (nVar instanceof AbstractC1760m) {
                Z.n nVar2 = ((AbstractC1760m) nVar).f17180B;
                while (nVar2 != 0) {
                    if (nVar2 instanceof InterfaceC1769w) {
                        return (InterfaceC1769w) nVar2;
                    }
                    nVar2 = (!(nVar2 instanceof AbstractC1760m) || (nVar2.f7935p & 2) == 0) ? nVar2.f7938s : ((AbstractC1760m) nVar2).f17180B;
                }
            }
        }
        return null;
    }

    public static final int h(long j5, long j6) {
        boolean z4 = ((int) (j5 & 4294967295L)) != 0;
        return z4 != (((int) (4294967295L & j6)) != 0) ? z4 ? -1 : 1 : (int) Math.signum(Float.intBitsToFloat((int) (j5 >> 32)) - Float.intBitsToFloat((int) (j6 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(InterfaceC1758k interfaceC1758k, AbstractC0371p0 abstractC0371p0) {
        if (!((Z.n) interfaceC1758k).f7933n.f7945z) {
            e3.d.Y("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        V.d dVar = (V.d) t(interfaceC1758k).f16954G;
        dVar.getClass();
        return C0346d.S(dVar, abstractC0371p0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final o0 j(InterfaceC1759l interfaceC1759l, Object obj) {
        C0379u c0379u;
        Z.n nVar = ((Z.n) interfaceC1759l).f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar2 = nVar.f7937r;
        D t4 = t(interfaceC1759l);
        while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f7935p & 262144) != 0) {
                        AbstractC1760m abstractC1760m = nVar2;
                        ?? r42 = 0;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof o0) {
                                o0 o0Var = (o0) abstractC1760m;
                                if (obj.equals(o0Var.v())) {
                                    return o0Var;
                                }
                            } else if ((abstractC1760m.f7935p & 262144) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar3 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r42 = r42;
                                while (nVar3 != null) {
                                    if ((nVar3.f7935p & 262144) != 0) {
                                        i5++;
                                        r42 = r42;
                                        if (i5 == 1) {
                                            abstractC1760m = nVar3;
                                        } else {
                                            if (r42 == 0) {
                                                r42 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r42.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r42.b(nVar3);
                                        }
                                    }
                                    nVar3 = nVar3.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r42 = r42;
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1760m = f(r42);
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [y0.l, y0.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final o0 k(o0 o0Var) {
        C0379u c0379u;
        Z.n nVar = ((Z.n) o0Var).f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar2 = nVar.f7937r;
        D t4 = t(o0Var);
        while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f7935p & 262144) != 0) {
                        AbstractC1760m abstractC1760m = nVar2;
                        ?? r5 = 0;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof o0) {
                                o0 o0Var2 = (o0) abstractC1760m;
                                if (C3.l.a(o0Var.v(), o0Var2.v()) && Z.a.a(o0Var, o0Var2)) {
                                    return o0Var2;
                                }
                            } else if ((abstractC1760m.f7935p & 262144) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar3 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r5 = r5;
                                while (nVar3 != null) {
                                    if ((nVar3.f7935p & 262144) != 0) {
                                        i5++;
                                        r5 = r5;
                                        if (i5 == 1) {
                                            abstractC1760m = nVar3;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r5.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r5.b(nVar3);
                                        }
                                    }
                                    nVar3 = nVar3.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r5 = r5;
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1760m = f(r5);
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
        return null;
    }

    public static final int l(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(InterfaceC1762o interfaceC1762o) {
        if (((Z.n) interfaceC1762o).f7933n.f7945z) {
            r(interfaceC1762o, 1).d1();
        }
    }

    public static final void n(InterfaceC1769w interfaceC1769w) {
        t(interfaceC1769w).A();
    }

    public static final void o(l0 l0Var) {
        t(l0Var).B();
    }

    public static final boolean p(D d5) {
        if (d5.f16967p != null) {
            D s5 = d5.s();
            if ((s5 != null ? s5.f16967p : null) == null || d5.f16955J.f17038b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(Z.n nVar, B3.a aVar) {
        b0 b0Var = nVar.f7939t;
        if (b0Var == null) {
            b0Var = new b0((a0) nVar);
            nVar.f7939t = b0Var;
        }
        ((C1842s) u(nVar)).getSnapshotObserver().a(b0Var, C1752e.f17145t, aVar);
    }

    public static final Y r(InterfaceC1759l interfaceC1759l, int i5) {
        Y y2 = ((Z.n) interfaceC1759l).f7933n.f7940u;
        C3.l.c(y2);
        if (y2.X0() != interfaceC1759l || !Z.h(i5)) {
            return y2;
        }
        Y y4 = y2.f17111A;
        C3.l.c(y4);
        return y4;
    }

    public static final Y s(InterfaceC1759l interfaceC1759l) {
        if (!((Z.n) interfaceC1759l).f7933n.f7945z) {
            e3.d.Y("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        Y r5 = r(interfaceC1759l, 2);
        if (r5.X0().f7945z) {
            return r5;
        }
        e3.d.Y("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final D t(InterfaceC1759l interfaceC1759l) {
        Y y2 = ((Z.n) interfaceC1759l).f7933n.f7940u;
        if (y2 != null) {
            return y2.f17128y;
        }
        e3.d.Z("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final e0 u(InterfaceC1759l interfaceC1759l) {
        e0 e0Var = t(interfaceC1759l).f16973v;
        if (e0Var != null) {
            return e0Var;
        }
        e3.d.Z("This node does not have an owner.");
        throw null;
    }

    public static final View v(InterfaceC1759l interfaceC1759l) {
        if (((Z.n) interfaceC1759l).f7933n.f7945z) {
            return (View) G.a(t(interfaceC1759l));
        }
        e3.d.Y("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [y0.l, y0.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [B3.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void w(o0 o0Var, B3.c cVar) {
        C0379u c0379u;
        Z.n nVar = ((Z.n) o0Var).f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar2 = nVar.f7937r;
        D t4 = t(o0Var);
        while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f7935p & 262144) != 0) {
                        AbstractC1760m abstractC1760m = nVar2;
                        ?? r5 = 0;
                        while (abstractC1760m != 0) {
                            boolean z4 = true;
                            if (abstractC1760m instanceof o0) {
                                o0 o0Var2 = (o0) abstractC1760m;
                                if (C3.l.a(o0Var.v(), o0Var2.v()) && Z.a.a(o0Var, o0Var2)) {
                                    z4 = ((Boolean) cVar.invoke(o0Var2)).booleanValue();
                                }
                                if (!z4) {
                                    return;
                                }
                            } else {
                                if (((abstractC1760m.f7935p & 262144) != 0) && (abstractC1760m instanceof AbstractC1760m)) {
                                    Z.n nVar3 = abstractC1760m.f17180B;
                                    int i5 = 0;
                                    abstractC1760m = abstractC1760m;
                                    r5 = r5;
                                    while (nVar3 != null) {
                                        if ((nVar3.f7935p & 262144) != 0) {
                                            i5++;
                                            r5 = r5;
                                            if (i5 == 1) {
                                                abstractC1760m = nVar3;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new P.d(new Z.n[16]);
                                                }
                                                if (abstractC1760m != 0) {
                                                    r5.b(abstractC1760m);
                                                    abstractC1760m = 0;
                                                }
                                                r5.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f7938s;
                                        abstractC1760m = abstractC1760m;
                                        r5 = r5;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                            }
                            abstractC1760m = f(r5);
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [y0.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [B3.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void x(o0 o0Var, B3.c cVar) {
        Z.n nVar = ((Z.n) o0Var).f7933n;
        if (!nVar.f7945z) {
            e3.d.Y("visitSubtreeIf called on an unattached node");
            throw null;
        }
        P.d dVar = new P.d(new Z.n[16]);
        Z.n nVar2 = nVar.f7938s;
        if (nVar2 == null) {
            b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.l()) {
            Z.n nVar3 = (Z.n) dVar.n(dVar.f6367p - 1);
            if ((nVar3.f7936q & 262144) != 0) {
                for (Z.n nVar4 = nVar3; nVar4 != null; nVar4 = nVar4.f7938s) {
                    if ((nVar4.f7935p & 262144) != 0) {
                        ?? r8 = 0;
                        AbstractC1760m abstractC1760m = nVar4;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof o0) {
                                o0 o0Var2 = (o0) abstractC1760m;
                                n0 n0Var = (C3.l.a(o0Var.v(), o0Var2.v()) && Z.a.a(o0Var, o0Var2)) ? (n0) cVar.invoke(o0Var2) : n0.f17185n;
                                if (n0Var == n0.f17187p) {
                                    return;
                                }
                                if (n0Var == n0.f17186o) {
                                    break;
                                }
                            } else if ((abstractC1760m.f7935p & 262144) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar5 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r8 = r8;
                                while (nVar5 != null) {
                                    if ((nVar5.f7935p & 262144) != 0) {
                                        i5++;
                                        r8 = r8;
                                        if (i5 == 1) {
                                            abstractC1760m = nVar5;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r8.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r8.b(nVar5);
                                        }
                                    }
                                    nVar5 = nVar5.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r8 = r8;
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1760m = f(r8);
                        }
                    }
                }
            }
            b(dVar, nVar3);
        }
    }
}
