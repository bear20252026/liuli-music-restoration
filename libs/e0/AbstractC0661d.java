package e0;

import B2.C0042f;
import C.C0076h;
import N.C0379u;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import f0.C0700d;
import java.util.Arrays;
import p.AbstractC1254i;
import s.C1415b;
import w0.AbstractC1629X;
import w0.AbstractC1638h;
import x.C1712m;
import x.C1714o;
import x.C1715p;
import x.InterfaceC1716q;
import x0.C1732g;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.D;
import y0.InterfaceC1759l;
import y0.Y;
import y0.m0;
import z0.C1842s;

/* renamed from: e0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0661d {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f9199a = new int[2];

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
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [P.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [P.d] */
    public static final void A(s sVar) {
        C0379u c0379u;
        Z.n nVar = sVar.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        D t4 = AbstractC1753f.t(sVar);
        Z.n nVar2 = nVar;
        while (t4 != null) {
            if ((((Z.n) t4.I.f5733f).f7936q & 5120) != 0) {
                while (nVar2 != null) {
                    int i5 = nVar2.f7935p;
                    if ((i5 & 5120) != 0) {
                        if (nVar2 != nVar && (i5 & 1024) != 0) {
                            return;
                        }
                        if ((i5 & 4096) != 0) {
                            AbstractC1760m abstractC1760m = nVar2;
                            ?? r42 = 0;
                            while (abstractC1760m != 0) {
                                if (abstractC1760m instanceof InterfaceC0660c) {
                                    InterfaceC0660c interfaceC0660c = (InterfaceC0660c) abstractC1760m;
                                    interfaceC0660c.U(o(interfaceC0660c));
                                } else if ((abstractC1760m.f7935p & 4096) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                    Z.n nVar3 = abstractC1760m.f17180B;
                                    int i6 = 0;
                                    abstractC1760m = abstractC1760m;
                                    r42 = r42;
                                    while (nVar3 != null) {
                                        if ((nVar3.f7935p & 4096) != 0) {
                                            i6++;
                                            r42 = r42;
                                            if (i6 == 1) {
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
                                    if (i6 == 1) {
                                    }
                                }
                                abstractC1760m = AbstractC1753f.f(r42);
                            }
                        }
                    }
                    nVar2 = nVar2.f7937r;
                }
            }
            t4 = t4.s();
            nVar2 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
    }

    public static final boolean B(s sVar) {
        Boolean C4 = C(sVar, 7);
        if (C4 != null) {
            return C4.booleanValue();
        }
        return false;
    }

    public static final Boolean C(s sVar, int i5) {
        Boolean valueOf;
        C0042f F4 = F(sVar);
        t tVar = new t(sVar, 1);
        try {
            if (F4.f581o) {
                C0042f.a(F4);
            }
            F4.f581o = true;
            ((P.d) F4.f583q).b(tVar);
            int c5 = AbstractC1254i.c(w(sVar, i5));
            if (c5 != 0) {
                if (c5 != 1) {
                    if (c5 == 2) {
                        valueOf = Boolean.TRUE;
                    } else if (c5 != 3) {
                        throw new RuntimeException();
                    }
                }
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(x(sVar));
            }
            return valueOf;
        } finally {
            C0042f.b(F4);
        }
    }

    public static final boolean D(s sVar, s sVar2) {
        Z.n nVar;
        Z.n nVar2;
        C0379u c0379u;
        C0379u c0379u2;
        Z.n nVar3 = sVar2.f7933n;
        if (!nVar3.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar4 = nVar3.f7937r;
        D t4 = AbstractC1753f.t(sVar2);
        loop0: while (true) {
            if (t4 == null) {
                nVar = null;
                break;
            }
            if ((((Z.n) t4.I.f5733f).f7936q & 1024) != 0) {
                while (nVar4 != null) {
                    if ((nVar4.f7935p & 1024) != 0) {
                        nVar = nVar4;
                        P.d dVar = null;
                        while (nVar != null) {
                            if (nVar instanceof s) {
                                break loop0;
                            }
                            if ((nVar.f7935p & 1024) != 0 && (nVar instanceof AbstractC1760m)) {
                                int i5 = 0;
                                for (Z.n nVar5 = ((AbstractC1760m) nVar).f17180B; nVar5 != null; nVar5 = nVar5.f7938s) {
                                    if ((nVar5.f7935p & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nVar = nVar5;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new P.d(new Z.n[16]);
                                            }
                                            if (nVar != null) {
                                                dVar.b(nVar);
                                                nVar = null;
                                            }
                                            dVar.b(nVar5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            nVar = AbstractC1753f.f(dVar);
                        }
                    }
                    nVar4 = nVar4.f7937r;
                }
            }
            t4 = t4.s();
            nVar4 = (t4 == null || (c0379u2 = t4.I) == null) ? null : (m0) c0379u2.f5732e;
        }
        if (!C3.l.a(nVar, sVar)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int ordinal = sVar.Q0().ordinal();
        r rVar = r.f9235o;
        if (ordinal == 0) {
            p(sVar2);
            sVar.U0(rVar);
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                return false;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            Z.n nVar6 = sVar.f7933n;
            if (!nVar6.f7945z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Z.n nVar7 = nVar6.f7937r;
            D t5 = AbstractC1753f.t(sVar);
            loop4: while (true) {
                if (t5 == null) {
                    nVar2 = null;
                    break;
                }
                if ((((Z.n) t5.I.f5733f).f7936q & 1024) != 0) {
                    while (nVar7 != null) {
                        if ((nVar7.f7935p & 1024) != 0) {
                            nVar2 = nVar7;
                            P.d dVar2 = null;
                            while (nVar2 != null) {
                                if (nVar2 instanceof s) {
                                    break loop4;
                                }
                                if ((nVar2.f7935p & 1024) != 0 && (nVar2 instanceof AbstractC1760m)) {
                                    int i6 = 0;
                                    for (Z.n nVar8 = ((AbstractC1760m) nVar2).f17180B; nVar8 != null; nVar8 = nVar8.f7938s) {
                                        if ((nVar8.f7935p & 1024) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                nVar2 = nVar8;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new P.d(new Z.n[16]);
                                                }
                                                if (nVar2 != null) {
                                                    dVar2.b(nVar2);
                                                    nVar2 = null;
                                                }
                                                dVar2.b(nVar8);
                                            }
                                        }
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                nVar2 = AbstractC1753f.f(dVar2);
                            }
                        }
                        nVar7 = nVar7.f7937r;
                    }
                }
                t5 = t5.s();
                nVar7 = (t5 == null || (c0379u = t5.I) == null) ? null : (m0) c0379u.f5732e;
            }
            s sVar3 = (s) nVar2;
            if (sVar3 != null || !((Boolean) ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(sVar)).getFocusOwner()).f8446a.invoke(null, null)).booleanValue()) {
                if (sVar3 == null || !D(sVar3, sVar)) {
                    return false;
                }
                boolean D4 = D(sVar, sVar2);
                if (sVar.Q0() != rVar) {
                    throw new IllegalStateException("Deactivated node is focused".toString());
                }
                if (!D4) {
                    return D4;
                }
                A(sVar3);
                return D4;
            }
            p(sVar2);
            sVar.U0(rVar);
        } else {
            if (n(sVar) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            s n5 = n(sVar);
            if (!(n5 != null ? e(n5, false, true) : true)) {
                return false;
            }
            p(sVar2);
        }
        return true;
    }

    public static final boolean E(View view, Integer num, Rect rect) {
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C1842s)) {
            if (rect != null) {
                View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final C0042f F(s sVar) {
        return ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(sVar)).getFocusOwner()).f8453h;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [C3.w, java.lang.Object] */
    public static final Object G(s sVar, int i5, B3.c cVar) {
        int i6;
        Object obj;
        Z.n nVar;
        InterfaceC1716q interfaceC1716q;
        C0379u c0379u;
        Z.n nVar2 = sVar.f7933n;
        if (!nVar2.f7945z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Z.n nVar3 = nVar2.f7937r;
        D t4 = AbstractC1753f.t(sVar);
        loop0: while (true) {
            i6 = 1;
            obj = null;
            if (t4 == null) {
                nVar = null;
                break;
            }
            if ((((Z.n) t4.I.f5733f).f7936q & 1024) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f7935p & 1024) != 0) {
                        nVar = nVar3;
                        P.d dVar = null;
                        while (nVar != null) {
                            if (nVar instanceof s) {
                                break loop0;
                            }
                            if ((nVar.f7935p & 1024) != 0 && (nVar instanceof AbstractC1760m)) {
                                int i7 = 0;
                                for (Z.n nVar4 = ((AbstractC1760m) nVar).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            nVar = nVar4;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new P.d(new Z.n[16]);
                                            }
                                            if (nVar != null) {
                                                dVar.b(nVar);
                                                nVar = null;
                                            }
                                            dVar.b(nVar4);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            nVar = AbstractC1753f.f(dVar);
                        }
                    }
                    nVar3 = nVar3.f7937r;
                }
            }
            t4 = t4.s();
            nVar3 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
        }
        s sVar2 = (s) nVar;
        if (sVar2 != null) {
            C1732g c1732g = AbstractC1638h.f16071a;
            if (C3.l.a((C1715p) sVar2.i(c1732g), (C1715p) sVar.i(c1732g))) {
                return null;
            }
        }
        C1715p c1715p = (C1715p) sVar.i(AbstractC1638h.f16071a);
        if (c1715p == null) {
            return null;
        }
        int i8 = 5;
        if (!C0659b.a(i5, 5)) {
            i8 = 6;
            if (!C0659b.a(i5, 6)) {
                i8 = 3;
                if (!C0659b.a(i5, 3)) {
                    i8 = 4;
                    if (!C0659b.a(i5, 4)) {
                        if (C0659b.a(i5, 1)) {
                            i6 = 2;
                        } else if (!C0659b.a(i5, 2)) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
                        }
                        interfaceC1716q = c1715p.f16630b;
                        if (interfaceC1716q.a() > 0 || !interfaceC1716q.c()) {
                            return cVar.invoke(C1715p.f16629g);
                        }
                        int b5 = c1715p.k(i6) ? interfaceC1716q.b() : interfaceC1716q.e();
                        ?? obj2 = new Object();
                        C1415b c1415b = c1715p.f16631c;
                        c1415b.getClass();
                        C1712m c1712m = new C1712m(b5, b5);
                        P.d dVar2 = c1415b.f14401a;
                        dVar2.b(c1712m);
                        obj2.f1301n = c1712m;
                        while (obj == null && c1715p.j((C1712m) obj2.f1301n, i6)) {
                            C1712m c1712m2 = (C1712m) obj2.f1301n;
                            int i9 = c1712m2.f16624a;
                            boolean k5 = c1715p.k(i6);
                            int i10 = c1712m2.f16625b;
                            if (k5) {
                                i10++;
                            } else {
                                i9--;
                            }
                            C1712m c1712m3 = new C1712m(i9, i10);
                            dVar2.b(c1712m3);
                            dVar2.m((C1712m) obj2.f1301n);
                            obj2.f1301n = c1712m3;
                            interfaceC1716q.d();
                            obj = cVar.invoke(new C1714o(c1715p, obj2, i6));
                        }
                        dVar2.m((C1712m) obj2.f1301n);
                        interfaceC1716q.d();
                        return obj;
                    }
                }
            }
        }
        i6 = i8;
        interfaceC1716q = c1715p.f16630b;
        if (interfaceC1716q.a() > 0) {
        }
        return cVar.invoke(C1715p.f16629g);
    }

    public static final boolean H(int i5, C0076h c0076h, s sVar, C0700d c0700d) {
        s h5;
        P.d dVar = new P.d(new s[16]);
        Z.n nVar = sVar.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        P.d dVar2 = new P.d(new Z.n[16]);
        Z.n nVar2 = nVar.f7938s;
        if (nVar2 == null) {
            AbstractC1753f.b(dVar2, nVar);
        } else {
            dVar2.b(nVar2);
        }
        while (dVar2.l()) {
            Z.n nVar3 = (Z.n) dVar2.n(dVar2.f6367p - 1);
            if ((nVar3.f7936q & 1024) == 0) {
                AbstractC1753f.b(dVar2, nVar3);
            } else {
                while (true) {
                    if (nVar3 == null) {
                        break;
                    }
                    if ((nVar3.f7935p & 1024) != 0) {
                        P.d dVar3 = null;
                        while (nVar3 != null) {
                            if (nVar3 instanceof s) {
                                s sVar2 = (s) nVar3;
                                if (sVar2.f7945z) {
                                    dVar.b(sVar2);
                                }
                            } else if ((nVar3.f7935p & 1024) != 0 && (nVar3 instanceof AbstractC1760m)) {
                                int i6 = 0;
                                for (Z.n nVar4 = ((AbstractC1760m) nVar3).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            nVar3 = nVar4;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new P.d(new Z.n[16]);
                                            }
                                            if (nVar3 != null) {
                                                dVar3.b(nVar3);
                                                nVar3 = null;
                                            }
                                            dVar3.b(nVar4);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            nVar3 = AbstractC1753f.f(dVar3);
                        }
                    } else {
                        nVar3 = nVar3.f7938s;
                    }
                }
            }
        }
        while (dVar.l() && (h5 = h(dVar, c0700d, i5)) != null) {
            if (h5.P0().f9217a) {
                return ((Boolean) c0076h.invoke(h5)).booleanValue();
            }
            if (l(i5, c0076h, h5, c0700d)) {
                return true;
            }
            dVar.m(h5);
        }
        return false;
    }

    public static final boolean I(s sVar, s sVar2, int i5, C0076h c0076h) {
        Z.n nVar;
        C0379u c0379u;
        if (sVar.Q0() != r.f9235o) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArr = new s[16];
        Z.n nVar2 = sVar.f7933n;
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
        int i6 = 0;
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
                            if (nVar4 instanceof s) {
                                s sVar3 = (s) nVar4;
                                int i7 = i6 + 1;
                                if (objArr.length < i7) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i7, objArr.length * 2));
                                    C3.l.e(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i6] = sVar3;
                                i6 = i7;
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
        u uVar = u.f9243n;
        C3.l.f(objArr, "<this>");
        Arrays.sort(objArr, 0, i6, uVar);
        if (C0659b.a(i5, 1)) {
            int i9 = new H3.b(0, i6 - 1, 1).f3025o;
            if (i9 >= 0) {
                boolean z4 = false;
                int i10 = 0;
                while (true) {
                    if (z4) {
                        s sVar4 = (s) objArr[i10];
                        if (t(sVar4) && k(sVar4, c0076h)) {
                            return true;
                        }
                    }
                    if (C3.l.a(objArr[i10], sVar2)) {
                        z4 = true;
                    }
                    if (i10 == i9) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            if (!C0659b.a(i5, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i11 = new H3.b(0, i6 - 1, 1).f3025o;
            if (i11 >= 0) {
                boolean z5 = false;
                while (true) {
                    if (z5) {
                        s sVar5 = (s) objArr[i11];
                        if (t(sVar5) && a(sVar5, c0076h)) {
                            return true;
                        }
                    }
                    if (C3.l.a(objArr[i11], sVar2)) {
                        z5 = true;
                    }
                    if (i11 == 0) {
                        break;
                    }
                    i11--;
                }
            }
        }
        if (!C0659b.a(i5, 1) && sVar.P0().f9217a) {
            Z.n nVar6 = sVar.f7933n;
            if (!nVar6.f7945z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Z.n nVar7 = nVar6.f7937r;
            D t4 = AbstractC1753f.t(sVar);
            loop5: while (true) {
                if (t4 == null) {
                    nVar = null;
                    break;
                }
                if ((((Z.n) t4.I.f5733f).f7936q & 1024) != 0) {
                    while (nVar7 != null) {
                        if ((nVar7.f7935p & 1024) != 0) {
                            Z.n nVar8 = nVar7;
                            P.d dVar3 = null;
                            while (nVar8 != null) {
                                if (nVar8 instanceof s) {
                                    nVar = nVar8;
                                    break loop5;
                                }
                                if ((nVar8.f7935p & 1024) != 0 && (nVar8 instanceof AbstractC1760m)) {
                                    int i12 = 0;
                                    for (Z.n nVar9 = ((AbstractC1760m) nVar8).f17180B; nVar9 != null; nVar9 = nVar9.f7938s) {
                                        if ((nVar9.f7935p & 1024) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                nVar8 = nVar9;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new P.d(new Z.n[16]);
                                                }
                                                if (nVar8 != null) {
                                                    dVar3.b(nVar8);
                                                    nVar8 = null;
                                                }
                                                dVar3.b(nVar9);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                nVar8 = AbstractC1753f.f(dVar3);
                            }
                        }
                        nVar7 = nVar7.f7937r;
                    }
                }
                t4 = t4.s();
                nVar7 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
            }
            if (nVar != null) {
                return ((Boolean) c0076h.invoke(sVar)).booleanValue();
            }
        }
        return false;
    }

    public static final Integer J(int i5) {
        if (C0659b.a(i5, 5)) {
            return 33;
        }
        if (C0659b.a(i5, 6)) {
            return 130;
        }
        if (C0659b.a(i5, 3)) {
            return 17;
        }
        if (C0659b.a(i5, 4)) {
            return 66;
        }
        if (C0659b.a(i5, 1)) {
            return 2;
        }
        return C0659b.a(i5, 2) ? 1 : null;
    }

    public static final C0659b K(int i5) {
        if (i5 == 1) {
            return new C0659b(2);
        }
        if (i5 == 2) {
            return new C0659b(1);
        }
        if (i5 == 17) {
            return new C0659b(3);
        }
        if (i5 == 33) {
            return new C0659b(5);
        }
        if (i5 == 66) {
            return new C0659b(4);
        }
        if (i5 != 130) {
            return null;
        }
        return new C0659b(6);
    }

    public static final Boolean L(int i5, C0076h c0076h, s sVar, C0700d c0700d) {
        int ordinal = sVar.Q0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                s n5 = n(sVar);
                if (n5 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int ordinal2 = n5.Q0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean L4 = L(i5, c0076h, n5, c0700d);
                        if (!C3.l.a(L4, Boolean.FALSE)) {
                            return L4;
                        }
                        if (c0700d == null) {
                            if (n5.Q0() != r.f9235o) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy".toString());
                            }
                            s g5 = g(n5);
                            if (g5 == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                            }
                            c0700d = j(g5);
                        }
                        return Boolean.valueOf(l(i5, c0076h, sVar, c0700d));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            throw new RuntimeException();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                if (c0700d == null) {
                    c0700d = j(n5);
                }
                return Boolean.valueOf(l(i5, c0076h, sVar, c0700d));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return sVar.P0().f9217a ? (Boolean) c0076h.invoke(sVar) : c0700d == null ? Boolean.valueOf(i(sVar, i5, c0076h)) : Boolean.valueOf(H(i5, c0076h, sVar, c0700d));
                }
                throw new RuntimeException();
            }
        }
        return Boolean.valueOf(i(sVar, i5, c0076h));
    }

    public static final boolean a(s sVar, C0076h c0076h) {
        int ordinal = sVar.Q0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                s n5 = n(sVar);
                if (n5 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int ordinal2 = n5.Q0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                throw new RuntimeException();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!a(n5, c0076h) && !m(sVar, n5, 2, c0076h) && (!n5.P0().f9217a || !((Boolean) c0076h.invoke(n5)).booleanValue())) {
                        return false;
                    }
                }
                return m(sVar, n5, 2, c0076h);
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                if (!y(sVar, c0076h)) {
                    if (!(sVar.P0().f9217a ? ((Boolean) c0076h.invoke(sVar)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return y(sVar, c0076h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        if (e0.C0659b.a(r19, 3) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (e0.C0659b.a(r19, 4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (e0.C0659b.a(r19, 3) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        r1 = r0 - r17.f9519c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
    
        r1 = java.lang.Math.max(0.0f, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        if (e0.C0659b.a(r19, 3) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        r0 = r0 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
    
        if (r1 >= java.lang.Math.max(1.0f, r0)) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (e0.C0659b.a(r19, 4) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        r0 = r2 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        if (e0.C0659b.a(r19, 5) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        r0 = r5 - r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (e0.C0659b.a(r19, 6) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        r0 = r13 - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if (e0.C0659b.a(r19, 4) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r1 = r17.f9517a - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (e0.C0659b.a(r19, 5) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        r1 = r5 - r17.f9520d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (e0.C0659b.a(r19, 6) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
    
        r1 = r17.f9518b - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d5, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003f, code lost:
    
        if (r7 <= r14) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        if (r5 >= r13) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0055, code lost:
    
        if (r15 <= r12) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r0 >= r2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00be, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean b(f0.C0700d r16, f0.C0700d r17, f0.C0700d r18, int r19) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC0661d.b(f0.d, f0.d, f0.d, int):boolean");
    }

    public static final boolean c(int i5, C0700d c0700d, C0700d c0700d2) {
        if (C0659b.a(i5, 3) ? true : C0659b.a(i5, 4)) {
            if (c0700d.f9520d > c0700d2.f9518b && c0700d.f9518b < c0700d2.f9520d) {
                return true;
            }
        } else {
            if (!(C0659b.a(i5, 5) ? true : C0659b.a(i5, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (c0700d.f9519c > c0700d2.f9517a && c0700d.f9517a < c0700d2.f9519c) {
                return true;
            }
        }
        return false;
    }

    public static final C0700d d(View view) {
        int[] iArr = f9199a;
        view.getLocationInWindow(iArr);
        int i5 = iArr[0];
        return new C0700d(i5, iArr[1], i5 + view.getWidth(), iArr[1] + view.getHeight());
    }

    public static final boolean e(s sVar, boolean z4, boolean z5) {
        int ordinal = sVar.Q0().ordinal();
        r rVar = r.f9236p;
        if (ordinal == 0) {
            sVar.U0(rVar);
            if (z5) {
                A(sVar);
            }
        } else if (ordinal == 1) {
            s n5 = n(sVar);
            if (!(n5 != null ? e(n5, z4, z5) : true)) {
                return false;
            }
            sVar.U0(rVar);
            if (z5) {
                A(sVar);
            }
        } else {
            if (ordinal == 2) {
                if (!z4) {
                    return z4;
                }
                sVar.U0(rVar);
                if (!z5) {
                    return z4;
                }
                A(sVar);
                return z4;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
        }
        return true;
    }

    public static final void f(InterfaceC1759l interfaceC1759l, P.d dVar) {
        Z.n nVar = ((Z.n) interfaceC1759l).f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        P.d dVar2 = new P.d(new Z.n[16]);
        Z.n nVar2 = nVar.f7938s;
        if (nVar2 == null) {
            AbstractC1753f.b(dVar2, nVar);
        } else {
            dVar2.b(nVar2);
        }
        while (dVar2.l()) {
            Z.n nVar3 = (Z.n) dVar2.n(dVar2.f6367p - 1);
            if ((nVar3.f7936q & 1024) == 0) {
                AbstractC1753f.b(dVar2, nVar3);
            } else {
                while (true) {
                    if (nVar3 == null) {
                        break;
                    }
                    if ((nVar3.f7935p & 1024) != 0) {
                        P.d dVar3 = null;
                        while (nVar3 != null) {
                            if (nVar3 instanceof s) {
                                s sVar = (s) nVar3;
                                if (sVar.f7945z && !AbstractC1753f.t(sVar).f16962Q) {
                                    if (sVar.P0().f9217a) {
                                        dVar.b(sVar);
                                    } else {
                                        f(sVar, dVar);
                                    }
                                }
                            } else if ((nVar3.f7935p & 1024) != 0 && (nVar3 instanceof AbstractC1760m)) {
                                int i5 = 0;
                                for (Z.n nVar4 = ((AbstractC1760m) nVar3).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nVar3 = nVar4;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new P.d(new Z.n[16]);
                                            }
                                            if (nVar3 != null) {
                                                dVar3.b(nVar3);
                                                nVar3 = null;
                                            }
                                            dVar3.b(nVar4);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            nVar3 = AbstractC1753f.f(dVar3);
                        }
                    } else {
                        nVar3 = nVar3.f7938s;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0035, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final e0.s g(e0.s r8) {
        /*
            e0.r r0 = r8.Q0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto Lb1
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L1b
            r1 = 2
            if (r0 == r1) goto Lb1
            r8 = 3
            if (r0 != r8) goto L15
            return r2
        L15:
            D0.e r8 = new D0.e
            r8.<init>()
            throw r8
        L1b:
            Z.n r8 = r8.f7933n
            boolean r0 = r8.f7945z
            if (r0 == 0) goto La5
            P.d r0 = new P.d
            r3 = 16
            Z.n[] r4 = new Z.n[r3]
            r0.<init>(r4)
            Z.n r4 = r8.f7938s
            if (r4 != 0) goto L32
            y0.AbstractC1753f.b(r0, r8)
            goto L35
        L32:
            r0.b(r4)
        L35:
            boolean r8 = r0.l()
            if (r8 == 0) goto La4
            int r8 = r0.f6367p
            int r8 = r8 - r1
            java.lang.Object r8 = r0.n(r8)
            Z.n r8 = (Z.n) r8
            int r4 = r8.f7936q
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L4e
            y0.AbstractC1753f.b(r0, r8)
            goto L35
        L4e:
            if (r8 == 0) goto L35
            int r4 = r8.f7935p
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La1
            r4 = r2
        L57:
            if (r8 == 0) goto L35
            boolean r5 = r8 instanceof e0.s
            if (r5 == 0) goto L66
            e0.s r8 = (e0.s) r8
            e0.s r8 = g(r8)
            if (r8 == 0) goto L9c
            return r8
        L66:
            int r5 = r8.f7935p
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L9c
            boolean r5 = r8 instanceof y0.AbstractC1760m
            if (r5 == 0) goto L9c
            r5 = r8
            y0.m r5 = (y0.AbstractC1760m) r5
            Z.n r5 = r5.f17180B
            r6 = 0
        L76:
            if (r5 == 0) goto L99
            int r7 = r5.f7935p
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L96
            int r6 = r6 + 1
            if (r6 != r1) goto L84
            r8 = r5
            goto L96
        L84:
            if (r4 != 0) goto L8d
            P.d r4 = new P.d
            Z.n[] r7 = new Z.n[r3]
            r4.<init>(r7)
        L8d:
            if (r8 == 0) goto L93
            r4.b(r8)
            r8 = r2
        L93:
            r4.b(r5)
        L96:
            Z.n r5 = r5.f7938s
            goto L76
        L99:
            if (r6 != r1) goto L9c
            goto L57
        L9c:
            Z.n r8 = y0.AbstractC1753f.f(r4)
            goto L57
        La1:
            Z.n r8 = r8.f7938s
            goto L4e
        La4:
            return r2
        La5:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        Lb1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC0661d.g(e0.s):e0.s");
    }

    public static final s h(P.d dVar, C0700d c0700d, int i5) {
        C0700d h5;
        if (C0659b.a(i5, 3)) {
            h5 = c0700d.h(c0700d.d() + 1, 0.0f);
        } else if (C0659b.a(i5, 4)) {
            h5 = c0700d.h(-(c0700d.d() + 1), 0.0f);
        } else if (C0659b.a(i5, 5)) {
            h5 = c0700d.h(0.0f, c0700d.c() + 1);
        } else {
            if (!C0659b.a(i5, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            h5 = c0700d.h(0.0f, -(c0700d.c() + 1));
        }
        int i6 = dVar.f6367p;
        s sVar = null;
        if (i6 > 0) {
            Object[] objArr = dVar.f6365n;
            int i7 = 0;
            do {
                s sVar2 = (s) objArr[i7];
                if (t(sVar2)) {
                    C0700d j5 = j(sVar2);
                    if (r(i5, j5, c0700d) && (!r(i5, h5, c0700d) || b(c0700d, j5, h5, i5) || (!b(c0700d, h5, j5, i5) && s(i5, c0700d, j5) < s(i5, c0700d, h5)))) {
                        sVar = sVar2;
                        h5 = j5;
                    }
                }
                i7++;
            } while (i7 < i6);
        }
        return sVar;
    }

    public static final boolean i(s sVar, int i5, B3.c cVar) {
        C0700d c0700d;
        P.d dVar = new P.d(new s[16]);
        f(sVar, dVar);
        if (dVar.f6367p <= 1) {
            s sVar2 = (s) (dVar.k() ? null : dVar.f6365n[0]);
            if (sVar2 != null) {
                return ((Boolean) cVar.invoke(sVar2)).booleanValue();
            }
            return false;
        }
        if (C0659b.a(i5, 7)) {
            i5 = 4;
        }
        if (C0659b.a(i5, 4) ? true : C0659b.a(i5, 6)) {
            C0700d j5 = j(sVar);
            float f5 = j5.f9518b;
            float f6 = j5.f9517a;
            c0700d = new C0700d(f6, f5, f6, f5);
        } else {
            if (!(C0659b.a(i5, 3) ? true : C0659b.a(i5, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            C0700d j6 = j(sVar);
            float f7 = j6.f9520d;
            float f8 = j6.f9519c;
            c0700d = new C0700d(f8, f7, f8, f7);
        }
        s h5 = h(dVar, c0700d, i5);
        if (h5 != null) {
            return ((Boolean) cVar.invoke(h5)).booleanValue();
        }
        return false;
    }

    public static final C0700d j(s sVar) {
        Y y2 = sVar.f7940u;
        return y2 != null ? AbstractC1629X.g(y2).N(y2, false) : C0700d.f9516e;
    }

    public static final boolean k(s sVar, C0076h c0076h) {
        int ordinal = sVar.Q0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                s n5 = n(sVar);
                if (n5 != null) {
                    return k(n5, c0076h) || m(sVar, n5, 1, c0076h);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return sVar.P0().f9217a ? ((Boolean) c0076h.invoke(sVar)).booleanValue() : z(sVar, c0076h);
                }
                throw new RuntimeException();
            }
        }
        return z(sVar, c0076h);
    }

    public static final boolean l(int i5, C0076h c0076h, s sVar, C0700d c0700d) {
        if (H(i5, c0076h, sVar, c0700d)) {
            return true;
        }
        Boolean bool = (Boolean) G(sVar, i5, new C.Y(sVar, c0700d, i5, c0076h, 4));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(s sVar, s sVar2, int i5, C0076h c0076h) {
        if (I(sVar, sVar2, i5, c0076h)) {
            return true;
        }
        Boolean bool = (Boolean) G(sVar, i5, new C.Y(sVar, sVar2, i5, c0076h, 3));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x001e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final e0.s n(e0.s r8) {
        /*
            Z.n r8 = r8.f7933n
            boolean r0 = r8.f7945z
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            if (r0 == 0) goto L9f
            P.d r0 = new P.d
            r2 = 16
            Z.n[] r3 = new Z.n[r2]
            r0.<init>(r3)
            Z.n r3 = r8.f7938s
            if (r3 != 0) goto L1b
            y0.AbstractC1753f.b(r0, r8)
            goto L1e
        L1b:
            r0.b(r3)
        L1e:
            boolean r8 = r0.l()
            if (r8 == 0) goto L9e
            int r8 = r0.f6367p
            r3 = 1
            int r8 = r8 - r3
            java.lang.Object r8 = r0.n(r8)
            Z.n r8 = (Z.n) r8
            int r4 = r8.f7936q
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L38
            y0.AbstractC1753f.b(r0, r8)
            goto L1e
        L38:
            if (r8 == 0) goto L1e
            int r4 = r8.f7935p
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L9b
            r4 = r1
        L41:
            if (r8 == 0) goto L1e
            boolean r5 = r8 instanceof e0.s
            if (r5 == 0) goto L60
            e0.s r8 = (e0.s) r8
            Z.n r5 = r8.f7933n
            boolean r5 = r5.f7945z
            if (r5 == 0) goto L96
            e0.r r5 = r8.Q0()
            int r5 = r5.ordinal()
            if (r5 == 0) goto L5f
            if (r5 == r3) goto L5f
            r6 = 2
            if (r5 == r6) goto L5f
            goto L96
        L5f:
            return r8
        L60:
            int r5 = r8.f7935p
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L96
            boolean r5 = r8 instanceof y0.AbstractC1760m
            if (r5 == 0) goto L96
            r5 = r8
            y0.m r5 = (y0.AbstractC1760m) r5
            Z.n r5 = r5.f17180B
            r6 = 0
        L70:
            if (r5 == 0) goto L93
            int r7 = r5.f7935p
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L90
            int r6 = r6 + 1
            if (r6 != r3) goto L7e
            r8 = r5
            goto L90
        L7e:
            if (r4 != 0) goto L87
            P.d r4 = new P.d
            Z.n[] r7 = new Z.n[r2]
            r4.<init>(r7)
        L87:
            if (r8 == 0) goto L8d
            r4.b(r8)
            r8 = r1
        L8d:
            r4.b(r5)
        L90:
            Z.n r5 = r5.f7938s
            goto L70
        L93:
            if (r6 != r3) goto L96
            goto L41
        L96:
            Z.n r8 = y0.AbstractC1753f.f(r4)
            goto L41
        L9b:
            Z.n r8 = r8.f7938s
            goto L38
        L9e:
            return r1
        L9f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC0661d.n(e0.s):e0.s");
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0075, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final e0.r o(e0.InterfaceC0660c r10) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC0661d.o(e0.c):e0.r");
    }

    public static final void p(s sVar) {
        AbstractC1753f.q(sVar, new t(sVar, 0));
        int ordinal = sVar.Q0().ordinal();
        if (ordinal == 1 || ordinal == 3) {
            sVar.U0(r.f9234n);
        }
    }

    public static final void q(s sVar) {
        C0662e c0662e = ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(sVar)).getFocusOwner()).f8452g;
        c0662e.b(c0662e.f9202c, sVar);
    }

    public static final boolean r(int i5, C0700d c0700d, C0700d c0700d2) {
        boolean a5 = C0659b.a(i5, 3);
        float f5 = c0700d.f9517a;
        float f6 = c0700d.f9519c;
        if (a5) {
            float f7 = c0700d2.f9519c;
            float f8 = c0700d2.f9517a;
            if ((f7 <= f6 && f8 < f6) || f8 <= f5) {
                return false;
            }
        } else if (C0659b.a(i5, 4)) {
            float f9 = c0700d2.f9517a;
            float f10 = c0700d2.f9519c;
            if ((f9 >= f5 && f10 > f5) || f10 >= f6) {
                return false;
            }
        } else {
            boolean a6 = C0659b.a(i5, 5);
            float f11 = c0700d.f9518b;
            float f12 = c0700d.f9520d;
            if (a6) {
                float f13 = c0700d2.f9520d;
                float f14 = c0700d2.f9518b;
                if ((f13 <= f12 && f14 < f12) || f14 <= f11) {
                    return false;
                }
            } else {
                if (!C0659b.a(i5, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                float f15 = c0700d2.f9518b;
                float f16 = c0700d2.f9520d;
                if ((f15 >= f11 && f16 > f11) || f16 >= f12) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long s(int r10, f0.C0700d r11, f0.C0700d r12) {
        /*
            r0 = 3
            boolean r1 = e0.C0659b.a(r10, r0)
            float r2 = r12.f9518b
            float r3 = r12.f9517a
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r5 = 6
            r6 = 5
            r7 = 4
            if (r1 == 0) goto L16
            float r1 = r11.f9517a
            float r8 = r12.f9519c
        L14:
            float r1 = r1 - r8
            goto L36
        L16:
            boolean r1 = e0.C0659b.a(r10, r7)
            if (r1 == 0) goto L21
            float r1 = r11.f9519c
            float r1 = r3 - r1
            goto L36
        L21:
            boolean r1 = e0.C0659b.a(r10, r6)
            if (r1 == 0) goto L2c
            float r1 = r11.f9518b
            float r8 = r12.f9520d
            goto L14
        L2c:
            boolean r1 = e0.C0659b.a(r10, r5)
            if (r1 == 0) goto L95
            float r1 = r11.f9520d
            float r1 = r2 - r1
        L36:
            r8 = 0
            float r1 = java.lang.Math.max(r8, r1)
            float r1 = java.lang.Math.abs(r1)
            long r8 = (long) r1
            boolean r0 = e0.C0659b.a(r10, r0)
            r1 = 1
            if (r0 == 0) goto L49
            r0 = r1
            goto L4d
        L49:
            boolean r0 = e0.C0659b.a(r10, r7)
        L4d:
            r7 = 2
            if (r0 == 0) goto L61
            float r10 = r11.c()
            float r0 = (float) r7
            float r10 = r10 / r0
            float r11 = r11.f9518b
            float r10 = r10 + r11
            float r11 = r12.c()
            float r11 = r11 / r0
            float r11 = r11 + r2
        L5f:
            float r10 = r10 - r11
            goto L7e
        L61:
            boolean r0 = e0.C0659b.a(r10, r6)
            if (r0 == 0) goto L68
            goto L6c
        L68:
            boolean r1 = e0.C0659b.a(r10, r5)
        L6c:
            if (r1 == 0) goto L8b
            float r10 = r11.d()
            float r0 = (float) r7
            float r10 = r10 / r0
            float r11 = r11.f9517a
            float r10 = r10 + r11
            float r11 = r12.d()
            float r11 = r11 / r0
            float r11 = r11 + r3
            goto L5f
        L7e:
            float r10 = java.lang.Math.abs(r10)
            long r10 = (long) r10
            r12 = 13
            long r0 = (long) r12
            long r0 = r0 * r8
            long r0 = r0 * r8
            long r10 = r10 * r10
            long r10 = r10 + r0
            return r10
        L8b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = r4.toString()
            r10.<init>(r11)
            throw r10
        L95:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = r4.toString()
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.AbstractC0661d.s(int, f0.d, f0.d):long");
    }

    public static final boolean t(s sVar) {
        D d5;
        Y y2;
        D d6;
        Y y4 = sVar.f7940u;
        return (y4 == null || (d5 = y4.f17128y) == null || !d5.F() || (y2 = sVar.f7940u) == null || (d6 = y2.f17128y) == null || !d6.E()) ? false : true;
    }

    public static final int u(s sVar, int i5) {
        int ordinal = sVar.Q0().ordinal();
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                return 2;
            }
            if (ordinal == 3) {
                return 1;
            }
            throw new RuntimeException();
        }
        s n5 = n(sVar);
        if (n5 == null) {
            throw new IllegalArgumentException("ActiveParent with no focused child".toString());
        }
        int u4 = u(n5, i5);
        if (u4 == 1) {
            u4 = 0;
        }
        if (u4 != 0) {
            return u4;
        }
        if (sVar.f9238A) {
            return 1;
        }
        sVar.f9238A = true;
        try {
            sVar.P0().f9227k.getClass();
            o oVar = o.f9230b;
            return 1;
        } finally {
            sVar.f9238A = false;
        }
    }

    public static final void v(s sVar) {
        if (sVar.f9239B) {
            return;
        }
        sVar.f9239B = true;
        try {
            sVar.P0().f9226j.getClass();
            o oVar = o.f9230b;
        } finally {
            sVar.f9239B = false;
        }
    }

    public static final int w(s sVar, int i5) {
        Z.n nVar;
        C0379u c0379u;
        int ordinal = sVar.Q0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                s n5 = n(sVar);
                if (n5 != null) {
                    return u(n5, i5);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                Z.n nVar2 = sVar.f7933n;
                if (!nVar2.f7945z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                Z.n nVar3 = nVar2.f7937r;
                D t4 = AbstractC1753f.t(sVar);
                loop0: while (true) {
                    nVar = null;
                    if (t4 == null) {
                        break;
                    }
                    if ((((Z.n) t4.I.f5733f).f7936q & 1024) != 0) {
                        while (nVar3 != null) {
                            if ((nVar3.f7935p & 1024) != 0) {
                                Z.n nVar4 = nVar3;
                                P.d dVar = null;
                                while (nVar4 != null) {
                                    if (nVar4 instanceof s) {
                                        nVar = nVar4;
                                        break loop0;
                                    }
                                    if ((nVar4.f7935p & 1024) != 0 && (nVar4 instanceof AbstractC1760m)) {
                                        int i6 = 0;
                                        for (Z.n nVar5 = ((AbstractC1760m) nVar4).f17180B; nVar5 != null; nVar5 = nVar5.f7938s) {
                                            if ((nVar5.f7935p & 1024) != 0) {
                                                i6++;
                                                if (i6 == 1) {
                                                    nVar4 = nVar5;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new P.d(new Z.n[16]);
                                                    }
                                                    if (nVar4 != null) {
                                                        dVar.b(nVar4);
                                                        nVar4 = null;
                                                    }
                                                    dVar.b(nVar5);
                                                }
                                            }
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    nVar4 = AbstractC1753f.f(dVar);
                                }
                            }
                            nVar3 = nVar3.f7937r;
                        }
                    }
                    t4 = t4.s();
                    nVar3 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
                }
                s sVar2 = (s) nVar;
                if (sVar2 == null) {
                    return 1;
                }
                int ordinal2 = sVar2.Q0().ordinal();
                if (ordinal2 == 0) {
                    v(sVar2);
                    return 1;
                }
                if (ordinal2 == 1) {
                    return w(sVar2, i5);
                }
                if (ordinal2 == 2) {
                    return 2;
                }
                if (ordinal2 != 3) {
                    throw new RuntimeException();
                }
                int w4 = w(sVar2, i5);
                int i7 = w4 != 1 ? w4 : 0;
                if (i7 != 0) {
                    return i7;
                }
                v(sVar2);
                return 1;
            }
        }
        return 1;
    }

    public static final boolean x(s sVar) {
        Z.n nVar;
        C0379u c0379u;
        int ordinal = sVar.Q0().ordinal();
        boolean z4 = true;
        if (ordinal != 0) {
            if (ordinal == 1) {
                s n5 = n(sVar);
                if (n5 != null ? e(n5, false, true) : true) {
                    p(sVar);
                }
                z4 = false;
            } else if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                Z.n nVar2 = sVar.f7933n;
                if (!nVar2.f7945z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                Z.n nVar3 = nVar2.f7937r;
                D t4 = AbstractC1753f.t(sVar);
                loop0: while (true) {
                    if (t4 == null) {
                        nVar = null;
                        break;
                    }
                    if ((((Z.n) t4.I.f5733f).f7936q & 1024) != 0) {
                        while (nVar3 != null) {
                            if ((nVar3.f7935p & 1024) != 0) {
                                nVar = nVar3;
                                P.d dVar = null;
                                while (nVar != null) {
                                    if (nVar instanceof s) {
                                        break loop0;
                                    }
                                    if ((nVar.f7935p & 1024) != 0 && (nVar instanceof AbstractC1760m)) {
                                        int i5 = 0;
                                        for (Z.n nVar4 = ((AbstractC1760m) nVar).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                            if ((nVar4.f7935p & 1024) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    nVar = nVar4;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new P.d(new Z.n[16]);
                                                    }
                                                    if (nVar != null) {
                                                        dVar.b(nVar);
                                                        nVar = null;
                                                    }
                                                    dVar.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    nVar = AbstractC1753f.f(dVar);
                                }
                            }
                            nVar3 = nVar3.f7937r;
                        }
                    }
                    t4 = t4.s();
                    nVar3 = (t4 == null || (c0379u = t4.I) == null) ? null : (m0) c0379u.f5732e;
                }
                s sVar2 = (s) nVar;
                if (sVar2 != null) {
                    r Q02 = sVar2.Q0();
                    z4 = D(sVar2, sVar);
                    if (z4 && Q02 != sVar2.Q0()) {
                        A(sVar2);
                    }
                } else {
                    if (((Boolean) ((androidx.compose.ui.focus.b) ((C1842s) AbstractC1753f.u(sVar)).getFocusOwner()).f8446a.invoke(null, null)).booleanValue()) {
                        p(sVar);
                    }
                    z4 = false;
                }
            }
        }
        if (z4) {
            A(sVar);
        }
        return z4;
    }

    public static final boolean y(s sVar, C0076h c0076h) {
        Object[] objArr = new s[16];
        Z.n nVar = sVar.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        P.d dVar = new P.d(new Z.n[16]);
        Z.n nVar2 = nVar.f7938s;
        if (nVar2 == null) {
            AbstractC1753f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        int i5 = 0;
        while (dVar.l()) {
            Z.n nVar3 = (Z.n) dVar.n(dVar.f6367p - 1);
            if ((nVar3.f7936q & 1024) == 0) {
                AbstractC1753f.b(dVar, nVar3);
            } else {
                while (true) {
                    if (nVar3 == null) {
                        break;
                    }
                    if ((nVar3.f7935p & 1024) != 0) {
                        P.d dVar2 = null;
                        while (nVar3 != null) {
                            if (nVar3 instanceof s) {
                                s sVar2 = (s) nVar3;
                                int i6 = i5 + 1;
                                if (objArr.length < i6) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i6, objArr.length * 2));
                                    C3.l.e(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i5] = sVar2;
                                i5 = i6;
                            } else if ((nVar3.f7935p & 1024) != 0 && (nVar3 instanceof AbstractC1760m)) {
                                int i7 = 0;
                                for (Z.n nVar4 = ((AbstractC1760m) nVar3).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            nVar3 = nVar4;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new P.d(new Z.n[16]);
                                            }
                                            if (nVar3 != null) {
                                                dVar2.b(nVar3);
                                                nVar3 = null;
                                            }
                                            dVar2.b(nVar4);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            nVar3 = AbstractC1753f.f(dVar2);
                        }
                    } else {
                        nVar3 = nVar3.f7938s;
                    }
                }
            }
        }
        u uVar = u.f9243n;
        C3.l.f(objArr, "<this>");
        Arrays.sort(objArr, 0, i5, uVar);
        if (i5 > 0) {
            int i8 = i5 - 1;
            do {
                s sVar3 = (s) objArr[i8];
                if (t(sVar3) && a(sVar3, c0076h)) {
                    return true;
                }
                i8--;
            } while (i8 >= 0);
        }
        return false;
    }

    public static final boolean z(s sVar, C0076h c0076h) {
        Object[] objArr = new s[16];
        Z.n nVar = sVar.f7933n;
        if (!nVar.f7945z) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        P.d dVar = new P.d(new Z.n[16]);
        Z.n nVar2 = nVar.f7938s;
        if (nVar2 == null) {
            AbstractC1753f.b(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        int i5 = 0;
        while (dVar.l()) {
            Z.n nVar3 = (Z.n) dVar.n(dVar.f6367p - 1);
            if ((nVar3.f7936q & 1024) == 0) {
                AbstractC1753f.b(dVar, nVar3);
            } else {
                while (true) {
                    if (nVar3 == null) {
                        break;
                    }
                    if ((nVar3.f7935p & 1024) != 0) {
                        P.d dVar2 = null;
                        while (nVar3 != null) {
                            if (nVar3 instanceof s) {
                                s sVar2 = (s) nVar3;
                                int i6 = i5 + 1;
                                if (objArr.length < i6) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i6, objArr.length * 2));
                                    C3.l.e(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i5] = sVar2;
                                i5 = i6;
                            } else if ((nVar3.f7935p & 1024) != 0 && (nVar3 instanceof AbstractC1760m)) {
                                int i7 = 0;
                                for (Z.n nVar4 = ((AbstractC1760m) nVar3).f17180B; nVar4 != null; nVar4 = nVar4.f7938s) {
                                    if ((nVar4.f7935p & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            nVar3 = nVar4;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new P.d(new Z.n[16]);
                                            }
                                            if (nVar3 != null) {
                                                dVar2.b(nVar3);
                                                nVar3 = null;
                                            }
                                            dVar2.b(nVar4);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            nVar3 = AbstractC1753f.f(dVar2);
                        }
                    } else {
                        nVar3 = nVar3.f7938s;
                    }
                }
            }
        }
        u uVar = u.f9243n;
        C3.l.f(objArr, "<this>");
        Arrays.sort(objArr, 0, i5, uVar);
        if (i5 <= 0) {
            return false;
        }
        int i8 = 0;
        do {
            s sVar3 = (s) objArr[i8];
            if (t(sVar3) && k(sVar3, c0076h)) {
                return true;
            }
            i8++;
        } while (i8 < i5);
        return false;
    }
}
