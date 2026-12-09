package f2;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import u1.K;

/* renamed from: f2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0709d implements K {
    public static final Parcelable.Creator<C0709d> CREATOR = new C0685k(8);

    /* renamed from: n, reason: collision with root package name */
    public final float f9545n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9546o;

    public C0709d(float f5, int i5) {
        this.f9545n = f5;
        this.f9546o = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0709d.class != obj.getClass()) {
            return false;
        }
        C0709d c0709d = (C0709d) obj;
        return this.f9545n == c0709d.f9545n && this.f9546o == c0709d.f9546o;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f9545n).hashCode() + 527) * 31) + this.f9546o;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f9545n + ", svcTemporalLayerCount=" + this.f9546o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeFloat(this.f9545n);
        parcel.writeInt(this.f9546o);
    }

    public C0709d(Parcel parcel) {
        this.f9545n = parcel.readFloat();
        this.f9546o = parcel.readInt();
    }
}
