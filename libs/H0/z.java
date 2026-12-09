package H0;

import android.util.Log;
import f0.C0699c;
import g0.C0743u;
import g0.Q;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class z extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2979o;

    /* renamed from: p, reason: collision with root package name */
    public static final z f2968p = new z(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final z f2969q = new z(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final z f2970r = new z(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final z f2971s = new z(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final z f2972t = new z(1, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final z f2973u = new z(1, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final z f2974v = new z(1, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final z f2975w = new z(1, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final z f2976x = new z(1, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final z f2977y = new z(1, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final z f2978z = new z(1, 10);

    /* renamed from: A, reason: collision with root package name */
    public static final z f2959A = new z(1, 11);

    /* renamed from: B, reason: collision with root package name */
    public static final z f2960B = new z(1, 12);

    /* renamed from: C, reason: collision with root package name */
    public static final z f2961C = new z(1, 13);

    /* renamed from: D, reason: collision with root package name */
    public static final z f2962D = new z(1, 14);

    /* renamed from: E, reason: collision with root package name */
    public static final z f2963E = new z(1, 15);

    /* renamed from: F, reason: collision with root package name */
    public static final z f2964F = new z(1, 16);

    /* renamed from: G, reason: collision with root package name */
    public static final z f2965G = new z(1, 17);
    public static final z H = new z(1, 18);
    public static final z I = new z(1, 19);

    /* renamed from: J, reason: collision with root package name */
    public static final z f2966J = new z(1, 20);

    /* renamed from: K, reason: collision with root package name */
    public static final z f2967K = new z(1, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i5, int i6) {
        super(i5);
        this.f2979o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5 = 0;
        List list = null;
        r9 = null;
        C c5 = null;
        r9 = null;
        T0.m mVar = null;
        r9 = null;
        Q q5 = null;
        r9 = null;
        S0.o oVar = null;
        r9 = null;
        H h5 = null;
        r9 = null;
        H h6 = null;
        r9 = null;
        C0209j c0209j = null;
        r9 = null;
        C0210k c0210k = null;
        r9 = null;
        K k5 = null;
        r9 = null;
        L l5 = null;
        r9 = null;
        C c6 = null;
        r9 = null;
        t tVar = null;
        list = null;
        switch (this.f2979o) {
            case 0:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                E.v vVar = B.f2784a;
                Boolean bool = Boolean.FALSE;
                List list3 = (C3.l.a(obj2, bool) || obj2 == null) ? null : (List) ((B3.c) vVar.f1835p).invoke(obj2);
                Object obj3 = list2.get(2);
                List list4 = (C3.l.a(obj3, bool) || obj3 == null) ? null : (List) ((B3.c) vVar.f1835p).invoke(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                C3.l.c(str);
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!C3.l.a(obj5, bool) && obj5 != null) {
                    list = (List) ((B3.c) vVar.f1835p).invoke(obj5);
                }
                return new C0205f(str, list3, list4, list);
            case 1:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i5 < size) {
                    Object obj6 = list5.get(i5);
                    C0203d c0203d = (C3.l.a(obj6, Boolean.FALSE) || obj6 == null) ? null : (C0203d) ((B3.c) B.f2785b.f1835p).invoke(obj6);
                    C3.l.c(c0203d);
                    arrayList.add(c0203d);
                    i5++;
                }
                return arrayList;
            case 2:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC0207h enumC0207h = obj7 != null ? (EnumC0207h) obj7 : null;
                C3.l.c(enumC0207h);
                Object obj8 = list6.get(2);
                Integer num = obj8 != null ? (Integer) obj8 : null;
                C3.l.c(num);
                int intValue = num.intValue();
                Object obj9 = list6.get(3);
                Integer num2 = obj9 != null ? (Integer) obj9 : null;
                C3.l.c(num2);
                int intValue2 = num2.intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                C3.l.c(str2);
                switch (enumC0207h.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        E.v vVar2 = B.f2790g;
                        if (!C3.l.a(obj11, Boolean.FALSE) && obj11 != null) {
                            tVar = (t) ((B3.c) vVar2.f1835p).invoke(obj11);
                        }
                        C3.l.c(tVar);
                        return new C0203d(tVar, intValue, intValue2, str2);
                    case 1:
                        Object obj12 = list6.get(1);
                        E.v vVar3 = B.f2791h;
                        if (!C3.l.a(obj12, Boolean.FALSE) && obj12 != null) {
                            c6 = (C) ((B3.c) vVar3.f1835p).invoke(obj12);
                        }
                        C3.l.c(c6);
                        return new C0203d(c6, intValue, intValue2, str2);
                    case 2:
                        Object obj13 = list6.get(1);
                        E.v vVar4 = B.f2786c;
                        if (!C3.l.a(obj13, Boolean.FALSE) && obj13 != null) {
                            l5 = (L) ((B3.c) vVar4.f1835p).invoke(obj13);
                        }
                        C3.l.c(l5);
                        return new C0203d(l5, intValue, intValue2, str2);
                    case 3:
                        Object obj14 = list6.get(1);
                        E.v vVar5 = B.f2787d;
                        if (!C3.l.a(obj14, Boolean.FALSE) && obj14 != null) {
                            k5 = (K) ((B3.c) vVar5.f1835p).invoke(obj14);
                        }
                        C3.l.c(k5);
                        return new C0203d(k5, intValue, intValue2, str2);
                    case 4:
                        Object obj15 = list6.get(1);
                        E.v vVar6 = B.f2788e;
                        if (!C3.l.a(obj15, Boolean.FALSE) && obj15 != null) {
                            c0210k = (C0210k) ((B3.c) vVar6.f1835p).invoke(obj15);
                        }
                        C3.l.c(c0210k);
                        return new C0203d(c0210k, intValue, intValue2, str2);
                    case AbstractC1557c.f15657f /* 5 */:
                        Object obj16 = list6.get(1);
                        E.v vVar7 = B.f2789f;
                        if (!C3.l.a(obj16, Boolean.FALSE) && obj16 != null) {
                            c0209j = (C0209j) ((B3.c) vVar7.f1835p).invoke(obj16);
                        }
                        C3.l.c(c0209j);
                        return new C0203d(c0209j, intValue, intValue2, str2);
                    case AbstractC1557c.f15655d /* 6 */:
                        Object obj17 = list6.get(1);
                        String str3 = obj17 != null ? (String) obj17 : null;
                        C3.l.c(str3);
                        return new C0203d(str3, intValue, intValue2, str2);
                    default:
                        throw new RuntimeException();
                }
            case 3:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.Float");
                return new S0.a(((Float) obj).floatValue());
            case 4:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str4 = obj18 != null ? (String) obj18 : null;
                C3.l.c(str4);
                Object obj19 = list7.get(1);
                E.v vVar8 = B.f2792i;
                if (!C3.l.a(obj19, Boolean.FALSE) && obj19 != null) {
                    h6 = (H) ((B3.c) vVar8.f1835p).invoke(obj19);
                }
                return new C0209j(str4, h6);
            case AbstractC1557c.f15657f /* 5 */:
                if (C3.l.a(obj, Boolean.FALSE)) {
                    return new C0743u(C0743u.f9687g);
                }
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C0743u(g0.L.c(((Integer) obj).intValue()));
            case AbstractC1557c.f15655d /* 6 */:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return new M0.k(((Integer) obj).intValue());
            case 7:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str5 = obj20 != null ? (String) obj20 : null;
                C3.l.c(str5);
                Object obj21 = list8.get(1);
                E.v vVar9 = B.f2792i;
                if (!C3.l.a(obj21, Boolean.FALSE) && obj21 != null) {
                    h5 = (H) ((B3.c) vVar9.f1835p).invoke(obj21);
                }
                return new C0210k(str5, h5);
            case 8:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i5 < size2) {
                    Object obj22 = list9.get(i5);
                    O0.a aVar = (C3.l.a(obj22, Boolean.FALSE) || obj22 == null) ? null : (O0.a) ((B3.c) B.f2803t.f1835p).invoke(obj22);
                    C3.l.c(aVar);
                    arrayList2.add(aVar);
                    i5++;
                }
                return new O0.b(arrayList2);
            case AbstractC1557c.f15654c /* 9 */:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) obj;
                O0.c.f6187a.getClass();
                Locale forLanguageTag = Locale.forLanguageTag(str6);
                if (C3.l.a(forLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str6 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new O0.a(forLanguageTag);
            case AbstractC1557c.f15656e /* 10 */:
                if (C3.l.a(obj, Boolean.FALSE)) {
                    return new C0699c(9205357640488583168L);
                }
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                Float f5 = obj23 != null ? (Float) obj23 : null;
                C3.l.c(f5);
                float floatValue = f5.floatValue();
                Object obj24 = list10.get(1);
                Float f6 = obj24 != null ? (Float) obj24 : null;
                C3.l.c(f6);
                return new C0699c(e3.d.r(floatValue, f6.floatValue()));
            case 11:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                S0.i iVar = obj25 != null ? (S0.i) obj25 : null;
                C3.l.c(iVar);
                Object obj26 = list11.get(1);
                S0.k kVar = obj26 != null ? (S0.k) obj26 : null;
                C3.l.c(kVar);
                Object obj27 = list11.get(2);
                T0.n[] nVarArr = T0.m.f7209b;
                A a5 = B.f2800q;
                Boolean bool2 = Boolean.FALSE;
                T0.m mVar2 = ((!C3.l.a(obj27, bool2) || (a5 instanceof A)) && obj27 != null) ? (T0.m) a5.f2783o.invoke(obj27) : null;
                C3.l.c(mVar2);
                Object obj28 = list11.get(3);
                S0.o oVar2 = S0.o.f7084c;
                E.v vVar10 = B.f2795l;
                if (!C3.l.a(obj28, bool2) && obj28 != null) {
                    oVar = (S0.o) ((B3.c) vVar10.f1835p).invoke(obj28);
                }
                return new t(iVar.f7074a, kVar.f7079a, mVar2.f7211a, oVar, null, null, 0, Integer.MIN_VALUE, null);
            case 12:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i6 = C0743u.f9688h;
                A a6 = B.f2799p;
                Boolean bool3 = Boolean.FALSE;
                C0743u c0743u = ((!C3.l.a(obj29, bool3) || (a6 instanceof A)) && obj29 != null) ? (C0743u) a6.f2783o.invoke(obj29) : null;
                C3.l.c(c0743u);
                Object obj30 = list12.get(1);
                A a7 = B.f2801r;
                C0699c c0699c = ((!C3.l.a(obj30, bool3) || (a7 instanceof A)) && obj30 != null) ? (C0699c) a7.f2783o.invoke(obj30) : null;
                C3.l.c(c0699c);
                Object obj31 = list12.get(2);
                Float f7 = obj31 != null ? (Float) obj31 : null;
                C3.l.c(f7);
                return new Q(c0743u.f9689a, c0699c.f9515a, f7.floatValue());
            case 13:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i7 = C0743u.f9688h;
                A a8 = B.f2799p;
                Boolean bool4 = Boolean.FALSE;
                C0743u c0743u2 = ((!C3.l.a(obj32, bool4) || (a8 instanceof A)) && obj32 != null) ? (C0743u) a8.f2783o.invoke(obj32) : null;
                C3.l.c(c0743u2);
                Object obj33 = list13.get(1);
                T0.n[] nVarArr2 = T0.m.f7209b;
                A a9 = B.f2800q;
                T0.m mVar3 = ((!C3.l.a(obj33, bool4) || (a9 instanceof A)) && obj33 != null) ? (T0.m) a9.f2783o.invoke(obj33) : null;
                C3.l.c(mVar3);
                Object obj34 = list13.get(2);
                M0.k kVar2 = M0.k.f5258o;
                M0.k kVar3 = (C3.l.a(obj34, bool4) || obj34 == null) ? null : (M0.k) ((B3.c) B.f2796m.f1835p).invoke(obj34);
                Object obj35 = list13.get(3);
                M0.i iVar2 = obj35 != null ? (M0.i) obj35 : null;
                Object obj36 = list13.get(4);
                M0.j jVar = obj36 != null ? (M0.j) obj36 : null;
                Object obj37 = list13.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                T0.m mVar4 = ((!C3.l.a(obj38, bool4) || (a9 instanceof A)) && obj38 != null) ? (T0.m) a9.f2783o.invoke(obj38) : null;
                C3.l.c(mVar4);
                Object obj39 = list13.get(8);
                S0.a aVar2 = (C3.l.a(obj39, bool4) || obj39 == null) ? null : (S0.a) ((B3.c) B.f2797n.f1835p).invoke(obj39);
                Object obj40 = list13.get(9);
                S0.n nVar = (C3.l.a(obj40, bool4) || obj40 == null) ? null : (S0.n) ((B3.c) B.f2794k.f1835p).invoke(obj40);
                Object obj41 = list13.get(10);
                O0.b bVar = O0.b.f6184p;
                O0.b bVar2 = (C3.l.a(obj41, bool4) || obj41 == null) ? null : (O0.b) ((B3.c) B.f2802s.f1835p).invoke(obj41);
                Object obj42 = list13.get(11);
                C0743u c0743u3 = ((!C3.l.a(obj42, bool4) || (a8 instanceof A)) && obj42 != null) ? (C0743u) a8.f2783o.invoke(obj42) : null;
                C3.l.c(c0743u3);
                Object obj43 = list13.get(12);
                S0.j jVar2 = (C3.l.a(obj43, bool4) || obj43 == null) ? null : (S0.j) ((B3.c) B.f2793j.f1835p).invoke(obj43);
                Object obj44 = list13.get(13);
                Q q6 = Q.f9627d;
                E.v vVar11 = B.f2798o;
                if (!C3.l.a(obj44, bool4) && obj44 != null) {
                    q5 = (Q) ((B3.c) vVar11.f1835p).invoke(obj44);
                }
                return new C(c0743u2.f9689a, mVar3.f7211a, kVar3, iVar2, jVar, null, str7, mVar4.f7211a, aVar2, nVar, bVar2, c0743u3.f9689a, jVar2, q5, 49184);
            case 14:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.Int");
                return new S0.j(((Integer) obj).intValue());
            case 15:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list14 = (List) obj;
                return new S0.n(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 16:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                T0.n[] nVarArr3 = T0.m.f7209b;
                A a10 = B.f2800q;
                Boolean bool5 = Boolean.FALSE;
                T0.m mVar5 = ((!C3.l.a(obj45, bool5) || (a10 instanceof A)) && obj45 != null) ? (T0.m) a10.f2783o.invoke(obj45) : null;
                C3.l.c(mVar5);
                Object obj46 = list15.get(1);
                if ((!C3.l.a(obj46, bool5) || (a10 instanceof A)) && obj46 != null) {
                    mVar = (T0.m) a10.f2783o.invoke(obj46);
                }
                C3.l.c(mVar);
                return new S0.o(mVar5.f7211a, mVar.f7211a);
            case 17:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                E.v vVar12 = B.f2791h;
                Boolean bool6 = Boolean.FALSE;
                C c7 = (C3.l.a(obj47, bool6) || obj47 == null) ? null : (C) ((B3.c) vVar12.f1835p).invoke(obj47);
                Object obj48 = list16.get(1);
                C c8 = (C3.l.a(obj48, bool6) || obj48 == null) ? null : (C) ((B3.c) vVar12.f1835p).invoke(obj48);
                Object obj49 = list16.get(2);
                C c9 = (C3.l.a(obj49, bool6) || obj49 == null) ? null : (C) ((B3.c) vVar12.f1835p).invoke(obj49);
                Object obj50 = list16.get(3);
                if (!C3.l.a(obj50, bool6) && obj50 != null) {
                    c5 = (C) ((B3.c) vVar12.f1835p).invoke(obj50);
                }
                return new H(c7, c8, c9, c5);
            case 18:
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                Integer num3 = obj51 != null ? (Integer) obj51 : null;
                C3.l.c(num3);
                int intValue3 = num3.intValue();
                Object obj52 = list17.get(1);
                Integer num4 = obj52 != null ? (Integer) obj52 : null;
                C3.l.c(num4);
                return new I(J2.a.w(intValue3, num4.intValue()));
            case 19:
                if (C3.l.a(obj, Boolean.FALSE)) {
                    return new T0.m(T0.m.f7210c);
                }
                C3.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                Float f8 = obj53 != null ? (Float) obj53 : null;
                C3.l.c(f8);
                float floatValue2 = f8.floatValue();
                Object obj54 = list18.get(1);
                T0.n nVar2 = obj54 != null ? (T0.n) obj54 : null;
                C3.l.c(nVar2);
                return new T0.m(E3.a.d0(floatValue2, nVar2.f7212a));
            case 20:
                String str8 = obj != null ? (String) obj : null;
                C3.l.c(str8);
                return new K(str8);
            default:
                String str9 = obj != null ? (String) obj : null;
                C3.l.c(str9);
                return new L(str9);
        }
    }
}
