package A2;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.List;

/* loaded from: classes.dex */
public final class U extends MediaSession.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f180a;

    public U(V v4) {
        this.f180a = v4;
    }

    public static void b(X x4) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        String c5 = x4.c();
        if (TextUtils.isEmpty(c5)) {
            c5 = "android.media.session.MediaController";
        }
        x4.g(new k0(-1, -1, c5));
    }

    public final X a() {
        X x4;
        synchronized (this.f180a.f181a) {
            x4 = (X) this.f180a.f184d.get();
        }
        if (x4 == null || this.f180a != x4.b()) {
            return null;
        }
        return x4;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        J2.d dVar;
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    d0 d0Var = a5.f190c;
                    InterfaceC0017f a6 = d0Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a6 == null ? null : a6.asBinder());
                    synchronized (d0Var.f209n) {
                        dVar = d0Var.f212q;
                    }
                    if (dVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(dVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (bundle != null) {
                    this.f180a.b((Q) android.support.v4.media.session.b.j(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), Q.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (bundle != null) {
                    this.f180a.c((Q) android.support.v4.media.session.b.j(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), Q.CREATOR), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (bundle != null) {
                    this.f180a.q((Q) android.support.v4.media.session.b.j(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), Q.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                List list = a5.f195h;
                if (list != null && bundle != null) {
                    int i5 = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    b0 b0Var = (i5 < 0 || i5 >= list.size()) ? null : (b0) list.get(i5);
                    if (b0Var != null) {
                        this.f180a.q(b0Var.f204n);
                    }
                }
            } else {
                this.f180a.d(str, bundle, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        try {
            boolean equals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
            V v4 = this.f180a;
            if (equals) {
                if (bundle != null) {
                    Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                    Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                    e0.a(bundle2);
                    v4.l(uri, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                v4.m();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                if (bundle != null) {
                    String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                    Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                    e0.a(bundle3);
                    v4.n(string, bundle3);
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                if (bundle != null) {
                    String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                    Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                    e0.a(bundle4);
                    v4.o(string2, bundle4);
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                if (bundle != null) {
                    Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                    Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                    e0.a(bundle5);
                    v4.p(uri2, bundle5);
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                if (bundle != null) {
                    bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                    v4.getClass();
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                if (bundle != null) {
                    v4.w(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                if (bundle != null) {
                    v4.x(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                if (bundle != null) {
                    s0 s0Var = (s0) android.support.v4.media.session.b.j(bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), s0.CREATOR);
                    e0.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                    v4.v(s0Var);
                }
            } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                v4.e(str, bundle);
            } else if (bundle != null) {
                v4.t(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
        }
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.f();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        X a5 = a();
        if (a5 == null) {
            return false;
        }
        b(a5);
        boolean g5 = this.f180a.g(intent);
        a5.g(null);
        return g5 || super.onMediaButtonEvent(intent);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.h();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.i();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        this.f180a.j(str, bundle);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        this.f180a.k(str, bundle);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        this.f180a.l(uri, bundle);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.m();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        this.f180a.n(str, bundle);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        this.f180a.o(str, bundle);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        e0.a(bundle);
        b(a5);
        this.f180a.p(uri, bundle);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.r();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j5) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.s(j5);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f5) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.t(f5);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.u(s0.a(rating));
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.y();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.z();
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j5) {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.A(j5);
        a5.g(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        X a5 = a();
        if (a5 == null) {
            return;
        }
        b(a5);
        this.f180a.B();
        a5.g(null);
    }
}
