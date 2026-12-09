package H0;

import f0.C0699c;
import g0.C0743u;
import g0.Q;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1307o;
import p3.C1314v;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class y extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2958o;

    /* renamed from: p, reason: collision with root package name */
    public static final y f2947p = new y(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final y f2948q = new y(2, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final y f2949r = new y(2, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final y f2950s = new y(2, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final y f2951t = new y(2, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final y f2952u = new y(2, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final y f2953v = new y(2, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final y f2954w = new y(2, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final y f2955x = new y(2, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final y f2956y = new y(2, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final y f2957z = new y(2, 10);

    /* renamed from: A, reason: collision with root package name */
    public static final y f2938A = new y(2, 11);

    /* renamed from: B, reason: collision with root package name */
    public static final y f2939B = new y(2, 12);

    /* renamed from: C, reason: collision with root package name */
    public static final y f2940C = new y(2, 13);

    /* renamed from: D, reason: collision with root package name */
    public static final y f2941D = new y(2, 14);

    /* renamed from: E, reason: collision with root package name */
    public static final y f2942E = new y(2, 15);

    /* renamed from: F, reason: collision with root package name */
    public static final y f2943F = new y(2, 16);

    /* renamed from: G, reason: collision with root package name */
    public static final y f2944G = new y(2, 17);
    public static final y H = new y(2, 18);
    public static final y I = new y(2, 19);

    /* renamed from: J, reason: collision with root package name */
    public static final y f2945J = new y(2, 20);

    /* renamed from: K, reason: collision with root package name */
    public static final y f2946K = new y(2, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i5, int i6) {
        super(i5);
        this.f2958o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = 0;
        switch (this.f2958o) {
            case 0:
                W.b bVar = (W.b) obj;
                C0205f c0205f = (C0205f) obj2;
                String str = c0205f.f2873a;
                E.v vVar = B.f2784a;
                List a5 = c0205f.a();
                E.v vVar2 = B.f2784a;
                Object a6 = B.a(a5, vVar2, bVar);
                Object obj3 = c0205f.f2875c;
                if (obj3 == null) {
                    obj3 = C1314v.f13647n;
                }
                return AbstractC1307o.T(str, a6, B.a(obj3, vVar2, bVar), B.a(c0205f.f2876d, vVar2, bVar));
            case 1:
                W.b bVar2 = (W.b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                while (i5 < size) {
                    arrayList.add(B.a((C0203d) list.get(i5), B.f2785b, bVar2));
                    i5++;
                }
                return arrayList;
            case 2:
                W.b bVar3 = (W.b) obj;
                C0203d c0203d = (C0203d) obj2;
                Object obj4 = c0203d.f2869a;
                EnumC0207h enumC0207h = obj4 instanceof t ? EnumC0207h.f2878n : obj4 instanceof C ? EnumC0207h.f2879o : obj4 instanceof L ? EnumC0207h.f2880p : obj4 instanceof K ? EnumC0207h.f2881q : obj4 instanceof C0210k ? EnumC0207h.f2882r : obj4 instanceof C0209j ? EnumC0207h.f2883s : EnumC0207h.f2884t;
                int ordinal = enumC0207h.ordinal();
                Object obj5 = c0203d.f2869a;
                switch (ordinal) {
                    case 0:
                        C3.l.d(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        obj5 = B.a((t) obj5, B.f2790g, bVar3);
                        break;
                    case 1:
                        C3.l.d(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        obj5 = B.a((C) obj5, B.f2791h, bVar3);
                        break;
                    case 2:
                        C3.l.d(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        obj5 = B.a((L) obj5, B.f2786c, bVar3);
                        break;
                    case 3:
                        C3.l.d(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        obj5 = B.a((K) obj5, B.f2787d, bVar3);
                        break;
                    case 4:
                        C3.l.d(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        obj5 = B.a((C0210k) obj5, B.f2788e, bVar3);
                        break;
                    case AbstractC1557c.f15657f /* 5 */:
                        C3.l.d(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        obj5 = B.a((C0209j) obj5, B.f2789f, bVar3);
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        E.v vVar3 = B.f2784a;
                        break;
                    default:
                        throw new RuntimeException();
                }
                return AbstractC1307o.T(enumC0207h, obj5, Integer.valueOf(c0203d.f2870b), Integer.valueOf(c0203d.f2871c), c0203d.f2872d);
            case 3:
                return Float.valueOf(((S0.a) obj2).f7058a);
            case 4:
                C0209j c0209j = (C0209j) obj2;
                return AbstractC1307o.T(c0209j.f2887a, B.a(c0209j.f2888b, B.f2792i, (W.b) obj));
            case AbstractC1557c.f15657f /* 5 */:
                long j5 = ((C0743u) obj2).f9689a;
                return j5 == 16 ? Boolean.FALSE : Integer.valueOf(g0.L.G(j5));
            case AbstractC1557c.f15655d /* 6 */:
                return Integer.valueOf(((M0.k) obj2).f5266n);
            case 7:
                C0210k c0210k = (C0210k) obj2;
                return AbstractC1307o.T(c0210k.f2889a, B.a(c0210k.f2890b, B.f2792i, (W.b) obj));
            case 8:
                W.b bVar4 = (W.b) obj;
                List list2 = ((O0.b) obj2).f6185n;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i5 < size2) {
                    arrayList2.add(B.a((O0.a) list2.get(i5), B.f2803t, bVar4));
                    i5++;
                }
                return arrayList2;
            case AbstractC1557c.f15654c /* 9 */:
                return ((O0.a) obj2).f6183a.toLanguageTag();
            case AbstractC1557c.f15656e /* 10 */:
                long j6 = ((C0699c) obj2).f9515a;
                if (C0699c.b(j6, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float valueOf = Float.valueOf(C0699c.d(j6));
                E.v vVar4 = B.f2784a;
                return AbstractC1307o.T(valueOf, Float.valueOf(C0699c.e(j6)));
            case 11:
                W.b bVar5 = (W.b) obj;
                t tVar = (t) obj2;
                S0.i iVar = new S0.i(tVar.f2921a);
                E.v vVar5 = B.f2784a;
                S0.k kVar = new S0.k(tVar.f2922b);
                Object a7 = B.a(new T0.m(tVar.f2923c), B.f2800q, bVar5);
                S0.o oVar = S0.o.f7084c;
                return AbstractC1307o.T(iVar, kVar, a7, B.a(tVar.f2924d, B.f2795l, bVar5));
            case 12:
                W.b bVar6 = (W.b) obj;
                Q q5 = (Q) obj2;
                return AbstractC1307o.T(B.a(new C0743u(q5.f9628a), B.f2799p, bVar6), B.a(new C0699c(q5.f9629b), B.f2801r, bVar6), Float.valueOf(q5.f9630c));
            case 13:
                W.b bVar7 = (W.b) obj;
                C c5 = (C) obj2;
                C0743u c0743u = new C0743u(c5.f2804a.b());
                A a8 = B.f2799p;
                Object a9 = B.a(c0743u, a8, bVar7);
                T0.m mVar = new T0.m(c5.f2805b);
                A a10 = B.f2800q;
                Object a11 = B.a(mVar, a10, bVar7);
                M0.k kVar2 = M0.k.f5258o;
                Object a12 = B.a(c5.f2806c, B.f2796m, bVar7);
                Object a13 = B.a(new T0.m(c5.f2811h), a10, bVar7);
                Object a14 = B.a(c5.f2812i, B.f2797n, bVar7);
                Object a15 = B.a(c5.f2813j, B.f2794k, bVar7);
                O0.b bVar8 = O0.b.f6184p;
                Object a16 = B.a(c5.f2814k, B.f2802s, bVar7);
                Object a17 = B.a(new C0743u(c5.f2815l), a8, bVar7);
                Object a18 = B.a(c5.f2816m, B.f2793j, bVar7);
                Q q6 = Q.f9627d;
                return AbstractC1307o.T(a9, a11, a12, c5.f2807d, c5.f2808e, -1, c5.f2810g, a13, a14, a15, a16, a17, a18, B.a(c5.f2817n, B.f2798o, bVar7));
            case 14:
                return Integer.valueOf(((S0.j) obj2).f7078a);
            case 15:
                S0.n nVar = (S0.n) obj2;
                return AbstractC1307o.T(Float.valueOf(nVar.f7082a), Float.valueOf(nVar.f7083b));
            case 16:
                W.b bVar9 = (W.b) obj;
                S0.o oVar2 = (S0.o) obj2;
                T0.m mVar2 = new T0.m(oVar2.f7085a);
                A a19 = B.f2800q;
                return AbstractC1307o.T(B.a(mVar2, a19, bVar9), B.a(new T0.m(oVar2.f7086b), a19, bVar9));
            case 17:
                W.b bVar10 = (W.b) obj;
                H h5 = (H) obj2;
                C c6 = h5.f2842a;
                E.v vVar6 = B.f2791h;
                return AbstractC1307o.T(B.a(c6, vVar6, bVar10), B.a(h5.f2843b, vVar6, bVar10), B.a(h5.f2844c, vVar6, bVar10), B.a(h5.f2845d, vVar6, bVar10));
            case 18:
                long j7 = ((I) obj2).f2848a;
                int i6 = I.f2847c;
                Integer valueOf2 = Integer.valueOf((int) (j7 >> 32));
                E.v vVar7 = B.f2784a;
                return AbstractC1307o.T(valueOf2, Integer.valueOf((int) (j7 & 4294967295L)));
            case 19:
                long j8 = ((T0.m) obj2).f7211a;
                if (T0.m.a(j8, T0.m.f7210c)) {
                    return Boolean.FALSE;
                }
                Float valueOf3 = Float.valueOf(T0.m.c(j8));
                E.v vVar8 = B.f2784a;
                return AbstractC1307o.T(valueOf3, new T0.n(T0.m.b(j8)));
            case 20:
                String str2 = ((K) obj2).f2853a;
                E.v vVar9 = B.f2784a;
                return str2;
            default:
                String str3 = ((L) obj2).f2854a;
                E.v vVar10 = B.f2784a;
                return str3;
        }
    }
}
