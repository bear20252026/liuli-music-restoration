package android.support.v4.media;

import A2.C0021j;
import B1.s;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import m.C0993G;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* renamed from: n, reason: collision with root package name */
    public final Bundle f8196n;

    /* JADX WARN: Type inference failed for: r0v0, types: [m.e, m.G] */
    static {
        ?? c0993g = new C0993G(0);
        s.p(1, c0993g, "android.media.metadata.TITLE", 1, "android.media.metadata.ARTIST");
        s.p(0, c0993g, "android.media.metadata.DURATION", 1, "android.media.metadata.ALBUM");
        s.p(1, c0993g, "android.media.metadata.AUTHOR", 1, "android.media.metadata.WRITER");
        s.p(1, c0993g, "android.media.metadata.COMPOSER", 1, "android.media.metadata.COMPILATION");
        s.p(1, c0993g, "android.media.metadata.DATE", 0, "android.media.metadata.YEAR");
        s.p(1, c0993g, "android.media.metadata.GENRE", 0, "android.media.metadata.TRACK_NUMBER");
        s.p(0, c0993g, "android.media.metadata.NUM_TRACKS", 0, "android.media.metadata.DISC_NUMBER");
        s.p(1, c0993g, "android.media.metadata.ALBUM_ARTIST", 2, "android.media.metadata.ART");
        s.p(1, c0993g, "android.media.metadata.ART_URI", 2, "android.media.metadata.ALBUM_ART");
        s.p(1, c0993g, "android.media.metadata.ALBUM_ART_URI", 3, "android.media.metadata.USER_RATING");
        s.p(3, c0993g, "android.media.metadata.RATING", 1, "android.media.metadata.DISPLAY_TITLE");
        s.p(1, c0993g, "android.media.metadata.DISPLAY_SUBTITLE", 1, "android.media.metadata.DISPLAY_DESCRIPTION");
        s.p(2, c0993g, "android.media.metadata.DISPLAY_ICON", 1, "android.media.metadata.DISPLAY_ICON_URI");
        s.p(1, c0993g, "android.media.metadata.MEDIA_ID", 0, "android.media.metadata.BT_FOLDER_TYPE");
        s.p(1, c0993g, "android.media.metadata.MEDIA_URI", 0, "android.media.metadata.ADVERTISEMENT");
        c0993g.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new C0021j(16);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.f8196n = parcel.readBundle(android.support.v4.media.session.b.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeBundle(this.f8196n);
    }
}
