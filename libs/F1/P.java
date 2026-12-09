package F1;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final AudioTrack f2303a;

    /* renamed from: b, reason: collision with root package name */
    public final C0157k f2304b;

    /* renamed from: c, reason: collision with root package name */
    public O f2305c = new AudioRouting.OnRoutingChangedListener() { // from class: F1.O
        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public final void onRoutingChanged(AudioRouting audioRouting) {
            P.this.b(audioRouting);
        }
    };

    /* JADX WARN: Type inference failed for: r3v1, types: [F1.O] */
    public P(AudioTrack audioTrack, C0157k c0157k) {
        this.f2303a = audioTrack;
        this.f2304b = c0157k;
        audioTrack.addOnRoutingChangedListener(this.f2305c, new Handler(Looper.myLooper()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AudioRouting audioRouting) {
        if (this.f2305c == null || audioRouting.getRoutedDevice() == null) {
            return;
        }
        this.f2304b.b(audioRouting.getRoutedDevice());
    }

    public void c() {
        O o5 = this.f2305c;
        o5.getClass();
        this.f2303a.removeOnRoutingChangedListener(o5);
        this.f2305c = null;
    }
}
