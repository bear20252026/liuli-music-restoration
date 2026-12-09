package android.support.v4.media.session;

import B1.s;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(4);

    /* renamed from: n, reason: collision with root package name */
    public final int f8209n;

    /* renamed from: o, reason: collision with root package name */
    public final long f8210o;

    /* renamed from: p, reason: collision with root package name */
    public final long f8211p;

    /* renamed from: q, reason: collision with root package name */
    public final float f8212q;

    /* renamed from: r, reason: collision with root package name */
    public final long f8213r;

    /* renamed from: s, reason: collision with root package name */
    public final int f8214s;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f8215t;

    /* renamed from: u, reason: collision with root package name */
    public final long f8216u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f8217v;

    /* renamed from: w, reason: collision with root package name */
    public final long f8218w;

    /* renamed from: x, reason: collision with root package name */
    public final Bundle f8219x;

    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();

        /* renamed from: n, reason: collision with root package name */
        public final String f8220n;

        /* renamed from: o, reason: collision with root package name */
        public final CharSequence f8221o;

        /* renamed from: p, reason: collision with root package name */
        public final int f8222p;

        /* renamed from: q, reason: collision with root package name */
        public final Bundle f8223q;

        public CustomAction(Parcel parcel) {
            this.f8220n = parcel.readString();
            this.f8221o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f8222p = parcel.readInt();
            this.f8223q = parcel.readBundle(b.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f8221o) + ", mIcon=" + this.f8222p + ", mExtras=" + this.f8223q;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f8220n);
            TextUtils.writeToParcel(this.f8221o, parcel, i5);
            parcel.writeInt(this.f8222p);
            parcel.writeBundle(this.f8223q);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f8209n = parcel.readInt();
        this.f8210o = parcel.readLong();
        this.f8212q = parcel.readFloat();
        this.f8216u = parcel.readLong();
        this.f8211p = parcel.readLong();
        this.f8213r = parcel.readLong();
        this.f8215t = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f8217v = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f8218w = parcel.readLong();
        this.f8219x = parcel.readBundle(b.class.getClassLoader());
        this.f8214s = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f8209n);
        sb.append(", position=");
        sb.append(this.f8210o);
        sb.append(", buffered position=");
        sb.append(this.f8211p);
        sb.append(", speed=");
        sb.append(this.f8212q);
        sb.append(", updated=");
        sb.append(this.f8216u);
        sb.append(", actions=");
        sb.append(this.f8213r);
        sb.append(", error code=");
        sb.append(this.f8214s);
        sb.append(", error message=");
        sb.append(this.f8215t);
        sb.append(", custom actions=");
        sb.append(this.f8217v);
        sb.append(", active item id=");
        return s.f(this.f8218w, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f8209n);
        parcel.writeLong(this.f8210o);
        parcel.writeFloat(this.f8212q);
        parcel.writeLong(this.f8216u);
        parcel.writeLong(this.f8211p);
        parcel.writeLong(this.f8213r);
        TextUtils.writeToParcel(this.f8215t, parcel, i5);
        parcel.writeTypedList(this.f8217v);
        parcel.writeLong(this.f8218w);
        parcel.writeBundle(this.f8219x);
        parcel.writeInt(this.f8214s);
    }
}
