package r0;

import B2.C;
import N3.InterfaceC0417w;
import Z.n;
import f0.C0699c;
import p3.C1305m;
import y0.AbstractC1753f;
import y0.o0;

/* loaded from: classes.dex */
public final class f extends n implements o0, InterfaceC1378a {

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC1378a f14061A;

    /* renamed from: B, reason: collision with root package name */
    public C f14062B;

    /* renamed from: C, reason: collision with root package name */
    public final String f14063C;

    public f(InterfaceC1378a interfaceC1378a, C c5) {
        this.f14061A = interfaceC1378a;
        this.f14062B = c5 == null ? new C(16) : c5;
        this.f14063C = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // Z.n
    public final void H0() {
        C c5 = this.f14062B;
        c5.f450o = this;
        c5.f451p = new C1305m(5, this);
        c5.f452q = D0();
    }

    @Override // Z.n
    public final void I0() {
        C c5 = this.f14062B;
        if (((f) c5.f450o) == this) {
            c5.f450o = null;
        }
    }

    @Override // r0.InterfaceC1378a
    public final long N(int i5, long j5, long j6) {
        long N4 = this.f14061A.N(i5, j5, j6);
        boolean z4 = this.f7945z;
        f fVar = null;
        if (z4 && z4) {
            fVar = (f) AbstractC1753f.k(this);
        }
        f fVar2 = fVar;
        return C0699c.h(N4, fVar2 != null ? fVar2.N(i5, C0699c.h(j5, N4), C0699c.g(j6, N4)) : 0L);
    }

    public final InterfaceC0417w P0() {
        f fVar = this.f7945z ? (f) AbstractC1753f.k(this) : null;
        if (fVar != null) {
            return fVar.P0();
        }
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f14062B.f452q;
        if (interfaceC0417w != null) {
            return interfaceC0417w;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // r0.InterfaceC1378a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g0(long r10, s3.InterfaceC1488d r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof r0.e
            if (r0 == 0) goto L13
            r0 = r12
            r0.e r0 = (r0.e) r0
            int r1 = r0.f14060r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14060r = r1
            goto L18
        L13:
            r0.e r0 = new r0.e
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f14058p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14060r
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            long r10 = r0.f14057o
            e3.d.a0(r12)
            goto L7d
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            long r10 = r0.f14057o
            r0.f r2 = r0.f14056n
            e3.d.a0(r12)
            goto L5e
        L3d:
            e3.d.a0(r12)
            boolean r12 = r9.f7945z
            if (r12 == 0) goto L4d
            if (r12 == 0) goto L4d
            y0.o0 r12 = y0.AbstractC1753f.k(r9)
            r0.f r12 = (r0.f) r12
            goto L4e
        L4d:
            r12 = r3
        L4e:
            if (r12 == 0) goto L66
            r0.f14056n = r9
            r0.f14057o = r10
            r0.f14060r = r5
            java.lang.Object r12 = r12.g0(r10, r0)
            if (r12 != r1) goto L5d
            return r1
        L5d:
            r2 = r9
        L5e:
            T0.o r12 = (T0.o) r12
            long r5 = r12.f7213a
        L62:
            r7 = r10
            r10 = r5
            r5 = r7
            goto L6a
        L66:
            r5 = 0
            r2 = r9
            goto L62
        L6a:
            r0.a r12 = r2.f14061A
            long r5 = T0.o.d(r5, r10)
            r0.f14056n = r3
            r0.f14057o = r10
            r0.f14060r = r4
            java.lang.Object r12 = r12.g0(r5, r0)
            if (r12 != r1) goto L7d
            return r1
        L7d:
            T0.o r12 = (T0.o) r12
            long r0 = r12.f7213a
            long r10 = T0.o.e(r10, r0)
            T0.o r12 = new T0.o
            r12.<init>(r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.f.g0(long, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // r0.InterfaceC1378a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(long r16, long r18, s3.InterfaceC1488d r20) {
        /*
            r15 = this;
            r0 = r15
            r1 = r20
            boolean r2 = r1 instanceof r0.d
            if (r2 == 0) goto L16
            r2 = r1
            r0.d r2 = (r0.d) r2
            int r3 = r2.f14055s
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f14055s = r3
            goto L1b
        L16:
            r0.d r2 = new r0.d
            r2.<init>(r15, r1)
        L1b:
            java.lang.Object r1 = r2.f14053q
            t3.a r9 = t3.a.f14864n
            int r3 = r2.f14055s
            r10 = 2
            r4 = 1
            if (r3 == 0) goto L44
            if (r3 == r4) goto L38
            if (r3 != r10) goto L30
            long r2 = r2.f14051o
            e3.d.a0(r1)
            goto L92
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L38:
            long r3 = r2.f14052p
            long r5 = r2.f14051o
            r0.f r7 = r2.f14050n
            e3.d.a0(r1)
            r13 = r3
            r11 = r5
            goto L62
        L44:
            e3.d.a0(r1)
            r0.a r3 = r0.f14061A
            r2.f14050n = r0
            r11 = r16
            r2.f14051o = r11
            r13 = r18
            r2.f14052p = r13
            r2.f14055s = r4
            r4 = r16
            r6 = r18
            r8 = r2
            java.lang.Object r1 = r3.k(r4, r6, r8)
            if (r1 != r9) goto L61
            return r9
        L61:
            r7 = r0
        L62:
            T0.o r1 = (T0.o) r1
            long r4 = r1.f7213a
            boolean r1 = r7.f7945z
            r3 = 0
            if (r1 == 0) goto L74
            if (r1 == 0) goto L74
            y0.o0 r1 = y0.AbstractC1753f.k(r7)
            r0.f r1 = (r0.f) r1
            goto L75
        L74:
            r1 = r3
        L75:
            if (r1 == 0) goto L98
            long r6 = T0.o.e(r11, r4)
            long r11 = T0.o.d(r13, r4)
            r2.f14050n = r3
            r2.f14051o = r4
            r2.f14055s = r10
            r3 = r1
            r13 = r4
            r4 = r6
            r6 = r11
            r8 = r2
            java.lang.Object r1 = r3.k(r4, r6, r8)
            if (r1 != r9) goto L91
            return r9
        L91:
            r2 = r13
        L92:
            T0.o r1 = (T0.o) r1
            long r4 = r1.f7213a
            r13 = r2
            goto L9b
        L98:
            r13 = r4
            r4 = 0
        L9b:
            long r1 = T0.o.e(r13, r4)
            T0.o r3 = new T0.o
            r3.<init>(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.f.k(long, long, s3.d):java.lang.Object");
    }

    @Override // r0.InterfaceC1378a
    public final long q(long j5, int i5) {
        boolean z4 = this.f7945z;
        f fVar = null;
        if (z4 && z4) {
            fVar = (f) AbstractC1753f.k(this);
        }
        long q5 = fVar != null ? fVar.q(j5, i5) : 0L;
        return C0699c.h(q5, this.f14061A.q(C0699c.g(j5, q5), i5));
    }

    @Override // y0.o0
    public final Object v() {
        return this.f14063C;
    }
}
