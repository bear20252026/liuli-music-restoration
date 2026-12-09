package x1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class a extends OutputStream {

    /* renamed from: n, reason: collision with root package name */
    public final FileOutputStream f16662n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16663o = false;

    public a(File file) {
        this.f16662n = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileOutputStream fileOutputStream = this.f16662n;
        if (this.f16663o) {
            return;
        }
        this.f16663o = true;
        flush();
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException e5) {
            c.y("AtomicFile", "Failed to sync file descriptor:", e5);
        }
        fileOutputStream.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f16662n.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i5) {
        this.f16662n.write(i5);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f16662n.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        this.f16662n.write(bArr, i5, i6);
    }
}
