package K;

import G.C0188q;
import N.C0372q;
import N.C0374r0;

/* loaded from: classes.dex */
public final class B0 {

    /* renamed from: a, reason: collision with root package name */
    public static final B0 f3457a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final float f3458b = 56;

    /* renamed from: c, reason: collision with root package name */
    public static final float f3459c = 280;

    /* renamed from: d, reason: collision with root package name */
    public static final float f3460d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final float f3461e = 2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f5  */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r28, boolean r29, u.l r30, Z.o r31, K.K1 r32, g0.S r33, float r34, float r35, N.C0372q r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.B0.a(boolean, boolean, u.l, Z.o, K.K1, g0.S, float, float, N.q, int, int):void");
    }

    public final void b(int i5, int i6, B3.e eVar, B3.e eVar2, B3.e eVar3, B3.e eVar4, B3.e eVar5, B3.e eVar6, B3.e eVar7, B3.e eVar8, B3.e eVar9, C0188q c0188q, K1 k12, C0372q c0372q, String str, u.l lVar, v.L l5, boolean z4, boolean z5, boolean z6) {
        int i7;
        int i8;
        v.L l6;
        int i9;
        v.L l7;
        c0372q.Z(-350442135);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0372q.i(eVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= c0372q.h(z4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.h(z5) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.g(c0188q) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= c0372q.g(lVar) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i7 |= c0372q.h(z6) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i7 |= c0372q.i(eVar2) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= c0372q.i(eVar3) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= c0372q.i(eVar4) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i8 = (c0372q.i(eVar5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0372q.i(eVar6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= c0372q.i(eVar7) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= c0372q.i(eVar8) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= c0372q.g(k12) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            i8 |= 65536;
        }
        if ((i6 & 1572864) == 0) {
            i8 |= c0372q.i(eVar9) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= c0372q.g(this) ? 8388608 : 4194304;
        }
        if ((i7 & 306783379) == 306783378 && (4793491 & i8) == 4793490 && c0372q.D()) {
            c0372q.S();
            l7 = l5;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                float f5 = L.N.f4755b;
                l6 = new v.L(f5, f5, f5, f5);
                i9 = (-458753) & i8;
            } else {
                c0372q.S();
                i9 = i8 & (-458753);
                l6 = l5;
            }
            c0372q.r();
            int i10 = i7 << 3;
            int i11 = i7 >> 3;
            int i12 = i7 >> 9;
            int i13 = i9 << 21;
            L.N.a((i10 & 112) | 6 | (i10 & 896) | (i11 & 7168) | (i12 & 57344) | (i12 & 458752) | (i12 & 3670016) | (i13 & 29360128) | (i13 & 234881024) | (i13 & 1879048192), (i7 & 896) | ((i9 >> 9) & 14) | ((i7 >> 6) & 112) | (i12 & 7168) | (i11 & 57344) | ((i9 << 6) & 3670016) | ((i9 << 3) & 29360128), eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, c0188q, k12, c0372q, str, lVar, l6, z5, z4, z6);
            l7 = l6;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new A0(this, str, eVar, z4, z5, c0188q, lVar, z6, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, k12, l7, eVar9, i5, i6);
        }
    }
}
