package B1;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import x1.y;

/* loaded from: classes.dex */
public final class r extends BufferedOutputStream {

    /* renamed from: n, reason: collision with root package name */
    public boolean f416n;

    public final void b(OutputStream outputStream) {
        x1.c.i(this.f416n);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f416n = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f416n = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th == null) {
            return;
        }
        int i5 = y.f16720a;
        throw th;
    }
}
