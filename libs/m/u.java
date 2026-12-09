package m;

import java.util.NoSuchElementException;
import n.AbstractC1140a;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public long[] f11616a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f11617b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f11618c;

    /* renamed from: d, reason: collision with root package name */
    public int f11619d;

    /* renamed from: e, reason: collision with root package name */
    public int f11620e;

    /* renamed from: f, reason: collision with root package name */
    public int f11621f;

    public u(int i5) {
        this.f11616a = AbstractC0990D.f11539a;
        this.f11617b = AbstractC1140a.f12706c;
        this.f11618c = AbstractC1005j.f11571a;
        if (i5 >= 0) {
            d(AbstractC0990D.g(i5));
        } else {
            AbstractC1140a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i5) {
        int i6 = this.f11619d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f11616a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j5 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j6 = j5 & ((~j5) << 7) & (-9187201950435737472L);
            if (j6 != 0) {
                return (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
    }

    public final int b(Object obj) {
        long j5;
        int i5;
        long[] jArr;
        Object[] objArr;
        long j6;
        int i6 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i7 = hashCode ^ (hashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = this.f11619d;
        int i11 = i8 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr2 = this.f11616a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            long j7 = ((jArr2[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr2[i13] >>> i14);
            long j8 = i9;
            int i15 = i9;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = (i11 + (Long.numberOfTrailingZeros(j10) >> 3)) & i10;
                if (C3.l.a(this.f11617b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i16 = 8;
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int a5 = a(i8);
                long j11 = 128;
                long j12 = 255;
                if (this.f11621f != 0 || ((this.f11616a[a5 >> 3] >> ((a5 & 7) << 3)) & 255) == 254) {
                    j5 = j8;
                    i5 = 0;
                } else {
                    int i17 = this.f11619d;
                    if (i17 <= 8 || Long.compareUnsigned(this.f11620e * 32, i17 * 25) > 0) {
                        j5 = j8;
                        i5 = 0;
                        int e5 = AbstractC0990D.e(this.f11619d);
                        long[] jArr3 = this.f11616a;
                        Object[] objArr2 = this.f11617b;
                        int[] iArr = this.f11618c;
                        int i18 = this.f11619d;
                        d(e5);
                        long[] jArr4 = this.f11616a;
                        Object[] objArr3 = this.f11617b;
                        int[] iArr2 = this.f11618c;
                        int i19 = this.f11619d;
                        int i20 = 0;
                        while (i20 < i18) {
                            if (((jArr3[i20 >> 3] >> ((i20 & 7) << 3)) & j12) < 128) {
                                Object obj2 = objArr2[i20];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i21 = hashCode2 ^ (hashCode2 << 16);
                                int a6 = a(i21 >>> 7);
                                long j13 = i21 & 127;
                                int i22 = a6 >> 3;
                                int i23 = (a6 & 7) << 3;
                                jArr = jArr3;
                                objArr = objArr2;
                                long j14 = (jArr4[i22] & (~(255 << i23))) | (j13 << i23);
                                jArr4[i22] = j14;
                                jArr4[(((a6 - 7) & i19) + (i19 & 7)) >> 3] = j14;
                                objArr3[a6] = obj2;
                                iArr2[a6] = iArr[i20];
                            } else {
                                jArr = jArr3;
                                objArr = objArr2;
                            }
                            i20++;
                            jArr3 = jArr;
                            objArr2 = objArr;
                            j12 = 255;
                        }
                    } else {
                        long[] jArr5 = this.f11616a;
                        int i24 = this.f11619d;
                        Object[] objArr4 = this.f11617b;
                        int[] iArr3 = this.f11618c;
                        AbstractC0990D.a(jArr5, i24);
                        int i25 = 0;
                        int i26 = -1;
                        while (i25 != i24) {
                            int i27 = i25 >> 3;
                            int i28 = (i25 & 7) << 3;
                            long j15 = (jArr5[i27] >> i28) & 255;
                            if (j15 == j11) {
                                i26 = i25;
                                i25++;
                            } else if (j15 != 254) {
                                i25++;
                            } else {
                                Object obj3 = objArr4[i25];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i6;
                                int i29 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int a7 = a(i29);
                                int i30 = i29 & i24;
                                if (((a7 - i30) & i24) / 8 == ((i25 - i30) & i24) / i16) {
                                    jArr5[i27] = ((r21 & 127) << i28) | (jArr5[i27] & (~(255 << i28)));
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i25++;
                                    i16 = 8;
                                    i6 = -862048943;
                                } else {
                                    int i31 = i25;
                                    int i32 = a7 >> 3;
                                    long j16 = jArr5[i32];
                                    int i33 = (a7 & 7) << 3;
                                    if (((j16 >> i33) & 255) == j11) {
                                        j6 = j8;
                                        jArr5[i32] = ((r21 & 127) << i33) | (j16 & (~(255 << i33)));
                                        jArr5[i27] = (jArr5[i27] & (~(255 << i28))) | (128 << i28);
                                        objArr4[a7] = objArr4[i31];
                                        objArr4[i31] = null;
                                        iArr3[a7] = iArr3[i31];
                                        iArr3[i31] = 0;
                                        i26 = i31;
                                    } else {
                                        j6 = j8;
                                        jArr5[i32] = ((r21 & 127) << i33) | (j16 & (~(255 << i33)));
                                        int i34 = i26;
                                        i26 = i34 == -1 ? AbstractC0990D.b(jArr5, i31 + 1, i24) : i34;
                                        objArr4[i26] = objArr4[a7];
                                        objArr4[a7] = objArr4[i31];
                                        objArr4[i31] = objArr4[i26];
                                        iArr3[i26] = iArr3[a7];
                                        iArr3[a7] = iArr3[i31];
                                        iArr3[i31] = iArr3[i26];
                                        i31--;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i25 = i31 + 1;
                                    j8 = j6;
                                    i16 = 8;
                                    i6 = -862048943;
                                    j11 = 128;
                                }
                            }
                        }
                        j5 = j8;
                        i5 = 0;
                        this.f11621f = AbstractC0990D.c(this.f11619d) - this.f11620e;
                    }
                    a5 = a(i8);
                }
                this.f11620e++;
                int i35 = this.f11621f;
                long[] jArr6 = this.f11616a;
                int i36 = a5 >> 3;
                long j17 = jArr6[i36];
                int i37 = (a5 & 7) << 3;
                this.f11621f = i35 - (((j17 >> i37) & 255) != 128 ? i5 : 1);
                int i38 = this.f11619d;
                long j18 = (j17 & (~(255 << i37))) | (j5 << i37);
                jArr6[i36] = j18;
                jArr6[(((a5 - 7) & i38) + (i38 & 7)) >> 3] = j18;
                return ~a5;
            }
            i12 += 8;
            i11 = (i11 + i12) & i10;
            i9 = i15;
            i6 = -862048943;
        }
    }

    public final int c(Object obj) {
        int i5 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i6 = hashCode ^ (hashCode << 16);
        int i7 = i6 & 127;
        int i8 = this.f11619d;
        int i9 = i6 >>> 7;
        while (true) {
            int i10 = i9 & i8;
            long[] jArr = this.f11616a;
            int i11 = i10 >> 3;
            int i12 = (i10 & 7) << 3;
            long j5 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j6 = (i7 * 72340172838076673L) ^ j5;
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i10) & i8;
                if (C3.l.a(this.f11617b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i5 += 8;
            i9 = i10 + i5;
        }
    }

    public final void d(int i5) {
        long[] jArr;
        int max = i5 > 0 ? Math.max(7, AbstractC0990D.f(i5)) : 0;
        this.f11619d = max;
        if (max == 0) {
            jArr = AbstractC0990D.f11539a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1304l.P(jArr);
        }
        this.f11616a = jArr;
        int i6 = max >> 3;
        long j5 = 255 << ((max & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        this.f11621f = AbstractC0990D.c(this.f11619d) - this.f11620e;
        this.f11617b = new Object[max];
        this.f11618c = new int[max];
    }

    public final void e(int i5) {
        this.f11620e--;
        long[] jArr = this.f11616a;
        int i6 = this.f11619d;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f11617b[i5] = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (uVar.f11620e != this.f11620e) {
            return false;
        }
        Object[] objArr = this.f11617b;
        int[] iArr = this.f11618c;
        long[] jArr = this.f11616a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j5) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj2 = objArr[i8];
                            int i9 = iArr[i8];
                            int c5 = uVar.c(obj2);
                            if (c5 < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i9 != uVar.f11618c[c5]) {
                                return false;
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                }
                i5++;
            }
        }
        return true;
    }

    public final void f(int i5, Object obj) {
        int b5 = b(obj);
        if (b5 < 0) {
            b5 = ~b5;
        }
        this.f11617b[b5] = obj;
        this.f11618c[b5] = i5;
    }

    public final int hashCode() {
        Object[] objArr = this.f11617b;
        int[] iArr = this.f11618c;
        long[] jArr = this.f11616a;
        int length = jArr.length - 2;
        int i5 = 0;
        if (length >= 0) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                long j5 = jArr[i6];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((255 & j5) < 128) {
                            int i10 = (i6 << 3) + i9;
                            Object obj = objArr[i10];
                            i7 += Integer.hashCode(iArr[i10]) ^ (obj != null ? obj.hashCode() : 0);
                        }
                        j5 >>= 8;
                    }
                    if (i8 != 8) {
                        return i7;
                    }
                }
                if (i6 == length) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
        }
        return i5;
    }

    public final String toString() {
        if (this.f11620e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f11617b;
        int[] iArr = this.f11618c;
        long[] jArr = this.f11616a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j5) < 128) {
                            int i9 = (i5 << 3) + i8;
                            Object obj = objArr[i9];
                            int i10 = iArr[i9];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i10);
                            i6++;
                            if (i6 < this.f11620e) {
                                sb.append(", ");
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                }
                i5++;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C3.l.e(sb2, "s.append('}').toString()");
        return sb2;
    }

    public /* synthetic */ u() {
        this(6);
    }
}
