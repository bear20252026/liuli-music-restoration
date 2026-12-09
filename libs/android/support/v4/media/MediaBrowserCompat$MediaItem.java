package android.support.v4.media;

import A2.C0021j;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C0021j(14);

    /* renamed from: n, reason: collision with root package name */
    public final int f8185n;

    /* renamed from: o, reason: collision with root package name */
    public final MediaDescriptionCompat f8186o;

    public MediaBrowserCompat$MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i5) {
        if (!TextUtils.isEmpty(mediaDescriptionCompat.f8187n)) {
            this.f8185n = i5;
            this.f8186o = mediaDescriptionCompat;
            return;
        }
        throw new IllegalArgumentException("description must have a non-empty media id");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f8185n + ", mDescription=" + this.f8186o + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f8185n);
        this.f8186o.writeToParcel(parcel, i5);
    }

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f8185n = parcel.readInt();
        this.f8186o = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }
}
