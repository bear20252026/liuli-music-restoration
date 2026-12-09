package F1;

import A2.C0032v;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* loaded from: classes.dex */
public final class T extends AudioTrack$StreamEventCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U f2310a;

    public T(U u4) {
        this.f2310a = u4;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i5) {
        V v4;
        C0032v c0032v;
        D1.N n5;
        if (audioTrack.equals(this.f2310a.f2313c.f2375w) && (c0032v = (v4 = this.f2310a.f2313c).f2371s) != null && v4.f2339Y && (n5 = ((Y) c0032v.f311n).f3202T) != null) {
            n5.a();
        }
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (audioTrack.equals(this.f2310a.f2313c.f2375w)) {
            this.f2310a.f2313c.f2338X = true;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        V v4;
        C0032v c0032v;
        D1.N n5;
        if (audioTrack.equals(this.f2310a.f2313c.f2375w) && (c0032v = (v4 = this.f2310a.f2313c).f2371s) != null && v4.f2339Y && (n5 = ((Y) c0032v.f311n).f3202T) != null) {
            n5.a();
        }
    }
}
