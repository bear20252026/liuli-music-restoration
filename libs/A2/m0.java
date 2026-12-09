package A2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class m0 implements Parcelable {
    public static final Parcelable.Creator<m0> CREATOR = new C0021j(6);

    /* renamed from: n, reason: collision with root package name */
    public int f254n;

    /* renamed from: o, reason: collision with root package name */
    public int f255o;

    /* renamed from: p, reason: collision with root package name */
    public int f256p;

    /* renamed from: q, reason: collision with root package name */
    public int f257q;

    /* renamed from: r, reason: collision with root package name */
    public int f258r;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f254n);
        parcel.writeInt(this.f256p);
        parcel.writeInt(this.f257q);
        parcel.writeInt(this.f258r);
        parcel.writeInt(this.f255o);
    }
}
