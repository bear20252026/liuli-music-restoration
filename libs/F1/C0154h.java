package F1;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* renamed from: F1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0154h extends AudioDeviceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0157k f2428a;

    public C0154h(C0157k c0157k) {
        this.f2428a = c0157k;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0157k c0157k = this.f2428a;
        c0157k.a(C0152f.c(c0157k.f2434a, c0157k.f2442i, c0157k.f2441h));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0157k c0157k = this.f2428a;
        C0158l c0158l = c0157k.f2441h;
        int i5 = x1.y.f16720a;
        int length = audioDeviceInfoArr.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            if (x1.y.a(audioDeviceInfoArr[i6], c0158l)) {
                c0157k.f2441h = null;
                break;
            }
            i6++;
        }
        c0157k.a(C0152f.c(c0157k.f2434a, c0157k.f2442i, c0157k.f2441h));
    }
}
