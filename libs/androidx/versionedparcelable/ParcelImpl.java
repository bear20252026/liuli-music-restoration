package androidx.versionedparcelable;

import A2.C0021j;
import J2.c;
import J2.d;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0021j(11);

    /* renamed from: n, reason: collision with root package name */
    public final d f8605n;

    public ParcelImpl(d dVar) {
        this.f8605n = dVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new c(parcel).l(this.f8605n);
    }

    public ParcelImpl(Parcel parcel) {
        this.f8605n = new c(parcel).h();
    }
}
