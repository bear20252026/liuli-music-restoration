package B2;

import C.C0081j0;
import C.R0;
import C.w0;
import E.C0146f;
import N.InterfaceC0341a0;
import N.U0;
import android.os.Bundle;
import e.C0648a;
import f0.C0700d;
import f0.C0702f;
import g.C0713a;
import g.C0716d;
import g.C0719g;
import g0.AbstractC0739p;
import java.util.LinkedHashMap;
import java.util.List;
import p3.C1314v;
import y0.AbstractC1753f;
import z0.AbstractC1819g0;
import z0.O0;

/* renamed from: B2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0054s extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f629o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f630p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f631q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f632r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f633s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f634t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0054s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i5) {
        super(1);
        this.f629o = i5;
        this.f630p = obj;
        this.f631q = obj2;
        this.f632r = obj3;
        this.f633s = obj4;
        this.f634t = obj5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        List list;
        H0.G g5;
        int i5 = 1;
        o3.z zVar = o3.z.f13166a;
        Object obj2 = this.f630p;
        Object obj3 = this.f633s;
        Object obj4 = this.f632r;
        Object obj5 = this.f631q;
        Object obj6 = this.f634t;
        switch (this.f629o) {
            case 0:
                C0049m c0049m = (C0049m) obj;
                C3.l.f(c0049m, "entry");
                ((C3.s) obj2).f1297n = true;
                List list2 = (List) obj5;
                int indexOf = list2.indexOf(c0049m);
                if (indexOf != -1) {
                    C3.u uVar = (C3.u) obj4;
                    int i6 = indexOf + 1;
                    list = list2.subList(uVar.f1299n, i6);
                    uVar.f1299n = i6;
                } else {
                    list = C1314v.f13647n;
                }
                ((M) obj3).a(c0049m.f597o, (Bundle) obj6, c0049m, list);
                return zVar;
            case 1:
                y0.F f5 = (y0.F) obj;
                f5.b();
                float j5 = ((E.o) obj2).f1827b.j();
                if (j5 != 0.0f) {
                    long j6 = ((N0.y) obj4).f5907b;
                    int i7 = H0.I.f2847c;
                    int b5 = ((N0.s) obj5).b((int) (j6 >> 32));
                    R0 d5 = ((C0081j0) obj3).d();
                    C0700d c0700d = (d5 == null || (g5 = d5.f800a) == null) ? new C0700d(0.0f, 0.0f, 0.0f, 0.0f) : g5.c(b5);
                    float B4 = f5.B(w0.f1068a);
                    float f6 = B4 / 2;
                    float k5 = m4.d.k(m4.d.n(c0700d.f9517a + f6, C0702f.d(f5.f16988n.d()) - f6), f6);
                    f5.e((AbstractC0739p) obj6, e3.d.r(k5, c0700d.f9518b), e3.d.r(k5, c0700d.f9520d), B4, 0, j5, null, 3);
                }
                return zVar;
            case 2:
                E.B b6 = (E.B) obj;
                E.x xVar = ((C0146f) obj5).f1815a;
                b6.f1777h = (N0.y) obj2;
                b6.f1778i = (N0.m) obj4;
                b6.f1772c = (B3.c) obj3;
                b6.f1773d = (B3.c) obj6;
                b6.f1774e = xVar != null ? xVar.f1840B : null;
                b6.f1775f = xVar != null ? xVar.f1841C : null;
                b6.f1776g = xVar != null ? (O0) AbstractC1753f.i(xVar, AbstractC1819g0.f17546q) : null;
                return zVar;
            case 3:
                W0.u uVar2 = (W0.u) obj2;
                uVar2.f7609A.addView(uVar2, uVar2.f7610B);
                uVar2.k((B3.a) obj5, (W0.y) obj4, (String) obj3, (T0.k) obj6);
                return new C.r(3, uVar2);
            default:
                D1.G g6 = new D1.G(13, (InterfaceC0341a0) ((U0) obj6));
                d.j jVar = (d.j) obj5;
                jVar.getClass();
                String str = (String) obj4;
                C3.l.f(str, "key");
                e4.l lVar = (e4.l) obj3;
                C3.l.f(lVar, "contract");
                jVar.c(str);
                jVar.f9092e.put(str, new C0716d(g6, lVar));
                LinkedHashMap linkedHashMap = jVar.f9093f;
                if (linkedHashMap.containsKey(str)) {
                    Object obj7 = linkedHashMap.get(str);
                    linkedHashMap.remove(str);
                    g6.d(obj7);
                }
                Bundle bundle = jVar.f9094g;
                C0713a c0713a = (C0713a) q0.c.F(str, bundle);
                if (c0713a != null) {
                    bundle.remove(str);
                    g6.d(lVar.K(c0713a.f9564o, c0713a.f9563n));
                }
                C0648a c0648a = (C0648a) obj2;
                c0648a.f9176a = new C0719g(jVar, str, (h.d) lVar, i5);
                return new C.r(4, c0648a);
        }
    }
}
