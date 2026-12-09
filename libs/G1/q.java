package G1;

import android.media.MediaDrm;

/* loaded from: classes.dex */
public abstract class q {
    public static boolean a(Throwable th) {
        return th instanceof MediaDrm.MediaDrmStateException;
    }

    public static int b(Throwable th) {
        return x1.y.r(x1.y.s(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
    }
}
