package s;

import s0.C1465B;
import s0.C1473h;
import s0.EnumC1474i;
import s3.InterfaceC1488d;
import u.C1509a;
import u.C1510b;
import y0.AbstractC1760m;
import y0.InterfaceC1758k;

/* renamed from: s.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1412Q extends AbstractC1760m implements y0.j0, InterfaceC1758k {

    /* renamed from: C, reason: collision with root package name */
    public EnumC1418c0 f14344C;

    /* renamed from: D, reason: collision with root package name */
    public B3.c f14345D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f14346E;

    /* renamed from: F, reason: collision with root package name */
    public u.l f14347F;

    /* renamed from: G, reason: collision with root package name */
    public P3.k f14348G;
    public C1510b H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C1465B f14349J;

    public AbstractC1412Q(B3.c cVar, boolean z4, u.l lVar, EnumC1418c0 enumC1418c0) {
        this.f14344C = enumC1418c0;
        this.f14345D = cVar;
        this.f14346E = z4;
        this.f14347F = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object S0(s.AbstractC1412Q r5, s3.InterfaceC1488d r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof s.C1407L
            if (r0 == 0) goto L16
            r0 = r6
            s.L r0 = (s.C1407L) r0
            int r1 = r0.f14307q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f14307q = r1
            goto L1b
        L16:
            s.L r0 = new s.L
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f14305o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14307q
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            s.Q r5 = r0.f14304n
            e3.d.a0(r6)
            goto L4f
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            e3.d.a0(r6)
            u.b r6 = r5.H
            if (r6 == 0) goto L52
            u.l r2 = r5.f14347F
            if (r2 == 0) goto L4f
            u.a r4 = new u.a
            r4.<init>(r6)
            r0.f14304n = r5
            r0.f14307q = r3
            java.lang.Object r6 = r2.a(r4, r0)
            if (r6 != r1) goto L4f
            goto L59
        L4f:
            r6 = 0
            r5.H = r6
        L52:
            r0 = 0
            r5.Y0(r0)
            o3.z r1 = o3.z.f13166a
        L59:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1412Q.S0(s.Q, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r8v4, types: [u.k, u.b, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object T0(s.AbstractC1412Q r6, s.C1452u r7, s3.InterfaceC1488d r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof s.C1408M
            if (r0 == 0) goto L16
            r0 = r8
            s.M r0 = (s.C1408M) r0
            int r1 = r0.f14314s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f14314s = r1
            goto L1b
        L16:
            s.M r0 = new s.M
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f14312q
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14314s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            u.b r6 = r0.f14311p
            s.u r7 = r0.f14310o
            s.Q r0 = r0.f14309n
            e3.d.a0(r8)
            goto L7a
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            s.u r7 = r0.f14310o
            s.Q r6 = r0.f14309n
            e3.d.a0(r8)
            goto L60
        L43:
            e3.d.a0(r8)
            u.b r8 = r6.H
            if (r8 == 0) goto L60
            u.l r2 = r6.f14347F
            if (r2 == 0) goto L60
            u.a r5 = new u.a
            r5.<init>(r8)
            r0.f14309n = r6
            r0.f14310o = r7
            r0.f14314s = r4
            java.lang.Object r8 = r2.a(r5, r0)
            if (r8 != r1) goto L60
            goto L85
        L60:
            u.b r8 = new u.b
            r8.<init>()
            u.l r2 = r6.f14347F
            if (r2 == 0) goto L7c
            r0.f14309n = r6
            r0.f14310o = r7
            r0.f14311p = r8
            r0.f14314s = r3
            java.lang.Object r0 = r2.a(r8, r0)
            if (r0 != r1) goto L78
            goto L85
        L78:
            r0 = r6
            r6 = r8
        L7a:
            r8 = r6
            r6 = r0
        L7c:
            r6.H = r8
            long r7 = r7.f14548a
            r6.X0(r7)
            o3.z r1 = o3.z.f13166a
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1412Q.T0(s.Q, s.u, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object U0(s.AbstractC1412Q r5, s.C1454v r6, s3.InterfaceC1488d r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof s.C1409N
            if (r0 == 0) goto L16
            r0 = r7
            s.N r0 = (s.C1409N) r0
            int r1 = r0.f14320r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f14320r = r1
            goto L1b
        L16:
            s.N r0 = new s.N
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f14318p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14320r
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            s.v r6 = r0.f14317o
            s.Q r5 = r0.f14316n
            e3.d.a0(r7)
            goto L53
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            e3.d.a0(r7)
            u.b r7 = r5.H
            if (r7 == 0) goto L56
            u.l r2 = r5.f14347F
            if (r2 == 0) goto L53
            u.c r4 = new u.c
            r4.<init>(r7)
            r0.f14316n = r5
            r0.f14317o = r6
            r0.f14320r = r3
            java.lang.Object r7 = r2.a(r4, r0)
            if (r7 != r1) goto L53
            goto L5d
        L53:
            r7 = 0
            r5.H = r7
        L56:
            long r6 = r6.f14552a
            r5.Y0(r6)
            o3.z r1 = o3.z.f13166a
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1412Q.U0(s.Q, s.v, s3.d):java.lang.Object");
    }

    @Override // Z.n
    public final void I0() {
        this.I = false;
        V0();
    }

    public final void V0() {
        C1510b c1510b = this.H;
        if (c1510b != null) {
            u.l lVar = this.f14347F;
            if (lVar != null) {
                lVar.b(new C1509a(c1510b));
            }
            this.H = null;
        }
    }

    public abstract Object W0(C1410O c1410o, InterfaceC1488d interfaceC1488d);

    public abstract void X0(long j5);

    public abstract void Y0(long j5);

    @Override // y0.j0
    public void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        if (this.f14346E && this.f14349J == null) {
            C1406K c1406k = new C1406K(this, null);
            C1473h c1473h2 = s0.v.f14666a;
            C1465B c1465b = new C1465B(null, null, null, c1406k);
            P0(c1465b);
            this.f14349J = c1465b;
        }
        C1465B c1465b2 = this.f14349J;
        if (c1465b2 != null) {
            c1465b2.Z(c1473h, enumC1474i, j5);
        }
    }

    public abstract boolean Z0();

    public final void a1(B3.c cVar, boolean z4, u.l lVar, EnumC1418c0 enumC1418c0, boolean z5) {
        C1465B c1465b;
        this.f14345D = cVar;
        boolean z6 = true;
        if (this.f14346E != z4) {
            this.f14346E = z4;
            if (!z4) {
                V0();
                C1465B c1465b2 = this.f14349J;
                if (c1465b2 != null) {
                    Q0(c1465b2);
                }
                this.f14349J = null;
            }
            z5 = true;
        }
        if (!C3.l.a(this.f14347F, lVar)) {
            V0();
            this.f14347F = lVar;
        }
        if (this.f14344C != enumC1418c0) {
            this.f14344C = enumC1418c0;
        } else {
            z6 = z5;
        }
        if (!z6 || (c1465b = this.f14349J) == null) {
            return;
        }
        c1465b.R0();
    }

    @Override // y0.j0
    public final void k0() {
        C1465B c1465b = this.f14349J;
        if (c1465b != null) {
            c1465b.k0();
        }
    }
}
