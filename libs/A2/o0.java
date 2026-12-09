package A2;

import android.media.session.PlaybackState;
import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class o0 {
    public static Bundle a(PlaybackState playbackState) {
        return playbackState.getExtras();
    }

    public static void b(PlaybackState.Builder builder, Bundle bundle) {
        builder.setExtras(bundle);
    }
}
