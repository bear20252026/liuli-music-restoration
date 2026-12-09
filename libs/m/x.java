package m;

import n.AbstractC1140a;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public long[] f11630a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f11631b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f11632c;

    /* renamed from: d, reason: collision with root package name */
    public int f11633d;

    /* renamed from: e, reason: collision with root package name */
    public int f11634e;

    /* renamed from: f, reason: collision with root package name */
    public int f11635f;

    public x(int i5) {
        this.f11630a = AbstractC0990D.f11539a;
        Object[] objArr = AbstractC1140a.f12706c;
        this.f11631b = objArr;
        this.f11632c = objArr;
        if (i5 >= 0) {
            f(AbstractC0990D.g(i5));
        } else {
            AbstractC1140a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f11634e = 0;
        long[] jArr = this.f11630a;
        if (jArr != AbstractC0990D.f11539a) {
            AbstractC1304l.P(jArr);
            long[] jArr2 = this.f11630a;
            int i5 = this.f11633d;
            int i6 = i5 >> 3;
            long j5 = 255 << ((i5 & 7) << 3);
            jArr2[i6] = (jArr2[i6] & (~j5)) | j5;
        }
        AbstractC1304l.O(0, this.f11633d, null, this.f11632c);
        AbstractC1304l.O(0, this.f11633d, null, this.f11631b);
        this.f11635f = AbstractC0990D.c(this.f11633d) - this.f11634e;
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
    public final boolean b(java.lang.Object r18) {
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
            int r5 = r0.f11633d
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f11630a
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
            java.lang.Object[] r15 = r0.f11631b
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
        throw new UnsupportedOperationException("Method not decompiled: m.x.b(java.lang.Object):boolean");
    }

    public final int c(int i5) {
        int i6 = this.f11633d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.f11630a;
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

    public final int d(Object obj) {
        long j5;
        int i5;
        long[] jArr;
        Object[] objArr;
        long j6;
        int i6;
        int i7 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i8 = hashCode ^ (hashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f11633d;
        int i12 = i9 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr2 = this.f11630a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j7 = ((jArr2[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr2[i14] >>> i15);
            long j8 = i10;
            int i16 = i10;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j10) >> 3)) & i11;
                if (C3.l.a(this.f11631b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i17 = 8;
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int c5 = c(i9);
                long j11 = 128;
                long j12 = 255;
                if (this.f11635f != 0 || ((this.f11630a[c5 >> 3] >> ((c5 & 7) << 3)) & 255) == 254) {
                    j5 = j8;
                    i5 = 0;
                } else {
                    int i18 = this.f11633d;
                    if (i18 <= 8 || Long.compareUnsigned(this.f11634e * 32, i18 * 25) > 0) {
                        j5 = j8;
                        i5 = 0;
                        int e5 = AbstractC0990D.e(this.f11633d);
                        long[] jArr3 = this.f11630a;
                        Object[] objArr2 = this.f11631b;
                        Object[] objArr3 = this.f11632c;
                        int i19 = this.f11633d;
                        f(e5);
                        long[] jArr4 = this.f11630a;
                        Object[] objArr4 = this.f11631b;
                        Object[] objArr5 = this.f11632c;
                        int i20 = this.f11633d;
                        int i21 = 0;
                        while (i21 < i19) {
                            if (((jArr3[i21 >> 3] >> ((i21 & 7) << 3)) & j12) < 128) {
                                Object obj2 = objArr2[i21];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i22 = hashCode2 ^ (hashCode2 << 16);
                                int c6 = c(i22 >>> 7);
                                long j13 = i22 & 127;
                                int i23 = c6 >> 3;
                                int i24 = (c6 & 7) << 3;
                                jArr = jArr3;
                                objArr = objArr2;
                                long j14 = (jArr4[i23] & (~(255 << i24))) | (j13 << i24);
                                jArr4[i23] = j14;
                                jArr4[(((c6 - 7) & i20) + (i20 & 7)) >> 3] = j14;
                                objArr4[c6] = obj2;
                                objArr5[c6] = objArr3[i21];
                            } else {
                                jArr = jArr3;
                                objArr = objArr2;
                            }
                            i21++;
                            jArr3 = jArr;
                            objArr2 = objArr;
                            j12 = 255;
                        }
                    } else {
                        long[] jArr5 = this.f11630a;
                        int i25 = this.f11633d;
                        Object[] objArr6 = this.f11631b;
                        Object[] objArr7 = this.f11632c;
                        AbstractC0990D.a(jArr5, i25);
                        int i26 = 0;
                        int i27 = -1;
                        while (i26 != i25) {
                            int i28 = i26 >> 3;
                            int i29 = (i26 & 7) << 3;
                            long j15 = (jArr5[i28] >> i29) & 255;
                            if (j15 == j11) {
                                i27 = i26;
                                i26++;
                            } else if (j15 != 254) {
                                i26++;
                            } else {
                                Object obj3 = objArr6[i26];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i7;
                                int i30 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int c7 = c(i30);
                                int i31 = i30 & i25;
                                if (((c7 - i31) & i25) / 8 == ((i26 - i31) & i25) / i17) {
                                    jArr5[i28] = ((r21 & 127) << i29) | (jArr5[i28] & (~(255 << i29)));
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i26++;
                                    i17 = 8;
                                    i7 = -862048943;
                                } else {
                                    int i32 = i26;
                                    int i33 = c7 >> 3;
                                    long j16 = jArr5[i33];
                                    int i34 = (c7 & 7) << 3;
                                    if (((j16 >> i34) & 255) == j11) {
                                        j6 = j8;
                                        jArr5[i33] = ((r21 & 127) << i34) | (j16 & (~(255 << i34)));
                                        jArr5[i28] = (jArr5[i28] & (~(255 << i29))) | (128 << i29);
                                        objArr6[c7] = objArr6[i32];
                                        objArr6[i32] = null;
                                        objArr7[c7] = objArr7[i32];
                                        objArr7[i32] = null;
                                        i6 = i32;
                                        i27 = i6;
                                    } else {
                                        j6 = j8;
                                        jArr5[i33] = ((r21 & 127) << i34) | (j16 & (~(255 << i34)));
                                        int i35 = i27;
                                        i27 = i35 == -1 ? AbstractC0990D.b(jArr5, i32 + 1, i25) : i35;
                                        objArr6[i27] = objArr6[c7];
                                        objArr6[c7] = objArr6[i32];
                                        objArr6[i32] = objArr6[i27];
                                        objArr7[i27] = objArr7[c7];
                                        objArr7[c7] = objArr7[i32];
                                        objArr7[i32] = objArr7[i27];
                                        i6 = i32 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i26 = i6 + 1;
                                    j8 = j6;
                                    i17 = 8;
                                    i7 = -862048943;
                                    j11 = 128;
                                }
                            }
                        }
                        j5 = j8;
                        i5 = 0;
                        this.f11635f = AbstractC0990D.c(this.f11633d) - this.f11634e;
                    }
                    c5 = c(i9);
                }
                this.f11634e++;
                int i36 = this.f11635f;
                long[] jArr6 = this.f11630a;
                int i37 = c5 >> 3;
                long j17 = jArr6[i37];
                int i38 = (c5 & 7) << 3;
                this.f11635f = i36 - (((j17 >> i38) & 255) != 128 ? i5 : 1);
                int i39 = this.f11633d;
                long j18 = (j17 & (~(255 << i38))) | (j5 << i38);
                jArr6[i37] = j18;
                jArr6[(((c5 - 7) & i39) + (i39 & 7)) >> 3] = j18;
                return ~c5;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
            i10 = i16;
            i7 = -862048943;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.f11633d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f11630a
            int r5 = r1 >> 3
            r6 = r1 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L43:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L62
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.f11631b
            r11 = r11[r10]
            boolean r11 = C3.l.a(r11, r14)
            if (r11 == 0) goto L5c
            goto L6c
        L5c:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L43
        L62:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L75
            r10 = -1
        L6c:
            if (r10 < 0) goto L73
            java.lang.Object[] r14 = r13.f11632c
            r14 = r14[r10]
            goto L74
        L73:
            r14 = 0
        L74:
            return r14
        L75:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: m.x.e(java.lang.Object):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (xVar.f11634e != this.f11634e) {
            return false;
        }
        Object[] objArr = this.f11631b;
        Object[] objArr2 = this.f11632c;
        long[] jArr = this.f11630a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            loop0: while (true) {
                long j5 = jArr[i5];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j5) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj2 = objArr[i8];
                            Object obj3 = objArr2[i8];
                            if (obj3 == null) {
                                if (xVar.e(obj2) != null || !xVar.b(obj2)) {
                                    break loop0;
                                }
                            } else if (!obj3.equals(xVar.e(obj2))) {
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
            return false;
        }
        return true;
    }

    public final void f(int i5) {
        long[] jArr;
        int max = i5 > 0 ? Math.max(7, AbstractC0990D.f(i5)) : 0;
        this.f11633d = max;
        if (max == 0) {
            jArr = AbstractC0990D.f11539a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1304l.P(jArr);
        }
        this.f11630a = jArr;
        int i6 = max >> 3;
        long j5 = 255 << ((max & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j5)) | j5;
        this.f11635f = AbstractC0990D.c(this.f11633d) - this.f11634e;
        this.f11631b = new Object[max];
        this.f11632c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.f11633d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f11630a
            int r5 = r1 >> 3
            r6 = r1 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L43:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L62
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.f11631b
            r11 = r11[r10]
            boolean r11 = C3.l.a(r11, r14)
            if (r11 == 0) goto L5c
            goto L6c
        L5c:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L43
        L62:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L75
            r10 = -1
        L6c:
            if (r10 < 0) goto L73
            java.lang.Object r14 = r13.h(r10)
            return r14
        L73:
            r14 = 0
            return r14
        L75:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: m.x.g(java.lang.Object):java.lang.Object");
    }

    public final Object h(int i5) {
        this.f11634e--;
        long[] jArr = this.f11630a;
        int i6 = this.f11633d;
        int i7 = i5 >> 3;
        int i8 = (i5 & 7) << 3;
        long j5 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j5;
        jArr[(((i5 - 7) & i6) + (i6 & 7)) >> 3] = j5;
        this.f11631b[i5] = null;
        Object[] objArr = this.f11632c;
        Object obj = objArr[i5];
        objArr[i5] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f11631b;
        Object[] objArr2 = this.f11632c;
        long[] jArr = this.f11630a;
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
                            Object obj2 = objArr2[i10];
                            i7 += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    public final void i(Object obj, Object obj2) {
        int d5 = d(obj);
        if (d5 < 0) {
            d5 = ~d5;
        }
        this.f11631b[d5] = obj;
        this.f11632c[d5] = obj2;
    }

    public final String toString() {
        if (this.f11634e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f11631b;
        Object[] objArr2 = this.f11632c;
        long[] jArr = this.f11630a;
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
                            Object obj2 = objArr2[i9];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i6++;
                            if (i6 < this.f11634e) {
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

    public /* synthetic */ x() {
        this(6);
    }
}
