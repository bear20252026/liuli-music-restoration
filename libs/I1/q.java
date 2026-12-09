package I1;

import android.media.MediaFormat;
import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class q {
    public static void a(i iVar, E1.l lVar) {
        LogSessionId logSessionId;
        boolean equals;
        String stringId;
        E1.k kVar = lVar.f1976b;
        kVar.getClass();
        LogSessionId logSessionId2 = kVar.f1974a;
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId2.equals(logSessionId);
        if (equals) {
            return;
        }
        MediaFormat mediaFormat = iVar.f3149b;
        stringId = logSessionId2.getStringId();
        mediaFormat.setString("log-session-id", stringId);
    }
}
