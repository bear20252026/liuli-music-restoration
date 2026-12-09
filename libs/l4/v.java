package l4;

import r4.C1392h;
import r4.H;
import r4.J;

/* loaded from: classes.dex */
public final class v implements H {

    /* renamed from: n, reason: collision with root package name */
    public final long f11501n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11502o;

    /* renamed from: p, reason: collision with root package name */
    public final C1392h f11503p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public final C1392h f11504q = new Object();

    /* renamed from: r, reason: collision with root package name */
    public boolean f11505r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ x f11506s;

    /* JADX WARN: Type inference failed for: r1v1, types: [r4.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [r4.h, java.lang.Object] */
    public v(x xVar, long j5, boolean z4) {
        this.f11506s = xVar;
        this.f11501n = j5;
        this.f11502o = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089 A[LOOP:0: B:3:0x0010->B:40:0x0089, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c A[SYNTHETIC] */
    @Override // r4.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long G(r4.C1392h r16, long r17) {
        /*
            r15 = this;
            r1 = r15
            r0 = r16
            r2 = r17
            java.lang.String r4 = "sink"
            C3.l.f(r0, r4)
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto Laa
        L10:
            l4.x r6 = r1.f11506s
            monitor-enter(r6)
            l4.w r7 = r6.f11518k     // Catch: java.lang.Throwable -> L95
            r7.h()     // Catch: java.lang.Throwable -> L95
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L33
            int r7 = r6.f11520m     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            if (r7 == 0) goto L39
            boolean r7 = r1.f11502o     // Catch: java.lang.Throwable -> L33
            if (r7 != 0) goto L39
            java.io.IOException r7 = r6.f11521n     // Catch: java.lang.Throwable -> L33
            if (r7 != 0) goto L3a
            l4.C r7 = new l4.C     // Catch: java.lang.Throwable -> L33
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L33
            int r8 = r6.f11520m     // Catch: java.lang.Throwable -> L36
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L33
            B1.s.n(r8)     // Catch: java.lang.Throwable -> L33
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L33
            goto L3a
        L33:
            r0 = move-exception
            goto La2
        L36:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L36
            throw r0     // Catch: java.lang.Throwable -> L33
        L39:
            r7 = 0
        L3a:
            boolean r8 = r1.f11505r     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto L97
            r4.h r8 = r1.f11504q     // Catch: java.lang.Throwable -> L33
            long r9 = r8.f14154o     // Catch: java.lang.Throwable -> L33
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r12 = -1
            r14 = 0
            if (r11 <= 0) goto L76
            long r9 = java.lang.Math.min(r2, r9)     // Catch: java.lang.Throwable -> L33
            long r8 = r8.G(r0, r9)     // Catch: java.lang.Throwable -> L33
            long r10 = r6.f11510c     // Catch: java.lang.Throwable -> L33
            long r10 = r10 + r8
            r6.f11510c = r10     // Catch: java.lang.Throwable -> L33
            long r4 = r6.f11511d     // Catch: java.lang.Throwable -> L33
            long r10 = r10 - r4
            if (r7 != 0) goto L81
            l4.p r4 = r6.f11509b     // Catch: java.lang.Throwable -> L33
            l4.B r4 = r4.f11457E     // Catch: java.lang.Throwable -> L33
            int r4 = r4.a()     // Catch: java.lang.Throwable -> L33
            int r4 = r4 / 2
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L33
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 < 0) goto L81
            l4.p r4 = r6.f11509b     // Catch: java.lang.Throwable -> L33
            int r5 = r6.f11508a     // Catch: java.lang.Throwable -> L33
            r4.x(r10, r5)     // Catch: java.lang.Throwable -> L33
            long r4 = r6.f11510c     // Catch: java.lang.Throwable -> L33
            r6.f11511d = r4     // Catch: java.lang.Throwable -> L33
            goto L81
        L76:
            boolean r4 = r1.f11502o     // Catch: java.lang.Throwable -> L33
            if (r4 != 0) goto L80
            if (r7 != 0) goto L80
            r6.k()     // Catch: java.lang.Throwable -> L33
            r14 = 1
        L80:
            r8 = r12
        L81:
            l4.w r4 = r6.f11518k     // Catch: java.lang.Throwable -> L95
            r4.l()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r6)
            if (r14 == 0) goto L8c
            r4 = 0
            goto L10
        L8c:
            int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r0 == 0) goto L91
            return r8
        L91:
            if (r7 != 0) goto L94
            return r12
        L94:
            throw r7
        L95:
            r0 = move-exception
            goto La8
        L97:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L33
            java.lang.String r2 = "stream closed"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L33
            throw r0     // Catch: java.lang.Throwable -> L33
        L9f:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9f
            throw r0     // Catch: java.lang.Throwable -> L33
        La2:
            l4.w r2 = r6.f11518k     // Catch: java.lang.Throwable -> L95
            r2.l()     // Catch: java.lang.Throwable -> L95
            throw r0     // Catch: java.lang.Throwable -> L95
        La8:
            monitor-exit(r6)
            throw r0
        Laa:
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r0 = f1.AbstractC0703a.f(r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.v.G(r4.h, long):long");
    }

    @Override // r4.H
    public final J a() {
        return this.f11506s.f11518k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j5;
        x xVar = this.f11506s;
        synchronized (xVar) {
            this.f11505r = true;
            C1392h c1392h = this.f11504q;
            j5 = c1392h.f14154o;
            c1392h.b();
            xVar.notifyAll();
        }
        if (j5 > 0) {
            byte[] bArr = f4.b.f9556a;
            this.f11506s.f11509b.j(j5);
        }
        this.f11506s.a();
    }
}
