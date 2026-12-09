package android.support.v4.media;

import A2.C0021j;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0021j(17);

    /* renamed from: n, reason: collision with root package name */
    public final int f8197n;

    /* renamed from: o, reason: collision with root package name */
    public final float f8198o;

    public RatingCompat(float f5, int i5) {
        this.f8197n = i5;
        this.f8198o = f5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f8197n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f8197n);
        sb.append(" rating=");
        float f5 = this.f8198o;
        sb.append(f5 < 0.0f ? "unrated" : String.valueOf(f5));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f8197n);
        parcel.writeFloat(this.f8198o);
    }
}
