package c4;

import b4.AbstractC0551c;
import d.F;

/* loaded from: classes.dex */
public final class i extends E3.a {

    /* renamed from: j, reason: collision with root package name */
    public final u f8945j;

    /* renamed from: k, reason: collision with root package name */
    public final F f8946k;

    public i(u uVar, AbstractC0551c abstractC0551c) {
        C3.l.f(uVar, "lexer");
        C3.l.f(abstractC0551c, "json");
        this.f8945j = uVar;
        this.f8946k = abstractC0551c.f8698b;
    }

    @Override // Z3.a
    public final F b() {
        return this.f8946k;
    }

    @Override // E3.a, Z3.c
    public final long f() {
        u uVar = this.f8945j;
        String l5 = uVar.l();
        try {
            C3.l.f(l5, "<this>");
            o3.u m02 = E3.a.m0(l5);
            if (m02 != null) {
                return m02.f13161n;
            }
            K3.v.a0(l5);
            throw null;
        } catch (IllegalArgumentException unused) {
            u.q(uVar, "Failed to parse type 'ULong' for input '" + l5 + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // E3.a, Z3.c
    public final int s() {
        u uVar = this.f8945j;
        String l5 = uVar.l();
        try {
            C3.l.f(l5, "<this>");
            o3.s l02 = E3.a.l0(l5);
            if (l02 != null) {
                return l02.f13159n;
            }
            K3.v.a0(l5);
            throw null;
        } catch (IllegalArgumentException unused) {
            u.q(uVar, "Failed to parse type 'UInt' for input '" + l5 + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // Z3.a
    public final int t(Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[Catch: IllegalArgumentException -> 0x002d, TryCatch #0 {IllegalArgumentException -> 0x002d, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001e, B:9:0x0026, B:12:0x0029, B:13:0x002c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[Catch: IllegalArgumentException -> 0x002d, TryCatch #0 {IllegalArgumentException -> 0x002d, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001e, B:9:0x0026, B:12:0x0029, B:13:0x002c), top: B:2:0x0007 }] */
    @Override // E3.a, Z3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte v() {
        /*
            r5 = this;
            c4.u r0 = r5.f8945j
            java.lang.String r1 = r0.l()
            r2 = 0
            java.lang.String r3 = "<this>"
            C3.l.f(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L2d
            o3.s r3 = E3.a.l0(r1)     // Catch: java.lang.IllegalArgumentException -> L2d
            if (r3 == 0) goto L1c
            int r3 = r3.f13159n     // Catch: java.lang.IllegalArgumentException -> L2d
            r4 = 255(0xff, float:3.57E-43)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L2d
            if (r4 <= 0) goto L1e
        L1c:
            r4 = r2
            goto L24
        L1e:
            byte r3 = (byte) r3     // Catch: java.lang.IllegalArgumentException -> L2d
            o3.q r4 = new o3.q     // Catch: java.lang.IllegalArgumentException -> L2d
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L2d
        L24:
            if (r4 == 0) goto L29
            byte r0 = r4.f13157n     // Catch: java.lang.IllegalArgumentException -> L2d
            return r0
        L29:
            K3.v.a0(r1)     // Catch: java.lang.IllegalArgumentException -> L2d
            throw r2     // Catch: java.lang.IllegalArgumentException -> L2d
        L2d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to parse type 'UByte' for input '"
            r3.<init>(r4)
            r3.append(r1)
            r1 = 39
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 6
            r4 = 0
            c4.u.q(r0, r1, r4, r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.i.v():byte");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001f, B:9:0x0027, B:12:0x002a, B:13:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001f, B:9:0x0027, B:12:0x002a, B:13:0x002d), top: B:2:0x0007 }] */
    @Override // E3.a, Z3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final short w() {
        /*
            r5 = this;
            c4.u r0 = r5.f8945j
            java.lang.String r1 = r0.l()
            r2 = 0
            java.lang.String r3 = "<this>"
            C3.l.f(r1, r3)     // Catch: java.lang.IllegalArgumentException -> L2e
            o3.s r3 = E3.a.l0(r1)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r3 == 0) goto L1d
            int r3 = r3.f13159n     // Catch: java.lang.IllegalArgumentException -> L2e
            r4 = 65535(0xffff, float:9.1834E-41)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r4 <= 0) goto L1f
        L1d:
            r4 = r2
            goto L25
        L1f:
            short r3 = (short) r3     // Catch: java.lang.IllegalArgumentException -> L2e
            o3.x r4 = new o3.x     // Catch: java.lang.IllegalArgumentException -> L2e
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L2e
        L25:
            if (r4 == 0) goto L2a
            short r0 = r4.f13164n     // Catch: java.lang.IllegalArgumentException -> L2e
            return r0
        L2a:
            K3.v.a0(r1)     // Catch: java.lang.IllegalArgumentException -> L2e
            throw r2     // Catch: java.lang.IllegalArgumentException -> L2e
        L2e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to parse type 'UShort' for input '"
            r3.<init>(r4)
            r3.append(r1)
            r1 = 39
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 6
            r4 = 0
            c4.u.q(r0, r1, r4, r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.i.w():short");
    }
}
