package d2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import u1.I;
import u1.K;

/* loaded from: classes.dex */
public final class c implements K {
    public static final Parcelable.Creator<c> CREATOR = new C0021j(23);

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f9172n;

    /* renamed from: o, reason: collision with root package name */
    public final String f9173o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9174p;

    public c(String str, String str2, byte[] bArr) {
        this.f9172n = bArr;
        this.f9173o = str;
        this.f9174p = str2;
    }

    @Override // u1.K
    public final void c(I i5) {
        String str = this.f9173o;
        if (str != null) {
            i5.f14978a = str;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f9172n, ((c) obj).f9172n);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9172n);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f9173o + "\", url=\"" + this.f9174p + "\", rawMetadata.length=\"" + this.f9172n.length + "\"";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeByteArray(this.f9172n);
        parcel.writeString(this.f9173o);
        parcel.writeString(this.f9174p);
    }

    public c(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        createByteArray.getClass();
        this.f9172n = createByteArray;
        this.f9173o = parcel.readString();
        this.f9174p = parcel.readString();
    }
}
