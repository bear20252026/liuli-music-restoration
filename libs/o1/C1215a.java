package o1;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: o1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1215a extends MediaDataSource {

    /* renamed from: n, reason: collision with root package name */
    public long f12988n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1220f f12989o;

    public C1215a(C1220f c1220f) {
        this.f12989o = c1220f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j5, byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        if (j5 < 0) {
            return -1;
        }
        try {
            long j6 = this.f12988n;
            C1220f c1220f = this.f12989o;
            if (j6 != j5) {
                if (j6 >= 0 && j5 >= j6 + c1220f.f12990n.available()) {
                    return -1;
                }
                c1220f.c(j5);
                this.f12988n = j5;
            }
            if (i6 > c1220f.f12990n.available()) {
                i6 = c1220f.f12990n.available();
            }
            int read = c1220f.read(bArr, i5, i6);
            if (read >= 0) {
                this.f12988n += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f12988n = -1L;
        return -1;
    }
}
