package D1;

import android.media.AudioManager;
import android.os.Handler;

/* renamed from: D1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0118c implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f1511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0119d f1512b;

    public C0118c(C0119d c0119d, Handler handler) {
        this.f1512b = c0119d;
        this.f1511a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i5) {
        this.f1511a.post(new RunnableC0117b(i5, 0, this));
    }
}
