package x1;

import android.net.Uri;
import u1.J;

/* loaded from: classes.dex */
public interface b {
    default g3.w b(J j5) {
        byte[] bArr = j5.f15056k;
        if (bArr != null) {
            return g(bArr);
        }
        Uri uri = j5.f15058m;
        if (uri != null) {
            return p(uri);
        }
        return null;
    }

    g3.w g(byte[] bArr);

    g3.w p(Uri uri);
}
