package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(3);

    /* renamed from: n, reason: collision with root package name */
    public int f8204n;

    /* renamed from: o, reason: collision with root package name */
    public int f8205o;

    /* renamed from: p, reason: collision with root package name */
    public int f8206p;

    /* renamed from: q, reason: collision with root package name */
    public int f8207q;

    /* renamed from: r, reason: collision with root package name */
    public int f8208r;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f8204n);
        parcel.writeInt(this.f8206p);
        parcel.writeInt(this.f8207q);
        parcel.writeInt(this.f8208r);
        parcel.writeInt(this.f8205o);
    }
}
