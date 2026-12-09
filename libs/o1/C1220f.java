package o1;

import java.io.InputStream;

/* renamed from: o1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1220f extends C1216b {
    public C1220f(byte[] bArr) {
        super(bArr);
        this.f12990n.mark(Integer.MAX_VALUE);
    }

    public final void c(long j5) {
        int i5 = this.f12991o;
        if (i5 > j5) {
            this.f12991o = 0;
            this.f12990n.reset();
        } else {
            j5 -= i5;
        }
        b((int) j5);
    }

    public C1220f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f12990n.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
