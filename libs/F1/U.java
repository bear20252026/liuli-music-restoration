package F1;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f2311a = new Handler(Looper.myLooper());

    /* renamed from: b, reason: collision with root package name */
    public final T f2312b = new T(this);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V f2313c;

    public U(V v4) {
        this.f2313c = v4;
    }

    public void a(AudioTrack audioTrack) {
        Handler handler = this.f2311a;
        Objects.requireNonNull(handler);
        audioTrack.registerStreamEventCallback(new S(handler, 0), this.f2312b);
    }

    public void b(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.f2312b);
        this.f2311a.removeCallbacksAndMessages(null);
    }
}
