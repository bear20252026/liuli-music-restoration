package F1;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* loaded from: classes.dex */
public abstract class G {
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, F1.m] */
    public static C0160n a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z4) {
        int playbackOffloadSupport;
        playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return C0160n.f2448d;
        }
        ?? obj = new Object();
        boolean z5 = x1.y.f16720a > 32 && playbackOffloadSupport == 2;
        obj.f2445a = true;
        obj.f2446b = z5;
        obj.f2447c = z4;
        return obj.a();
    }
}
