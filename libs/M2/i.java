package M2;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class i extends InputStream {

    /* renamed from: n, reason: collision with root package name */
    public final InputStream f5439n;

    /* renamed from: o, reason: collision with root package name */
    public int f5440o = 1073741824;

    public i(InputStream inputStream) {
        this.f5439n = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f5440o;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5439n.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        int read = this.f5439n.read();
        if (read == -1) {
            this.f5440o = 0;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final long skip(long j5) {
        return this.f5439n.skip(j5);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        int read = this.f5439n.read(bArr);
        if (read == -1) {
            this.f5440o = 0;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int read = this.f5439n.read(bArr, i5, i6);
        if (read == -1) {
            this.f5440o = 0;
        }
        return read;
    }
}
