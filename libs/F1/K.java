package F1;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class K {
    public static void a(AudioTrack audioTrack, E1.l lVar) {
        LogSessionId logSessionId;
        boolean equals;
        E1.k kVar = lVar.f1976b;
        kVar.getClass();
        LogSessionId logSessionId2 = kVar.f1974a;
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId2.equals(logSessionId);
        if (equals) {
            return;
        }
        audioTrack.setLogSessionId(logSessionId2);
    }
}
