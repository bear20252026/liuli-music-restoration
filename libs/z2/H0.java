package z2;

import android.content.ComponentName;
import android.media.session.MediaSession;

/* loaded from: classes.dex */
public abstract class H0 {
    public static void a(A2.e0 e0Var, ComponentName componentName) {
        MediaSession mediaSession = e0Var.f215a.f188a;
        mediaSession.getClass();
        mediaSession.setMediaButtonBroadcastReceiver(componentName);
    }
}
