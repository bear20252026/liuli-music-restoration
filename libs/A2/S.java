package A2;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import m.C0993G;
import m.C1000e;

/* loaded from: classes.dex */
public final class S implements Parcelable {
    public static final Parcelable.Creator<S> CREATOR;

    /* renamed from: p, reason: collision with root package name */
    public static final C1000e f176p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f177q;

    /* renamed from: n, reason: collision with root package name */
    public final Bundle f178n;

    /* renamed from: o, reason: collision with root package name */
    public MediaMetadata f179o;

    /* JADX WARN: Type inference failed for: r0v0, types: [m.e, m.G] */
    static {
        ?? c0993g = new C0993G(0);
        f176p = c0993g;
        B1.s.p(1, c0993g, "android.media.metadata.TITLE", 1, "android.media.metadata.ARTIST");
        B1.s.p(0, c0993g, "android.media.metadata.DURATION", 1, "android.media.metadata.ALBUM");
        B1.s.p(1, c0993g, "android.media.metadata.AUTHOR", 1, "android.media.metadata.WRITER");
        B1.s.p(1, c0993g, "android.media.metadata.COMPOSER", 1, "android.media.metadata.COMPILATION");
        B1.s.p(1, c0993g, "android.media.metadata.DATE", 0, "android.media.metadata.YEAR");
        B1.s.p(1, c0993g, "android.media.metadata.GENRE", 0, "android.media.metadata.TRACK_NUMBER");
        B1.s.p(0, c0993g, "android.media.metadata.NUM_TRACKS", 0, "android.media.metadata.DISC_NUMBER");
        B1.s.p(1, c0993g, "android.media.metadata.ALBUM_ARTIST", 2, "android.media.metadata.ART");
        B1.s.p(1, c0993g, "android.media.metadata.ART_URI", 2, "android.media.metadata.ALBUM_ART");
        B1.s.p(1, c0993g, "android.media.metadata.ALBUM_ART_URI", 3, "android.media.metadata.USER_RATING");
        B1.s.p(3, c0993g, "android.media.metadata.RATING", 1, "android.media.metadata.DISPLAY_TITLE");
        B1.s.p(1, c0993g, "android.media.metadata.DISPLAY_SUBTITLE", 1, "android.media.metadata.DISPLAY_DESCRIPTION");
        B1.s.p(2, c0993g, "android.media.metadata.DISPLAY_ICON", 1, "android.media.metadata.DISPLAY_ICON_URI");
        B1.s.p(1, c0993g, "android.media.metadata.MEDIA_ID", 0, "android.media.metadata.BT_FOLDER_TYPE");
        B1.s.p(1, c0993g, "android.media.metadata.MEDIA_URI", 0, "android.media.metadata.ADVERTISEMENT");
        c0993g.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f177q = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        CREATOR = new C0021j(2);
    }

    public S(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f178n = bundle2;
        e0.a(bundle2);
    }

    public final long a(String str) {
        return this.f178n.getLong(str, 0L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeBundle(this.f178n);
    }

    public S(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(e0.class.getClassLoader());
        readBundle.getClass();
        this.f178n = readBundle;
    }
}
