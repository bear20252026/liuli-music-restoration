package r4;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface F extends Closeable, Flushable {
    J a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void e(C1392h c1392h, long j5);

    void flush();
}
