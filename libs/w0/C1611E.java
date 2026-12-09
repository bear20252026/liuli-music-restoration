package w0;

import N.C0379u;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.n0;
import y0.o0;
import z0.C1842s;

/* renamed from: w0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1611E implements InterfaceC1630Y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1612F f16006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16007b;

    public C1611E(C1612F c1612f, Object obj) {
        this.f16006a = c1612f;
        this.f16007b = obj;
    }

    @Override // w0.InterfaceC1630Y
    public final void a() {
        C1612F c1612f = this.f16006a;
        c1612f.e();
        y0.D d5 = (y0.D) c1612f.f16020w.remove(this.f16007b);
        if (d5 != null) {
            if (c1612f.f16009B <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose".toString());
            }
            y0.D d6 = c1612f.f16011n;
            int indexOf = d6.p().indexOf(d5);
            int size = d6.p().size();
            int i5 = c1612f.f16009B;
            if (indexOf < size - i5) {
                throw new IllegalStateException("Item is not in pre-composed item range".toString());
            }
            c1612f.f16008A++;
            c1612f.f16009B = i5 - 1;
            int size2 = (d6.p().size() - c1612f.f16009B) - c1612f.f16008A;
            d6.f16975x = true;
            d6.I(indexOf, size2, 1);
            d6.f16975x = false;
            c1612f.d(size2);
        }
    }

    @Override // w0.InterfaceC1630Y
    public final int b() {
        y0.D d5 = (y0.D) this.f16006a.f16020w.get(this.f16007b);
        if (d5 != null) {
            return d5.n().size();
        }
        return 0;
    }

    @Override // w0.InterfaceC1630Y
    public final void c(long j5, int i5) {
        C1612F c1612f = this.f16006a;
        y0.D d5 = (y0.D) c1612f.f16020w.get(this.f16007b);
        if (d5 == null || !d5.E()) {
            return;
        }
        int size = d5.n().size();
        if (i5 < 0 || i5 >= size) {
            throw new IndexOutOfBoundsException("Index (" + i5 + ") is out of bound of [0, " + size + ')');
        }
        if (!(!d5.F())) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed".toString());
        }
        y0.D d6 = c1612f.f16011n;
        d6.f16975x = true;
        ((C1842s) y0.G.a(d5)).v((y0.D) d5.n().get(i5), j5);
        d6.f16975x = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [B2.K] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [Z.n] */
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
    @Override // w0.InterfaceC1630Y
    public final void d(B2.K k5) {
        C0379u c0379u;
        Z.n nVar;
        n0 n0Var;
        y0.D d5 = (y0.D) this.f16006a.f16020w.get(this.f16007b);
        if (d5 == null || (c0379u = d5.I) == null || (nVar = (Z.n) c0379u.f5733f) == null) {
            return;
        }
        Z.n nVar2 = nVar.f7933n;
        if (!nVar2.f7945z) {
            e3.d.Y("visitSubtreeIf called on an unattached node");
            throw null;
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
            if ((nVar4.f7936q & 262144) != 0) {
                for (Z.n nVar5 = nVar4; nVar5 != null; nVar5 = nVar5.f7938s) {
                    if ((nVar5.f7935p & 262144) != 0) {
                        ?? r8 = 0;
                        AbstractC1760m abstractC1760m = nVar5;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof o0) {
                                o0 o0Var = (o0) abstractC1760m;
                                boolean equals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(o0Var.v());
                                n0 n0Var2 = n0.f17186o;
                                if (equals) {
                                    k5.invoke(o0Var);
                                    n0Var = n0Var2;
                                } else {
                                    n0Var = n0.f17185n;
                                }
                                if (n0Var == n0.f17187p) {
                                    return;
                                }
                                if (n0Var == n0Var2) {
                                    break;
                                }
                            } else if ((abstractC1760m.f7935p & 262144) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar6 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r8 = r8;
                                while (nVar6 != null) {
                                    if ((nVar6.f7935p & 262144) != 0) {
                                        i5++;
                                        r8 = r8;
                                        if (i5 == 1) {
                                            abstractC1760m = nVar6;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r8.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r8.b(nVar6);
                                        }
                                    }
                                    nVar6 = nVar6.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r8 = r8;
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1760m = AbstractC1753f.f(r8);
                        }
                    }
                }
            }
            AbstractC1753f.b(dVar, nVar4);
        }
    }
}
