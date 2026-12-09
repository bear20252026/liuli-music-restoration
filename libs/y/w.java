package y;

import K1.C0307m;
import N.C0349e0;
import N.C0351f0;
import X.AbstractC0472g;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1304l;
import p3.AbstractC1307o;
import p3.C1303k;
import p3.C1314v;
import p3.C1315w;
import s.EnumC1418c0;
import v.C1561g;
import v.L;
import w0.b0;
import x.C1681B;
import x.C1682C;

/* loaded from: classes.dex */
public final class w extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f16911o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ EnumC1418c0 f16912p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ L f16913q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f16914r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f16915s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ m f16916t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.a f16917u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.a f16918v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Z.f f16919w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f16920x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ t.l f16921y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(C1739d c1739d, L l5, boolean z4, float f5, m mVar, I3.c cVar, B3.a aVar, Z.f fVar, int i5, t.l lVar, S3.c cVar2) {
        super(2);
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        this.f16911o = c1739d;
        this.f16912p = enumC1418c0;
        this.f16913q = l5;
        this.f16914r = z4;
        this.f16915s = f5;
        this.f16916t = mVar;
        this.f16917u = cVar;
        this.f16918v = aVar;
        this.f16919w = fVar;
        this.f16920x = i5;
        this.f16921y = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v56, types: [H3.b] */
    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        long a5;
        int i5;
        EnumC1418c0 enumC1418c0;
        EnumC1418c0 enumC1418c02;
        C1681B c1681b;
        int i6;
        EnumC1418c0 enumC1418c03;
        B3.c cVar;
        int i7;
        int i8;
        int i9;
        C1315w c1315w;
        int i10;
        int i11;
        EnumC1418c0 enumC1418c04;
        int i12;
        Z.f fVar;
        long j5;
        boolean z4;
        Z.f fVar2;
        int i13;
        int i14;
        boolean z5;
        int i15;
        C1303k c1303k;
        int i16;
        int i17;
        int i18;
        int i19;
        C1303k c1303k2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        C1745j c1745j;
        int i25;
        int i26;
        C1745j c1745j2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        C1681B c1681b2;
        int i32;
        List list;
        List list2;
        int i33;
        List list3;
        EnumC1418c0 enumC1418c05;
        EnumC1418c0 enumC1418c06;
        boolean z6;
        int i34;
        C1745j c1745j3;
        b0 b0Var;
        int i35;
        ArrayList arrayList;
        List list4;
        ArrayList arrayList2;
        List list5;
        List list6;
        boolean z7;
        Object obj3;
        D d5;
        x xVar;
        int i36;
        int[] iArr;
        List list7;
        int i37;
        int i38;
        int i39;
        List arrayList3;
        int i40;
        List list8;
        C1303k c1303k3;
        int i41;
        w wVar = this;
        C1681B c1681b3 = (C1681B) obj;
        long j6 = ((T0.a) obj2).f7189a;
        D d6 = wVar.f16911o;
        d6.f16788B.getValue();
        EnumC1418c0 enumC1418c07 = EnumC1418c0.f14418n;
        EnumC1418c0 enumC1418c08 = wVar.f16912p;
        boolean z8 = enumC1418c08 == enumC1418c07;
        EnumC1418c0 enumC1418c09 = EnumC1418c0.f14419o;
        if (z8) {
            enumC1418c09 = enumC1418c07;
        }
        e3.g.w(j6, enumC1418c09);
        L l5 = wVar.f16913q;
        int Q4 = z8 ? c1681b3.f16523o.Q(l5.b(c1681b3.f16523o.getLayoutDirection())) : c1681b3.f16523o.Q(androidx.compose.foundation.layout.a.f(l5, c1681b3.f16523o.getLayoutDirection()));
        int Q5 = z8 ? c1681b3.f16523o.Q(l5.c(c1681b3.f16523o.getLayoutDirection())) : c1681b3.f16523o.Q(androidx.compose.foundation.layout.a.e(l5, c1681b3.f16523o.getLayoutDirection()));
        int Q6 = c1681b3.f16523o.Q(l5.d());
        float a6 = l5.a();
        b0 b0Var2 = c1681b3.f16523o;
        int Q7 = b0Var2.Q(a6);
        int i42 = Q6 + Q7;
        int i43 = Q4 + Q5;
        int i44 = z8 ? i42 : i43;
        boolean z9 = wVar.f16914r;
        if (z8 && !z9) {
            Q5 = Q6;
        } else if (z8 && z9) {
            Q5 = Q7;
        } else if (!z8 && !z9) {
            Q5 = Q4;
        }
        int i45 = i44 - Q5;
        int i46 = Q5;
        long k02 = J2.a.k0(-i43, -i42, j6);
        d6.f16808p = c1681b3;
        int Q8 = b0Var2.Q(wVar.f16915s);
        int g5 = z8 ? T0.a.g(j6) - i42 : T0.a.h(j6) - i43;
        if (!z9 || g5 > 0) {
            a5 = m4.l.a(Q4, Q6);
        } else {
            if (!z8) {
                Q4 += g5;
            }
            if (z8) {
                Q6 += g5;
            }
            a5 = m4.l.a(Q4, Q6);
        }
        int a7 = wVar.f16916t.a(c1681b3, g5);
        if (a7 < 0) {
            enumC1418c0 = enumC1418c07;
            enumC1418c02 = enumC1418c08;
            i5 = 0;
        } else {
            i5 = a7;
            enumC1418c0 = enumC1418c07;
            enumC1418c02 = enumC1418c08;
        }
        int h5 = enumC1418c02 == enumC1418c0 ? T0.a.h(k02) : i5;
        if (enumC1418c02 != enumC1418c0) {
            i6 = T0.a.g(k02);
            c1681b = c1681b3;
        } else {
            c1681b = c1681b3;
            i6 = i5;
        }
        EnumC1418c0 enumC1418c010 = enumC1418c02;
        d6.f16817y = J2.a.t(h5, i6, 5);
        v vVar = (v) wVar.f16917u.a();
        t.l lVar = wVar.f16921y;
        AbstractC0472g c5 = X.t.c();
        if (c5 != null) {
            enumC1418c03 = enumC1418c0;
            cVar = c5.f();
        } else {
            enumC1418c03 = enumC1418c0;
            cVar = null;
        }
        AbstractC0472g d7 = X.t.d(c5);
        try {
            int j7 = d6.j();
            int i47 = i42;
            C0307m c0307m = d6.f16795c;
            int L4 = e3.d.L(j7, c0307m.f4580e, vVar);
            if (j7 != L4) {
                ((C0351f0) c0307m.f4578c).k(L4);
                ((C1682C) c0307m.f4581f).a(j7);
            }
            d6.j();
            float j8 = ((C0349e0) c0307m.f4579d).j();
            d6.l();
            lVar.getClass();
            float f5 = 0;
            int i48 = i5 + Q8;
            int g02 = E3.a.g0(f5 - (j8 * i48));
            X.t.f(c5, d7, cVar);
            List o5 = AbstractC0691c.o(vVar, d6.f16818z, d6.f16813u);
            int intValue = ((Number) wVar.f16918v.a()).intValue();
            if (i46 < 0) {
                throw new IllegalArgumentException("negative beforeContentPadding".toString());
            }
            if (i45 < 0) {
                throw new IllegalArgumentException("negative afterContentPadding".toString());
            }
            int i49 = i48 < 0 ? 0 : i48;
            List list9 = C1314v.f13647n;
            C1315w c1315w2 = C1315w.f13648n;
            int i50 = g02;
            int i51 = wVar.f16920x;
            t.l lVar2 = wVar.f16921y;
            if (intValue <= 0) {
                xVar = new x(i5, Q8, i45, -i46, g5 + i45, i51, lVar2, b0Var2.l(J2.a.N(j6, T0.a.j(k02) + i43), J2.a.M(j6, T0.a.i(k02) + i47), c1315w2, C1738c.f16841q));
                d5 = d6;
            } else {
                int i52 = i46;
                EnumC1418c0 enumC1418c011 = enumC1418c03;
                EnumC1418c0 enumC1418c012 = enumC1418c010;
                b0 b0Var3 = b0Var2;
                if (enumC1418c012 == enumC1418c011) {
                    i7 = i48;
                    i8 = T0.a.h(k02);
                } else {
                    i7 = i48;
                    i8 = i5;
                }
                if (enumC1418c012 != enumC1418c011) {
                    c1315w = c1315w2;
                    i11 = 5;
                    i9 = g5;
                    i10 = T0.a.g(k02);
                } else {
                    i9 = g5;
                    c1315w = c1315w2;
                    i10 = i5;
                    i11 = 5;
                }
                long t4 = J2.a.t(i8, i10, i11);
                int i53 = L4;
                while (i53 > 0 && i50 > 0) {
                    i53--;
                    i50 -= i49;
                }
                int i54 = i50 * (-1);
                if (i53 >= intValue) {
                    i53 = intValue - 1;
                    i54 = 0;
                }
                C1303k c1303k4 = new C1303k();
                int i55 = -i52;
                if (Q8 < 0) {
                    i12 = Q8;
                    enumC1418c04 = enumC1418c011;
                } else {
                    enumC1418c04 = enumC1418c011;
                    i12 = 0;
                }
                int i56 = i55 + i12;
                List list10 = o5;
                int i57 = 0;
                int i58 = i54 + i56;
                while (true) {
                    fVar = wVar.f16919w;
                    j5 = k02;
                    z4 = wVar.f16914r;
                    if (i58 >= 0 || i53 <= 0) {
                        break;
                    }
                    int i59 = i53 - 1;
                    C1303k c1303k5 = c1303k4;
                    int i60 = i56;
                    int i61 = i49;
                    C1745j C4 = e3.g.C(c1681b, i59, t4, vVar, a5, fVar, b0Var3.getLayoutDirection(), z4, i5);
                    c1303k5.add(0, C4);
                    i57 = Math.max(i57, C4.f16884k);
                    c1303k4 = c1303k5;
                    i58 += i61;
                    i49 = i61;
                    i56 = i60;
                    vVar = vVar;
                    i55 = i55;
                    i53 = i59;
                    Q8 = Q8;
                    i52 = i52;
                    intValue = intValue;
                    enumC1418c012 = enumC1418c012;
                    k02 = j5;
                    enumC1418c04 = enumC1418c04;
                    wVar = this;
                    i47 = i47;
                    i9 = i9;
                    c1315w = c1315w;
                    b0Var3 = b0Var3;
                }
                C1303k c1303k6 = c1303k4;
                int i62 = Q8;
                int i63 = i52;
                EnumC1418c0 enumC1418c013 = enumC1418c012;
                int i64 = intValue;
                int i65 = i56;
                b0 b0Var4 = b0Var3;
                C1315w c1315w3 = c1315w;
                int i66 = i47;
                int i67 = i9;
                EnumC1418c0 enumC1418c014 = enumC1418c04;
                int i68 = i55;
                int i69 = i49;
                v vVar2 = vVar;
                int i70 = i65;
                int i71 = i58;
                if (i71 < i70) {
                    i71 = i70;
                }
                int i72 = i71 - i70;
                int i73 = i67 + i45;
                int i74 = i73 < 0 ? 0 : i73;
                int i75 = -i72;
                int i76 = i53;
                int i77 = 0;
                boolean z10 = false;
                while (i77 < c1303k6.f13643p) {
                    if (i75 >= i74) {
                        c1303k6.d(i77);
                        z10 = true;
                    } else {
                        i76++;
                        i75 += i69;
                        i77++;
                    }
                }
                int i78 = i72;
                boolean z11 = z10;
                int i79 = i76;
                int i80 = i57;
                int i81 = i53;
                int i82 = i75;
                int i83 = i64;
                while (true) {
                    if (i79 >= i83) {
                        fVar2 = fVar;
                        i13 = i83;
                        i14 = i80;
                        z5 = z4;
                        i15 = i81;
                        c1303k = c1303k6;
                        i16 = i82;
                        i17 = i79;
                        i18 = i67;
                        break;
                    }
                    if (i82 >= i74 && i82 > 0 && !c1303k6.isEmpty()) {
                        fVar2 = fVar;
                        i13 = i83;
                        i14 = i80;
                        z5 = z4;
                        i15 = i81;
                        i18 = i67;
                        c1303k = c1303k6;
                        i16 = i82;
                        i17 = i79;
                        break;
                    }
                    int i84 = i83;
                    int i85 = i81;
                    int i86 = i80;
                    C1303k c1303k7 = c1303k6;
                    int i87 = i82;
                    int i88 = i79;
                    int i89 = i74;
                    Z.f fVar3 = fVar;
                    Z.f fVar4 = fVar;
                    int i90 = i70;
                    boolean z12 = z4;
                    C1745j C5 = e3.g.C(c1681b, i79, t4, vVar2, a5, fVar3, b0Var4.getLayoutDirection(), z4, i5);
                    int i91 = i84 - 1;
                    i82 = i87 + (i88 == i91 ? i5 : i69);
                    if (i82 > i90 || i88 == i91) {
                        int max = Math.max(i86, C5.f16884k);
                        c1303k3 = c1303k7;
                        c1303k3.g(C5);
                        i41 = i85;
                        i80 = max;
                    } else {
                        i41 = i88 + 1;
                        i78 -= i69;
                        c1303k3 = c1303k7;
                        i80 = i86;
                        z11 = true;
                    }
                    int i92 = i88 + 1;
                    i70 = i90;
                    i81 = i41;
                    i83 = i84;
                    i74 = i89;
                    fVar = fVar4;
                    i79 = i92;
                    c1303k6 = c1303k3;
                    z4 = z12;
                }
                if (i16 < i18) {
                    int i93 = i18 - i16;
                    int i94 = i78 - i93;
                    i16 += i93;
                    i22 = i15;
                    int i95 = i14;
                    int i96 = i94;
                    int i97 = i63;
                    while (i96 < i97 && i22 > 0) {
                        int i98 = i22 - 1;
                        int i99 = i18;
                        C1303k c1303k8 = c1303k;
                        C1745j C6 = e3.g.C(c1681b, i98, t4, vVar2, a5, fVar2, b0Var4.getLayoutDirection(), z5, i5);
                        c1303k8.add(0, C6);
                        i95 = Math.max(i95, C6.f16884k);
                        i96 += i69;
                        c1303k = c1303k8;
                        i22 = i98;
                        i97 = i97;
                        i17 = i17;
                        i18 = i99;
                    }
                    i19 = i18;
                    i20 = i97;
                    int i100 = i96;
                    c1303k2 = c1303k;
                    i21 = i17;
                    i23 = i95;
                    if (i100 < 0) {
                        i16 += i100;
                        i24 = 0;
                    } else {
                        i24 = i100;
                    }
                } else {
                    i19 = i18;
                    c1303k2 = c1303k;
                    i20 = i63;
                    i21 = i17;
                    i22 = i15;
                    i23 = i14;
                    i24 = i78;
                }
                if (i24 < 0) {
                    throw new IllegalArgumentException("invalid currentFirstPageScrollOffset".toString());
                }
                int i101 = -i24;
                C1745j c1745j4 = (C1745j) c1303k2.first();
                int i102 = i62;
                if (i20 > 0 || i102 < 0) {
                    int i103 = c1303k2.f13643p;
                    int i104 = i24;
                    int i105 = 0;
                    while (i105 < i103 && i104 != 0 && i69 <= i104 && i105 != AbstractC1307o.V(c1303k2)) {
                        i104 -= i69;
                        i105++;
                        c1745j4 = (C1745j) c1303k2.get(i105);
                    }
                    c1745j = c1745j4;
                    i25 = i104;
                } else {
                    c1745j = c1745j4;
                    i25 = i24;
                }
                int max2 = Math.max(0, i22 - i51);
                int i106 = i22 - 1;
                if (max2 <= i106) {
                    int i107 = i106;
                    List list11 = null;
                    while (true) {
                        if (list11 == null) {
                            list11 = new ArrayList();
                        }
                        C1681B c1681b4 = c1681b;
                        i30 = i23;
                        c1681b2 = c1681b4;
                        i31 = i69;
                        list8 = list11;
                        i26 = i16;
                        int i108 = i107;
                        i29 = i13;
                        i32 = max2;
                        c1745j2 = c1745j;
                        i27 = i102;
                        i28 = i101;
                        list8.add(e3.g.C(c1681b4, Integer.valueOf(i107).intValue(), t4, vVar2, a5, fVar2, c1681b4.f16523o.getLayoutDirection(), z5, i5));
                        if (i108 == i32) {
                            break;
                        }
                        i107 = i108 - 1;
                        max2 = i32;
                        c1681b = c1681b2;
                        list11 = list8;
                        i69 = i31;
                        i16 = i26;
                        i13 = i29;
                        c1745j = c1745j2;
                        i102 = i27;
                        i101 = i28;
                        i23 = i30;
                    }
                    list = list8;
                } else {
                    i26 = i16;
                    c1745j2 = c1745j;
                    i27 = i102;
                    i28 = i101;
                    i29 = i13;
                    i30 = i23;
                    i31 = i69;
                    c1681b2 = c1681b;
                    i32 = max2;
                    list = null;
                }
                int size = list10.size();
                int i109 = 0;
                while (i109 < size) {
                    List list12 = list10;
                    int intValue2 = ((Number) list12.get(i109)).intValue();
                    if (intValue2 < i32) {
                        if (list == null) {
                            list = new ArrayList();
                        }
                        List list13 = list;
                        i40 = size;
                        list10 = list12;
                        list13.add(e3.g.C(c1681b2, Integer.valueOf(intValue2).intValue(), t4, vVar2, a5, fVar2, c1681b2.f16523o.getLayoutDirection(), z5, i5));
                        list = list13;
                    } else {
                        i40 = size;
                        list10 = list12;
                    }
                    i109++;
                    size = i40;
                }
                List list14 = list == null ? list9 : list;
                int size2 = list14.size();
                int i110 = i30;
                for (int i111 = 0; i111 < size2; i111++) {
                    i110 = Math.max(i110, ((C1745j) list14.get(i111)).f16884k);
                }
                int i112 = ((C1745j) c1303k2.last()).f16874a;
                int min = Math.min(i112 + i51, i29 - 1);
                int i113 = i112 + 1;
                if (i113 <= min) {
                    int i114 = i113;
                    List list15 = null;
                    while (true) {
                        i33 = i110;
                        arrayList3 = list15 == null ? new ArrayList() : list15;
                        list2 = list14;
                        int i115 = i114;
                        arrayList3.add(e3.g.C(c1681b2, Integer.valueOf(i114).intValue(), t4, vVar2, a5, fVar2, c1681b2.f16523o.getLayoutDirection(), z5, i5));
                        if (i115 == min) {
                            break;
                        }
                        i114 = i115 + 1;
                        list14 = list2;
                        list15 = arrayList3;
                        i110 = i33;
                    }
                    list3 = arrayList3;
                } else {
                    list2 = list14;
                    i33 = i110;
                    list3 = null;
                }
                int size3 = list10.size();
                int i116 = 0;
                while (i116 < size3) {
                    List list16 = list10;
                    int intValue3 = ((Number) list16.get(i116)).intValue();
                    if (min + 1 <= intValue3) {
                        int i117 = i29;
                        if (intValue3 < i117) {
                            if (list3 == null) {
                                list3 = new ArrayList();
                            }
                            List list17 = list3;
                            i39 = size3;
                            i37 = min;
                            i38 = i117;
                            list7 = list16;
                            list17.add(e3.g.C(c1681b2, Integer.valueOf(intValue3).intValue(), t4, vVar2, a5, fVar2, c1681b2.f16523o.getLayoutDirection(), z5, i5));
                            list3 = list17;
                        } else {
                            i39 = size3;
                            list7 = list16;
                            i37 = min;
                            i38 = i117;
                        }
                    } else {
                        list7 = list16;
                        i37 = min;
                        i38 = i29;
                        i39 = size3;
                    }
                    i116++;
                    size3 = i39;
                    i29 = i38;
                    min = i37;
                    list10 = list7;
                }
                int i118 = i29;
                List list18 = list3 == null ? list9 : list3;
                int size4 = list18.size();
                int i119 = i33;
                for (int i120 = 0; i120 < size4; i120++) {
                    i119 = Math.max(i119, ((C1745j) list18.get(i120)).f16884k);
                }
                C1745j c1745j5 = c1745j2;
                if (C3.l.a(c1745j5, c1303k2.first()) && list2.isEmpty() && list18.isEmpty()) {
                    enumC1418c05 = enumC1418c013;
                    enumC1418c06 = enumC1418c014;
                    z6 = true;
                } else {
                    enumC1418c05 = enumC1418c013;
                    enumC1418c06 = enumC1418c014;
                    z6 = false;
                }
                int N4 = J2.a.N(j5, enumC1418c05 == enumC1418c06 ? i119 : i26);
                if (enumC1418c05 == enumC1418c06) {
                    i119 = i26;
                }
                int M4 = J2.a.M(j5, i119);
                int i121 = enumC1418c05 == enumC1418c06 ? M4 : N4;
                int i122 = i19;
                int i123 = i26;
                boolean z13 = i123 < Math.min(i121, i122);
                int i124 = i28;
                if (z13 && i124 != 0) {
                    throw new IllegalStateException(AbstractC0703a.g("non-zero pagesScrollOffset=", i124).toString());
                }
                ArrayList arrayList4 = new ArrayList(list18.size() + list2.size() + c1303k2.a());
                if (!z13) {
                    i34 = i123;
                    c1745j3 = c1745j5;
                    b0Var = b0Var4;
                    i35 = i27;
                    arrayList = arrayList4;
                    int size5 = list2.size();
                    int i125 = i124;
                    for (int i126 = 0; i126 < size5; i126++) {
                        C1745j c1745j6 = (C1745j) list2.get(i126);
                        i125 -= i7;
                        c1745j6.b(i125, N4, M4);
                        arrayList.add(c1745j6);
                    }
                    list4 = list2;
                    int a8 = c1303k2.a();
                    int i127 = i124;
                    for (int i128 = 0; i128 < a8; i128++) {
                        C1745j c1745j7 = (C1745j) c1303k2.get(i128);
                        c1745j7.b(i127, N4, M4);
                        arrayList.add(c1745j7);
                        i127 += i7;
                    }
                    int size6 = list18.size();
                    for (int i129 = 0; i129 < size6; i129++) {
                        C1745j c1745j8 = (C1745j) list18.get(i129);
                        c1745j8.b(i127, N4, M4);
                        arrayList.add(c1745j8);
                        i127 += i7;
                    }
                } else {
                    if (!list2.isEmpty() || !list18.isEmpty()) {
                        throw new IllegalArgumentException("No extra pages".toString());
                    }
                    int a9 = c1303k2.a();
                    int[] iArr2 = new int[a9];
                    for (int i130 = 0; i130 < a9; i130++) {
                        iArr2[i130] = i5;
                    }
                    int[] iArr3 = new int[a9];
                    int i131 = 0;
                    while (i131 < a9) {
                        iArr3[i131] = 0;
                        i131++;
                        a9 = a9;
                    }
                    int i132 = a9;
                    int i133 = i27;
                    c1745j3 = c1745j5;
                    C1561g c1561g = new C1561g(b0Var4.y0(i133), false, null);
                    T0.k kVar = T0.k.f7205n;
                    if (enumC1418c05 == enumC1418c06) {
                        C1681B c1681b5 = c1681b2;
                        b0Var = b0Var4;
                        i36 = i132;
                        i35 = i133;
                        arrayList = arrayList4;
                        iArr = iArr3;
                        i34 = i123;
                        c1561g.b(c1681b5, i121, iArr2, kVar, iArr);
                    } else {
                        i34 = i123;
                        arrayList = arrayList4;
                        i36 = i132;
                        iArr = iArr3;
                        i35 = i133;
                        b0Var = b0Var4;
                        c1561g.b(c1681b2, i121, iArr2, kVar, iArr);
                    }
                    H3.d R4 = AbstractC1304l.R(iArr);
                    if (z5) {
                        R4 = new H3.b(R4.f3025o, R4.f3024n, -R4.f3026p);
                    }
                    int i134 = R4.f3024n;
                    int i135 = R4.f3025o;
                    int i136 = R4.f3026p;
                    if ((i136 > 0 && i134 <= i135) || (i136 < 0 && i135 <= i134)) {
                        while (true) {
                            int i137 = iArr[i134];
                            C1745j c1745j9 = (C1745j) c1303k2.get(!z5 ? i134 : (i36 - i134) - 1);
                            if (z5) {
                                i137 = (i121 - i137) - c1745j9.f16875b;
                            }
                            c1745j9.b(i137, N4, M4);
                            arrayList.add(c1745j9);
                            if (i134 == i135) {
                                break;
                            }
                            i134 += i136;
                        }
                    }
                    list4 = list2;
                }
                if (z6) {
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = new ArrayList(arrayList.size());
                    int size7 = arrayList.size();
                    for (int i138 = 0; i138 < size7; i138++) {
                        Object obj4 = arrayList.get(i138);
                        C1745j c1745j10 = (C1745j) obj4;
                        if (c1745j10.f16874a >= ((C1745j) c1303k2.first()).f16874a) {
                            if (c1745j10.f16874a <= ((C1745j) c1303k2.last()).f16874a) {
                                arrayList2.add(obj4);
                            }
                        }
                    }
                }
                if (list4.isEmpty()) {
                    list5 = list9;
                } else {
                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                    int size8 = arrayList.size();
                    for (int i139 = 0; i139 < size8; i139++) {
                        Object obj5 = arrayList.get(i139);
                        if (((C1745j) obj5).f16874a < ((C1745j) c1303k2.first()).f16874a) {
                            arrayList5.add(obj5);
                        }
                    }
                    list5 = arrayList5;
                }
                if (list18.isEmpty()) {
                    list6 = list9;
                } else {
                    ArrayList arrayList6 = new ArrayList(arrayList.size());
                    int size9 = arrayList.size();
                    for (int i140 = 0; i140 < size9; i140++) {
                        Object obj6 = arrayList.get(i140);
                        if (((C1745j) obj6).f16874a > ((C1745j) c1303k2.last()).f16874a) {
                            arrayList6.add(obj6);
                        }
                    }
                    list6 = arrayList6;
                }
                if (arrayList2.isEmpty()) {
                    z7 = true;
                    obj3 = null;
                } else {
                    Object obj7 = arrayList2.get(0);
                    int i141 = ((C1745j) obj7).f16886m;
                    lVar2.getClass();
                    float f6 = -Math.abs(i141 - f5);
                    int V4 = AbstractC1307o.V(arrayList2);
                    z7 = true;
                    if (1 <= V4) {
                        int i142 = 1;
                        while (true) {
                            Object obj8 = arrayList2.get(i142);
                            float f7 = -Math.abs(((C1745j) obj8).f16886m - f5);
                            if (Float.compare(f6, f7) < 0) {
                                obj7 = obj8;
                                f6 = f7;
                            }
                            if (i142 == V4) {
                                break;
                            }
                            i142++;
                        }
                    }
                    obj3 = obj7;
                }
                C1745j c1745j11 = (C1745j) obj3;
                lVar2.getClass();
                d5 = d6;
                xVar = new x(arrayList2, i5, i35, i45, i68, i73, z5, i51, c1745j3, c1745j11, i31 == 0 ? 0.0f : m4.d.p((0 - (c1745j11 != null ? c1745j11.f16886m : 0)) / i31, -0.5f, 0.5f), i25, (i21 < i118 || i34 > i122) ? z7 : false, lVar2, b0Var.l(J2.a.N(j6, N4 + i43), J2.a.M(j6, M4 + i66), c1315w3, new q.r(arrayList, 11, d5.f16787A)), z11, list5, list6);
            }
            d5.h(xVar, false);
            return xVar;
        } catch (Throwable th) {
            X.t.f(c5, d7, cVar);
            throw th;
        }
    }
}
