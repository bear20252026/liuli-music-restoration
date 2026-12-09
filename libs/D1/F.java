package D1;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;

/* loaded from: classes.dex */
public abstract class F {
    public static E1.l a(Context context, M m2, boolean z4, String str) {
        PlaybackSession createPlaybackSession;
        E1.j jVar;
        LogSessionId sessionId;
        LogSessionId logSessionId;
        MediaMetricsManager c5 = E1.i.c(context.getSystemService("media_metrics"));
        if (c5 == null) {
            jVar = null;
        } else {
            createPlaybackSession = c5.createPlaybackSession();
            jVar = new E1.j(context, createPlaybackSession);
        }
        if (jVar == null) {
            x1.c.x("ExoPlayerImpl", "MediaMetricsService unavailable.");
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            return new E1.l(logSessionId, str);
        }
        if (z4) {
            m2.getClass();
            E1.f fVar = m2.f1392q;
            fVar.getClass();
            fVar.f1927s.a(jVar);
        }
        sessionId = jVar.f1949c.getSessionId();
        return new E1.l(sessionId, str);
    }
}
