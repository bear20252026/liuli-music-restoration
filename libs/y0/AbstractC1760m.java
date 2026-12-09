package y0;

import N.C0379u;

/* renamed from: y0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1760m extends Z.n {

    /* renamed from: A, reason: collision with root package name */
    public final int f17179A = Z.f(this);

    /* renamed from: B, reason: collision with root package name */
    public Z.n f17180B;

    @Override // Z.n
    public final void F0() {
        super.F0();
        for (Z.n nVar = this.f17180B; nVar != null; nVar = nVar.f7938s) {
            nVar.O0(this.f7940u);
            if (!nVar.f7945z) {
                nVar.F0();
            }
        }
    }

    @Override // Z.n
    public final void G0() {
        for (Z.n nVar = this.f17180B; nVar != null; nVar = nVar.f7938s) {
            nVar.G0();
        }
        super.G0();
    }

    @Override // Z.n
    public final void K0() {
        super.K0();
        for (Z.n nVar = this.f17180B; nVar != null; nVar = nVar.f7938s) {
            nVar.K0();
        }
    }

    @Override // Z.n
    public final void L0() {
        for (Z.n nVar = this.f17180B; nVar != null; nVar = nVar.f7938s) {
            nVar.L0();
        }
        super.L0();
    }

    @Override // Z.n
    public final void M0() {
        super.M0();
        for (Z.n nVar = this.f17180B; nVar != null; nVar = nVar.f7938s) {
            nVar.M0();
        }
    }

    @Override // Z.n
    public final void N0(Z.n nVar) {
        this.f7933n = nVar;
        for (Z.n nVar2 = this.f17180B; nVar2 != null; nVar2 = nVar2.f7938s) {
            nVar2.N0(nVar);
        }
    }

    @Override // Z.n
    public final void O0(Y y2) {
        this.f7940u = y2;
        for (Z.n nVar = this.f17180B; nVar != null; nVar = nVar.f7938s) {
            nVar.O0(y2);
        }
    }

    public final void P0(InterfaceC1759l interfaceC1759l) {
        Z.n nVar = ((Z.n) interfaceC1759l).f7933n;
        if (nVar != interfaceC1759l) {
            Z.n nVar2 = interfaceC1759l instanceof Z.n ? (Z.n) interfaceC1759l : null;
            Z.n nVar3 = nVar2 != null ? nVar2.f7937r : null;
            if (nVar != this.f7933n || !C3.l.a(nVar3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node".toString());
            }
            return;
        }
        if (!(!nVar.f7945z)) {
            e3.d.Y("Cannot delegate to an already attached node");
            throw null;
        }
        nVar.N0(this.f7933n);
        int i5 = this.f7935p;
        int g5 = Z.g(nVar);
        nVar.f7935p = g5;
        int i6 = this.f7935p;
        int i7 = g5 & 2;
        if (i7 != 0 && (i6 & 2) != 0 && !(this instanceof InterfaceC1769w)) {
            e3.d.Y("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + nVar);
            throw null;
        }
        nVar.f7938s = this.f17180B;
        this.f17180B = nVar;
        nVar.f7937r = this;
        R0(g5 | i6, false);
        if (this.f7945z) {
            if (i7 == 0 || (i5 & 2) != 0) {
                O0(this.f7940u);
            } else {
                C0379u c0379u = AbstractC1753f.t(this).I;
                this.f7933n.O0(null);
                c0379u.k();
            }
            nVar.F0();
            nVar.L0();
            Z.a(nVar);
        }
    }

    public final void Q0(InterfaceC1759l interfaceC1759l) {
        Z.n nVar = null;
        for (Z.n nVar2 = this.f17180B; nVar2 != null; nVar2 = nVar2.f7938s) {
            if (nVar2 == interfaceC1759l) {
                boolean z4 = nVar2.f7945z;
                if (z4) {
                    m.u uVar = Z.f17130a;
                    if (!z4) {
                        e3.d.Y("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    Z.b(nVar2, -1, 2);
                    nVar2.M0();
                    nVar2.G0();
                }
                nVar2.N0(nVar2);
                nVar2.f7936q = 0;
                if (nVar == null) {
                    this.f17180B = nVar2.f7938s;
                } else {
                    nVar.f7938s = nVar2.f7938s;
                }
                nVar2.f7938s = null;
                nVar2.f7937r = null;
                int i5 = this.f7935p;
                int g5 = Z.g(this);
                R0(g5, true);
                if (this.f7945z && (i5 & 2) != 0 && (g5 & 2) == 0) {
                    C0379u c0379u = AbstractC1753f.t(this).I;
                    this.f7933n.O0(null);
                    c0379u.k();
                    return;
                }
                return;
            }
            nVar = nVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC1759l).toString());
    }

    public final void R0(int i5, boolean z4) {
        Z.n nVar;
        int i6 = this.f7935p;
        this.f7935p = i5;
        if (i6 != i5) {
            Z.n nVar2 = this.f7933n;
            if (nVar2 == this) {
                this.f7936q = i5;
            }
            if (this.f7945z) {
                Z.n nVar3 = this;
                while (nVar3 != null) {
                    i5 |= nVar3.f7935p;
                    nVar3.f7935p = i5;
                    if (nVar3 == nVar2) {
                        break;
                    } else {
                        nVar3 = nVar3.f7937r;
                    }
                }
                if (z4 && nVar3 == nVar2) {
                    i5 = Z.g(nVar2);
                    nVar2.f7935p = i5;
                }
                int i7 = i5 | ((nVar3 == null || (nVar = nVar3.f7938s) == null) ? 0 : nVar.f7936q);
                while (nVar3 != null) {
                    i7 |= nVar3.f7935p;
                    nVar3.f7936q = i7;
                    nVar3 = nVar3.f7937r;
                }
            }
        }
    }
}
