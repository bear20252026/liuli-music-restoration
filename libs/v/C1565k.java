package v;

import w0.InterfaceC1615I;
import w0.InterfaceC1647q;
import y0.InterfaceC1769w;

/* renamed from: v.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1565k extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public float f15681A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f15682B;

    public final long P0(long j5, boolean z4) {
        int round;
        int g5 = T0.a.g(j5);
        if (g5 == Integer.MAX_VALUE || (round = Math.round(g5 * this.f15681A)) <= 0) {
            return 0L;
        }
        long d5 = q0.c.d(round, g5);
        if (!z4 || J2.a.h0(j5, d5)) {
            return d5;
        }
        return 0L;
    }

    public final long Q0(long j5, boolean z4) {
        int round;
        int h5 = T0.a.h(j5);
        if (h5 == Integer.MAX_VALUE || (round = Math.round(h5 / this.f15681A)) <= 0) {
            return 0L;
        }
        long d5 = q0.c.d(h5, round);
        if (!z4 || J2.a.h0(j5, d5)) {
            return d5;
        }
        return 0L;
    }

    public final long R0(long j5, boolean z4) {
        int i5 = T0.a.i(j5);
        int round = Math.round(i5 * this.f15681A);
        if (round <= 0) {
            return 0L;
        }
        long d5 = q0.c.d(round, i5);
        if (!z4 || J2.a.h0(j5, d5)) {
            return d5;
        }
        return 0L;
    }

    public final long S0(long j5, boolean z4) {
        int j6 = T0.a.j(j5);
        int round = Math.round(j6 / this.f15681A);
        if (round <= 0) {
            return 0L;
        }
        long d5 = q0.c.d(j6, round);
        if (!z4 || J2.a.h0(j5, d5)) {
            return d5;
        }
        return 0L;
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return i5 != Integer.MAX_VALUE ? Math.round(i5 / this.f15681A) : interfaceC1615I.c(i5);
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return i5 != Integer.MAX_VALUE ? Math.round(i5 * this.f15681A) : interfaceC1615I.e0(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (T0.j.a(r5, 0) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bf, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        if (T0.j.a(r5, 0) == false) goto L53;
     */
    @Override // y0.InterfaceC1769w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w0.InterfaceC1617K e(w0.InterfaceC1618L r8, w0.InterfaceC1615I r9, long r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C1565k.e(w0.L, w0.I, long):w0.K");
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return i5 != Integer.MAX_VALUE ? Math.round(i5 / this.f15681A) : interfaceC1615I.g0(i5);
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return i5 != Integer.MAX_VALUE ? Math.round(i5 * this.f15681A) : interfaceC1615I.a0(i5);
    }
}
