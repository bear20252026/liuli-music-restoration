package z0;

import N.C0361k0;
import N3.AbstractC0413s;
import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1291E;
import p3.C1303k;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class V extends AbstractC0413s {

    /* renamed from: p, reason: collision with root package name */
    public final Choreographer f17455p;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f17456q;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17461v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17462w;

    /* renamed from: y, reason: collision with root package name */
    public final C0361k0 f17464y;

    /* renamed from: z, reason: collision with root package name */
    public static final o3.o f17454z = AbstractC1291E.u(C1799L.f17406v);

    /* renamed from: A, reason: collision with root package name */
    public static final F3.b f17453A = new F3.b(2);

    /* renamed from: r, reason: collision with root package name */
    public final Object f17457r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public final C1303k f17458s = new C1303k();

    /* renamed from: t, reason: collision with root package name */
    public List f17459t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public List f17460u = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public final U f17463x = new U(this);

    public V(Choreographer choreographer, Handler handler) {
        this.f17455p = choreographer;
        this.f17456q = handler;
        this.f17464y = new C0361k0(choreographer, this);
    }

    public static final void W(V v4) {
        Runnable runnable;
        boolean z4;
        do {
            synchronized (v4.f17457r) {
                C1303k c1303k = v4.f17458s;
                runnable = (Runnable) (c1303k.isEmpty() ? null : c1303k.p());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (v4.f17457r) {
                    C1303k c1303k2 = v4.f17458s;
                    runnable = (Runnable) (c1303k2.isEmpty() ? null : c1303k2.p());
                }
            }
            synchronized (v4.f17457r) {
                if (v4.f17458s.isEmpty()) {
                    z4 = false;
                    v4.f17461v = false;
                } else {
                    z4 = true;
                }
            }
        } while (z4);
    }

    @Override // N3.AbstractC0413s
    public final void S(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        synchronized (this.f17457r) {
            this.f17458s.g(runnable);
            if (!this.f17461v) {
                this.f17461v = true;
                this.f17456q.post(this.f17463x);
                if (!this.f17462w) {
                    this.f17462w = true;
                    this.f17455p.postFrameCallback(this.f17463x);
                }
            }
        }
    }
}
