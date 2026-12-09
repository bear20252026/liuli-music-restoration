package y0;

import N.C0346d;
import N.InterfaceC0385x;
import N.V0;
import w0.InterfaceC1616J;
import z0.AbstractC1819g0;
import z0.O0;

/* renamed from: y0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1755h extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final C1755h f17165p = new C1755h(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1755h f17166q = new C1755h(2, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1755h f17167r = new C1755h(2, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C1755h f17168s = new C1755h(2, 3);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17169o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1755h(int i5, int i6) {
        super(i5);
        this.f17169o = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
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
    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17169o) {
            case 0:
                ((Number) obj2).intValue();
                ((InterfaceC1757j) obj).getClass();
                return o3.z.f13166a;
            case 1:
                ((D) ((InterfaceC1757j) obj)).Y((InterfaceC1616J) obj2);
                return o3.z.f13166a;
            case 2:
                ((D) ((InterfaceC1757j) obj)).Z((Z.o) obj2);
                return o3.z.f13166a;
            default:
                InterfaceC0385x interfaceC0385x = (InterfaceC0385x) obj2;
                D d5 = (D) ((InterfaceC1757j) obj);
                d5.f16954G = interfaceC0385x;
                V0 v0 = AbstractC1819g0.f17535f;
                V.d dVar = (V.d) interfaceC0385x;
                dVar.getClass();
                d5.V((T0.b) C0346d.S(dVar, v0));
                d5.W((T0.k) C0346d.S(dVar, AbstractC1819g0.f17541l));
                d5.a0((O0) C0346d.S(dVar, AbstractC1819g0.f17546q));
                Z.n nVar = (Z.n) d5.I.f5733f;
                if ((nVar.f7936q & 32768) != 0) {
                    while (nVar != null) {
                        if ((nVar.f7935p & 32768) != 0) {
                            AbstractC1760m abstractC1760m = nVar;
                            ?? r22 = 0;
                            while (abstractC1760m != 0) {
                                if (abstractC1760m instanceof InterfaceC1758k) {
                                    Z.n nVar2 = ((Z.n) ((InterfaceC1758k) abstractC1760m)).f7933n;
                                    if (nVar2.f7945z) {
                                        Z.d(nVar2);
                                    } else {
                                        nVar2.f7942w = true;
                                    }
                                } else if ((abstractC1760m.f7935p & 32768) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                    Z.n nVar3 = abstractC1760m.f17180B;
                                    int i5 = 0;
                                    abstractC1760m = abstractC1760m;
                                    r22 = r22;
                                    while (nVar3 != null) {
                                        if ((nVar3.f7935p & 32768) != 0) {
                                            i5++;
                                            r22 = r22;
                                            if (i5 == 1) {
                                                abstractC1760m = nVar3;
                                            } else {
                                                if (r22 == 0) {
                                                    r22 = new P.d(new Z.n[16]);
                                                }
                                                if (abstractC1760m != 0) {
                                                    r22.b(abstractC1760m);
                                                    abstractC1760m = 0;
                                                }
                                                r22.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f7938s;
                                        abstractC1760m = abstractC1760m;
                                        r22 = r22;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                abstractC1760m = AbstractC1753f.f(r22);
                            }
                        }
                        if ((nVar.f7936q & 32768) != 0) {
                            nVar = nVar.f7938s;
                        }
                    }
                }
                return o3.z.f13166a;
        }
    }
}
