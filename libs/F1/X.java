package F1;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class X {
    public static void a(A a5, Object obj) {
        C0158l c0158l;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        V v4 = (V) a5;
        if (audioDeviceInfo == null) {
            c0158l = null;
        } else {
            v4.getClass();
            c0158l = new C0158l(audioDeviceInfo);
        }
        v4.f2346c0 = c0158l;
        C0157k c0157k = v4.f2377y;
        if (c0157k != null) {
            c0157k.b(audioDeviceInfo);
        }
        AudioTrack audioTrack = v4.f2375w;
        if (audioTrack != null) {
            J.a(audioTrack, v4.f2346c0);
        }
    }
}
