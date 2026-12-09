package D1;

import B2.C0042f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* renamed from: D1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0116a extends BroadcastReceiver implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final J f1492n;

    /* renamed from: o, reason: collision with root package name */
    public final Handler f1493o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0042f f1494p;

    public RunnableC0116a(C0042f c0042f, Handler handler, J j5) {
        this.f1494p = c0042f;
        this.f1493o = handler;
        this.f1492n = j5;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f1493o.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1494p.f581o) {
            this.f1492n.f1342a.u1(-1, 3, false);
        }
    }
}
