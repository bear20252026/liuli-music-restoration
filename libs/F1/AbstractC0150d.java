package F1;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import c3.AbstractC0582K;
import c3.C0579H;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import u1.C1518e;

/* renamed from: F1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0150d {
    public static C0152f a(AudioManager audioManager, C1518e c1518e) {
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        directProfilesForAttributes = audioManager.getDirectProfilesForAttributes((AudioAttributes) c1518e.b().f15096a);
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(e4.l.p(12)));
        for (int i5 = 0; i5 < directProfilesForAttributes.size(); i5++) {
            AudioProfile a5 = E1.i.a(directProfilesForAttributes.get(i5));
            encapsulationType = a5.getEncapsulationType();
            if (encapsulationType != 1) {
                format = a5.getFormat();
                if (!x1.y.B(format)) {
                    if (!C0152f.f2425e.containsKey(Integer.valueOf(format))) {
                    }
                }
                if (hashMap.containsKey(Integer.valueOf(format))) {
                    Set set = (Set) hashMap.get(Integer.valueOf(format));
                    set.getClass();
                    channelMasks2 = a5.getChannelMasks();
                    set.addAll(e4.l.p(channelMasks2));
                } else {
                    Integer valueOf = Integer.valueOf(format);
                    channelMasks = a5.getChannelMasks();
                    hashMap.put(valueOf, new HashSet(e4.l.p(channelMasks)));
                }
            }
        }
        C0579H j5 = AbstractC0582K.j();
        for (Map.Entry entry : hashMap.entrySet()) {
            j5.a(new C0151e(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new C0152f(j5.h());
    }

    public static C0158l b(AudioManager audioManager, C1518e c1518e) {
        List audioDevicesForAttributes;
        try {
            audioManager.getClass();
            audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((AudioAttributes) c1518e.b().f15096a);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new C0158l((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
