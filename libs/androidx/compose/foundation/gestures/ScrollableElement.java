package androidx.compose.foundation.gestures;

import Z.n;
import f1.AbstractC0703a;
import q.u0;
import s.C1423f;
import s.C1432j0;
import s.C1435l;
import s.C1459x0;
import s.EnumC1418c0;
import s.F0;
import s.InterfaceC1421e;
import s.InterfaceC1461y0;
import s.Z;
import u.l;
import y0.AbstractC1753f;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ScrollableElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1461y0 f8310b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1418c0 f8311c;

    /* renamed from: d, reason: collision with root package name */
    public final u0 f8312d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8313e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8314f;

    /* renamed from: g, reason: collision with root package name */
    public final Z f8315g;

    /* renamed from: h, reason: collision with root package name */
    public final l f8316h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC1421e f8317i;

    public ScrollableElement(u0 u0Var, InterfaceC1421e interfaceC1421e, Z z4, EnumC1418c0 enumC1418c0, InterfaceC1461y0 interfaceC1461y0, l lVar, boolean z5, boolean z6) {
        this.f8310b = interfaceC1461y0;
        this.f8311c = enumC1418c0;
        this.f8312d = u0Var;
        this.f8313e = z5;
        this.f8314f = z6;
        this.f8315g = z4;
        this.f8316h = lVar;
        this.f8317i = interfaceC1421e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return C3.l.a(this.f8310b, scrollableElement.f8310b) && this.f8311c == scrollableElement.f8311c && C3.l.a(this.f8312d, scrollableElement.f8312d) && this.f8313e == scrollableElement.f8313e && this.f8314f == scrollableElement.f8314f && C3.l.a(this.f8315g, scrollableElement.f8315g) && C3.l.a(this.f8316h, scrollableElement.f8316h) && C3.l.a(this.f8317i, scrollableElement.f8317i);
    }

    public final int hashCode() {
        int hashCode = (this.f8311c.hashCode() + (this.f8310b.hashCode() * 31)) * 31;
        u0 u0Var = this.f8312d;
        int d5 = AbstractC0703a.d(AbstractC0703a.d((hashCode + (u0Var != null ? u0Var.hashCode() : 0)) * 31, 31, this.f8313e), 31, this.f8314f);
        Z z4 = this.f8315g;
        int hashCode2 = (d5 + (z4 != null ? z4.hashCode() : 0)) * 31;
        l lVar = this.f8316h;
        int hashCode3 = (hashCode2 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        InterfaceC1421e interfaceC1421e = this.f8317i;
        return hashCode3 + (interfaceC1421e != null ? interfaceC1421e.hashCode() : 0);
    }

    @Override // y0.Q
    public final n j() {
        boolean z4 = this.f8313e;
        boolean z5 = this.f8314f;
        InterfaceC1461y0 interfaceC1461y0 = this.f8310b;
        return new C1459x0(this.f8312d, this.f8317i, this.f8315g, this.f8311c, interfaceC1461y0, this.f8316h, z4, z5);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        boolean z4;
        boolean z5;
        C1459x0 c1459x0 = (C1459x0) nVar;
        boolean z6 = c1459x0.f14346E;
        boolean z7 = this.f8313e;
        boolean z8 = false;
        if (z6 != z7) {
            c1459x0.f14570Q.f14520o = z7;
            c1459x0.f14567N.f14472A = z7;
            z4 = true;
        } else {
            z4 = false;
        }
        Z z9 = this.f8315g;
        Z z10 = z9 == null ? c1459x0.f14568O : z9;
        F0 f02 = c1459x0.f14569P;
        InterfaceC1461y0 interfaceC1461y0 = f02.f14254a;
        InterfaceC1461y0 interfaceC1461y02 = this.f8310b;
        if (!C3.l.a(interfaceC1461y0, interfaceC1461y02)) {
            f02.f14254a = interfaceC1461y02;
            z8 = true;
        }
        u0 u0Var = this.f8312d;
        f02.f14255b = u0Var;
        EnumC1418c0 enumC1418c0 = f02.f14257d;
        EnumC1418c0 enumC1418c02 = this.f8311c;
        if (enumC1418c0 != enumC1418c02) {
            f02.f14257d = enumC1418c02;
            z8 = true;
        }
        boolean z11 = f02.f14258e;
        boolean z12 = this.f8314f;
        if (z11 != z12) {
            f02.f14258e = z12;
            z5 = true;
        } else {
            z5 = z8;
        }
        f02.f14256c = z10;
        f02.f14259f = c1459x0.f14566M;
        C1435l c1435l = c1459x0.f14571R;
        c1435l.f14486A = enumC1418c02;
        c1435l.f14488C = z12;
        c1435l.f14489D = this.f8317i;
        c1459x0.f14564K = u0Var;
        c1459x0.f14565L = z9;
        C1432j0 c1432j0 = a.f8318a;
        C1423f c1423f = C1423f.f14448s;
        EnumC1418c0 enumC1418c03 = f02.f14257d;
        EnumC1418c0 enumC1418c04 = EnumC1418c0.f14418n;
        c1459x0.a1(c1423f, z7, this.f8316h, enumC1418c03 == enumC1418c04 ? enumC1418c04 : EnumC1418c0.f14419o, z5);
        if (z4) {
            c1459x0.f14573T = null;
            c1459x0.f14574U = null;
            AbstractC1753f.o(c1459x0);
        }
    }
}
