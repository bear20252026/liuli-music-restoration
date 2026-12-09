package A2;

import android.media.MediaDescription;
import android.media.session.MediaSession;

/* loaded from: classes.dex */
public abstract class a0 {
    public static MediaSession.QueueItem a(MediaDescription mediaDescription, long j5) {
        return new MediaSession.QueueItem(mediaDescription, j5);
    }

    public static MediaDescription b(MediaSession.QueueItem queueItem) {
        return queueItem.getDescription();
    }

    public static long c(MediaSession.QueueItem queueItem) {
        return queueItem.getQueueId();
    }
}
