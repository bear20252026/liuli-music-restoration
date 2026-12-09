package A1;

import D1.C0125j;
import android.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import u1.q0;

/* renamed from: A1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0008i implements b3.i {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f58n;

    public /* synthetic */ C0008i(int i5) {
        this.f58n = i5;
    }

    @Override // b3.i
    public final Object get() {
        switch (this.f58n) {
            case 0:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof g3.x) {
                    return (g3.x) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new g3.B((ScheduledExecutorService) newSingleThreadExecutor) : new g3.y(newSingleThreadExecutor);
            case 1:
                return new C0125j();
            case 2:
                byte[] bArr = new byte[12];
                E1.h.f1938i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object invoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    invoke.getClass();
                    return (q0) invoke;
                } catch (Exception e5) {
                    throw new IllegalStateException(e5);
                }
            default:
                throw new IllegalStateException();
        }
    }
}
