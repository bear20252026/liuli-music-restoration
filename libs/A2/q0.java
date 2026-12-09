package A2;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class q0 implements Parcelable {
    public static final Parcelable.Creator<q0> CREATOR = new C0021j(8);

    /* renamed from: n, reason: collision with root package name */
    public final String f284n;

    /* renamed from: o, reason: collision with root package name */
    public final CharSequence f285o;

    /* renamed from: p, reason: collision with root package name */
    public final int f286p;

    /* renamed from: q, reason: collision with root package name */
    public final Bundle f287q;

    /* renamed from: r, reason: collision with root package name */
    public PlaybackState.CustomAction f288r;

    public q0(String str, CharSequence charSequence, int i5, Bundle bundle) {
        this.f284n = str;
        this.f285o = charSequence;
        this.f286p = i5;
        this.f287q = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Action:mName='" + ((Object) this.f285o) + ", mIcon=" + this.f286p + ", mExtras=" + this.f287q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f284n);
        TextUtils.writeToParcel(this.f285o, parcel, i5);
        parcel.writeInt(this.f286p);
        parcel.writeBundle(this.f287q);
    }

    public q0(Parcel parcel) {
        String readString = parcel.readString();
        readString.getClass();
        this.f284n = readString;
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        charSequence.getClass();
        this.f285o = charSequence;
        this.f286p = parcel.readInt();
        this.f287q = parcel.readBundle(e0.class.getClassLoader());
    }
}
