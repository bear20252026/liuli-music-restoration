package c3;

import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k0 extends AbstractC0584M {

    /* renamed from: t, reason: collision with root package name */
    public static final k0 f8881t = new k0(0, null, new Object[0]);

    /* renamed from: q, reason: collision with root package name */
    public final transient Object f8882q;

    /* renamed from: r, reason: collision with root package name */
    public final transient Object[] f8883r;

    /* renamed from: s, reason: collision with root package name */
    public final transient int f8884s;

    public k0(int i5, Object obj, Object[] objArr) {
        this.f8882q = obj;
        this.f8883r = objArr;
        this.f8884s = i5;
    }

    public static Object h(Object[] objArr, int i5, int i6, int i7) {
        C0583L c0583l = null;
        if (i5 == 1) {
            Objects.requireNonNull(objArr[i7]);
            Objects.requireNonNull(objArr[i7 ^ 1]);
            return null;
        }
        int i8 = i6 - 1;
        int i9 = -1;
        if (i6 <= 128) {
            byte[] bArr = new byte[i6];
            Arrays.fill(bArr, (byte) -1);
            int i10 = 0;
            for (int i11 = 0; i11 < i5; i11++) {
                int i12 = (i11 * 2) + i7;
                int i13 = (i10 * 2) + i7;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 ^ 1];
                Objects.requireNonNull(obj2);
                int t4 = AbstractC0614r.t(obj.hashCode());
                while (true) {
                    int i14 = t4 & i8;
                    int i15 = bArr[i14] & 255;
                    if (i15 == 255) {
                        bArr[i14] = (byte) i13;
                        if (i10 < i11) {
                            objArr[i13] = obj;
                            objArr[i13 ^ 1] = obj2;
                        }
                        i10++;
                    } else {
                        if (obj.equals(objArr[i15])) {
                            int i16 = i15 ^ 1;
                            Object obj3 = objArr[i16];
                            Objects.requireNonNull(obj3);
                            c0583l = new C0583L(obj, obj2, obj3);
                            objArr[i16] = obj2;
                            break;
                        }
                        t4 = i14 + 1;
                    }
                }
            }
            return i10 == i5 ? bArr : new Object[]{bArr, Integer.valueOf(i10), c0583l};
        }
        if (i6 <= 32768) {
            short[] sArr = new short[i6];
            Arrays.fill(sArr, (short) -1);
            int i17 = 0;
            for (int i18 = 0; i18 < i5; i18++) {
                int i19 = (i18 * 2) + i7;
                int i20 = (i17 * 2) + i7;
                Object obj4 = objArr[i19];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i19 ^ 1];
                Objects.requireNonNull(obj5);
                int t5 = AbstractC0614r.t(obj4.hashCode());
                while (true) {
                    int i21 = t5 & i8;
                    int i22 = sArr[i21] & 65535;
                    if (i22 == 65535) {
                        sArr[i21] = (short) i20;
                        if (i17 < i18) {
                            objArr[i20] = obj4;
                            objArr[i20 ^ 1] = obj5;
                        }
                        i17++;
                    } else {
                        if (obj4.equals(objArr[i22])) {
                            int i23 = i22 ^ 1;
                            Object obj6 = objArr[i23];
                            Objects.requireNonNull(obj6);
                            c0583l = new C0583L(obj4, obj5, obj6);
                            objArr[i23] = obj5;
                            break;
                        }
                        t5 = i21 + 1;
                    }
                }
            }
            return i17 == i5 ? sArr : new Object[]{sArr, Integer.valueOf(i17), c0583l};
        }
        int[] iArr = new int[i6];
        Arrays.fill(iArr, -1);
        int i24 = 0;
        int i25 = 0;
        while (i24 < i5) {
            int i26 = (i24 * 2) + i7;
            int i27 = (i25 * 2) + i7;
            Object obj7 = objArr[i26];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i26 ^ 1];
            Objects.requireNonNull(obj8);
            int t6 = AbstractC0614r.t(obj7.hashCode());
            while (true) {
                int i28 = t6 & i8;
                int i29 = iArr[i28];
                if (i29 == i9) {
                    iArr[i28] = i27;
                    if (i25 < i24) {
                        objArr[i27] = obj7;
                        objArr[i27 ^ 1] = obj8;
                    }
                    i25++;
                } else {
                    if (obj7.equals(objArr[i29])) {
                        int i30 = i29 ^ 1;
                        Object obj9 = objArr[i30];
                        Objects.requireNonNull(obj9);
                        c0583l = new C0583L(obj7, obj8, obj9);
                        objArr[i30] = obj8;
                        break;
                    }
                    t6 = i28 + 1;
                    i9 = -1;
                }
            }
            i24++;
            i9 = -1;
        }
        return i25 == i5 ? iArr : new Object[]{iArr, Integer.valueOf(i25), c0583l};
    }

    public static Object i(Object obj, Object[] objArr, int i5, int i6, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i5 == 1) {
            Object obj3 = objArr[i6];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i6 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int t4 = AbstractC0614r.t(obj2.hashCode());
            while (true) {
                int i7 = t4 & length;
                int i8 = bArr[i7] & 255;
                if (i8 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                t4 = i7 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int t5 = AbstractC0614r.t(obj2.hashCode());
            while (true) {
                int i9 = t5 & length2;
                int i10 = sArr[i9] & 65535;
                if (i10 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i10])) {
                    return objArr[i10 ^ 1];
                }
                t5 = i9 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int t6 = AbstractC0614r.t(obj2.hashCode());
            while (true) {
                int i11 = t6 & length3;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i12])) {
                    return objArr[i12 ^ 1];
                }
                t6 = i11 + 1;
            }
        }
    }

    @Override // c3.AbstractC0584M
    public final h0 b() {
        return new h0(this, this.f8883r, 0, this.f8884s);
    }

    @Override // c3.AbstractC0584M
    public final i0 d() {
        return new i0(this, new j0(this.f8883r, 0, this.f8884s));
    }

    @Override // c3.AbstractC0584M
    public final AbstractC0577F e() {
        return new j0(this.f8883r, 1, this.f8884s);
    }

    @Override // c3.AbstractC0584M, java.util.Map
    public final Object get(Object obj) {
        Object i5 = i(this.f8882q, this.f8883r, this.f8884s, 0, obj);
        if (i5 == null) {
            return null;
        }
        return i5;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f8884s;
    }
}
