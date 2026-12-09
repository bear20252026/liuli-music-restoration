package A2;

import android.media.session.MediaController;
import android.os.Bundle;

/* loaded from: classes.dex */
public class L extends m4.d {

    /* renamed from: m, reason: collision with root package name */
    public final MediaController.TransportControls f166m;

    public L(MediaController.TransportControls transportControls) {
        this.f166m = transportControls;
    }

    public final void T(String str, Bundle bundle) {
        if (str != null && ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")))) {
            throw new IllegalArgumentException(B1.s.i("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
        }
        this.f166m.sendCustomAction(str, bundle);
    }

    public void U(float f5) {
        if (f5 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        Bundle bundle = new Bundle();
        bundle.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f5);
        T("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle);
    }
}
