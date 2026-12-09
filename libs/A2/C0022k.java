package A2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: A2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022k implements Parcelable {
    public static final Parcelable.Creator<C0022k> CREATOR = new C0021j(0);

    /* renamed from: n, reason: collision with root package name */
    public final int f237n;

    /* renamed from: o, reason: collision with root package name */
    public final Q f238o;

    public C0022k(Parcel parcel) {
        this.f237n = parcel.readInt();
        this.f238o = Q.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f237n + ", mDescription=" + this.f238o + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f237n);
        this.f238o.writeToParcel(parcel, i5);
    }
}
