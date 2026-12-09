package t;

import B2.C;
import p.C1272x;
import p.InterfaceC1260l;
import s.A0;
import s.C1423f;
import s.C1430i0;
import s.Z;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class g implements Z {

    /* renamed from: a, reason: collision with root package name */
    public final C f14766a;

    /* renamed from: b, reason: collision with root package name */
    public final C1272x f14767b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1260l f14768c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430i0 f14769d = androidx.compose.foundation.gestures.a.f8319b;

    public g(C c5, C1272x c1272x, InterfaceC1260l interfaceC1260l) {
        this.f14766a = c5;
        this.f14767b = c1272x;
        this.f14768c = interfaceC1260l;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(t.g r7, s.A0 r8, float r9, float r10, t.c r11, s3.InterfaceC1488d r12) {
        /*
            r7.getClass()
            boolean r0 = r12 instanceof t.f
            if (r0 == 0) goto L17
            r0 = r12
            t.f r0 = (t.f) r0
            int r1 = r0.f14765p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.f14765p = r1
        L15:
            r6 = r0
            goto L1d
        L17:
            t.f r0 = new t.f
            r0.<init>(r7, r12)
            goto L15
        L1d:
            java.lang.Object r12 = r6.f14763n
            t3.a r0 = t3.a.f14864n
            int r1 = r6.f14765p
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            e3.d.a0(r12)
            goto La3
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            e3.d.a0(r12)
            float r12 = java.lang.Math.abs(r9)
            r1 = 0
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 != 0) goto L42
            goto L4a
        L42:
            float r12 = java.lang.Math.abs(r10)
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 != 0) goto L52
        L4a:
            r7 = 28
            p.m r7 = p.AbstractC1244d.b(r9, r10, r7)
        L50:
            r0 = r7
            goto La8
        L52:
            r6.f14765p = r2
            p.B0 r12 = p.C0.f13182a
            D2.a r12 = new D2.a
            p.x r2 = r7.f14767b
            h1.h r3 = r2.f13553a
            r12.<init>(r3)
            p.n r3 = new p.n
            r3.<init>(r1)
            p.n r1 = new p.n
            r1.<init>(r10)
            p.r r12 = r12.y(r3, r1)
            p.n r12 = (p.C1263n) r12
            float r12 = r12.f13438a
            float r12 = java.lang.Math.abs(r12)
            float r1 = java.lang.Math.abs(r9)
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 < 0) goto L86
            h1.h r7 = new h1.h
            r12 = 13
            r7.<init>(r12, r2)
            r1 = r7
            goto L90
        L86:
            h1.h r12 = new h1.h
            p.l r7 = r7.f14768c
            r1 = 14
            r12.<init>(r1, r7)
            r1 = r12
        L90:
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r9)
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r10)
            r2 = r8
            r5 = r11
            java.lang.Object r12 = r1.n(r2, r3, r4, r5, r6)
            if (r12 != r0) goto La3
            goto La8
        La3:
            t.a r12 = (t.C1496a) r12
            p.m r7 = r12.f14746b
            goto L50
        La8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t.g.b(t.g, s.A0, float, float, t.c, s3.d):java.lang.Object");
    }

    @Override // s.Z
    public Object a(A0 a02, float f5, InterfaceC1488d interfaceC1488d) {
        return d(a02, f5, C1423f.f14449t, interfaceC1488d);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(s.A0 r11, float r12, B3.c r13, s3.InterfaceC1488d r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof t.C1497b
            if (r0 == 0) goto L13
            r0 = r14
            t.b r0 = (t.C1497b) r0
            int r1 = r0.f14750q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14750q = r1
            goto L18
        L13:
            t.b r0 = new t.b
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f14748o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14750q
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            B3.c r13 = r0.f14747n
            e3.d.a0(r14)
            goto L4c
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            e3.d.a0(r14)
            s.i0 r14 = r10.f14769d
            t.d r2 = new t.d
            r9 = 0
            r4 = r2
            r5 = r10
            r6 = r12
            r7 = r13
            r8 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f14747n = r13
            r0.f14750q = r3
            java.lang.Object r14 = N3.AbstractC0419y.B(r14, r2, r0)
            if (r14 != r1) goto L4c
            return r1
        L4c:
            t.a r14 = (t.C1496a) r14
            java.lang.Float r11 = new java.lang.Float
            r12 = 0
            r11.<init>(r12)
            r13.invoke(r11)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: t.g.c(s.A0, float, B3.c, s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(s.A0 r5, float r6, B3.c r7, s3.InterfaceC1488d r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof t.e
            if (r0 == 0) goto L13
            r0 = r8
            t.e r0 = (t.e) r0
            int r1 = r0.f14762p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14762p = r1
            goto L18
        L13:
            t.e r0 = new t.e
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f14760n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14762p
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r8)
            goto L3b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            e3.d.a0(r8)
            r0.f14762p = r3
            java.lang.Object r8 = r4.c(r5, r6, r7, r0)
            if (r8 != r1) goto L3b
            return r1
        L3b:
            t.a r8 = (t.C1496a) r8
            java.lang.Object r5 = r8.f14745a
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L4b
            goto L57
        L4b:
            p.m r5 = r8.f14746b
            java.lang.Object r5 = r5.a()
            java.lang.Number r5 = (java.lang.Number) r5
            float r6 = r5.floatValue()
        L57:
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: t.g.d(s.A0, float, B3.c, s3.d):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return C3.l.a(gVar.f14768c, this.f14768c) && C3.l.a(gVar.f14767b, this.f14767b) && C3.l.a(gVar.f14766a, this.f14766a);
    }

    public final int hashCode() {
        return this.f14766a.hashCode() + ((this.f14767b.hashCode() + (this.f14768c.hashCode() * 31)) * 31);
    }
}
