package q;

import C.C0074g;
import N3.AbstractC0419y;
import e0.InterfaceC0660c;
import p3.C1305m;
import w0.InterfaceC1650t;
import x.C1683D;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.InterfaceC1763p;

/* loaded from: classes.dex */
public final class K extends AbstractC1760m implements InterfaceC0660c, y0.l0, InterfaceC1763p, e0.p {

    /* renamed from: C, reason: collision with root package name */
    public e0.r f13708C;

    /* renamed from: D, reason: collision with root package name */
    public final I f13709D;

    /* renamed from: E, reason: collision with root package name */
    public final L f13710E;

    /* renamed from: F, reason: collision with root package name */
    public final M f13711F;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [y0.l, Z.n, q.I] */
    /* JADX WARN: Type inference failed for: r2v1, types: [y0.l, Z.n, q.L] */
    /* JADX WARN: Type inference failed for: r2v2, types: [q.M, y0.l, Z.n] */
    public K(u.l lVar) {
        ?? nVar = new Z.n();
        nVar.f13701A = lVar;
        P0(nVar);
        this.f13709D = nVar;
        ?? nVar2 = new Z.n();
        P0(nVar2);
        this.f13710E = nVar2;
        ?? nVar3 = new Z.n();
        P0(nVar3);
        this.f13711F = nVar3;
        P0(new Z.n());
    }

    @Override // y0.l0
    public final void C(F0.i iVar) {
        e0.r rVar = this.f13708C;
        boolean z4 = false;
        if (rVar != null && rVar.a()) {
            z4 = true;
        }
        I3.d[] dVarArr = F0.s.f2218a;
        F0.t tVar = F0.p.f2199k;
        I3.d dVar = F0.s.f2218a[4];
        tVar.a(iVar, Boolean.valueOf(z4));
        iVar.e(F0.h.f2147u, new F0.a(null, new C1305m(2, this)));
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // y0.InterfaceC1763p
    public final void J(y0.Y y2) {
        this.f13711F.J(y2);
    }

    public final void S0(u.l lVar) {
        u.f fVar;
        I i5 = this.f13709D;
        if (C3.l.a(i5.f13701A, lVar)) {
            return;
        }
        u.l lVar2 = i5.f13701A;
        if (lVar2 != null && (fVar = i5.f13702B) != null) {
            lVar2.b(new u.g(fVar));
        }
        i5.f13702B = null;
        i5.f13701A = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [u.k, java.lang.Object, u.f] */
    @Override // e0.InterfaceC0660c
    public final void U(e0.r rVar) {
        N P02;
        if (C3.l.a(this.f13708C, rVar)) {
            return;
        }
        boolean a5 = rVar.a();
        C1683D c1683d = null;
        if (a5) {
            AbstractC0419y.s(D0(), null, null, new J(this, null), 3);
        }
        if (this.f7945z) {
            AbstractC1753f.o(this);
        }
        I i5 = this.f13709D;
        u.l lVar = i5.f13701A;
        if (lVar != null) {
            if (a5) {
                u.f fVar = i5.f13702B;
                if (fVar != null) {
                    i5.P0(lVar, new u.g(fVar));
                    i5.f13702B = null;
                }
                ?? obj = new Object();
                i5.P0(lVar, obj);
                i5.f13702B = obj;
            } else {
                u.f fVar2 = i5.f13702B;
                if (fVar2 != null) {
                    i5.P0(lVar, new u.g(fVar2));
                    i5.f13702B = null;
                }
            }
        }
        M m2 = this.f13711F;
        if (a5 != m2.f13715A) {
            if (a5) {
                InterfaceC1650t interfaceC1650t = m2.f13716B;
                if (interfaceC1650t != null && interfaceC1650t.J() && (P02 = m2.P0()) != null) {
                    P02.P0(m2.f13716B);
                }
            } else {
                N P03 = m2.P0();
                if (P03 != null) {
                    P03.P0(null);
                }
            }
            m2.f13715A = a5;
        }
        L l5 = this.f13710E;
        if (a5) {
            l5.getClass();
            ?? obj2 = new Object();
            AbstractC1753f.q(l5, new C0074g(obj2, 9, l5));
            C1683D c1683d2 = (C1683D) obj2.f1301n;
            if (c1683d2 != null) {
                c1683d2.b();
                c1683d = c1683d2;
            }
            l5.f13712A = c1683d;
        } else {
            C1683D c1683d3 = l5.f13712A;
            if (c1683d3 != null) {
                c1683d3.c();
            }
            l5.f13712A = null;
        }
        l5.f13713B = a5;
        this.f13708C = rVar;
    }
}
