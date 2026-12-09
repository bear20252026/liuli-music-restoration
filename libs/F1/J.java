package F1;

import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class J {
    public static void a(AudioTrack audioTrack, C0158l c0158l) {
        audioTrack.setPreferredDevice(c0158l == null ? null : c0158l.f2444a);
    }
}
