package O1;

import android.view.Surface;

/* loaded from: classes.dex */
public abstract class q {
    public static void a(Surface surface, float f5) {
        try {
            surface.setFrameRate(f5, f5 == 0.0f ? 0 : 1);
        } catch (IllegalStateException e5) {
            x1.c.o("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e5);
        }
    }
}
