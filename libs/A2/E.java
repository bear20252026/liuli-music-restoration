package A2;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import java.lang.ref.WeakReference;
import java.util.List;
import m.C1000e;
import z2.C1873a0;

/* loaded from: classes.dex */
public final class E extends MediaController.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f148a;

    public E(C1873a0 c1873a0) {
        this.f148a = new WeakReference(c1873a0);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 == null || playbackInfo == null) {
            return;
        }
        c1873a0.a(new K(playbackInfo.getPlaybackType(), new C0013b(new C0012a(playbackInfo.getAudioAttributes())), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        e0.a(bundle);
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 != null) {
            c1873a0.c(bundle);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        S s5;
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 != null) {
            C1000e c1000e = S.f176p;
            if (mediaMetadata != null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                s5 = S.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                s5.f179o = mediaMetadata;
            } else {
                s5 = null;
            }
            c1873a0.d(s5);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 == null || c1873a0.f17976c != null) {
            return;
        }
        c1873a0.e(r0.a(playbackState));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 != null) {
            c1873a0.f(b0.a(list));
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 != null) {
            c1873a0.g(charSequence);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 != null) {
            c1873a0.f17978e.f18012b.R0();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionEvent(String str, Bundle bundle) {
        e0.a(bundle);
        C1873a0 c1873a0 = (C1873a0) this.f148a.get();
        if (c1873a0 != null) {
            c1873a0.h(str, bundle);
        }
    }
}
