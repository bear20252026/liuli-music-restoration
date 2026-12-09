package F1;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* loaded from: classes.dex */
public abstract class F {
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, F1.m] */
    public static C0160n a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z4) {
        boolean isOffloadedPlaybackSupported;
        isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes);
        if (!isOffloadedPlaybackSupported) {
            return C0160n.f2448d;
        }
        ?? obj = new Object();
        obj.f2445a = true;
        obj.f2447c = z4;
        return obj.a();
    }
}
