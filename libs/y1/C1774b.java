package y1;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import u1.K;

/* renamed from: y1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1774b implements K {
    public static final Parcelable.Creator<C1774b> CREATOR = new C0685k(22);

    /* renamed from: n, reason: collision with root package name */
    public final float f17221n;

    /* renamed from: o, reason: collision with root package name */
    public final float f17222o;

    public C1774b(float f5, float f6) {
        x1.c.c("Invalid latitude or longitude", f5 >= -90.0f && f5 <= 90.0f && f6 >= -180.0f && f6 <= 180.0f);
        this.f17221n = f5;
        this.f17222o = f6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1774b.class != obj.getClass()) {
            return false;
        }
        C1774b c1774b = (C1774b) obj;
        return this.f17221n == c1774b.f17221n && this.f17222o == c1774b.f17222o;
    }

    public final int hashCode() {
        return Float.valueOf(this.f17222o).hashCode() + ((Float.valueOf(this.f17221n).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f17221n + ", longitude=" + this.f17222o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeFloat(this.f17221n);
        parcel.writeFloat(this.f17222o);
    }

    public C1774b(Parcel parcel) {
        this.f17221n = parcel.readFloat();
        this.f17222o = parcel.readFloat();
    }
}
