package x0;

import N.C0379u;
import Z.n;
import e1.AbstractC0672c;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.D;
import y0.InterfaceC1759l;
import y0.m0;

/* renamed from: x0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1729d extends InterfaceC1731f, InterfaceC1759l {
    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX WARN: Type inference failed for: r9v0, types: [y0.l, x0.d] */
    @Override // x0.InterfaceC1731f
    default Object i(C1732g c1732g) {
        C0379u c0379u;
        n nVar = ((n) this).f7933n;
        boolean z4 = nVar.f7945z;
        if (!z4) {
            e3.d.X("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z4) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f7937r;
        D t4 = AbstractC1753f.t(this);
        while (t4 != null) {
            if ((((n) t4.I.f5733f).f7936q & 32) != 0) {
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
                                n nVar3 = abstractC1760m.f17180B;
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
                                                r42 = new P.d(new n[16]);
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

    default AbstractC0672c m() {
        return C1727b.f16654a;
    }
}
