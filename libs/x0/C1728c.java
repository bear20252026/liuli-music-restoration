package x0;

import Z.n;
import java.util.HashSet;
import p3.C1305m;
import v.C1552D;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.C1750c;
import y0.D;
import y0.e0;
import z0.C1842s;

/* renamed from: x0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1728c {

    /* renamed from: a, reason: collision with root package name */
    public final e0 f16655a;

    /* renamed from: b, reason: collision with root package name */
    public final P.d f16656b = new P.d(new C1750c[16]);

    /* renamed from: c, reason: collision with root package name */
    public final P.d f16657c = new P.d(new C1732g[16]);

    /* renamed from: d, reason: collision with root package name */
    public final P.d f16658d = new P.d(new D[16]);

    /* renamed from: e, reason: collision with root package name */
    public final P.d f16659e = new P.d(new C1732g[16]);

    /* renamed from: f, reason: collision with root package name */
    public boolean f16660f;

    public C1728c(e0 e0Var) {
        this.f16655a = e0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void b(n nVar, C1732g c1732g, HashSet hashSet) {
        n nVar2 = nVar.f7933n;
        if (!nVar2.f7945z) {
            e3.d.Y("visitSubtreeIf called on an unattached node");
            throw null;
        }
        P.d dVar = new P.d(new n[16]);
        n nVar3 = nVar2.f7938s;
        if (nVar3 == null) {
            AbstractC1753f.b(dVar, nVar2);
        } else {
            dVar.b(nVar3);
        }
        while (dVar.l()) {
            n nVar4 = (n) dVar.n(dVar.f6367p - 1);
            if ((nVar4.f7936q & 32) != 0) {
                for (n nVar5 = nVar4; nVar5 != null; nVar5 = nVar5.f7938s) {
                    if ((nVar5.f7935p & 32) != 0) {
                        ?? r6 = 0;
                        AbstractC1760m abstractC1760m = nVar5;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof InterfaceC1729d) {
                                InterfaceC1729d interfaceC1729d = (InterfaceC1729d) abstractC1760m;
                                if (interfaceC1729d instanceof C1750c) {
                                    C1750c c1750c = (C1750c) interfaceC1729d;
                                    if ((c1750c.f17134A instanceof C1552D) && c1750c.f17136C.contains(c1732g)) {
                                        hashSet.add(interfaceC1729d);
                                    }
                                }
                                if (!(!interfaceC1729d.m().o(c1732g))) {
                                    break;
                                }
                            } else if ((abstractC1760m.f7935p & 32) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                n nVar6 = abstractC1760m.f17180B;
                                int i5 = 0;
                                abstractC1760m = abstractC1760m;
                                r6 = r6;
                                while (nVar6 != null) {
                                    if ((nVar6.f7935p & 32) != 0) {
                                        i5++;
                                        r6 = r6;
                                        if (i5 == 1) {
                                            abstractC1760m = nVar6;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new P.d(new n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r6.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r6.b(nVar6);
                                        }
                                    }
                                    nVar6 = nVar6.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r6 = r6;
                                }
                                if (i5 == 1) {
                                }
                            }
                            abstractC1760m = AbstractC1753f.f(r6);
                        }
                    }
                }
            }
            AbstractC1753f.b(dVar, nVar4);
        }
    }

    public final void a() {
        if (this.f16660f) {
            return;
        }
        this.f16660f = true;
        C1305m c1305m = new C1305m(10, this);
        P.d dVar = ((C1842s) this.f16655a).f17633C0;
        if (dVar.h(c1305m)) {
            return;
        }
        dVar.b(c1305m);
    }
}
