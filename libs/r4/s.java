package r4;

import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class s implements H {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1394j f14179n;

    /* renamed from: o, reason: collision with root package name */
    public final Inflater f14180o;

    /* renamed from: p, reason: collision with root package name */
    public int f14181p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14182q;

    public s(B b5, Inflater inflater) {
        this.f14179n = b5;
        this.f14180o = inflater;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a A[SYNTHETIC] */
    @Override // r4.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long G(r4.C1392h r11, long r12) {
        /*
            r10 = this;
            java.lang.String r0 = "sink"
            C3.l.f(r11, r0)
        L5:
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 < 0) goto Lbd
            boolean r3 = r10.f14182q
            r4 = 1
            r3 = r3 ^ r4
            if (r3 == 0) goto Lb1
            r4.j r3 = r10.f14179n
            java.util.zip.Inflater r5 = r10.f14180o
            if (r2 != 0) goto L1a
        L17:
            r8 = r0
            goto L86
        L1a:
            r4.C r2 = r11.C(r4)     // Catch: java.util.zip.DataFormatException -> L74
            int r4 = r2.f14117c     // Catch: java.util.zip.DataFormatException -> L74
            int r4 = 8192 - r4
            long r6 = (long) r4     // Catch: java.util.zip.DataFormatException -> L74
            long r6 = java.lang.Math.min(r12, r6)     // Catch: java.util.zip.DataFormatException -> L74
            int r4 = (int) r6     // Catch: java.util.zip.DataFormatException -> L74
            boolean r6 = r5.needsInput()     // Catch: java.util.zip.DataFormatException -> L74
            if (r6 != 0) goto L2f
            goto L4b
        L2f:
            boolean r6 = r3.v()     // Catch: java.util.zip.DataFormatException -> L74
            if (r6 == 0) goto L36
            goto L4b
        L36:
            r4.h r6 = r3.u()     // Catch: java.util.zip.DataFormatException -> L74
            r4.C r6 = r6.f14153n     // Catch: java.util.zip.DataFormatException -> L74
            C3.l.c(r6)     // Catch: java.util.zip.DataFormatException -> L74
            int r7 = r6.f14117c     // Catch: java.util.zip.DataFormatException -> L74
            int r8 = r6.f14116b     // Catch: java.util.zip.DataFormatException -> L74
            int r7 = r7 - r8
            r10.f14181p = r7     // Catch: java.util.zip.DataFormatException -> L74
            byte[] r6 = r6.f14115a     // Catch: java.util.zip.DataFormatException -> L74
            r5.setInput(r6, r8, r7)     // Catch: java.util.zip.DataFormatException -> L74
        L4b:
            byte[] r6 = r2.f14115a     // Catch: java.util.zip.DataFormatException -> L74
            int r7 = r2.f14117c     // Catch: java.util.zip.DataFormatException -> L74
            int r4 = r5.inflate(r6, r7, r4)     // Catch: java.util.zip.DataFormatException -> L74
            int r6 = r10.f14181p     // Catch: java.util.zip.DataFormatException -> L74
            if (r6 != 0) goto L58
            goto L66
        L58:
            int r7 = r5.getRemaining()     // Catch: java.util.zip.DataFormatException -> L74
            int r6 = r6 - r7
            int r7 = r10.f14181p     // Catch: java.util.zip.DataFormatException -> L74
            int r7 = r7 - r6
            r10.f14181p = r7     // Catch: java.util.zip.DataFormatException -> L74
            long r6 = (long) r6     // Catch: java.util.zip.DataFormatException -> L74
            r3.l(r6)     // Catch: java.util.zip.DataFormatException -> L74
        L66:
            if (r4 <= 0) goto L76
            int r6 = r2.f14117c     // Catch: java.util.zip.DataFormatException -> L74
            int r6 = r6 + r4
            r2.f14117c = r6     // Catch: java.util.zip.DataFormatException -> L74
            long r6 = r11.f14154o     // Catch: java.util.zip.DataFormatException -> L74
            long r8 = (long) r4     // Catch: java.util.zip.DataFormatException -> L74
            long r6 = r6 + r8
            r11.f14154o = r6     // Catch: java.util.zip.DataFormatException -> L74
            goto L86
        L74:
            r11 = move-exception
            goto Lab
        L76:
            int r4 = r2.f14116b     // Catch: java.util.zip.DataFormatException -> L74
            int r6 = r2.f14117c     // Catch: java.util.zip.DataFormatException -> L74
            if (r4 != r6) goto L17
            r4.C r4 = r2.a()     // Catch: java.util.zip.DataFormatException -> L74
            r11.f14153n = r4     // Catch: java.util.zip.DataFormatException -> L74
            r4.D.a(r2)     // Catch: java.util.zip.DataFormatException -> L74
            goto L17
        L86:
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8b
            return r8
        L8b:
            boolean r0 = r5.finished()
            if (r0 != 0) goto La8
            boolean r0 = r5.needsDictionary()
            if (r0 == 0) goto L98
            goto La8
        L98:
            boolean r0 = r3.v()
            if (r0 != 0) goto La0
            goto L5
        La0:
            java.io.EOFException r11 = new java.io.EOFException
            java.lang.String r12 = "source exhausted prematurely"
            r11.<init>(r12)
            throw r11
        La8:
            r11 = -1
            return r11
        Lab:
            java.io.IOException r12 = new java.io.IOException
            r12.<init>(r11)
            throw r12
        Lb1:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "closed"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        Lbd:
            java.lang.String r11 = "byteCount < 0: "
            java.lang.String r11 = f1.AbstractC0703a.f(r12, r11)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.s.G(r4.h, long):long");
    }

    @Override // r4.H
    public final J a() {
        return this.f14179n.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f14182q) {
            return;
        }
        this.f14180o.end();
        this.f14182q = true;
        this.f14179n.close();
    }
}
