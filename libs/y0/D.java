package y0;

import B2.C0042f;
import C.C0074g;
import N.C0346d;
import N.C0357i0;
import N.C0379u;
import N.C0383w;
import N.InterfaceC0360k;
import N.InterfaceC0385x;
import d0.C0637c;
import f1.AbstractC0703a;
import j0.C0839b;
import j3.C0853D;
import java.util.List;
import p.AbstractC1254i;
import p3.C1305m;
import w0.C1612F;
import w0.InterfaceC1616J;
import z0.AbstractC1798K;
import z0.C1842s;
import z0.O0;

/* loaded from: classes.dex */
public final class D implements InterfaceC0360k, f0, InterfaceC1757j {

    /* renamed from: T, reason: collision with root package name */
    public static final C1747A f16945T = new B("Undefined intrinsics block and it is required");

    /* renamed from: U, reason: collision with root package name */
    public static final C1772z f16946U = new Object();

    /* renamed from: V, reason: collision with root package name */
    public static final I0.o f16947V = new I0.o(16);

    /* renamed from: A, reason: collision with root package name */
    public boolean f16948A;

    /* renamed from: B, reason: collision with root package name */
    public InterfaceC1616J f16949B;

    /* renamed from: C, reason: collision with root package name */
    public C0853D f16950C;

    /* renamed from: D, reason: collision with root package name */
    public T0.b f16951D;

    /* renamed from: E, reason: collision with root package name */
    public T0.k f16952E;

    /* renamed from: F, reason: collision with root package name */
    public O0 f16953F;

    /* renamed from: G, reason: collision with root package name */
    public InterfaceC0385x f16954G;
    public boolean H;
    public final C0379u I;

    /* renamed from: J, reason: collision with root package name */
    public final K f16955J;

    /* renamed from: K, reason: collision with root package name */
    public C1612F f16956K;

    /* renamed from: L, reason: collision with root package name */
    public Y f16957L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f16958M;

    /* renamed from: N, reason: collision with root package name */
    public Z.o f16959N;

    /* renamed from: O, reason: collision with root package name */
    public Z.o f16960O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f16961P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f16962Q;

    /* renamed from: R, reason: collision with root package name */
    public int f16963R;

    /* renamed from: S, reason: collision with root package name */
    public int f16964S;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f16965n;

    /* renamed from: o, reason: collision with root package name */
    public int f16966o;

    /* renamed from: p, reason: collision with root package name */
    public D f16967p;

    /* renamed from: q, reason: collision with root package name */
    public int f16968q;

    /* renamed from: r, reason: collision with root package name */
    public final C0853D f16969r;

    /* renamed from: s, reason: collision with root package name */
    public P.d f16970s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16971t;

    /* renamed from: u, reason: collision with root package name */
    public D f16972u;

    /* renamed from: v, reason: collision with root package name */
    public e0 f16973v;

    /* renamed from: w, reason: collision with root package name */
    public int f16974w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16975x;

    /* renamed from: y, reason: collision with root package name */
    public F0.i f16976y;

    /* renamed from: z, reason: collision with root package name */
    public final P.d f16977z;

    public D(int i5, int i6, boolean z4) {
        this(F0.j.f2156a.addAndGet(1), (i5 & 1) != 0 ? false : z4);
    }

    public static void Q(D d5, boolean z4, int i5) {
        D s5;
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        boolean z5 = (i5 & 2) != 0;
        boolean z6 = (i5 & 4) != 0;
        if (d5.f16967p == null) {
            e3.d.Y("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        e0 e0Var = d5.f16973v;
        if (e0Var == null || d5.f16975x || d5.f16965n) {
            return;
        }
        ((C1842s) e0Var).A(d5, true, z4, z5);
        if (z6) {
            I i6 = d5.f16955J.f17055s;
            C3.l.c(i6);
            K k5 = i6.f17002K;
            D s6 = k5.f17037a.s();
            int i7 = k5.f17037a.f16963R;
            if (s6 == null || i7 == 3) {
                return;
            }
            while (s6.f16963R == i7 && (s5 = s6.s()) != null) {
                s6 = s5;
            }
            int c5 = AbstractC1254i.c(i7);
            if (c5 == 0) {
                if (s6.f16967p != null) {
                    Q(s6, z4, 6);
                    return;
                } else {
                    S(s6, z4, 6);
                    return;
                }
            }
            if (c5 != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            if (s6.f16967p != null) {
                s6.P(z4);
            } else {
                s6.R(z4);
            }
        }
    }

    public static void S(D d5, boolean z4, int i5) {
        e0 e0Var;
        D s5;
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        boolean z5 = (i5 & 2) != 0;
        boolean z6 = (i5 & 4) != 0;
        if (d5.f16975x || d5.f16965n || (e0Var = d5.f16973v) == null) {
            return;
        }
        ((C1842s) e0Var).A(d5, false, z4, z5);
        if (z6) {
            K k5 = d5.f16955J.f17054r.f17028T;
            D s6 = k5.f17037a.s();
            int i6 = k5.f17037a.f16963R;
            if (s6 == null || i6 == 3) {
                return;
            }
            while (s6.f16963R == i6 && (s5 = s6.s()) != null) {
                s6 = s5;
            }
            int c5 = AbstractC1254i.c(i6);
            if (c5 == 0) {
                S(s6, z4, 6);
            } else {
                if (c5 != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
                }
                s6.R(z4);
            }
        }
    }

    public static void T(D d5) {
        int i5 = C.f16944a[AbstractC1254i.c(d5.f16955J.f17039c)];
        K k5 = d5.f16955J;
        if (i5 != 1) {
            throw new IllegalStateException("Unexpected state ".concat(AbstractC0703a.s(k5.f17039c)));
        }
        if (k5.f17043g) {
            Q(d5, true, 6);
            return;
        }
        if (k5.f17044h) {
            d5.P(true);
        }
        if (k5.f17040d) {
            S(d5, true, 6);
        } else if (k5.f17041e) {
            d5.R(true);
        }
    }

    public final void A() {
        if (this.f16967p != null) {
            Q(this, false, 7);
        } else {
            S(this, false, 7);
        }
    }

    public final void B() {
        this.f16976y = null;
        ((C1842s) G.a(this)).C();
    }

    public final void C() {
        D d5;
        if (this.f16968q > 0) {
            this.f16971t = true;
        }
        if (!this.f16965n || (d5 = this.f16972u) == null) {
            return;
        }
        d5.C();
    }

    @Override // y0.f0
    public final boolean D() {
        return E();
    }

    public final boolean E() {
        return this.f16973v != null;
    }

    public final boolean F() {
        return this.f16955J.f17054r.f17015E;
    }

    public final Boolean G() {
        I i5 = this.f16955J.f17055s;
        if (i5 != null) {
            return Boolean.valueOf(i5.f16996C);
        }
        return null;
    }

    public final void H() {
        D s5;
        if (this.f16963R == 3) {
            g();
        }
        I i5 = this.f16955J.f17055s;
        C3.l.c(i5);
        try {
            i5.f17003s = true;
            if (!i5.f17007w) {
                e3.d.Y("replace() called on item that was not placed");
                throw null;
            }
            i5.f17001J = false;
            boolean z4 = i5.f16996C;
            i5.E0(i5.f17010z, i5.f16994A, i5.f16995B);
            if (z4 && !i5.f17001J && (s5 = i5.f17002K.f17037a.s()) != null) {
                s5.P(false);
            }
        } finally {
            i5.f17003s = false;
        }
    }

    public final void I(int i5, int i6, int i7) {
        if (i5 == i6) {
            return;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = i5 > i6 ? i5 + i8 : i5;
            int i10 = i5 > i6 ? i6 + i8 : (i6 + i7) - 2;
            C0853D c0853d = this.f16969r;
            Object n5 = ((P.d) c0853d.f10393n).n(i9);
            B3.a aVar = (B3.a) c0853d.f10394o;
            aVar.a();
            ((P.d) c0853d.f10393n).a(i10, (D) n5);
            aVar.a();
        }
        L();
        C();
        A();
    }

    public final void J(D d5) {
        if (d5.f16955J.f17050n > 0) {
            this.f16955J.b(r0.f17050n - 1);
        }
        if (this.f16973v != null) {
            d5.i();
        }
        d5.f16972u = null;
        ((Y) d5.I.f5731d).f17112B = null;
        if (d5.f16965n) {
            this.f16968q--;
            P.d dVar = (P.d) d5.f16969r.f10393n;
            int i5 = dVar.f6367p;
            if (i5 > 0) {
                Object[] objArr = dVar.f6365n;
                int i6 = 0;
                do {
                    ((Y) ((D) objArr[i6]).I.f5731d).f17112B = null;
                    i6++;
                } while (i6 < i5);
            }
        }
        C();
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final void K() {
        Z.n nVar;
        C0379u c0379u = this.I;
        C1766t c1766t = (C1766t) c0379u.f5730c;
        boolean h5 = Z.h(128);
        if (h5) {
            nVar = c1766t.f17201Y;
        } else {
            nVar = c1766t.f17201Y.f7937r;
            if (nVar == null) {
                return;
            }
        }
        g0.O o5 = Y.f17106T;
        for (Z.n Z02 = c1766t.Z0(h5); Z02 != null && (Z02.f7936q & 128) != 0; Z02 = Z02.f7938s) {
            if ((Z02.f7935p & 128) != 0) {
                AbstractC1760m abstractC1760m = Z02;
                ?? r7 = 0;
                while (abstractC1760m != 0) {
                    if (abstractC1760m instanceof InterfaceC1768v) {
                        ((InterfaceC1768v) abstractC1760m).h0((C1766t) c0379u.f5730c);
                    } else if ((abstractC1760m.f7935p & 128) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                        Z.n nVar2 = abstractC1760m.f17180B;
                        int i5 = 0;
                        abstractC1760m = abstractC1760m;
                        r7 = r7;
                        while (nVar2 != null) {
                            if ((nVar2.f7935p & 128) != 0) {
                                i5++;
                                r7 = r7;
                                if (i5 == 1) {
                                    abstractC1760m = nVar2;
                                } else {
                                    if (r7 == 0) {
                                        r7 = new P.d(new Z.n[16]);
                                    }
                                    if (abstractC1760m != 0) {
                                        r7.b(abstractC1760m);
                                        abstractC1760m = 0;
                                    }
                                    r7.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f7938s;
                            abstractC1760m = abstractC1760m;
                            r7 = r7;
                        }
                        if (i5 == 1) {
                        }
                    }
                    abstractC1760m = AbstractC1753f.f(r7);
                }
            }
            if (Z02 == nVar) {
                return;
            }
        }
    }

    public final void L() {
        if (!this.f16965n) {
            this.f16948A = true;
            return;
        }
        D s5 = s();
        if (s5 != null) {
            s5.L();
        }
    }

    public final void M() {
        C0853D c0853d = this.f16969r;
        int i5 = ((P.d) c0853d.f10393n).f6367p;
        while (true) {
            i5--;
            P.d dVar = (P.d) c0853d.f10393n;
            if (-1 >= i5) {
                dVar.g();
                ((B3.a) c0853d.f10394o).a();
                return;
            }
            J((D) dVar.f6365n[i5]);
        }
    }

    public final void N(int i5, int i6) {
        if (i6 < 0) {
            e3.d.X("count (" + i6 + ") must be greater than 0");
            throw null;
        }
        int i7 = (i6 + i5) - 1;
        if (i5 > i7) {
            return;
        }
        while (true) {
            C0853D c0853d = this.f16969r;
            J((D) ((P.d) c0853d.f10393n).f6365n[i7]);
            Object n5 = ((P.d) c0853d.f10393n).n(i7);
            ((B3.a) c0853d.f10394o).a();
            if (i7 == i5) {
                return;
            } else {
                i7--;
            }
        }
    }

    public final void O() {
        D s5;
        if (this.f16963R == 3) {
            g();
        }
        J j5 = this.f16955J.f17054r;
        j5.getClass();
        try {
            j5.f17029s = true;
            if (!j5.f17033w) {
                e3.d.Y("replace called on unplaced item");
                throw null;
            }
            boolean z4 = j5.f17015E;
            j5.F0(j5.f17035y, j5.f17012B, j5.f17036z, j5.f17011A);
            if (z4 && !j5.f17021M && (s5 = j5.f17028T.f17037a.s()) != null) {
                s5.R(false);
            }
        } finally {
            j5.f17029s = false;
        }
    }

    public final void P(boolean z4) {
        e0 e0Var;
        if (this.f16965n || (e0Var = this.f16973v) == null) {
            return;
        }
        ((C1842s) e0Var).B(this, true, z4);
    }

    public final void R(boolean z4) {
        e0 e0Var;
        if (this.f16965n || (e0Var = this.f16973v) == null) {
            return;
        }
        ((C1842s) e0Var).B(this, false, z4);
    }

    public final void U() {
        P.d v4 = v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d5 = (D) objArr[i6];
                int i7 = d5.f16964S;
                d5.f16963R = i7;
                if (i7 != 3) {
                    d5.U();
                }
                i6++;
            } while (i6 < i5);
        }
    }

    public final void V(T0.b bVar) {
        if (C3.l.a(this.f16951D, bVar)) {
            return;
        }
        this.f16951D = bVar;
        A();
        D s5 = s();
        if (s5 != null) {
            s5.y();
        }
        z();
        for (Z.n nVar = (Z.n) this.I.f5733f; nVar != null; nVar = nVar.f7938s) {
            if ((nVar.f7935p & 16) != 0) {
                ((j0) nVar).n();
            } else if (nVar instanceof C0637c) {
                ((C0637c) nVar).P0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void W(T0.k kVar) {
        if (this.f16952E != kVar) {
            this.f16952E = kVar;
            A();
            D s5 = s();
            if (s5 != null) {
                s5.y();
            }
            z();
            Z.n nVar = (Z.n) this.I.f5733f;
            if ((nVar.f7936q & 4) != 0) {
                while (nVar != null) {
                    if ((nVar.f7935p & 4) != 0) {
                        AbstractC1760m abstractC1760m = nVar;
                        ?? r22 = 0;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof InterfaceC1762o) {
                                InterfaceC1762o interfaceC1762o = (InterfaceC1762o) abstractC1760m;
                                if (interfaceC1762o instanceof C0637c) {
                                    ((C0637c) interfaceC1762o).P0();
                                }
                            } else if ((abstractC1760m.f7935p & 4) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar2 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r22 = r22;
                                while (nVar2 != null) {
                                    if ((nVar2.f7935p & 4) != 0) {
                                        i5++;
                                        r22 = r22;
                                        if (i5 == 1) {
                                            abstractC1760m = nVar2;
                                        } else {
                                            if (r22 == 0) {
                                                r22 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r22.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r22.b(nVar2);
                                        }
                                    }
                                    nVar2 = nVar2.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r22 = r22;
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1760m = AbstractC1753f.f(r22);
                        }
                    }
                    if ((nVar.f7936q & 4) == 0) {
                        return;
                    } else {
                        nVar = nVar.f7938s;
                    }
                }
            }
        }
    }

    public final void X(D d5) {
        if (C3.l.a(d5, this.f16967p)) {
            return;
        }
        this.f16967p = d5;
        if (d5 != null) {
            K k5 = this.f16955J;
            if (k5.f17055s == null) {
                k5.f17055s = new I(k5);
            }
            C0379u c0379u = this.I;
            Y y2 = ((C1766t) c0379u.f5730c).f17111A;
            for (Y y4 = (Y) c0379u.f5731d; !C3.l.a(y4, y2) && y4 != null; y4 = y4.f17111A) {
                y4.S0();
            }
        }
        A();
    }

    public final void Y(InterfaceC1616J interfaceC1616J) {
        if (C3.l.a(this.f16949B, interfaceC1616J)) {
            return;
        }
        this.f16949B = interfaceC1616J;
        C0853D c0853d = this.f16950C;
        if (c0853d != null) {
            ((C0357i0) c0853d.f10394o).setValue(interfaceC1616J);
        }
        A();
    }

    public final void Z(Z.o oVar) {
        if (!(!this.f16965n || this.f16959N == Z.l.f7932b)) {
            e3.d.X("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (!(!this.f16962Q)) {
            e3.d.X("modifier is updated when deactivated");
            throw null;
        }
        if (E()) {
            d(oVar);
        } else {
            this.f16960O = oVar;
        }
    }

    @Override // N.InterfaceC0360k
    public final void a() {
        if (!E()) {
            e3.d.X("onReuse is only expected on attached node");
            throw null;
        }
        C1612F c1612f = this.f16956K;
        if (c1612f != null) {
            c1612f.f(false);
        }
        boolean z4 = this.f16962Q;
        C0379u c0379u = this.I;
        if (z4) {
            this.f16962Q = false;
            B();
        } else {
            for (Z.n nVar = (m0) c0379u.f5732e; nVar != null; nVar = nVar.f7937r) {
                if (nVar.f7945z) {
                    nVar.K0();
                }
            }
            Z.n nVar2 = (m0) c0379u.f5732e;
            for (Z.n nVar3 = nVar2; nVar3 != null; nVar3 = nVar3.f7937r) {
                if (nVar3.f7945z) {
                    nVar3.M0();
                }
            }
            while (nVar2 != null) {
                if (nVar2.f7945z) {
                    nVar2.G0();
                }
                nVar2 = nVar2.f7937r;
            }
        }
        this.f16966o = F0.j.f2156a.addAndGet(1);
        for (Z.n nVar4 = (Z.n) c0379u.f5733f; nVar4 != null; nVar4 = nVar4.f7938s) {
            nVar4.F0();
        }
        c0379u.i();
        T(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void a0(O0 o02) {
        if (C3.l.a(this.f16953F, o02)) {
            return;
        }
        this.f16953F = o02;
        Z.n nVar = (Z.n) this.I.f5733f;
        if ((nVar.f7936q & 16) != 0) {
            while (nVar != null) {
                if ((nVar.f7935p & 16) != 0) {
                    AbstractC1760m abstractC1760m = nVar;
                    ?? r32 = 0;
                    while (abstractC1760m != 0) {
                        if (abstractC1760m instanceof j0) {
                            ((j0) abstractC1760m).i0();
                        } else if ((abstractC1760m.f7935p & 16) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                            Z.n nVar2 = abstractC1760m.f17180B;
                            int i5 = 0;
                            abstractC1760m = abstractC1760m;
                            r32 = r32;
                            while (nVar2 != null) {
                                if ((nVar2.f7935p & 16) != 0) {
                                    i5++;
                                    r32 = r32;
                                    if (i5 == 1) {
                                        abstractC1760m = nVar2;
                                    } else {
                                        if (r32 == 0) {
                                            r32 = new P.d(new Z.n[16]);
                                        }
                                        if (abstractC1760m != 0) {
                                            r32.b(abstractC1760m);
                                            abstractC1760m = 0;
                                        }
                                        r32.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f7938s;
                                abstractC1760m = abstractC1760m;
                                r32 = r32;
                            }
                            if (i5 == 1) {
                            }
                        }
                        abstractC1760m = AbstractC1753f.f(r32);
                    }
                }
                if ((nVar.f7936q & 16) == 0) {
                    return;
                } else {
                    nVar = nVar.f7938s;
                }
            }
        }
    }

    @Override // N.InterfaceC0360k
    public final void b() {
        C1612F c1612f = this.f16956K;
        if (c1612f != null) {
            c1612f.b();
        }
        C0379u c0379u = this.I;
        Y y2 = ((C1766t) c0379u.f5730c).f17111A;
        for (Y y4 = (Y) c0379u.f5731d; !C3.l.a(y4, y2) && y4 != null; y4 = y4.f17111A) {
            y4.f17113C = true;
            y4.f17124P.a();
            if (y4.f17126R != null) {
                if (y4.f17127S != null) {
                    y4.f17127S = null;
                }
                y4.t1(null, false);
                y4.f17128y.R(false);
            }
        }
    }

    public final void b0() {
        if (this.f16968q <= 0 || !this.f16971t) {
            return;
        }
        int i5 = 0;
        this.f16971t = false;
        P.d dVar = this.f16970s;
        if (dVar == null) {
            dVar = new P.d(new D[16]);
            this.f16970s = dVar;
        }
        dVar.g();
        P.d dVar2 = (P.d) this.f16969r.f10393n;
        int i6 = dVar2.f6367p;
        if (i6 > 0) {
            Object[] objArr = dVar2.f6365n;
            do {
                D d5 = (D) objArr[i5];
                if (d5.f16965n) {
                    dVar.c(dVar.f6367p, d5.v());
                } else {
                    dVar.b(d5);
                }
                i5++;
            } while (i5 < i6);
        }
        K k5 = this.f16955J;
        k5.f17054r.I = true;
        I i7 = k5.f17055s;
        if (i7 != null) {
            i7.f16999F = true;
        }
    }

    @Override // N.InterfaceC0360k
    public final void c() {
        C1612F c1612f = this.f16956K;
        if (c1612f != null) {
            c1612f.f(true);
        }
        this.f16962Q = true;
        C0379u c0379u = this.I;
        for (Z.n nVar = (m0) c0379u.f5732e; nVar != null; nVar = nVar.f7937r) {
            if (nVar.f7945z) {
                nVar.K0();
            }
        }
        Z.n nVar2 = (m0) c0379u.f5732e;
        for (Z.n nVar3 = nVar2; nVar3 != null; nVar3 = nVar3.f7937r) {
            if (nVar3.f7945z) {
                nVar3.M0();
            }
        }
        while (nVar2 != null) {
            if (nVar2.f7945z) {
                nVar2.G0();
            }
            nVar2 = nVar2.f7937r;
        }
        if (E()) {
            B();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b9, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bf, code lost:
    
        if (r3 >= r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c1, code lost:
    
        if (r8 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c3, code lost:
    
        if (r4 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c7, code lost:
    
        if (r5.f16960O == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c9, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ca, code lost:
    
        r6.j(r3, r8, r9, r4, r0 ^ 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        e3.d.Z("structuralUpdate requires a non-null tail");
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00db, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00dc, code lost:
    
        e3.d.Z("expected prior modifier list to be non-empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00df, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0157  */
    /* JADX WARN: Type inference failed for: r1v14, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v0, types: [N.u] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(Z.o r15) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.D.d(Z.o):void");
    }

    public final void e(e0 e0Var) {
        D d5;
        if (!(this.f16973v == null)) {
            e3.d.Y("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        D d6 = this.f16972u;
        if (d6 != null && !C3.l.a(d6.f16973v, e0Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(e0Var);
            sb.append(") than the parent's owner(");
            D s5 = s();
            sb.append(s5 != null ? s5.f16973v : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            D d7 = this.f16972u;
            sb.append(d7 != null ? d7.h(0) : null);
            e3.d.Y(sb.toString());
            throw null;
        }
        D s6 = s();
        K k5 = this.f16955J;
        if (s6 == null) {
            k5.f17054r.f17015E = true;
            I i5 = k5.f17055s;
            if (i5 != null) {
                i5.f16996C = true;
            }
        }
        C0379u c0379u = this.I;
        ((Y) c0379u.f5731d).f17112B = s6 != null ? (C1766t) s6.I.f5730c : null;
        this.f16973v = e0Var;
        this.f16974w = (s6 != null ? s6.f16974w : -1) + 1;
        Z.o oVar = this.f16960O;
        if (oVar != null) {
            d(oVar);
        }
        this.f16960O = null;
        if (c0379u.f(8)) {
            B();
        }
        e0Var.getClass();
        D d8 = this.f16972u;
        if (d8 == null || (d5 = d8.f16967p) == null) {
            d5 = this.f16967p;
        }
        X(d5);
        if (this.f16967p == null && c0379u.f(512)) {
            X(this);
        }
        if (!this.f16962Q) {
            for (Z.n nVar = (Z.n) c0379u.f5733f; nVar != null; nVar = nVar.f7938s) {
                nVar.F0();
            }
        }
        P.d dVar = (P.d) this.f16969r.f10393n;
        int i6 = dVar.f6367p;
        if (i6 > 0) {
            Object[] objArr = dVar.f6365n;
            int i7 = 0;
            do {
                ((D) objArr[i7]).e(e0Var);
                i7++;
            } while (i7 < i6);
        }
        if (!this.f16962Q) {
            c0379u.i();
        }
        A();
        if (s6 != null) {
            s6.A();
        }
        Y y2 = ((C1766t) c0379u.f5730c).f17111A;
        for (Y y4 = (Y) c0379u.f5731d; !C3.l.a(y4, y2) && y4 != null; y4 = y4.f17111A) {
            y4.t1(y4.f17115E, true);
            d0 d0Var = y4.f17126R;
            if (d0Var != null) {
                d0Var.invalidate();
            }
        }
        k5.h();
        if (this.f16962Q) {
            return;
        }
        Z.n nVar2 = (Z.n) c0379u.f5733f;
        if ((nVar2.f7936q & 7168) != 0) {
            while (nVar2 != null) {
                int i8 = nVar2.f7935p;
                if (((i8 & 4096) != 0) | ((i8 & 1024) != 0) | ((i8 & 2048) != 0)) {
                    Z.a(nVar2);
                }
                nVar2 = nVar2.f7938s;
            }
        }
    }

    public final void f() {
        this.f16964S = this.f16963R;
        this.f16963R = 3;
        P.d v4 = v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d5 = (D) objArr[i6];
                if (d5.f16963R != 3) {
                    d5.f();
                }
                i6++;
            } while (i6 < i5);
        }
    }

    public final void g() {
        this.f16964S = this.f16963R;
        this.f16963R = 3;
        P.d v4 = v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d5 = (D) objArr[i6];
                if (d5.f16963R == 2) {
                    d5.g();
                }
                i6++;
            } while (i6 < i5);
        }
    }

    public final String h(int i5) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        P.d v4 = v();
        int i7 = v4.f6367p;
        if (i7 > 0) {
            Object[] objArr = v4.f6365n;
            int i8 = 0;
            do {
                sb.append(((D) objArr[i8]).h(i5 + 1));
                i8++;
            } while (i8 < i7);
        }
        String sb2 = sb.toString();
        if (i5 != 0) {
            return sb2;
        }
        String substring = sb2.substring(0, sb2.length() - 1);
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final void i() {
        E e5;
        e0 e0Var = this.f16973v;
        if (e0Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            D s5 = s();
            sb.append(s5 != null ? s5.h(0) : null);
            e3.d.Z(sb.toString());
            throw null;
        }
        D s6 = s();
        K k5 = this.f16955J;
        if (s6 != null) {
            s6.y();
            s6.A();
            k5.f17054r.f17034x = 3;
            I i5 = k5.f17055s;
            if (i5 != null) {
                i5.f17006v = 3;
            }
        }
        E e6 = k5.f17054r.f17017G;
        e6.f16979b = true;
        e6.f16980c = false;
        e6.f16982e = false;
        e6.f16981d = false;
        e6.f16983f = false;
        e6.f16984g = false;
        e6.f16985h = null;
        I i6 = k5.f17055s;
        if (i6 != null && (e5 = i6.f16997D) != null) {
            e5.f16979b = true;
            e5.f16980c = false;
            e5.f16982e = false;
            e5.f16981d = false;
            e5.f16983f = false;
            e5.f16984g = false;
            e5.f16985h = null;
        }
        C0379u c0379u = this.I;
        if (c0379u.f(8)) {
            B();
        }
        Z.n nVar = (m0) c0379u.f5732e;
        for (Z.n nVar2 = nVar; nVar2 != null; nVar2 = nVar2.f7937r) {
            if (nVar2.f7945z) {
                nVar2.M0();
            }
        }
        this.f16975x = true;
        P.d dVar = (P.d) this.f16969r.f10393n;
        int i7 = dVar.f6367p;
        if (i7 > 0) {
            Object[] objArr = dVar.f6365n;
            int i8 = 0;
            do {
                ((D) objArr[i8]).i();
                i8++;
            } while (i8 < i7);
        }
        this.f16975x = false;
        while (nVar != null) {
            if (nVar.f7945z) {
                nVar.G0();
            }
            nVar = nVar.f7937r;
        }
        C1842s c1842s = (C1842s) e0Var;
        P p4 = c1842s.f17656T;
        C0853D c0853d = p4.f17075b;
        ((C0042f) c0853d.f10393n).o(this);
        ((C0042f) c0853d.f10394o).o(this);
        ((P.d) p4.f17078e.f10393n).m(this);
        c1842s.f17648L = true;
        this.f16973v = null;
        X(null);
        this.f16974w = 0;
        J j5 = k5.f17054r;
        j5.f17031u = Integer.MAX_VALUE;
        j5.f17030t = Integer.MAX_VALUE;
        j5.f17015E = false;
        I i9 = k5.f17055s;
        if (i9 != null) {
            i9.f17005u = Integer.MAX_VALUE;
            i9.f17004t = Integer.MAX_VALUE;
            i9.f16996C = false;
        }
    }

    public final void j(g0.r rVar, C0839b c0839b) {
        ((Y) this.I.f5731d).P0(rVar, c0839b);
    }

    public final void k() {
        if (this.f16967p != null) {
            Q(this, false, 5);
        } else {
            S(this, false, 5);
        }
        J j5 = this.f16955J.f17054r;
        T0.a aVar = j5.f17032v ? new T0.a(j5.f16037q) : null;
        if (aVar != null) {
            e0 e0Var = this.f16973v;
            if (e0Var != null) {
                ((C1842s) e0Var).v(this, aVar.f7189a);
                return;
            }
            return;
        }
        e0 e0Var2 = this.f16973v;
        if (e0Var2 != null) {
            ((C1842s) e0Var2).u(true);
        }
    }

    public final List l() {
        I i5 = this.f16955J.f17055s;
        C3.l.c(i5);
        K k5 = i5.f17002K;
        k5.f17037a.n();
        boolean z4 = i5.f16999F;
        P.d dVar = i5.f16998E;
        if (!z4) {
            return dVar.f();
        }
        D d5 = k5.f17037a;
        P.d v4 = d5.v();
        int i6 = v4.f6367p;
        if (i6 > 0) {
            Object[] objArr = v4.f6365n;
            int i7 = 0;
            do {
                D d6 = (D) objArr[i7];
                if (dVar.f6367p <= i7) {
                    I i8 = d6.f16955J.f17055s;
                    C3.l.c(i8);
                    dVar.b(i8);
                } else {
                    I i9 = d6.f16955J.f17055s;
                    C3.l.c(i9);
                    Object[] objArr2 = dVar.f6365n;
                    Object obj = objArr2[i7];
                    objArr2[i7] = i9;
                }
                i7++;
            } while (i7 < i6);
        }
        dVar.o(d5.n().size(), dVar.f6367p);
        i5.f16999F = false;
        return dVar.f();
    }

    public final List m() {
        return this.f16955J.f17054r.q0();
    }

    public final List n() {
        return v().f();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [C3.w, java.lang.Object] */
    public final F0.i o() {
        if (!E() || this.f16962Q) {
            return null;
        }
        if (!this.I.f(8) || this.f16976y != null) {
            return this.f16976y;
        }
        ?? obj = new Object();
        obj.f1301n = new F0.i();
        g0 snapshotObserver = ((C1842s) G.a(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f17160d, new C0074g(this, 12, obj));
        F0.i iVar = (F0.i) obj.f1301n;
        this.f16976y = iVar;
        return iVar;
    }

    public final List p() {
        return ((P.d) this.f16969r.f10393n).f();
    }

    public final int q() {
        int i5;
        I i6 = this.f16955J.f17055s;
        if (i6 == null || (i5 = i6.f17006v) == 0) {
            return 3;
        }
        return i5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, j3.D] */
    public final C0853D r() {
        C0853D c0853d = this.f16950C;
        if (c0853d != null) {
            return c0853d;
        }
        InterfaceC1616J interfaceC1616J = this.f16949B;
        ?? obj = new Object();
        obj.f10393n = this;
        obj.f10394o = C0346d.Q(interfaceC1616J, N.V.f5595s);
        this.f16950C = obj;
        return obj;
    }

    public final D s() {
        D d5 = this.f16972u;
        while (d5 != null && d5.f16965n) {
            d5 = d5.f16972u;
        }
        return d5;
    }

    public final int t() {
        return this.f16955J.f17054r.f17031u;
    }

    public final String toString() {
        return AbstractC1798K.x(this) + " children: " + n().size() + " measurePolicy: " + this.f16949B;
    }

    public final P.d u() {
        boolean z4 = this.f16948A;
        P.d dVar = this.f16977z;
        if (z4) {
            dVar.g();
            dVar.c(dVar.f6367p, v());
            dVar.p(f16947V);
            this.f16948A = false;
        }
        return dVar;
    }

    public final P.d v() {
        b0();
        if (this.f16968q == 0) {
            return (P.d) this.f16969r.f10393n;
        }
        P.d dVar = this.f16970s;
        C3.l.c(dVar);
        return dVar;
    }

    public final void w(long j5, r rVar, boolean z4, boolean z5) {
        C0379u c0379u = this.I;
        Y y2 = (Y) c0379u.f5731d;
        g0.O o5 = Y.f17106T;
        ((Y) c0379u.f5731d).b1(Y.f17109W, y2.U0(j5, true), rVar, z4, z5);
    }

    public final void x(int i5, D d5) {
        if (!(d5.f16972u == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(d5);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            D d6 = d5.f16972u;
            sb.append(d6 != null ? d6.h(0) : null);
            e3.d.Y(sb.toString());
            throw null;
        }
        if (d5.f16973v != null) {
            e3.d.Y("Cannot insert " + d5 + " because it already has an owner. This tree: " + h(0) + " Other tree: " + d5.h(0));
            throw null;
        }
        d5.f16972u = this;
        C0853D c0853d = this.f16969r;
        ((P.d) c0853d.f10393n).a(i5, d5);
        ((B3.a) c0853d.f10394o).a();
        L();
        if (d5.f16965n) {
            this.f16968q++;
        }
        C();
        e0 e0Var = this.f16973v;
        if (e0Var != null) {
            d5.e(e0Var);
        }
        if (d5.f16955J.f17050n > 0) {
            K k5 = this.f16955J;
            k5.b(k5.f17050n + 1);
        }
    }

    public final void y() {
        if (this.f16958M) {
            C0379u c0379u = this.I;
            Y y2 = (C1766t) c0379u.f5730c;
            Y y4 = ((Y) c0379u.f5731d).f17112B;
            this.f16957L = null;
            while (true) {
                if (C3.l.a(y2, y4)) {
                    break;
                }
                if ((y2 != null ? y2.f17126R : null) != null) {
                    this.f16957L = y2;
                    break;
                }
                y2 = y2 != null ? y2.f17112B : null;
            }
        }
        Y y5 = this.f16957L;
        if (y5 != null && y5.f17126R == null) {
            e3.d.Z("layer was not set");
            throw null;
        }
        if (y5 != null) {
            y5.d1();
            return;
        }
        D s5 = s();
        if (s5 != null) {
            s5.y();
        }
    }

    public final void z() {
        C0379u c0379u = this.I;
        Y y2 = (Y) c0379u.f5731d;
        C1766t c1766t = (C1766t) c0379u.f5730c;
        while (y2 != c1766t) {
            C3.l.d(y2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C1771y c1771y = (C1771y) y2;
            d0 d0Var = c1771y.f17126R;
            if (d0Var != null) {
                d0Var.invalidate();
            }
            y2 = c1771y.f17111A;
        }
        d0 d0Var2 = ((C1766t) c0379u.f5730c).f17126R;
        if (d0Var2 != null) {
            d0Var2.invalidate();
        }
    }

    public D(int i5, boolean z4) {
        this.f16965n = z4;
        this.f16966o = i5;
        this.f16969r = new C0853D(new P.d(new D[16]), new C1305m(11, this));
        this.f16977z = new P.d(new D[16]);
        this.f16948A = true;
        this.f16949B = f16945T;
        this.f16951D = G.f16990a;
        this.f16952E = T0.k.f7205n;
        this.f16953F = f16946U;
        InterfaceC0385x.f5778d.getClass();
        this.f16954G = C0383w.f5768b;
        this.f16963R = 3;
        this.f16964S = 3;
        this.I = new C0379u(this);
        this.f16955J = new K(this);
        this.f16958M = true;
        this.f16959N = Z.l.f7932b;
    }
}
