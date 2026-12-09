package v;

import C.P0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class T extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public float f15611A;

    /* renamed from: B, reason: collision with root package name */
    public float f15612B;

    /* renamed from: C, reason: collision with root package name */
    public float f15613C;

    /* renamed from: D, reason: collision with root package name */
    public float f15614D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f15615E;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r5 != Integer.MAX_VALUE) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long P0(T0.b r8) {
        /*
            r7 = this;
            float r0 = r7.f15613C
            r1 = 2143289344(0x7fc00000, float:NaN)
            boolean r0 = T0.e.a(r0, r1)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            if (r0 != 0) goto L18
            float r0 = r7.f15613C
            int r0 = r8.Q(r0)
            if (r0 >= 0) goto L19
            r0 = r3
            goto L19
        L18:
            r0 = r2
        L19:
            float r4 = r7.f15614D
            boolean r4 = T0.e.a(r4, r1)
            if (r4 != 0) goto L2b
            float r4 = r7.f15614D
            int r4 = r8.Q(r4)
            if (r4 >= 0) goto L2c
            r4 = r3
            goto L2c
        L2b:
            r4 = r2
        L2c:
            float r5 = r7.f15611A
            boolean r5 = T0.e.a(r5, r1)
            if (r5 != 0) goto L43
            float r5 = r7.f15611A
            int r5 = r8.Q(r5)
            if (r5 <= r0) goto L3d
            r5 = r0
        L3d:
            if (r5 >= 0) goto L40
            r5 = r3
        L40:
            if (r5 == r2) goto L43
            goto L44
        L43:
            r5 = r3
        L44:
            float r6 = r7.f15612B
            boolean r1 = T0.e.a(r6, r1)
            if (r1 != 0) goto L5b
            float r1 = r7.f15612B
            int r8 = r8.Q(r1)
            if (r8 <= r4) goto L55
            r8 = r4
        L55:
            if (r8 >= 0) goto L58
            r8 = r3
        L58:
            if (r8 == r2) goto L5b
            r3 = r8
        L5b:
            long r0 = J2.a.s(r5, r0, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v.T.P0(T0.b):long");
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        long P02 = P0(interfaceC1647q);
        return T0.a.e(P02) ? T0.a.g(P02) : J2.a.M(P02, interfaceC1615I.c(i5));
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        long P02 = P0(interfaceC1647q);
        return T0.a.f(P02) ? T0.a.h(P02) : J2.a.N(P02, interfaceC1615I.e0(i5));
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        int j6;
        int h5;
        int i5;
        int g5;
        long s5;
        long P02 = P0(interfaceC1618L);
        if (this.f15615E) {
            s5 = J2.a.L(j5, P02);
        } else {
            if (T0.e.a(this.f15611A, Float.NaN)) {
                j6 = T0.a.j(j5);
                int h6 = T0.a.h(P02);
                if (j6 > h6) {
                    j6 = h6;
                }
            } else {
                j6 = T0.a.j(P02);
            }
            if (T0.e.a(this.f15613C, Float.NaN)) {
                h5 = T0.a.h(j5);
                int j7 = T0.a.j(P02);
                if (h5 < j7) {
                    h5 = j7;
                }
            } else {
                h5 = T0.a.h(P02);
            }
            if (T0.e.a(this.f15612B, Float.NaN)) {
                i5 = T0.a.i(j5);
                int g6 = T0.a.g(P02);
                if (i5 > g6) {
                    i5 = g6;
                }
            } else {
                i5 = T0.a.i(P02);
            }
            if (T0.e.a(this.f15614D, Float.NaN)) {
                g5 = T0.a.g(j5);
                int i6 = T0.a.i(P02);
                if (g5 < i6) {
                    g5 = i6;
                }
            } else {
                g5 = T0.a.g(P02);
            }
            s5 = J2.a.s(j6, h5, i5, g5);
        }
        AbstractC1624S b5 = interfaceC1615I.b(s5);
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new P0(b5, 11));
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        long P02 = P0(interfaceC1647q);
        return T0.a.e(P02) ? T0.a.g(P02) : J2.a.M(P02, interfaceC1615I.g0(i5));
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        long P02 = P0(interfaceC1647q);
        return T0.a.f(P02) ? T0.a.h(P02) : J2.a.N(P02, interfaceC1615I.a0(i5));
    }
}
