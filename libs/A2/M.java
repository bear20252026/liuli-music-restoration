package A2;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Trace;
import android.view.contentcapture.ContentCaptureSession;

/* loaded from: classes.dex */
public abstract /* synthetic */ class M {
    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint b() {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint c(int i5, int i6, int i7) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i5, i6, i7);
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ MediaSession e(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession f(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* synthetic */ void h() {
    }

    public static /* bridge */ /* synthetic */ boolean v() {
        return Trace.isEnabled();
    }
}
