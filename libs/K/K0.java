package K;

import e4.AbstractC0691c;
import f0.C0702f;
import java.util.List;
import java.util.NoSuchElementException;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;

/* loaded from: classes.dex */
public final class K0 implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f3659a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3660b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3661c;

    /* renamed from: d, reason: collision with root package name */
    public final v.L f3662d;

    public K0(B3.c cVar, boolean z4, float f5, v.L l5) {
        this.f3659a = cVar;
        this.f3660b = z4;
        this.f3661c = f5;
        this.f3662d = l5;
    }

    @Override // w0.InterfaceC1616J
    public final int a(InterfaceC1647q interfaceC1647q, List list, int i5) {
        return c(interfaceC1647q, list, i5, B.f3451r);
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        Object obj;
        Object obj2;
        Object obj3;
        AbstractC1624S abstractC1624S;
        AbstractC1624S abstractC1624S2;
        Object obj4;
        AbstractC1624S abstractC1624S3;
        Object obj5;
        Object obj6;
        Object obj7;
        v.L l5 = this.f3662d;
        int Q4 = interfaceC1618L.Q(l5.a());
        long a5 = T0.a.a(j5, 0, 0, 0, 0, 10);
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj), "Leading")) {
                break;
            }
            i5++;
        }
        InterfaceC1615I interfaceC1615I = (InterfaceC1615I) obj;
        AbstractC1624S b5 = interfaceC1615I != null ? interfaceC1615I.b(a5) : null;
        int f5 = L.N.f(b5);
        int max = Math.max(0, L.N.e(b5));
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) obj2;
        AbstractC1624S b6 = interfaceC1615I2 != null ? interfaceC1615I2.b(J2.a.l0(-f5, 0, 2, a5)) : null;
        int f6 = L.N.f(b6) + f5;
        int max2 = Math.max(max, L.N.e(b6));
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj3), "Prefix")) {
                break;
            }
            i7++;
        }
        InterfaceC1615I interfaceC1615I3 = (InterfaceC1615I) obj3;
        if (interfaceC1615I3 != null) {
            abstractC1624S = b5;
            abstractC1624S2 = interfaceC1615I3.b(J2.a.l0(-f6, 0, 2, a5));
        } else {
            abstractC1624S = b5;
            abstractC1624S2 = null;
        }
        int f7 = L.N.f(abstractC1624S2) + f6;
        int max3 = Math.max(max2, L.N.e(abstractC1624S2));
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            int i9 = size4;
            if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj4), "Suffix")) {
                break;
            }
            i8++;
            size4 = i9;
        }
        InterfaceC1615I interfaceC1615I4 = (InterfaceC1615I) obj4;
        AbstractC1624S b7 = interfaceC1615I4 != null ? interfaceC1615I4.b(J2.a.l0(-f7, 0, 2, a5)) : null;
        int f8 = L.N.f(b7) + f7;
        int max4 = Math.max(max3, L.N.e(b7));
        InterfaceC1618L interfaceC1618L2 = interfaceC1618L;
        int Q5 = interfaceC1618L2.Q(l5.c(interfaceC1618L.getLayoutDirection())) + interfaceC1618L2.Q(l5.b(interfaceC1618L.getLayoutDirection()));
        int i10 = -f8;
        K0 k02 = this;
        int a02 = E3.a.a0(k02.f3661c, i10 - Q5, -Q5);
        int i11 = -Q4;
        AbstractC1624S abstractC1624S4 = b7;
        long k03 = J2.a.k0(a02, i11, a5);
        int size5 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size5) {
                abstractC1624S3 = abstractC1624S4;
                obj5 = null;
                break;
            }
            obj5 = list.get(i12);
            int i13 = size5;
            abstractC1624S3 = abstractC1624S4;
            if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj5), "Label")) {
                break;
            }
            i12++;
            abstractC1624S4 = abstractC1624S3;
            size5 = i13;
        }
        InterfaceC1615I interfaceC1615I5 = (InterfaceC1615I) obj5;
        AbstractC1624S b8 = interfaceC1615I5 != null ? interfaceC1615I5.b(k03) : null;
        k02.f3659a.invoke(new C0702f(b8 != null ? AbstractC0691c.i(b8.f16034n, b8.f16035o) : 0L));
        int size6 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i14);
            int i15 = size6;
            if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj6), "Supporting")) {
                break;
            }
            i14++;
            size6 = i15;
        }
        InterfaceC1615I interfaceC1615I6 = (InterfaceC1615I) obj6;
        int g02 = interfaceC1615I6 != null ? interfaceC1615I6.g0(T0.a.j(j5)) : 0;
        int max5 = Math.max(L.N.e(b8) / 2, interfaceC1618L2.Q(l5.d()));
        long a6 = T0.a.a(J2.a.k0(i10, (i11 - max5) - g02, j5), 0, 0, 0, 0, 11);
        int size7 = list.size();
        int i16 = 0;
        while (i16 < size7) {
            int i17 = size7;
            InterfaceC1615I interfaceC1615I7 = (InterfaceC1615I) list.get(i16);
            int i18 = i16;
            if (C3.l.a(androidx.compose.ui.layout.a.a(interfaceC1615I7), "TextField")) {
                AbstractC1624S b9 = interfaceC1615I7.b(a6);
                long a7 = T0.a.a(a6, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i19);
                    int i20 = size8;
                    if (C3.l.a(androidx.compose.ui.layout.a.a((InterfaceC1615I) obj7), "Hint")) {
                        break;
                    }
                    i19++;
                    size8 = i20;
                }
                InterfaceC1615I interfaceC1615I8 = (InterfaceC1615I) obj7;
                AbstractC1624S b10 = interfaceC1615I8 != null ? interfaceC1615I8.b(a7) : null;
                int max6 = Math.max(max4, Math.max(L.N.e(b9), L.N.e(b10)) + max5 + Q4);
                int d5 = I0.d(L.N.f(abstractC1624S), L.N.f(b6), L.N.f(abstractC1624S2), L.N.f(abstractC1624S3), b9.f16034n, L.N.f(b8), L.N.f(b10), k02.f3661c, j5, interfaceC1618L.a(), k02.f3662d);
                AbstractC1624S b11 = interfaceC1615I6 != null ? interfaceC1615I6.b(T0.a.a(J2.a.l0(0, -max6, 1, a5), 0, d5, 0, 0, 9)) : null;
                int e5 = L.N.e(b11);
                int c5 = I0.c(L.N.e(abstractC1624S), L.N.e(b6), L.N.e(abstractC1624S2), L.N.e(abstractC1624S3), b9.f16035o, L.N.e(b8), L.N.e(b10), L.N.e(b11), k02.f3661c, j5, interfaceC1618L.a(), k02.f3662d);
                int i21 = c5 - e5;
                int size9 = list.size();
                for (int i22 = 0; i22 < size9; i22++) {
                    InterfaceC1615I interfaceC1615I9 = (InterfaceC1615I) list.get(i22);
                    if (C3.l.a(androidx.compose.ui.layout.a.a(interfaceC1615I9), "Container")) {
                        return interfaceC1618L.l(d5, c5, C1315w.f13648n, new J0(c5, d5, abstractC1624S, b6, abstractC1624S2, abstractC1624S3, b9, b8, b10, interfaceC1615I9.b(J2.a.s(d5 != Integer.MAX_VALUE ? d5 : 0, d5, i21 != Integer.MAX_VALUE ? i21 : 0, i21)), b11, this, interfaceC1618L));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i16 = i18 + 1;
            size7 = i17;
            k02 = this;
            interfaceC1618L2 = interfaceC1618L2;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int c(InterfaceC1647q interfaceC1647q, List list, int i5, B3.e eVar) {
        Object obj;
        int i6;
        int i7;
        Object obj2;
        int i8;
        Object obj3;
        Object obj4;
        int i9;
        Object obj5;
        int i10;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj), "Leading")) {
                break;
            }
            i11++;
        }
        InterfaceC1615I interfaceC1615I = (InterfaceC1615I) obj;
        if (interfaceC1615I != null) {
            i6 = i5 == Integer.MAX_VALUE ? i5 : i5 - interfaceC1615I.e0(Integer.MAX_VALUE);
            i7 = ((Number) eVar.invoke(interfaceC1615I, Integer.valueOf(i5))).intValue();
        } else {
            i6 = i5;
            i7 = 0;
        }
        int size2 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i12);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) obj2;
        if (interfaceC1615I2 != null) {
            int e02 = interfaceC1615I2.e0(Integer.MAX_VALUE);
            if (i6 != Integer.MAX_VALUE) {
                i6 -= e02;
            }
            i8 = ((Number) eVar.invoke(interfaceC1615I2, Integer.valueOf(i5))).intValue();
        } else {
            i8 = 0;
        }
        int size3 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i13);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj3), "Label")) {
                break;
            }
            i13++;
        }
        Object obj8 = (InterfaceC1615I) obj3;
        int intValue = obj8 != null ? ((Number) eVar.invoke(obj8, Integer.valueOf(E3.a.a0(this.f3661c, i6, i5)))).intValue() : 0;
        int size4 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i14);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj4), "Prefix")) {
                break;
            }
            i14++;
        }
        InterfaceC1615I interfaceC1615I3 = (InterfaceC1615I) obj4;
        if (interfaceC1615I3 != null) {
            i9 = ((Number) eVar.invoke(interfaceC1615I3, Integer.valueOf(i6))).intValue();
            int e03 = interfaceC1615I3.e0(Integer.MAX_VALUE);
            if (i6 != Integer.MAX_VALUE) {
                i6 -= e03;
            }
        } else {
            i9 = 0;
        }
        int size5 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i15);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj5), "Suffix")) {
                break;
            }
            i15++;
        }
        InterfaceC1615I interfaceC1615I4 = (InterfaceC1615I) obj5;
        if (interfaceC1615I4 != null) {
            int intValue2 = ((Number) eVar.invoke(interfaceC1615I4, Integer.valueOf(i6))).intValue();
            int e04 = interfaceC1615I4.e0(Integer.MAX_VALUE);
            if (i6 != Integer.MAX_VALUE) {
                i6 -= e04;
            }
            i10 = intValue2;
        } else {
            i10 = 0;
        }
        int size6 = list.size();
        for (int i16 = 0; i16 < size6; i16++) {
            Object obj9 = list.get(i16);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj9), "TextField")) {
                int intValue3 = ((Number) eVar.invoke(obj9, Integer.valueOf(i6))).intValue();
                int size7 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i17);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj6), "Hint")) {
                        break;
                    }
                    i17++;
                }
                Object obj10 = (InterfaceC1615I) obj6;
                int intValue4 = obj10 != null ? ((Number) eVar.invoke(obj10, Integer.valueOf(i6))).intValue() : 0;
                int size8 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i18);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i18++;
                }
                Object obj12 = (InterfaceC1615I) obj7;
                return I0.c(i7, i8, i9, i10, intValue3, intValue, intValue4, obj12 != null ? ((Number) eVar.invoke(obj12, Integer.valueOf(i5))).intValue() : 0, this.f3661c, L.N.f4754a, interfaceC1647q.a(), this.f3662d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // w0.InterfaceC1616J
    public final int d(InterfaceC1647q interfaceC1647q, List list, int i5) {
        return e(interfaceC1647q, list, i5, B.f3452s);
    }

    public final int e(InterfaceC1647q interfaceC1647q, List list, int i5, B3.e eVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj7 = list.get(i6);
            if (C3.l.a(L.N.d((InterfaceC1615I) obj7), "TextField")) {
                int intValue = ((Number) eVar.invoke(obj7, Integer.valueOf(i5))).intValue();
                int size2 = list.size();
                int i7 = 0;
                while (true) {
                    obj = null;
                    if (i7 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i7);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj2), "Label")) {
                        break;
                    }
                    i7++;
                }
                InterfaceC1615I interfaceC1615I = (InterfaceC1615I) obj2;
                int intValue2 = interfaceC1615I != null ? ((Number) eVar.invoke(interfaceC1615I, Integer.valueOf(i5))).intValue() : 0;
                int size3 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i8);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj3), "Trailing")) {
                        break;
                    }
                    i8++;
                }
                InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) obj3;
                int intValue3 = interfaceC1615I2 != null ? ((Number) eVar.invoke(interfaceC1615I2, Integer.valueOf(i5))).intValue() : 0;
                int size4 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i9);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj4), "Leading")) {
                        break;
                    }
                    i9++;
                }
                InterfaceC1615I interfaceC1615I3 = (InterfaceC1615I) obj4;
                int intValue4 = interfaceC1615I3 != null ? ((Number) eVar.invoke(interfaceC1615I3, Integer.valueOf(i5))).intValue() : 0;
                int size5 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i10);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj5), "Prefix")) {
                        break;
                    }
                    i10++;
                }
                InterfaceC1615I interfaceC1615I4 = (InterfaceC1615I) obj5;
                int intValue5 = interfaceC1615I4 != null ? ((Number) eVar.invoke(interfaceC1615I4, Integer.valueOf(i5))).intValue() : 0;
                int size6 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj6), "Suffix")) {
                        break;
                    }
                    i11++;
                }
                InterfaceC1615I interfaceC1615I5 = (InterfaceC1615I) obj6;
                int intValue6 = interfaceC1615I5 != null ? ((Number) eVar.invoke(interfaceC1615I5, Integer.valueOf(i5))).intValue() : 0;
                int size7 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i12);
                    if (C3.l.a(L.N.d((InterfaceC1615I) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i12++;
                }
                InterfaceC1615I interfaceC1615I6 = (InterfaceC1615I) obj;
                return I0.d(intValue4, intValue3, intValue5, intValue6, intValue, intValue2, interfaceC1615I6 != null ? ((Number) eVar.invoke(interfaceC1615I6, Integer.valueOf(i5))).intValue() : 0, this.f3661c, L.N.f4754a, interfaceC1647q.a(), this.f3662d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // w0.InterfaceC1616J
    public final int g(InterfaceC1647q interfaceC1647q, List list, int i5) {
        return e(interfaceC1647q, list, i5, B.f3454u);
    }

    @Override // w0.InterfaceC1616J
    public final int h(InterfaceC1647q interfaceC1647q, List list, int i5) {
        return c(interfaceC1647q, list, i5, B.f3453t);
    }
}
