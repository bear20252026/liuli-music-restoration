package r4;

import f1.AbstractC0703a;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class B implements InterfaceC1394j {

    /* renamed from: n, reason: collision with root package name */
    public final H f14112n;

    /* renamed from: o, reason: collision with root package name */
    public final C1392h f14113o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14114p;

    /* JADX WARN: Type inference failed for: r2v1, types: [r4.h, java.lang.Object] */
    public B(H h5) {
        C3.l.f(h5, "source");
        this.f14112n = h5;
        this.f14113o = new Object();
    }

    @Override // r4.InterfaceC1394j
    public final long D() {
        J(8L);
        return this.f14113o.D();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [r4.h, java.lang.Object] */
    @Override // r4.InterfaceC1394j
    public final String E(long j5) {
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "limit < 0: ").toString());
        }
        long j6 = j5 == Long.MAX_VALUE ? Long.MAX_VALUE : j5 + 1;
        long b5 = b((byte) 10, 0L, j6);
        C1392h c1392h = this.f14113o;
        if (b5 != -1) {
            return s4.a.a(c1392h, b5);
        }
        if (j6 < Long.MAX_VALUE && n(j6) && c1392h.g(j6 - 1) == 13 && n(1 + j6) && c1392h.g(j6) == 10) {
            return s4.a.a(c1392h, j6);
        }
        ?? obj = new Object();
        c1392h.f(obj, 0L, Math.min(32, c1392h.f14154o));
        throw new EOFException("\\n not found: limit=" + Math.min(c1392h.f14154o, j5) + " content=" + obj.k(obj.f14154o).e() + (char) 8230);
    }

    @Override // r4.H
    public final long G(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        if (!(!this.f14114p)) {
            throw new IllegalStateException("closed".toString());
        }
        C1392h c1392h2 = this.f14113o;
        if (c1392h2.f14154o == 0 && this.f14112n.G(c1392h2, 8192L) == -1) {
            return -1L;
        }
        return c1392h2.G(c1392h, Math.min(j5, c1392h2.f14154o));
    }

    @Override // r4.InterfaceC1394j
    public final void J(long j5) {
        if (!n(j5)) {
            throw new EOFException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
    
        return -1;
     */
    @Override // r4.InterfaceC1394j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int L(r4.x r8) {
        /*
            r7 = this;
            java.lang.String r0 = "options"
            C3.l.f(r8, r0)
            boolean r0 = r7.f14114p
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L36
        Lb:
            r4.h r0 = r7.f14113o
            int r2 = s4.a.b(r0, r8, r1)
            r3 = -2
            r4 = -1
            if (r2 == r3) goto L26
            if (r2 == r4) goto L24
            r4.k[] r8 = r8.f14188n
            r8 = r8[r2]
            int r8 = r8.d()
            long r3 = (long) r8
            r0.l(r3)
            goto L35
        L24:
            r2 = r4
            goto L35
        L26:
            r4.H r2 = r7.f14112n
            r5 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2.G(r0, r5)
            r5 = -1
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto L24
        L35:
            return r2
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.B.L(r4.x):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        android.support.v4.media.session.b.h(16);
        r1 = java.lang.Integer.toString(r2, 16);
        C3.l.e(r1, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r1));
     */
    @Override // r4.InterfaceC1394j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long N() {
        /*
            r6 = this;
            r0 = 1
            r6.J(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r6.n(r2)
            r4.h r3 = r6.f14113o
            if (r2 == 0) goto L4e
            long r4 = (long) r0
            byte r2 = r3.g(r4)
            r4 = 48
            if (r2 < r4) goto L1e
            r4 = 57
            if (r2 <= r4) goto L2f
        L1e:
            r4 = 97
            if (r2 < r4) goto L26
            r4 = 102(0x66, float:1.43E-43)
            if (r2 <= r4) goto L2f
        L26:
            r4 = 65
            if (r2 < r4) goto L31
            r4 = 70
            if (r2 <= r4) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L4e
        L34:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r1 = 16
            android.support.v4.media.session.b.h(r1)
            java.lang.String r1 = java.lang.Integer.toString(r2, r1)
            java.lang.String r2 = "toString(...)"
            C3.l.e(r1, r2)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L4e:
            long r0 = r3.N()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.B.N():long");
    }

    @Override // r4.InterfaceC1394j
    public final long O(A a5) {
        C1392h c1392h;
        long j5 = 0;
        while (true) {
            H h5 = this.f14112n;
            c1392h = this.f14113o;
            if (h5.G(c1392h, 8192L) == -1) {
                break;
            }
            long c5 = c1392h.c();
            if (c5 > 0) {
                j5 += c5;
                a5.e(c1392h, c5);
            }
        }
        long j6 = c1392h.f14154o;
        if (j6 <= 0) {
            return j5;
        }
        long j7 = j5 + j6;
        a5.e(c1392h, j6);
        return j7;
    }

    @Override // r4.InterfaceC1394j
    public final String P(Charset charset) {
        C1392h c1392h = this.f14113o;
        c1392h.I(this.f14112n);
        return c1392h.A(c1392h.f14154o, charset);
    }

    @Override // r4.InterfaceC1394j
    public final InputStream R() {
        return new C1391g(this, 1);
    }

    @Override // r4.H
    public final J a() {
        return this.f14112n.a();
    }

    public final long b(byte b5, long j5, long j6) {
        if (!(!this.f14114p)) {
            throw new IllegalStateException("closed".toString());
        }
        long j7 = 0;
        if (0 > j6) {
            throw new IllegalArgumentException(AbstractC0703a.f(j6, "fromIndex=0 toIndex=").toString());
        }
        while (j7 < j6) {
            long i5 = this.f14113o.i(b5, j7, j6);
            if (i5 != -1) {
                return i5;
            }
            C1392h c1392h = this.f14113o;
            long j8 = c1392h.f14154o;
            if (j8 >= j6 || this.f14112n.G(c1392h, 8192L) == -1) {
                return -1L;
            }
            j7 = Math.max(j7, j8);
        }
        return -1L;
    }

    public final short c() {
        J(2L);
        return this.f14113o.z();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f14114p) {
            return;
        }
        this.f14114p = true;
        this.f14112n.close();
        this.f14113o.b();
    }

    public final String f(long j5) {
        J(j5);
        C1392h c1392h = this.f14113o;
        c1392h.getClass();
        return c1392h.A(j5, K3.a.f4666a);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f14114p;
    }

    @Override // r4.InterfaceC1394j
    public final C1395k k(long j5) {
        J(j5);
        return this.f14113o.k(j5);
    }

    @Override // r4.InterfaceC1394j
    public final void l(long j5) {
        if (!(!this.f14114p)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j5 > 0) {
            C1392h c1392h = this.f14113o;
            if (c1392h.f14154o == 0 && this.f14112n.G(c1392h, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j5, c1392h.f14154o);
            c1392h.l(min);
            j5 -= min;
        }
    }

    @Override // r4.InterfaceC1394j
    public final boolean n(long j5) {
        C1392h c1392h;
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        if (!(!this.f14114p)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            c1392h = this.f14113o;
            if (c1392h.f14154o >= j5) {
                return true;
            }
        } while (this.f14112n.G(c1392h, 8192L) != -1);
        return false;
    }

    @Override // r4.InterfaceC1394j
    public final String r() {
        return E(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C3.l.f(byteBuffer, "sink");
        C1392h c1392h = this.f14113o;
        if (c1392h.f14154o == 0 && this.f14112n.G(c1392h, 8192L) == -1) {
            return -1;
        }
        return c1392h.read(byteBuffer);
    }

    @Override // r4.InterfaceC1394j
    public final byte readByte() {
        J(1L);
        return this.f14113o.readByte();
    }

    @Override // r4.InterfaceC1394j
    public final int readInt() {
        J(4L);
        return this.f14113o.readInt();
    }

    @Override // r4.InterfaceC1394j
    public final short readShort() {
        J(2L);
        return this.f14113o.readShort();
    }

    @Override // r4.InterfaceC1394j
    public final byte[] s() {
        C1392h c1392h = this.f14113o;
        c1392h.I(this.f14112n);
        return c1392h.x(c1392h.f14154o);
    }

    @Override // r4.InterfaceC1394j
    public final int t() {
        J(4L);
        return this.f14113o.t();
    }

    public final String toString() {
        return "buffer(" + this.f14112n + ')';
    }

    @Override // r4.InterfaceC1394j
    public final C1392h u() {
        return this.f14113o;
    }

    @Override // r4.InterfaceC1394j
    public final boolean v() {
        if (!(!this.f14114p)) {
            throw new IllegalStateException("closed".toString());
        }
        C1392h c1392h = this.f14113o;
        return c1392h.v() && this.f14112n.G(c1392h, 8192L) == -1;
    }
}
