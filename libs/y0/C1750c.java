package y0;

import N.C0379u;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import d0.InterfaceC0636b;
import e0.InterfaceC0660c;
import e0.InterfaceC0667j;
import e1.AbstractC0672c;
import f1.AbstractC0703a;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import o.C1198l;
import o3.InterfaceC1230e;
import s0.C1473h;
import s0.EnumC1474i;
import s3.C1495k;
import v.C1552D;
import v.C1578y;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import w0.InterfaceC1650t;
import w0.InterfaceC1652v;
import x.C1702c;
import x0.C1726a;
import x0.C1727b;
import x0.C1728c;
import x0.C1732g;
import x0.InterfaceC1729d;
import x0.InterfaceC1730e;
import x0.InterfaceC1731f;
import z0.C1842s;

/* renamed from: y0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1750c extends Z.n implements InterfaceC1769w, InterfaceC1762o, l0, j0, InterfaceC1729d, InterfaceC1731f, h0, InterfaceC1768v, InterfaceC1763p, InterfaceC0660c, e0.m, e0.p, f0, InterfaceC0636b {

    /* renamed from: A, reason: collision with root package name */
    public Z.m f17134A;

    /* renamed from: B, reason: collision with root package name */
    public C1726a f17135B;

    /* renamed from: C, reason: collision with root package name */
    public HashSet f17136C;

    @Override // y0.l0
    public final void C(F0.i iVar) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) mVar;
        F0.i iVar2 = new F0.i();
        iVar2.f2154o = appendedSemanticsElement.f8496b;
        appendedSemanticsElement.f8497c.invoke(iVar2);
        C3.l.d(iVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (iVar2.f2154o) {
            iVar.f2154o = true;
        }
        if (iVar2.f2155p) {
            iVar.f2155p = true;
        }
        for (Map.Entry entry : iVar2.f2153n.entrySet()) {
            F0.t tVar = (F0.t) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = iVar.f2153n;
            if (!linkedHashMap.containsKey(tVar)) {
                linkedHashMap.put(tVar, value);
            } else if (value instanceof F0.a) {
                Object obj = linkedHashMap.get(tVar);
                C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                F0.a aVar = (F0.a) obj;
                String str = aVar.f2111a;
                if (str == null) {
                    str = ((F0.a) value).f2111a;
                }
                InterfaceC1230e interfaceC1230e = aVar.f2112b;
                if (interfaceC1230e == null) {
                    interfaceC1230e = ((F0.a) value).f2112b;
                }
                linkedHashMap.put(tVar, new F0.a(str, interfaceC1230e));
            }
        }
    }

    @Override // y0.f0
    public final boolean D() {
        return this.f7945z;
    }

    @Override // Z.n
    public final void H0() {
        P0(true);
    }

    @Override // Z.n
    public final void I0() {
        Q0();
    }

    @Override // y0.InterfaceC1763p
    public final void J(Y y2) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C1702c c1702c = (C1702c) mVar;
        if (c1702c.f16586b) {
            return;
        }
        c1702c.f16586b = true;
        C1495k c1495k = c1702c.f16587c;
        if (c1495k != null) {
            c1495k.resumeWith(o3.z.f13166a);
        }
        c1702c.f16587c = null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, x0.a] */
    public final void P0(boolean z4) {
        if (!this.f7945z) {
            e3.d.Y("initializeModifier called on unattached node");
            throw null;
        }
        Z.m mVar = this.f17134A;
        if ((this.f7935p & 32) != 0) {
            if (mVar instanceof C1552D) {
                C1749b c1749b = new C1749b(this, 0);
                P.d dVar = ((C1842s) AbstractC1753f.u(this)).f17633C0;
                if (!dVar.h(c1749b)) {
                    dVar.b(c1749b);
                }
            }
            if (mVar instanceof InterfaceC1730e) {
                InterfaceC1730e interfaceC1730e = (InterfaceC1730e) mVar;
                C1726a c1726a = this.f17135B;
                if (c1726a == null || !c1726a.o(interfaceC1730e.getKey())) {
                    ?? obj = new Object();
                    obj.f16653a = interfaceC1730e;
                    this.f17135B = obj;
                    if (AbstractC1753f.d(this)) {
                        C1728c modifierLocalManager = ((C1842s) AbstractC1753f.u(this)).getModifierLocalManager();
                        C1732g key = interfaceC1730e.getKey();
                        modifierLocalManager.f16656b.b(this);
                        modifierLocalManager.f16657c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    c1726a.f16653a = interfaceC1730e;
                    C1728c modifierLocalManager2 = ((C1842s) AbstractC1753f.u(this)).getModifierLocalManager();
                    C1732g key2 = interfaceC1730e.getKey();
                    modifierLocalManager2.f16656b.b(this);
                    modifierLocalManager2.f16657c.b(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f7935p & 4) != 0 && !z4) {
            AbstractC1753f.r(this, 2).d1();
        }
        if ((this.f7935p & 2) != 0) {
            if (AbstractC1753f.d(this)) {
                Y y2 = this.f7940u;
                C3.l.c(y2);
                ((C1771y) y2).w1(this);
                d0 d0Var = y2.f17126R;
                if (d0Var != null) {
                    d0Var.invalidate();
                }
            }
            if (!z4) {
                AbstractC1753f.r(this, 2).d1();
                AbstractC1753f.t(this).A();
            }
        }
        if (mVar instanceof w.s) {
            ((w.s) mVar).j(AbstractC1753f.t(this));
        }
        if ((this.f7935p & 256) != 0 && (mVar instanceof C1702c) && AbstractC1753f.d(this)) {
            AbstractC1753f.t(this).A();
        }
        if ((this.f7935p & 8) != 0) {
            ((C1842s) AbstractC1753f.u(this)).C();
        }
    }

    public final void Q0() {
        if (!this.f7945z) {
            e3.d.Y("unInitializeModifier called on unattached node");
            throw null;
        }
        Z.m mVar = this.f17134A;
        if ((this.f7935p & 32) != 0) {
            if (mVar instanceof InterfaceC1730e) {
                C1728c modifierLocalManager = ((C1842s) AbstractC1753f.u(this)).getModifierLocalManager();
                C1732g key = ((InterfaceC1730e) mVar).getKey();
                modifierLocalManager.f16658d.b(AbstractC1753f.t(this));
                modifierLocalManager.f16659e.b(key);
                modifierLocalManager.a();
            }
            if (mVar instanceof C1552D) {
                C1552D c1552d = (C1552D) mVar;
                c1552d.getClass();
                v.X x4 = (v.X) v.a0.f15649a.f16661a.a();
                v.X x5 = c1552d.f15576b;
                c1552d.f15577c.setValue(new C1578y(x5, x4));
                c1552d.f15578d.setValue(new v.U(x4, x5));
            }
        }
        if ((this.f7935p & 8) != 0) {
            ((C1842s) AbstractC1753f.u(this)).C();
        }
    }

    public final void R0() {
        if (this.f7945z) {
            this.f17136C.clear();
            ((C1842s) AbstractC1753f.u(this)).getSnapshotObserver().a(this, C1752e.f17141p, new C1749b(this, 1));
        }
    }

    @Override // e0.InterfaceC0660c
    public final void U(e0.r rVar) {
        e3.d.Y("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        AbstractC0703a.p(mVar);
        throw null;
    }

    @Override // d0.InterfaceC0636b
    public final T0.b a() {
        return AbstractC1753f.t(this).f16951D;
    }

    @Override // y0.j0
    public final boolean a0() {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        AbstractC0703a.p(mVar);
        throw null;
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1652v) mVar).b(interfaceC1647q, interfaceC1615I, i5);
    }

    @Override // e0.m
    public final void b0(InterfaceC0667j interfaceC0667j) {
        e3.d.Y("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1652v) mVar).c(interfaceC1647q, interfaceC1615I, i5);
    }

    @Override // d0.InterfaceC0636b
    public final long d() {
        return q0.c.U(AbstractC1753f.r(this, 128).f16036p);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1652v) mVar).e(interfaceC1618L, interfaceC1615I, j5);
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1652v) mVar).f(interfaceC1647q, interfaceC1615I, i5);
    }

    @Override // y0.InterfaceC1762o
    public final void g(F f5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((d0.f) mVar).g(f5);
    }

    @Override // d0.InterfaceC0636b
    public final T0.k getLayoutDirection() {
        return AbstractC1753f.t(this).f16952E;
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC1652v) mVar).h(interfaceC1647q, interfaceC1615I, i5);
    }

    @Override // y0.InterfaceC1768v
    public final void h0(InterfaceC1650t interfaceC1650t) {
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
    @Override // x0.InterfaceC1729d, x0.InterfaceC1731f
    public final Object i(C1732g c1732g) {
        C0379u c0379u;
        this.f17136C.add(c1732g);
        Z.n nVar = this.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar2 = nVar.f7937r;
        D t4 = AbstractC1753f.t(this);
        while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f7935p & 32) != 0) {
                        AbstractC1760m abstractC1760m = nVar2;
                        ?? r42 = 0;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof InterfaceC1729d) {
                                InterfaceC1729d interfaceC1729d = (InterfaceC1729d) abstractC1760m;
                                if (interfaceC1729d.m().o(c1732g)) {
                                    return interfaceC1729d.m().r(c1732g);
                                }
                            } else if ((abstractC1760m.f7935p & 32) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar3 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r42 = r42;
                                while (nVar3 != null) {
                                    if ((nVar3.f7935p & 32) != 0) {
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
                            abstractC1760m = AbstractC1753f.f(r42);
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
        return c1732g.f16661a.a();
    }

    @Override // y0.j0
    public final void k0() {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        AbstractC0703a.p(mVar);
        throw null;
    }

    @Override // x0.InterfaceC1729d
    public final AbstractC0672c m() {
        C1726a c1726a = this.f17135B;
        return c1726a != null ? c1726a : C1727b.f16654a;
    }

    public final String toString() {
        return this.f17134A.toString();
    }

    @Override // y0.h0
    public final Object u0(Object obj) {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return (C1198l) mVar;
    }

    @Override // y0.InterfaceC1762o
    public final void v0() {
        AbstractC1753f.m(this);
    }

    @Override // y0.InterfaceC1768v
    public final void w(long j5) {
    }

    @Override // y0.j0
    public final boolean x0() {
        Z.m mVar = this.f17134A;
        C3.l.d(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        AbstractC0703a.p(mVar);
        throw null;
    }
}
