package l2;

import A2.C0032v;
import B2.e0;
import Q1.A;
import Q1.AbstractC0430b;
import Q1.K;
import c3.AbstractC0582K;
import c4.u;
import j3.C0853D;
import java.util.ArrayList;
import java.util.Arrays;
import u1.C1529p;
import u1.C1530q;
import u1.L;
import u1.M;
import u1.N;
import x1.r;

/* renamed from: l2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0954i extends AbstractC0953h {

    /* renamed from: n, reason: collision with root package name */
    public u f11067n;

    /* renamed from: o, reason: collision with root package name */
    public int f11068o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11069p;

    /* renamed from: q, reason: collision with root package name */
    public A f11070q;

    /* renamed from: r, reason: collision with root package name */
    public C0032v f11071r;

    @Override // l2.AbstractC0953h
    public final void a(long j5) {
        this.f11060g = j5;
        this.f11069p = j5 != 0;
        A a5 = this.f11070q;
        this.f11068o = a5 != null ? a5.f6516e : 0;
    }

    @Override // l2.AbstractC0953h
    public final long b(r rVar) {
        byte b5 = rVar.f16706a[0];
        if ((b5 & 1) == 1) {
            return -1L;
        }
        u uVar = this.f11067n;
        x1.c.j(uVar);
        boolean z4 = ((e0[]) uVar.f8988s)[(b5 >> 1) & (255 >>> (8 - uVar.f8984o))].f579a;
        A a5 = (A) uVar.f8985p;
        int i5 = !z4 ? a5.f6516e : a5.f6517f;
        long j5 = this.f11069p ? (this.f11068o + i5) / 4 : 0;
        byte[] bArr = rVar.f16706a;
        int length = bArr.length;
        int i6 = rVar.f16708c + 4;
        if (length < i6) {
            byte[] copyOf = Arrays.copyOf(bArr, i6);
            rVar.E(copyOf, copyOf.length);
        } else {
            rVar.F(i6);
        }
        byte[] bArr2 = rVar.f16706a;
        int i7 = rVar.f16708c;
        bArr2[i7 - 4] = (byte) (j5 & 255);
        bArr2[i7 - 3] = (byte) ((j5 >>> 8) & 255);
        bArr2[i7 - 2] = (byte) ((j5 >>> 16) & 255);
        bArr2[i7 - 1] = (byte) ((j5 >>> 24) & 255);
        this.f11069p = true;
        this.f11068o = i5;
        return j5;
    }

    /* JADX WARN: Type inference failed for: r1v49, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v8, types: [Q1.A, java.lang.Object] */
    @Override // l2.AbstractC0953h
    public final boolean c(r rVar, long j5, C0853D c0853d) {
        u uVar;
        A a5;
        A a6;
        byte[] bArr;
        long j6;
        if (this.f11067n != null) {
            ((C1530q) c0853d.f10393n).getClass();
            return false;
        }
        A a7 = this.f11070q;
        int i5 = 4;
        if (a7 == null) {
            AbstractC0430b.t(1, rVar, false);
            rVar.m();
            int u4 = rVar.u();
            int m2 = rVar.m();
            int i6 = rVar.i();
            if (i6 <= 0) {
                i6 = -1;
            }
            int i7 = rVar.i();
            int i8 = i7 <= 0 ? -1 : i7;
            rVar.i();
            int u5 = rVar.u();
            int pow = (int) Math.pow(2.0d, u5 & 15);
            int pow2 = (int) Math.pow(2.0d, (u5 & 240) >> 4);
            rVar.u();
            ?? copyOf = Arrays.copyOf(rVar.f16706a, rVar.f16708c);
            ?? obj = new Object();
            obj.f6512a = u4;
            obj.f6513b = m2;
            obj.f6514c = i6;
            obj.f6515d = i8;
            obj.f6516e = pow;
            obj.f6517f = pow2;
            obj.f6518g = copyOf;
            this.f11070q = obj;
        } else {
            C0032v c0032v = this.f11071r;
            if (c0032v == null) {
                this.f11071r = AbstractC0430b.s(rVar, true, true);
            } else {
                int i9 = rVar.f16708c;
                byte[] bArr2 = new byte[i9];
                System.arraycopy(rVar.f16706a, 0, bArr2, 0, i9);
                int i10 = 5;
                AbstractC0430b.t(5, rVar, false);
                int u6 = rVar.u() + 1;
                K k5 = new K(rVar.f16706a);
                k5.t(rVar.f16707b * 8);
                int i11 = 0;
                while (true) {
                    int i12 = 2;
                    int i13 = 16;
                    if (i11 >= u6) {
                        A a8 = a7;
                        byte[] bArr3 = bArr2;
                        int i14 = 6;
                        int i15 = k5.i(6) + 1;
                        for (int i16 = 0; i16 < i15; i16++) {
                            if (k5.i(16) != 0) {
                                throw N.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i17 = k5.i(6) + 1;
                        int i18 = 0;
                        while (true) {
                            int i19 = 3;
                            if (i18 < i17) {
                                int i20 = k5.i(i13);
                                if (i20 == 0) {
                                    int i21 = 8;
                                    k5.t(8);
                                    k5.t(16);
                                    k5.t(16);
                                    k5.t(6);
                                    k5.t(8);
                                    int i22 = k5.i(4) + 1;
                                    int i23 = 0;
                                    while (i23 < i22) {
                                        k5.t(i21);
                                        i23++;
                                        i21 = 8;
                                    }
                                } else {
                                    if (i20 != 1) {
                                        throw N.a(null, "floor type greater than 1 not decodable: " + i20);
                                    }
                                    int i24 = k5.i(5);
                                    int[] iArr = new int[i24];
                                    int i25 = -1;
                                    for (int i26 = 0; i26 < i24; i26++) {
                                        int i27 = k5.i(4);
                                        iArr[i26] = i27;
                                        if (i27 > i25) {
                                            i25 = i27;
                                        }
                                    }
                                    int i28 = i25 + 1;
                                    int[] iArr2 = new int[i28];
                                    int i29 = 0;
                                    while (i29 < i28) {
                                        iArr2[i29] = k5.i(i19) + 1;
                                        int i30 = k5.i(i12);
                                        int i31 = 8;
                                        if (i30 > 0) {
                                            k5.t(8);
                                        }
                                        int i32 = 0;
                                        while (i32 < (1 << i30)) {
                                            k5.t(i31);
                                            i32++;
                                            i31 = 8;
                                        }
                                        i29++;
                                        i19 = 3;
                                        i12 = 2;
                                    }
                                    k5.t(i12);
                                    int i33 = k5.i(4);
                                    int i34 = 0;
                                    int i35 = 0;
                                    for (int i36 = 0; i36 < i24; i36++) {
                                        i34 += iArr2[iArr[i36]];
                                        while (i35 < i34) {
                                            k5.t(i33);
                                            i35++;
                                        }
                                    }
                                }
                                i18++;
                                i14 = 6;
                                i13 = 16;
                                i12 = 2;
                            } else {
                                int i37 = k5.i(i14) + 1;
                                int i38 = 0;
                                while (i38 < i37) {
                                    if (k5.i(16) > 2) {
                                        throw N.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    k5.t(24);
                                    k5.t(24);
                                    k5.t(24);
                                    int i39 = k5.i(i14) + 1;
                                    int i40 = 8;
                                    k5.t(8);
                                    int[] iArr3 = new int[i39];
                                    for (int i41 = 0; i41 < i39; i41++) {
                                        iArr3[i41] = ((k5.h() ? k5.i(5) : 0) * 8) + k5.i(3);
                                    }
                                    int i42 = 0;
                                    while (i42 < i39) {
                                        int i43 = 0;
                                        while (i43 < i40) {
                                            if ((iArr3[i42] & (1 << i43)) != 0) {
                                                k5.t(i40);
                                            }
                                            i43++;
                                            i40 = 8;
                                        }
                                        i42++;
                                        i40 = 8;
                                    }
                                    i38++;
                                    i14 = 6;
                                }
                                int i44 = k5.i(i14) + 1;
                                int i45 = 0;
                                while (i45 < i44) {
                                    int i46 = k5.i(16);
                                    if (i46 != 0) {
                                        x1.c.n("VorbisUtil", "mapping type other than 0 not supported: " + i46);
                                        a5 = a8;
                                    } else {
                                        int i47 = k5.h() ? k5.i(4) + 1 : 1;
                                        boolean h5 = k5.h();
                                        a5 = a8;
                                        int i48 = a5.f6512a;
                                        if (h5) {
                                            int i49 = k5.i(8) + 1;
                                            for (int i50 = 0; i50 < i49; i50++) {
                                                int i51 = i48 - 1;
                                                k5.t(AbstractC0430b.l(i51));
                                                k5.t(AbstractC0430b.l(i51));
                                            }
                                        }
                                        if (k5.i(2) != 0) {
                                            throw N.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i47 > 1) {
                                            for (int i52 = 0; i52 < i48; i52++) {
                                                k5.t(4);
                                            }
                                        }
                                        for (int i53 = 0; i53 < i47; i53++) {
                                            k5.t(8);
                                            k5.t(8);
                                            k5.t(8);
                                        }
                                    }
                                    i45++;
                                    a8 = a5;
                                }
                                A a9 = a8;
                                int i54 = k5.i(6);
                                int i55 = i54 + 1;
                                e0[] e0VarArr = new e0[i55];
                                for (int i56 = 0; i56 < i55; i56++) {
                                    boolean h6 = k5.h();
                                    k5.i(16);
                                    k5.i(16);
                                    k5.i(8);
                                    e0VarArr[i56] = new e0(h6);
                                }
                                if (!k5.h()) {
                                    throw N.a(null, "framing bit after modes not set as expected");
                                }
                                uVar = new u(a9, c0032v, bArr3, e0VarArr, AbstractC0430b.l(i54));
                            }
                        }
                    } else {
                        if (k5.i(24) != 5653314) {
                            throw N.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((k5.f6544c * 8) + k5.f6546e));
                        }
                        int i57 = k5.i(16);
                        int i58 = k5.i(24);
                        if (k5.h()) {
                            k5.t(i10);
                            for (int i59 = 0; i59 < i58; i59 += k5.i(AbstractC0430b.l(i58 - i59))) {
                            }
                        } else {
                            boolean h7 = k5.h();
                            for (int i60 = 0; i60 < i58; i60++) {
                                if (!h7) {
                                    k5.t(i10);
                                } else if (k5.h()) {
                                    k5.t(i10);
                                }
                            }
                        }
                        int i61 = k5.i(i5);
                        if (i61 > 2) {
                            throw N.a(null, "lookup type greater than 2 not decodable: " + i61);
                        }
                        if (i61 == 1 || i61 == 2) {
                            k5.t(32);
                            k5.t(32);
                            int i62 = k5.i(i5) + 1;
                            k5.t(1);
                            if (i61 != 1) {
                                a6 = a7;
                                bArr = bArr2;
                                j6 = i58 * i57;
                            } else if (i57 != 0) {
                                a6 = a7;
                                bArr = bArr2;
                                j6 = (long) Math.floor(Math.pow(i58, 1.0d / i57));
                            } else {
                                a6 = a7;
                                bArr = bArr2;
                                j6 = 0;
                            }
                            k5.t((int) (j6 * i62));
                        } else {
                            a6 = a7;
                            bArr = bArr2;
                        }
                        i11++;
                        a7 = a6;
                        bArr2 = bArr;
                        i5 = 4;
                        i10 = 5;
                    }
                }
            }
        }
        uVar = null;
        this.f11067n = uVar;
        if (uVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        A a10 = (A) uVar.f8985p;
        arrayList.add((byte[]) a10.f6518g);
        arrayList.add((byte[]) uVar.f8987r);
        L p4 = AbstractC0430b.p(AbstractC0582K.l((String[]) ((C0032v) uVar.f8986q).f311n));
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i("audio/vorbis");
        c1529p.f15400g = a10.f6515d;
        c1529p.f15401h = a10.f6514c;
        c1529p.f15386A = a10.f6512a;
        c1529p.f15387B = a10.f6513b;
        c1529p.f15409p = arrayList;
        c1529p.f15403j = p4;
        c0853d.f10393n = new C1530q(c1529p);
        return true;
    }

    @Override // l2.AbstractC0953h
    public final void d(boolean z4) {
        super.d(z4);
        if (z4) {
            this.f11067n = null;
            this.f11070q = null;
            this.f11071r = null;
        }
        this.f11068o = 0;
        this.f11069p = false;
    }
}
