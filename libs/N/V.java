package N;

import s3.InterfaceC1492h;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class V implements InterfaceC1492h, L0 {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ V f5591o = new V(0);

    /* renamed from: p, reason: collision with root package name */
    public static final V f5592p = new V(1);

    /* renamed from: q, reason: collision with root package name */
    public static final V f5593q = new V(2);

    /* renamed from: r, reason: collision with root package name */
    public static final V f5594r = new V(3);

    /* renamed from: s, reason: collision with root package name */
    public static final V f5595s = new V(4);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5596n;

    public /* synthetic */ V(int i5) {
        this.f5596n = i5;
    }

    public static final void b(V v4) {
        Q3.T t4;
        Q.f fVar;
        T.b bVar;
        Q3.T t5 = C0388y0.f5791v;
        do {
            t4 = C0388y0.f5791v;
            fVar = (Q.f) t4.getValue();
            bVar = (T.b) fVar;
            S.c cVar = bVar.f7188p;
            T.a aVar = (T.a) cVar.get(v4);
            if (aVar != null) {
                int hashCode = v4 != null ? v4.hashCode() : 0;
                S.n nVar = cVar.f7024n;
                S.n v5 = nVar.v(hashCode, 0, v4);
                if (nVar != v5) {
                    cVar = v5 == null ? S.c.f7023p : new S.c(v5, cVar.f7025o - 1);
                }
                U.b bVar2 = U.b.f7243a;
                Object obj = aVar.f7183a;
                boolean z4 = obj != bVar2;
                Object obj2 = aVar.f7184b;
                if (z4) {
                    Object obj3 = cVar.get(obj);
                    C3.l.c(obj3);
                    cVar = cVar.b(obj, new T.a(((T.a) obj3).f7183a, obj2));
                }
                if (obj2 != bVar2) {
                    Object obj4 = cVar.get(obj2);
                    C3.l.c(obj4);
                    cVar = cVar.b(obj2, new T.a(obj, ((T.a) obj4).f7184b));
                }
                Object obj5 = obj != bVar2 ? bVar.f7186n : obj2;
                if (obj2 != bVar2) {
                    obj = bVar.f7187o;
                }
                bVar = new T.b(obj5, obj, cVar);
            }
            if (fVar == bVar) {
                return;
            }
        } while (!t4.k(fVar, bVar));
    }

    @Override // N.L0
    public boolean a(Object obj, Object obj2) {
        switch (this.f5596n) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return C3.l.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f5596n) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case AbstractC1557c.f15657f /* 5 */:
                return "Empty";
        }
    }
}
