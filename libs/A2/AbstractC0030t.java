package A2;

import android.media.session.MediaSessionManager;
import android.text.PrecomputedText;

/* renamed from: A2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0030t {
    public static /* synthetic */ void m(int i5, int i6, String str) {
        new MediaSessionManager.RemoteUserInfo(str, i5, i6);
    }

    public static /* bridge */ /* synthetic */ boolean t(Object obj) {
        return obj instanceof PrecomputedText;
    }
}
