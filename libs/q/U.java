package q;

import N3.AbstractC0419y;
import s0.AbstractC1480o;
import s0.C1473h;
import s0.EnumC1474i;

/* loaded from: classes.dex */
public final class U extends Z.n implements y0.j0 {

    /* renamed from: A, reason: collision with root package name */
    public u.l f13734A;

    /* renamed from: B, reason: collision with root package name */
    public u.i f13735B;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r5v3, types: [u.i, u.k, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P0(q.U r4, s3.InterfaceC1488d r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof q.P
            if (r0 == 0) goto L16
            r0 = r5
            q.P r0 = (q.P) r0
            int r1 = r0.f13725r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13725r = r1
            goto L1b
        L16:
            q.P r0 = new q.P
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f13723p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f13725r
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            u.i r4 = r0.f13722o
            q.U r0 = r0.f13721n
            e3.d.a0(r5)
            r5 = r4
            r4 = r0
            goto L53
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            e3.d.a0(r5)
            u.i r5 = r4.f13735B
            if (r5 != 0) goto L55
            u.i r5 = new u.i
            r5.<init>()
            u.l r2 = r4.f13734A
            r0.f13721n = r4
            r0.f13722o = r5
            r0.f13725r = r3
            java.lang.Object r0 = r2.a(r5, r0)
            if (r0 != r1) goto L53
            goto L57
        L53:
            r4.f13735B = r5
        L55:
            o3.z r1 = o3.z.f13166a
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q.U.P0(q.U, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Q0(q.U r4, s3.InterfaceC1488d r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof q.Q
            if (r0 == 0) goto L16
            r0 = r5
            q.Q r0 = (q.Q) r0
            int r1 = r0.f13729q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f13729q = r1
            goto L1b
        L16:
            q.Q r0 = new q.Q
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f13727o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f13729q
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            q.U r4 = r0.f13726n
            e3.d.a0(r5)
            goto L4d
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            e3.d.a0(r5)
            u.i r5 = r4.f13735B
            if (r5 == 0) goto L50
            u.j r2 = new u.j
            r2.<init>(r5)
            u.l r5 = r4.f13734A
            r0.f13726n = r4
            r0.f13729q = r3
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L4d
            goto L52
        L4d:
            r5 = 0
            r4.f13735B = r5
        L50:
            o3.z r1 = o3.z.f13166a
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q.U.Q0(q.U, s3.d):java.lang.Object");
    }

    @Override // Z.n
    public final void I0() {
        R0();
    }

    public final void R0() {
        u.i iVar = this.f13735B;
        if (iVar != null) {
            this.f13734A.b(new u.j(iVar));
            this.f13735B = null;
        }
    }

    @Override // y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        if (enumC1474i == EnumC1474i.f14627o) {
            int i5 = c1473h.f14625c;
            if (AbstractC1480o.d(i5, 4)) {
                AbstractC0419y.s(D0(), null, null, new S(this, null), 3);
            } else if (AbstractC1480o.d(i5, 5)) {
                AbstractC0419y.s(D0(), null, null, new T(this, null), 3);
            }
        }
    }

    @Override // y0.j0
    public final void k0() {
        R0();
    }
}
