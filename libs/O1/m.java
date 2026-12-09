package O1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;

/* loaded from: classes.dex */
public final class m extends HandlerThread implements Handler.Callback {

    /* renamed from: n, reason: collision with root package name */
    public x1.g f6269n;

    /* renamed from: o, reason: collision with root package name */
    public Handler f6270o;

    /* renamed from: p, reason: collision with root package name */
    public Error f6271p;

    /* renamed from: q, reason: collision with root package name */
    public RuntimeException f6272q;

    /* renamed from: r, reason: collision with root package name */
    public n f6273r;

    public final void a(int i5) {
        EGLSurface eglCreatePbufferSurface;
        this.f6269n.getClass();
        x1.g gVar = this.f6269n;
        gVar.getClass();
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        x1.c.e("eglGetDisplay failed", eglGetDisplay != null);
        int[] iArr = new int[2];
        x1.c.e("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1));
        gVar.f16678p = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, x1.g.f16675t, 0, eGLConfigArr, 0, 1, iArr2, 0);
        boolean z4 = eglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
        int i6 = x1.y.f16720a;
        x1.c.e(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z4);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(gVar.f16678p, eGLConfig, EGL14.EGL_NO_CONTEXT, i5 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        x1.c.e("eglCreateContext failed", eglCreateContext != null);
        gVar.f16679q = eglCreateContext;
        EGLDisplay eGLDisplay = gVar.f16678p;
        if (i5 == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i5 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            x1.c.e("eglCreatePbufferSurface failed", eglCreatePbufferSurface != null);
        }
        x1.c.e("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
        gVar.f16680r = eglCreatePbufferSurface;
        int[] iArr3 = gVar.f16677o;
        GLES20.glGenTextures(1, iArr3, 0);
        StringBuilder sb = new StringBuilder();
        boolean z5 = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z5) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x" + Integer.toHexString(glGetError);
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            z5 = true;
        }
        if (z5) {
            throw new Exception(sb.toString());
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        gVar.f16681s = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(gVar);
        SurfaceTexture surfaceTexture2 = this.f6269n.f16681s;
        surfaceTexture2.getClass();
        this.f6273r = new n(this, surfaceTexture2, i5 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f6269n.getClass();
        x1.g gVar = this.f6269n;
        gVar.f16676n.removeCallbacks(gVar);
        try {
            SurfaceTexture surfaceTexture = gVar.f16681s;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, gVar.f16677o, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = gVar.f16678p;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = gVar.f16678p;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = gVar.f16680r;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(gVar.f16678p, gVar.f16680r);
            }
            EGLContext eGLContext = gVar.f16679q;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(gVar.f16678p, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = gVar.f16678p;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(gVar.f16678p);
            }
            gVar.f16678p = null;
            gVar.f16679q = null;
            gVar.f16680r = null;
            gVar.f16681s = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i5 = message.what;
        try {
            if (i5 != 1) {
                if (i5 != 2) {
                    return true;
                }
                try {
                    b();
                } finally {
                    try {
                        return true;
                    } finally {
                    }
                }
                return true;
            }
            try {
                a(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Error e5) {
                x1.c.o("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                this.f6271p = e5;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e6) {
                x1.c.o("PlaceholderSurface", "Failed to initialize placeholder surface", e6);
                this.f6272q = e6;
                synchronized (this) {
                    notify();
                }
            } catch (x1.h e7) {
                x1.c.o("PlaceholderSurface", "Failed to initialize placeholder surface", e7);
                this.f6272q = new IllegalStateException(e7);
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }
}
