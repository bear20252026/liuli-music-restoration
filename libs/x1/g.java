package x1;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* loaded from: classes.dex */
public final class g implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f16675t = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: n, reason: collision with root package name */
    public final Handler f16676n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f16677o = new int[1];

    /* renamed from: p, reason: collision with root package name */
    public EGLDisplay f16678p;

    /* renamed from: q, reason: collision with root package name */
    public EGLContext f16679q;

    /* renamed from: r, reason: collision with root package name */
    public EGLSurface f16680r;

    /* renamed from: s, reason: collision with root package name */
    public SurfaceTexture f16681s;

    public g(Handler handler) {
        this.f16676n = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f16676n.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f16681s;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
