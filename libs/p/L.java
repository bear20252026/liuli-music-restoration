package p;

import java.util.Arrays;
import m.C1010o;
import m.C1011p;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class L implements InterfaceC1273y {

    /* renamed from: a, reason: collision with root package name */
    public final I1.A f13249a;

    public L(I1.A a5) {
        this.f13249a = a5;
    }

    @Override // p.InterfaceC1273y, p.InterfaceC1233B, p.InterfaceC1260l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final I0 a(B0 b02) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i5;
        I1.A a5 = this.f13249a;
        C1010o c1010o = new C1010o(((C1011p) a5.f3101p).f11592e + 2);
        C1011p c1011p = (C1011p) a5.f3101p;
        C1011p c1011p2 = new C1011p(c1011p.f11592e);
        int[] iArr3 = c1011p.f11589b;
        Object[] objArr3 = c1011p.f11590c;
        long[] jArr = c1011p.f11588a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j5 = jArr[i6];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j5 & 255) < 128) {
                            int i10 = (i6 << 3) + i9;
                            int i11 = iArr3[i10];
                            K k5 = (K) objArr3[i10];
                            c1010o.a(i11);
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            c1011p2.i(i11, new H0((r) b02.f13180a.invoke(k5.f13245a), k5.f13246b, k5.f13247c));
                            i5 = 8;
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i5 = i7;
                        }
                        j5 >>= i5;
                        i9++;
                        i7 = i5;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!c1011p.b(0)) {
            int i12 = c1010o.f11587b;
            if (i12 < 0) {
                throw new IndexOutOfBoundsException("Index 0 must be in 0.." + c1010o.f11587b);
            }
            c1010o.b(i12 + 1);
            int[] iArr4 = c1010o.f11586a;
            int i13 = c1010o.f11587b;
            if (i13 != 0) {
                AbstractC1304l.H(1, 0, i13, iArr4, iArr4);
            }
            iArr4[0] = 0;
            c1010o.f11587b++;
        }
        if (!c1011p.b(a5.f3100o)) {
            c1010o.a(a5.f3100o);
        }
        int i14 = c1010o.f11587b;
        if (i14 != 0) {
            int[] iArr5 = c1010o.f11586a;
            C3.l.f(iArr5, "<this>");
            Arrays.sort(iArr5, 0, i14);
        }
        return new I0(c1010o, c1011p2, a5.f3100o, AbstractC1232A.f13176b);
    }

    @Override // p.InterfaceC1233B, p.InterfaceC1260l
    public final /* bridge */ /* synthetic */ F0 a(B0 b02) {
        return a(C0.f13182a);
    }
}
