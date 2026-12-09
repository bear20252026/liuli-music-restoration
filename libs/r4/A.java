package r4;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class A implements InterfaceC1393i {

    /* renamed from: n, reason: collision with root package name */
    public final F f14109n;

    /* renamed from: o, reason: collision with root package name */
    public final C1392h f14110o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14111p;

    /* JADX WARN: Type inference failed for: r2v1, types: [r4.h, java.lang.Object] */
    public A(F f5) {
        C3.l.f(f5, "sink");
        this.f14109n = f5;
        this.f14110o = new Object();
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i K(String str) {
        C3.l.f(str, "string");
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.X(str);
        b();
        return this;
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i M(long j5) {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.S(j5);
        b();
        return this;
    }

    @Override // r4.F
    public final J a() {
        return this.f14109n.a();
    }

    public final InterfaceC1393i b() {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        C1392h c1392h = this.f14110o;
        long c5 = c1392h.c();
        if (c5 > 0) {
            this.f14109n.e(c1392h, c5);
        }
        return this;
    }

    public final InterfaceC1393i c(byte[] bArr, int i5, int i6) {
        C3.l.f(bArr, "source");
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.H(bArr, i5, i6);
        b();
        return this;
    }

    @Override // r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        F f5 = this.f14109n;
        if (this.f14111p) {
            return;
        }
        try {
            C1392h c1392h = this.f14110o;
            long j5 = c1392h.f14154o;
            if (j5 > 0) {
                f5.e(c1392h, j5);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            f5.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f14111p = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i d(C1395k c1395k) {
        C3.l.f(c1395k, "byteString");
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.F(c1395k);
        b();
        return this;
    }

    @Override // r4.F
    public final void e(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "source");
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.e(c1392h, j5);
        b();
    }

    @Override // r4.InterfaceC1393i, r4.F, java.io.Flushable
    public final void flush() {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        C1392h c1392h = this.f14110o;
        long j5 = c1392h.f14154o;
        F f5 = this.f14109n;
        if (j5 > 0) {
            f5.e(c1392h, j5);
        }
        f5.flush();
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i h(long j5) {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.T(j5);
        b();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f14111p;
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i m(int i5) {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.V(i5);
        b();
        return this;
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i p(int i5) {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.U(i5);
        b();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f14109n + ')';
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i w(int i5) {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f14110o.Q(i5);
        b();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        C3.l.f(byteBuffer, "source");
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        int write = this.f14110o.write(byteBuffer);
        b();
        return write;
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i y(byte[] bArr) {
        if (!(!this.f14111p)) {
            throw new IllegalStateException("closed".toString());
        }
        C1392h c1392h = this.f14110o;
        c1392h.getClass();
        c1392h.H(bArr, 0, bArr.length);
        b();
        return this;
    }
}
