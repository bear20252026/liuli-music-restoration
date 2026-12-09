package O1;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

/* loaded from: classes.dex */
public final class n extends Surface {

    /* renamed from: q, reason: collision with root package name */
    public static int f6274q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f6275r;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6276n;

    /* renamed from: o, reason: collision with root package name */
    public final m f6277o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6278p;

    public n(m mVar, SurfaceTexture surfaceTexture, boolean z4) {
        super(surfaceTexture);
        this.f6277o = mVar;
        this.f6276n = z4;
    }

    public static synchronized boolean a(Context context) {
        boolean z4;
        String eglQueryString;
        int i5;
        synchronized (n.class) {
            try {
                if (!f6275r) {
                    int i6 = x1.y.f16720a;
                    if (i6 >= 24 && ((i6 >= 26 || (!"samsung".equals(x1.y.f16722c) && !"XT1650".equals(x1.y.f16723d))) && ((i6 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content")))) {
                        String eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                        i5 = eglQueryString2 != null && eglQueryString2.contains("EGL_KHR_surfaceless_context") ? 1 : 2;
                        f6274q = i5;
                        f6275r = true;
                    }
                    i5 = 0;
                    f6274q = i5;
                    f6275r = true;
                }
                z4 = f6274q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [android.os.HandlerThread, O1.m, java.lang.Thread, android.os.Handler$Callback, java.lang.Object] */
    public static n d(Context context, boolean z4) {
        boolean z5 = false;
        x1.c.i(!z4 || a(context));
        ?? handlerThread = new HandlerThread("ExoPlayer:PlaceholderSurface");
        int i5 = z4 ? f6274q : 0;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), handlerThread);
        handlerThread.f6270o = handler;
        handlerThread.f6269n = new x1.g(handler);
        synchronized (handlerThread) {
            handlerThread.f6270o.obtainMessage(1, i5, 0).sendToTarget();
            while (handlerThread.f6273r == null && handlerThread.f6272q == null && handlerThread.f6271p == null) {
                try {
                    handlerThread.wait();
                } catch (InterruptedException unused) {
                    z5 = true;
                }
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = handlerThread.f6272q;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = handlerThread.f6271p;
        if (error != null) {
            throw error;
        }
        n nVar = handlerThread.f6273r;
        nVar.getClass();
        return nVar;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f6277o) {
            try {
                if (!this.f6278p) {
                    m mVar = this.f6277o;
                    mVar.f6270o.getClass();
                    mVar.f6270o.sendEmptyMessage(2);
                    this.f6278p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
