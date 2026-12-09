package A1;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class m extends InputStream {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0007h f67n;

    /* renamed from: o, reason: collision with root package name */
    public final o f68o;

    /* renamed from: q, reason: collision with root package name */
    public boolean f70q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f71r = false;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f69p = new byte[1];

    public m(H h5, o oVar) {
        this.f67n = h5;
        this.f68o = oVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f71r) {
            return;
        }
        this.f67n.close();
        this.f71r = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f69p;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        x1.c.i(!this.f71r);
        boolean z4 = this.f70q;
        InterfaceC0007h interfaceC0007h = this.f67n;
        if (!z4) {
            interfaceC0007h.g(this.f68o);
            this.f70q = true;
        }
        int n5 = interfaceC0007h.n(bArr, i5, i6);
        if (n5 == -1) {
            return -1;
        }
        return n5;
    }
}
