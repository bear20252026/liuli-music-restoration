package t;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final float f14786a = 400;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r1v2, types: [C3.t, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(s.A0 r13, float r14, p.C1262m r15, p.C1272x r16, t.c r17, s3.InterfaceC1488d r18) {
        /*
            r0 = r15
            r1 = r18
            boolean r2 = r1 instanceof t.h
            if (r2 == 0) goto L16
            r2 = r1
            t.h r2 = (t.h) r2
            int r3 = r2.f14774r
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f14774r = r3
            goto L1b
        L16:
            t.h r2 = new t.h
            r2.<init>(r1)
        L1b:
            java.lang.Object r1 = r2.f14773q
            t3.a r3 = t3.a.f14864n
            int r4 = r2.f14774r
            r5 = 1
            if (r4 == 0) goto L38
            if (r4 != r5) goto L30
            float r0 = r2.f14770n
            C3.t r3 = r2.f14772p
            p.m r2 = r2.f14771o
            e3.d.a0(r1)
            goto L74
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            e3.d.a0(r1)
            C3.t r1 = new C3.t
            r1.<init>()
            java.lang.Object r4 = r15.a()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L51
            r4 = r5
            goto L52
        L51:
            r4 = 0
        L52:
            r4 = r4 ^ r5
            t.i r12 = new t.i
            r11 = 0
            r6 = r12
            r7 = r14
            r8 = r1
            r9 = r13
            r10 = r17
            r6.<init>(r7, r8, r9, r10, r11)
            r2.f14771o = r0
            r2.f14772p = r1
            r6 = r14
            r2.f14770n = r6
            r2.f14774r = r5
            r5 = r16
            java.lang.Object r2 = p.AbstractC1244d.f(r15, r5, r4, r12, r2)
            if (r2 != r3) goto L71
            goto L82
        L71:
            r2 = r0
            r3 = r1
            r0 = r6
        L74:
            t.a r1 = new t.a
            float r3 = r3.f1298n
            float r0 = r0 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            r1.<init>(r3, r2)
            r3 = r1
        L82:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: t.k.a(s.A0, float, p.m, p.x, t.c, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r1v2, types: [C3.t, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(s.A0 r17, float r18, float r19, p.C1262m r20, p.InterfaceC1260l r21, B3.c r22, s3.InterfaceC1488d r23) {
        /*
            r0 = r18
            r1 = r23
            boolean r2 = r1 instanceof t.j
            if (r2 == 0) goto L18
            r2 = r1
            t.j r2 = (t.j) r2
            int r3 = r2.f14785s
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f14785s = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            t.j r2 = new t.j
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.f14784r
            t3.a r2 = t3.a.f14864n
            int r3 = r8.f14785s
            r9 = 0
            r4 = 1
            if (r3 == 0) goto L41
            if (r3 != r4) goto L39
            float r0 = r8.f14781o
            float r2 = r8.f14780n
            C3.t r3 = r8.f14783q
            p.m r4 = r8.f14782p
            e3.d.a0(r1)
            r11 = r0
            r0 = r2
            r10 = r4
            goto L96
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            e3.d.a0(r1)
            C3.t r1 = new C3.t
            r1.<init>()
            java.lang.Object r3 = r20.a()
            java.lang.Number r3 = (java.lang.Number) r3
            float r7 = r3.floatValue()
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r0)
            java.lang.Object r3 = r20.a()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L68
            r3 = r4
            goto L69
        L68:
            r3 = 0
        L69:
            r6 = r3 ^ 1
            t.i r16 = new t.i
            r15 = 1
            r10 = r16
            r11 = r19
            r12 = r1
            r13 = r17
            r14 = r22
            r10.<init>(r11, r12, r13, r14, r15)
            r10 = r20
            r8.f14782p = r10
            r8.f14783q = r1
            r8.f14780n = r0
            r8.f14781o = r7
            r8.f14785s = r4
            r3 = r20
            r4 = r5
            r5 = r21
            r11 = r7
            r7 = r16
            java.lang.Object r3 = p.AbstractC1244d.h(r3, r4, r5, r6, r7, r8)
            if (r3 != r2) goto L95
            goto Lb7
        L95:
            r3 = r1
        L96:
            java.lang.Object r1 = r10.a()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = c(r1, r11)
            t.a r2 = new t.a
            float r3 = r3.f1298n
            float r0 = r0 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            r0 = 29
            p.m r0 = p.AbstractC1244d.l(r10, r9, r1, r0)
            r2.<init>(r3, r0)
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t.k.b(s.A0, float, float, p.m, p.l, B3.c, s3.d):java.lang.Object");
    }

    public static final float c(float f5, float f6) {
        if (f6 == 0.0f) {
            return 0.0f;
        }
        return f6 > 0.0f ? m4.d.n(f5, f6) : m4.d.k(f5, f6);
    }
}
