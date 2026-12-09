package B1;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface p {
    static long a(p pVar) {
        byte[] bArr = (byte[]) ((q) pVar).f415b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
