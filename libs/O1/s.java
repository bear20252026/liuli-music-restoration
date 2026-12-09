package O1;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;

/* loaded from: classes.dex */
public final class s implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: r, reason: collision with root package name */
    public static final s f6295r = new s();

    /* renamed from: n, reason: collision with root package name */
    public volatile long f6296n = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public final Handler f6297o;

    /* renamed from: p, reason: collision with root package name */
    public Choreographer f6298p;

    /* renamed from: q, reason: collision with root package name */
    public int f6299q;

    public s() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i5 = x1.y.f16720a;
        Handler handler = new Handler(looper, this);
        this.f6297o = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        this.f6296n = j5;
        Choreographer choreographer = this.f6298p;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i5 = message.what;
        if (i5 == 1) {
            try {
                this.f6298p = Choreographer.getInstance();
            } catch (RuntimeException e5) {
                x1.c.y("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e5);
            }
            return true;
        }
        if (i5 == 2) {
            Choreographer choreographer = this.f6298p;
            if (choreographer != null) {
                int i6 = this.f6299q + 1;
                this.f6299q = i6;
                if (i6 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        }
        if (i5 != 3) {
            return false;
        }
        Choreographer choreographer2 = this.f6298p;
        if (choreographer2 != null) {
            int i7 = this.f6299q - 1;
            this.f6299q = i7;
            if (i7 == 0) {
                choreographer2.removeFrameCallback(this);
                this.f6296n = -9223372036854775807L;
            }
        }
        return true;
    }
}
