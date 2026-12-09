package x;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: x.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1704e implements Parcelable {
    public static final Parcelable.Creator<C1704e> CREATOR = new Object();

    /* renamed from: n, reason: collision with root package name */
    public final int f16588n;

    public C1704e(int i5) {
        this.f16588n = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1704e) && this.f16588n == ((C1704e) obj).f16588n;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16588n);
    }

    public final String toString() {
        return B1.s.j(new StringBuilder("DefaultLazyKey(index="), this.f16588n, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f16588n);
    }
}
