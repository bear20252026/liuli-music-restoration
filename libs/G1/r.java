package G1;

import android.media.MediaDrmResetException;

/* loaded from: classes.dex */
public abstract class r {
    public static boolean a(Throwable th) {
        return th instanceof MediaDrmResetException;
    }
}
