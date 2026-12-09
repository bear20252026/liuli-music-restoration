package z0;

import android.view.Choreographer;
import java.util.List;

/* loaded from: classes.dex */
public final class U implements Choreographer.FrameCallback, Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V f17452n;

    public U(V v4) {
        this.f17452n = v4;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        this.f17452n.f17456q.removeCallbacks(this);
        V.W(this.f17452n);
        V v4 = this.f17452n;
        synchronized (v4.f17457r) {
            if (v4.f17462w) {
                v4.f17462w = false;
                List list = v4.f17459t;
                v4.f17459t = v4.f17460u;
                v4.f17460u = list;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((Choreographer.FrameCallback) list.get(i5)).doFrame(j5);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        V.W(this.f17452n);
        V v4 = this.f17452n;
        synchronized (v4.f17457r) {
            if (v4.f17459t.isEmpty()) {
                v4.f17455p.removeFrameCallback(this);
                v4.f17462w = false;
            }
        }
    }
}
