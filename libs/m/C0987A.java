package m;

import n.AbstractC1140a;
import p3.AbstractC1304l;

/* renamed from: m.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0987A {

    /* renamed from: a, reason: collision with root package name */
    public long[] f11532a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f11533b;

    /* renamed from: c, reason: collision with root package name */
    public int f11534c;

    /* renamed from: d, reason: collision with root package name */
    public int f11535d;

    /* renamed from: e, reason: collision with root package name */
    public int f11536e;

    public C0987A(int i5) {
        this.f11532a = AbstractC0990D.f11539a;
        this.f11533b = AbstractC1140a.f12706c;
        if (i5 >= 0) {
            f(AbstractC0990D.g(i5));
        } else {
            AbstractC1140a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i5 = this.f11535d;
        this.f11533b[d(obj)] = obj;
        return this.f11535d != i5;
    }

    public final void b() {
        this.f11535d = 0;
        long[] jArr = this.f11532a;
        if (jArr != AbstractC0990D.f11539a) {
            AbstractC1304l.P(jArr);
            long[] jArr2 = this.f11532a;
            int i5 = this.f11534c;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        AbstractC1304l.O(0, this.f11534c, null, this.f11533b);
        this.f11536e = AbstractC0990D.c(this.f11534c) - this.f11535d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r18.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f11534c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f11532a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f11533b
            r15 = r15[r11]
            boolean r15 = C3.l.a(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L75
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            r2 = r12
        L74:
            return r2
        L75:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C0987A.c(java.lang.Object):boolean");
    }

    public final int d(Object obj) {
        long j5;
        int i5;
        long j6;
        int i6;
        int i7;
        int i8 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 >>> 7;
        int i11 = i9 & 127;
        int i12 = this.f11534c;
        int i13 = i10 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f11532a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j7 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j8 = i11;
            int i17 = i11;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = (i13 + (Long.numberOfTrailingZeros(j10) >> 3)) & i12;
                if (C3.l.a(this.f11533b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i18 = 8;
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int e5 = e(i10);
                long j11 = 128;
                long j12 = 255;
                if (this.f11536e != 0 || ((this.f11532a[e5 >> 3] >> ((e5 & 7) << 3)) & 255) == 254) {
                    j5 = j8;
                    i5 = 0;
                } else {
                    int i19 = this.f11534c;
                    if (i19 <= 8 || Long.compareUnsigned(this.f11535d * 32, i19 * 25) > 0) {
                        j5 = j8;
                        i5 = 0;
                        int e6 = AbstractC0990D.e(this.f11534c);
                        long[] jArr2 = this.f11532a;
                        Object[] objArr = this.f11533b;
                        int i20 = this.f11534c;
                        f(e6);
                        long[] jArr3 = this.f11532a;
                        Object[] objArr2 = this.f11533b;
                        int i21 = this.f11534c;
                        int i22 = 0;
                        while (i22 < i20) {
                            if (((jArr2[i22 >> 3] >> ((i22 & 7) << 3)) & j12) < 128) {
                                Object obj2 = objArr[i22];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i23 = hashCode2 ^ (hashCode2 << 16);
                                int e7 = e(i23 >>> 7);
                                long j13 = i23 & 127;
                                int i24 = e7 >> 3;
                                int i25 = (e7 & 7) << 3;
                                long j14 = (j13 << i25) | (jArr3[i24] & (~(255 << i25)));
                                jArr3[i24] = j14;
                                jArr3[(((e7 - 7) & i21) + (i21 & 7)) >> 3] = j14;
                                objArr2[e7] = obj2;
                            }
                            i22++;
                            j12 = 255;
                        }
                    } else {
                        long[] jArr4 = this.f11532a;
                        int i26 = this.f11534c;
                        Object[] objArr3 = this.f11533b;
                        AbstractC0990D.a(jArr4, i26);
                        int i27 = 0;
                        int i28 = -1;
                        while (i27 != i26) {
                            int i29 = i27 >> 3;
                            int i30 = (i27 & 7) << 3;
                            long j15 = (jArr4[i29] >> i30) & 255;
                            if (j15 == j11) {
                                i28 = i27;
                                i27++;
                            } else if (j15 != 254) {
                                i27++;
                            } else {
                                Object obj3 = objArr3[i27];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i8;
                                int i31 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int e8 = e(i31);
                                int i32 = i31 & i26;
                                if (((e8 - i32) & i26) / 8 == ((i27 - i32) & i26) / i18) {
                                    jArr4[i29] = ((r21 & 127) << i30) | (jArr4[i29] & (~(255 << i30)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i27++;
                                } else {
                                    int i33 = i28;
                                    int i34 = e8 >> 3;
                                    long j16 = jArr4[i34];
                                    int i35 = (e8 & 7) << 3;
                                    if (((j16 >> i35) & 255) == 128) {
                                        i7 = i27;
                                        j6 = j8;
                                        jArr4[i34] = (j16 & (~(255 << i35))) | ((r21 & 127) << i35);
                                        jArr4[i29] = (jArr4[i29] & (~(255 << i30))) | (128 << i30);
                                        objArr3[e8] = objArr3[i7];
                                        objArr3[i7] = null;
                                        i6 = i7;
                                    } else {
                                        j6 = j8;
                                        int i36 = i27;
                                        jArr4[i34] = (j16 & (~(255 << i35))) | ((r21 & 127) << i35);
                                        if (i33 == -1) {
                                            i33 = AbstractC0990D.b(jArr4, i36 + 1, i26);
                                        }
                                        objArr3[i33] = objArr3[e8];
                                        objArr3[e8] = objArr3[i36];
                                        objArr3[i36] = objArr3[i33];
                                        i6 = i36 - 1;
                                        i7 = i33;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i27 = i6 + 1;
                                    i28 = i7;
                                    j8 = j6;
                                }
                                i18 = 8;
                                i8 = -862048943;
                                j11 = 128;
                            }
                        }
                        j5 = j8;
                        i5 = 0;
                        this.f11536e = AbstractC0990D.c(this.f11534c) - this.f11535d;
                    }
                    e5 = e(i10);
                }
                this.f11535d++;
                int i37 = this.f11536e;
                long[] jArr5 = this.f11532a;
                int i38 = e5 >> 3;
                long j17 = jArr5[i38];
                int i39 = (e5 & 7) << 3;
                this.f11536e = i37 - (((j17 >> i39) & 255) != 128 ? i5 : 1);
                int i40 = this.f11534c;
                long j18 = (j17 & (~(255 << i39))) | (j5 << i39);
                jArr5[i38] = j18;
                jArr5[(((e5 - 7) & i40) + (i40 & 7)) >> 3] = j18;
                return e5;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
            i11 = i17;
            i8 = -862048943;
        }
    }

    public final int e(int i5) {
        int i6 = this.f11534c;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f11532a;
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0987A)) {
            return false;
        }
        C0987A c0987a = (C0987A) obj;
        if (c0987a.f11535d != this.f11535d) {
            return false;
        }
        Object[] objArr = this.f11533b;
        long[] jArr = this.f11532a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j5) < 128 && !c0987a.c(objArr[(i5 << 3) + i7])) {
                            return false;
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

    public final void f(int i5) {
        long[] jArr;
        int max = i5 > 0 ? Math.max(7, AbstractC0990D.f(i5)) : 0;
        this.f11534c = max;
        if (max == 0) {
            jArr = AbstractC0990D.f11539a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1304l.P(jArr);
        }
        this.f11532a = jArr;
        int i6 = max >> 3;
        long j5 = 255 << ((max & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        this.f11536e = AbstractC0990D.c(this.f11534c) - this.f11535d;
        this.f11533b = new Object[max];
    }

    public final boolean g() {
        return this.f11535d == 0;
    }

    public final boolean h() {
        return this.f11535d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f11533b;
        long[] jArr = this.f11532a;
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
                            Object obj = objArr[(i6 << 3) + i9];
                            i7 += obj != null ? obj.hashCode() : 0;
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

    public final void i(C0987A c0987a) {
        C3.l.f(c0987a, "elements");
        Object[] objArr = c0987a.f11533b;
        long[] jArr = c0987a.f11532a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        Object obj = objArr[(i5 << 3) + i7];
                        this.f11533b[d(obj)] = obj;
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r18.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f11534c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f11532a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f11533b
            r15 = r15[r11]
            boolean r15 = C3.l.a(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L7a
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            r2 = r12
        L74:
            if (r2 == 0) goto L79
            r0.k(r11)
        L79:
            return r2
        L7a:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C0987A.j(java.lang.Object):boolean");
    }

    public final void k(int i5) {
        this.f11535d--;
        long[] jArr = this.f11532a;
        int i6 = this.f11534c;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f11533b[i5] = null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.f11533b;
        long[] jArr = this.f11532a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            int i6 = 0;
            loop0: while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j5) < 128) {
                            Object obj = objArr[(i5 << 3) + i8];
                            if (i6 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i6 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
                            i6++;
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
        sb.append((CharSequence) "]");
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public /* synthetic */ C0987A() {
        this(6);
    }
}
