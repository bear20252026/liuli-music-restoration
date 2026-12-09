package k2;

import K1.S;
import Q1.AbstractC0430b;
import android.util.Pair;
import b3.AbstractC0545d;
import u1.M;
import x1.y;
import y1.C1775c;

/* renamed from: k2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0883f {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f10556a;

    static {
        int i5 = y.f16720a;
        f10556a = "OpusHead".getBytes(AbstractC0545d.f8670c);
    }

    public static S a(int i5, x1.r rVar) {
        rVar.G(i5 + 12);
        rVar.H(1);
        b(rVar);
        rVar.H(2);
        int u4 = rVar.u();
        if ((u4 & 128) != 0) {
            rVar.H(2);
        }
        if ((u4 & 64) != 0) {
            rVar.H(rVar.u());
        }
        if ((u4 & 32) != 0) {
            rVar.H(2);
        }
        rVar.H(1);
        b(rVar);
        String b5 = M.b(rVar.u());
        if ("audio/mpeg".equals(b5) || "audio/vnd.dts".equals(b5) || "audio/vnd.dts.hd".equals(b5)) {
            return new S(b5, null, -1L, -1L);
        }
        rVar.H(4);
        long w4 = rVar.w();
        long w5 = rVar.w();
        rVar.H(1);
        int b6 = b(rVar);
        byte[] bArr = new byte[b6];
        rVar.e(bArr, 0, b6);
        return new S(b5, bArr, w5 > 0 ? w5 : -1L, w4 > 0 ? w4 : -1L);
    }

    public static int b(x1.r rVar) {
        int u4 = rVar.u();
        int i5 = u4 & 127;
        while ((u4 & 128) == 128) {
            u4 = rVar.u();
            i5 = (i5 << 7) | (u4 & 127);
        }
        return i5;
    }

    public static C1775c c(x1.r rVar) {
        long o5;
        long o6;
        rVar.G(8);
        if (C1.a.d(rVar.g()) == 0) {
            o5 = rVar.w();
            o6 = rVar.w();
        } else {
            o5 = rVar.o();
            o6 = rVar.o();
        }
        return new C1775c(o5, o6, rVar.w());
    }

    public static Pair d(x1.r rVar, int i5, int i6) {
        Integer num;
        r rVar2;
        Pair create;
        int i7;
        int i8;
        byte[] bArr;
        int i9 = rVar.f16707b;
        while (i9 - i5 < i6) {
            rVar.G(i9);
            int g5 = rVar.g();
            AbstractC0430b.c("childAtomSize must be positive", g5 > 0);
            if (rVar.g() == 1936289382) {
                int i10 = i9 + 8;
                int i11 = 0;
                int i12 = -1;
                String str = null;
                Integer num2 = null;
                while (i10 - i9 < g5) {
                    rVar.G(i10);
                    int g6 = rVar.g();
                    int g7 = rVar.g();
                    if (g7 == 1718775137) {
                        num2 = Integer.valueOf(rVar.g());
                    } else if (g7 == 1935894637) {
                        rVar.H(4);
                        str = rVar.s(4, AbstractC0545d.f8670c);
                    } else if (g7 == 1935894633) {
                        i12 = i10;
                        i11 = g6;
                    }
                    i10 += g6;
                }
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    AbstractC0430b.c("frma atom is mandatory", num2 != null);
                    AbstractC0430b.c("schi atom is mandatory", i12 != -1);
                    int i13 = i12 + 8;
                    while (true) {
                        if (i13 - i12 >= i11) {
                            num = num2;
                            rVar2 = null;
                            break;
                        }
                        rVar.G(i13);
                        int g8 = rVar.g();
                        if (rVar.g() == 1952804451) {
                            int d5 = C1.a.d(rVar.g());
                            rVar.H(1);
                            if (d5 == 0) {
                                rVar.H(1);
                                i7 = 0;
                                i8 = 0;
                            } else {
                                int u4 = rVar.u();
                                int i14 = (u4 & 240) >> 4;
                                i7 = u4 & 15;
                                i8 = i14;
                            }
                            boolean z4 = rVar.u() == 1;
                            int u5 = rVar.u();
                            byte[] bArr2 = new byte[16];
                            rVar.e(bArr2, 0, 16);
                            if (z4 && u5 == 0) {
                                int u6 = rVar.u();
                                byte[] bArr3 = new byte[u6];
                                rVar.e(bArr3, 0, u6);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = num2;
                            rVar2 = new r(z4, str, u5, bArr2, i8, i7, bArr);
                        } else {
                            i13 += g8;
                        }
                    }
                    AbstractC0430b.c("tenc atom is mandatory", rVar2 != null);
                    int i15 = y.f16720a;
                    create = Pair.create(num, rVar2);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i9 += g5;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:653:0x0de4, code lost:
    
        if (r3 != 3) goto L634;
     */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0c46  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0c48  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static J0.g e(x1.r r60, int r61, int r62, java.lang.String r63, u1.C1526m r64, boolean r65) {
        /*
            Method dump skipped, instructions count: 3861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.AbstractC0883f.e(x1.r, int, int, java.lang.String, u1.m, boolean):J0.g");
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x00db, code lost:
    
        if (r6 == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x00dd, code lost:
    
        r6 = -9223372036854775807L;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x054f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x08ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x06d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList f(k2.C0878a r45, Q1.w r46, long r47, u1.C1526m r49, boolean r50, boolean r51, b3.InterfaceC0546e r52) {
        /*
            Method dump skipped, instructions count: 2229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.AbstractC0883f.f(k2.a, Q1.w, long, u1.m, boolean, boolean, b3.e):java.util.ArrayList");
    }
}
