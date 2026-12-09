package I1;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface k {
    void a();

    void b(int i5, int i6, int i7, long j5);

    void e(Bundle bundle);

    void f(int i5, C1.c cVar, long j5, int i6);

    void flush();

    int g(MediaCodec.BufferInfo bufferInfo);

    void i(long j5, int i5);

    void j(int i5, boolean z4);

    void l(int i5);

    MediaFormat o();

    void p(O1.k kVar, Handler handler);

    ByteBuffer q(int i5);

    void r(Surface surface);

    ByteBuffer s(int i5);

    int u();

    default boolean v(s sVar) {
        return false;
    }
}
