package F1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import c3.AbstractC0576E;
import c3.AbstractC0586O;
import c3.AbstractC0614r;

/* renamed from: F1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0148b {
    /* JADX WARN: Type inference failed for: r0v0, types: [c3.E, c3.N] */
    private static AbstractC0586O a() {
        ?? abstractC0576E = new AbstractC0576E(4);
        Integer[] numArr = {8, 7};
        AbstractC0614r.d(2, numArr);
        abstractC0576E.g(abstractC0576E.f8795b + 2);
        System.arraycopy(numArr, 0, abstractC0576E.f8794a, abstractC0576E.f8795b, 2);
        abstractC0576E.f8795b += 2;
        int i5 = x1.y.f16720a;
        if (i5 >= 31) {
            Integer[] numArr2 = {26, 27};
            AbstractC0614r.d(2, numArr2);
            abstractC0576E.g(abstractC0576E.f8795b + 2);
            System.arraycopy(numArr2, 0, abstractC0576E.f8794a, abstractC0576E.f8795b, 2);
            abstractC0576E.f8795b += 2;
        }
        if (i5 >= 33) {
            abstractC0576E.a(30);
        }
        return abstractC0576E.i();
    }

    public static boolean b(AudioManager audioManager, C0158l c0158l) {
        AudioDeviceInfo[] audioDeviceInfoArr;
        if (c0158l == null) {
            audioManager.getClass();
            audioDeviceInfoArr = audioManager.getDevices(2);
        } else {
            audioDeviceInfoArr = new AudioDeviceInfo[]{c0158l.f2444a};
        }
        AbstractC0586O a5 = a();
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            if (a5.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return true;
            }
        }
        return false;
    }
}
