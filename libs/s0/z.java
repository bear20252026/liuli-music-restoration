package s0;

import N3.C0403h;
import N3.InterfaceC0401f;
import e4.AbstractC0691c;
import f0.C0702f;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import y0.AbstractC1753f;
import z0.O0;

/* loaded from: classes.dex */
public final class z implements T0.b, InterfaceC1488d {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1488d f14677n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f14678o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC0401f f14679p;

    /* renamed from: q, reason: collision with root package name */
    public EnumC1474i f14680q = EnumC1474i.f14627o;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1465B f14681r;

    public z(C1465B c1465b, C0403h c0403h) {
        this.f14681r = c1465b;
        this.f14677n = c0403h;
        this.f14678o = c1465b;
    }

    @Override // T0.b
    public final long A(long j5) {
        return this.f14678o.A(j5);
    }

    @Override // T0.b
    public final float B(float f5) {
        return this.f14678o.a() * f5;
    }

    @Override // T0.b
    public final float L(long j5) {
        return this.f14678o.L(j5);
    }

    @Override // T0.b
    public final int Q(float f5) {
        return this.f14678o.Q(f5);
    }

    @Override // T0.b
    public final float a() {
        return this.f14678o.a();
    }

    public final Object c(EnumC1474i enumC1474i, InterfaceC1488d interfaceC1488d) {
        C0403h c0403h = new C0403h(1, e4.l.F(interfaceC1488d));
        c0403h.t();
        this.f14680q = enumC1474i;
        this.f14679p = c0403h;
        Object s5 = c0403h.s();
        t3.a aVar = t3.a.f14864n;
        return s5;
    }

    @Override // T0.b
    public final long d0(long j5) {
        return this.f14678o.d0(j5);
    }

    public final long f() {
        C1465B c1465b = this.f14681r;
        c1465b.getClass();
        long d02 = c1465b.d0(AbstractC1753f.t(c1465b).f16953F.g());
        long j5 = c1465b.f14600J;
        return AbstractC0691c.i(Math.max(0.0f, C0702f.d(d02) - ((int) (j5 >> 32))) / 2.0f, Math.max(0.0f, C0702f.b(d02) - ((int) (j5 & 4294967295L))) / 2.0f);
    }

    public final O0 g() {
        C1465B c1465b = this.f14681r;
        c1465b.getClass();
        return AbstractC1753f.t(c1465b).f16953F;
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return C1494j.f14697n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [N3.Y] */
    /* JADX WARN: Type inference failed for: r7v4, types: [N3.Y] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [B3.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(long r7, B3.e r9, s3.InterfaceC1488d r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof s0.w
            if (r0 == 0) goto L13
            r0 = r10
            s0.w r0 = (s0.w) r0
            int r1 = r0.f14670q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14670q = r1
            goto L18
        L13:
            s0.w r0 = new s0.w
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f14668o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14670q
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            N3.m0 r7 = r0.f14667n
            e3.d.a0(r10)     // Catch: java.lang.Throwable -> L29
            goto L68
        L29:
            r8 = move-exception
            goto L6e
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            e3.d.a0(r10)
            r4 = 0
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 > 0) goto L4c
            N3.f r10 = r6.f14679p
            if (r10 == 0) goto L4c
            s0.j r2 = new s0.j
            r2.<init>(r7)
            o3.l r2 = e3.d.J(r2)
            r10.resumeWith(r2)
        L4c:
            s0.B r10 = r6.f14681r
            N3.w r10 = r10.D0()
            s0.x r2 = new s0.x
            r4 = 0
            r2.<init>(r7, r6, r4)
            r7 = 3
            N3.m0 r7 = N3.AbstractC0419y.s(r10, r4, r4, r2, r7)
            r0.f14667n = r7     // Catch: java.lang.Throwable -> L29
            r0.f14670q = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r10 = r9.invoke(r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r10 != r1) goto L68
            return r1
        L68:
            s0.b r8 = s0.C1467b.f14602n
            r7.c(r8)
            return r10
        L6e:
            s0.b r9 = s0.C1467b.f14602n
            r7.c(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.z.i(long, B3.e, s3.d):java.lang.Object");
    }

    @Override // T0.b
    public final float j0(long j5) {
        return this.f14678o.j0(j5);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(long r5, s.H0 r7, s3.InterfaceC1488d r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof s0.y
            if (r0 == 0) goto L13
            r0 = r8
            s0.y r0 = (s0.y) r0
            int r1 = r0.f14676p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14676p = r1
            goto L18
        L13:
            s0.y r0 = new s0.y
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f14674n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14676p
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r8)     // Catch: s0.C1475j -> L3b
            goto L3c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            e3.d.a0(r8)
            r0.f14676p = r3     // Catch: s0.C1475j -> L3b
            java.lang.Object r8 = r4.i(r5, r7, r0)     // Catch: s0.C1475j -> L3b
            if (r8 != r1) goto L3c
            return r1
        L3b:
            r8 = 0
        L3c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.z.n(long, s.H0, s3.d):java.lang.Object");
    }

    @Override // T0.b
    public final float r() {
        return this.f14678o.r();
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        C1465B c1465b = this.f14681r;
        synchronized (c1465b.f14599G) {
            c1465b.f14599G.m(this);
        }
        this.f14677n.resumeWith(obj);
    }

    @Override // T0.b
    public final long s0(float f5) {
        return this.f14678o.s0(f5);
    }

    @Override // T0.b
    public final float y0(int i5) {
        return this.f14678o.y0(i5);
    }

    @Override // T0.b
    public final long z(float f5) {
        return this.f14678o.z(f5);
    }

    @Override // T0.b
    public final float z0(float f5) {
        return f5 / this.f14678o.a();
    }
}
