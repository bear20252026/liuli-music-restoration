package y0;

import androidx.compose.ui.semantics.AppendedSemanticsElement;
import e0.AbstractC0661d;
import e0.C0662e;
import e0.InterfaceC0660c;
import m.AbstractC0988B;
import o.C1198l;
import u0.C1511a;
import v.C1552D;
import w0.InterfaceC1652v;
import x.C1702c;
import x0.InterfaceC1729d;
import x0.InterfaceC1730e;
import z0.C1842s;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final m.u f17130a;

    static {
        m.u uVar = AbstractC0988B.f11537a;
        f17130a = new m.u();
    }

    public static final void a(Z.n nVar) {
        if (nVar.f7945z) {
            b(nVar, -1, 1);
        } else {
            e3.d.Y("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(Z.n nVar, int i5, int i6) {
        if (!(nVar instanceof AbstractC1760m)) {
            c(nVar, i5 & nVar.f7935p, i6);
            return;
        }
        AbstractC1760m abstractC1760m = (AbstractC1760m) nVar;
        c(nVar, abstractC1760m.f17179A & i5, i6);
        int i7 = (~abstractC1760m.f17179A) & i5;
        for (Z.n nVar2 = abstractC1760m.f17180B; nVar2 != null; nVar2 = nVar2.f7938s) {
            b(nVar2, i7, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(Z.n nVar, int i5, int i6) {
        if (i6 != 0 || nVar.E0()) {
            if ((i5 & 2) != 0 && (nVar instanceof InterfaceC1769w)) {
                AbstractC1753f.n((InterfaceC1769w) nVar);
                if (i6 == 2) {
                    Y r5 = AbstractC1753f.r(nVar, 2);
                    r5.f17113C = true;
                    r5.f17124P.a();
                    if (r5.f17126R != null) {
                        if (r5.f17127S != null) {
                            r5.f17127S = null;
                        }
                        r5.t1(null, false);
                        r5.f17128y.R(false);
                    }
                }
            }
            if ((i5 & 128) != 0 && (nVar instanceof InterfaceC1768v) && i6 != 2) {
                AbstractC1753f.t(nVar).A();
            }
            if ((i5 & 256) != 0 && (nVar instanceof InterfaceC1763p) && i6 != 2) {
                D t4 = AbstractC1753f.t(nVar);
                K k5 = t4.f16955J;
                if (!k5.f17041e && !k5.f17040d && !t4.f16961P) {
                    C1842s c1842s = (C1842s) G.a(t4);
                    ((P.d) c1842s.f17656T.f17078e.f10393n).b(t4);
                    t4.f16961P = true;
                    c1842s.F(null);
                }
            }
            if ((i5 & 4) != 0 && (nVar instanceof InterfaceC1762o)) {
                AbstractC1753f.m((InterfaceC1762o) nVar);
            }
            if ((i5 & 8) != 0 && (nVar instanceof l0)) {
                AbstractC1753f.o((l0) nVar);
            }
            if ((i5 & 64) != 0 && (nVar instanceof h0)) {
                K k6 = AbstractC1753f.t((h0) nVar).f16955J;
                k6.f17054r.f17013C = true;
                I i7 = k6.f17055s;
                if (i7 != null) {
                    i7.H = true;
                }
            }
            if ((i5 & 1024) != 0 && (nVar instanceof e0.s) && i6 != 2) {
                AbstractC0661d.q((e0.s) nVar);
            }
            if ((i5 & 2048) != 0 && (nVar instanceof e0.m)) {
                e0.m mVar = (e0.m) nVar;
                C1754g.f17156b = null;
                mVar.b0(C1754g.f17155a);
                if (C1754g.f17156b != null) {
                    if (i6 == 2) {
                        Z.n nVar2 = ((Z.n) mVar).f7933n;
                        if (!nVar2.f7945z) {
                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                        }
                        P.d dVar = new P.d(new Z.n[16]);
                        Z.n nVar3 = nVar2.f7938s;
                        if (nVar3 == null) {
                            AbstractC1753f.b(dVar, nVar2);
                        } else {
                            dVar.b(nVar3);
                        }
                        while (dVar.l()) {
                            Z.n nVar4 = (Z.n) dVar.n(dVar.f6367p - 1);
                            if ((nVar4.f7936q & 1024) == 0) {
                                AbstractC1753f.b(dVar, nVar4);
                            } else {
                                while (true) {
                                    if (nVar4 == null) {
                                        break;
                                    }
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        P.d dVar2 = null;
                                        while (nVar4 != null) {
                                            if (nVar4 instanceof e0.s) {
                                                AbstractC0661d.q((e0.s) nVar4);
                                            } else if ((nVar4.f7935p & 1024) != 0 && (nVar4 instanceof AbstractC1760m)) {
                                                int i8 = 0;
                                                for (Z.n nVar5 = ((AbstractC1760m) nVar4).f17180B; nVar5 != null; nVar5 = nVar5.f7938s) {
                                                    if ((nVar5.f7935p & 1024) != 0) {
                                                        i8++;
                                                        if (i8 == 1) {
                                                            nVar4 = nVar5;
                                                        } else {
                                                            if (dVar2 == null) {
                                                                dVar2 = new P.d(new Z.n[16]);
                                                            }
                                                            if (nVar4 != null) {
                                                                dVar2.b(nVar4);
                                                                nVar4 = null;
                                                            }
                                                            dVar2.b(nVar5);
                                                        }
                                                    }
                                                }
                                                if (i8 == 1) {
                                                }
                                            }
                                            nVar4 = AbstractC1753f.f(dVar2);
                                        }
                                    } else {
                                        nVar4 = nVar4.f7938s;
                                    }
                                }
                            }
                        }
                    } else {
                        C0662e c0662e = ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(mVar)).getFocusOwner()).f8452g;
                        c0662e.b(c0662e.f9204e, mVar);
                    }
                }
            }
            if ((i5 & 4096) == 0 || !(nVar instanceof InterfaceC0660c)) {
                return;
            }
            InterfaceC0660c interfaceC0660c = (InterfaceC0660c) nVar;
            C0662e c0662e2 = ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(interfaceC0660c)).getFocusOwner()).f8452g;
            c0662e2.b(c0662e2.f9203d, interfaceC0660c);
        }
    }

    public static final void d(Z.n nVar) {
        if (nVar.f7945z) {
            b(nVar, -1, 0);
        } else {
            e3.d.Y("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(Z.m mVar) {
        int i5 = mVar instanceof InterfaceC1652v ? 3 : 1;
        if (mVar instanceof d0.f) {
            i5 |= 4;
        }
        if (mVar instanceof AppendedSemanticsElement) {
            i5 |= 8;
        }
        if ((mVar instanceof C1552D) || (mVar instanceof InterfaceC1730e)) {
            i5 |= 32;
        }
        if (mVar instanceof C1702c) {
            i5 |= 256;
        }
        return mVar instanceof C1198l ? i5 | 64 : i5;
    }

    public static final int f(Z.n nVar) {
        int i5 = nVar.f7935p;
        if (i5 != 0) {
            return i5;
        }
        Class<?> cls = nVar.getClass();
        m.u uVar = f17130a;
        int c5 = uVar.c(cls);
        if (c5 >= 0) {
            return uVar.f11618c[c5];
        }
        int i6 = nVar instanceof InterfaceC1769w ? 3 : 1;
        if (nVar instanceof InterfaceC1762o) {
            i6 |= 4;
        }
        if (nVar instanceof l0) {
            i6 |= 8;
        }
        if (nVar instanceof j0) {
            i6 |= 16;
        }
        if (nVar instanceof InterfaceC1729d) {
            i6 |= 32;
        }
        if (nVar instanceof h0) {
            i6 |= 64;
        }
        if (nVar instanceof InterfaceC1768v) {
            i6 |= 128;
        }
        if (nVar instanceof InterfaceC1763p) {
            i6 |= 256;
        }
        if (nVar instanceof e0.s) {
            i6 |= 1024;
        }
        if (nVar instanceof e0.m) {
            i6 |= 2048;
        }
        if (nVar instanceof InterfaceC0660c) {
            i6 |= 4096;
        }
        if (nVar instanceof q0.d) {
            i6 |= 8192;
        }
        if (nVar instanceof C1511a) {
            i6 |= 16384;
        }
        if (nVar instanceof InterfaceC1758k) {
            i6 |= 32768;
        }
        int i7 = nVar instanceof o0 ? 262144 | i6 : i6;
        uVar.f(i7, cls);
        return i7;
    }

    public static final int g(Z.n nVar) {
        if (!(nVar instanceof AbstractC1760m)) {
            return f(nVar);
        }
        AbstractC1760m abstractC1760m = (AbstractC1760m) nVar;
        int i5 = abstractC1760m.f17179A;
        for (Z.n nVar2 = abstractC1760m.f17180B; nVar2 != null; nVar2 = nVar2.f7938s) {
            i5 |= g(nVar2);
        }
        return i5;
    }

    public static final boolean h(int i5) {
        return (i5 & 128) != 0;
    }
}
