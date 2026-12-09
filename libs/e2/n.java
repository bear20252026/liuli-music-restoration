package e2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import x1.y;

/* loaded from: classes.dex */
public final class n extends AbstractC0683i {
    public static final Parcelable.Creator<n> CREATOR = new C0685k(2);

    /* renamed from: o, reason: collision with root package name */
    public final String f9284o;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f9285p;

    public n(String str, byte[] bArr) {
        super("PRIV");
        this.f9284o = str;
        this.f9285p = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return y.a(this.f9284o, nVar.f9284o) && Arrays.equals(this.f9285p, nVar.f9285p);
    }

    public final int hashCode() {
        String str = this.f9284o;
        return Arrays.hashCode(this.f9285p) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": owner=" + this.f9284o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9284o);
        parcel.writeByteArray(this.f9285p);
    }

    public n(Parcel parcel) {
        super("PRIV");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9284o = readString;
        this.f9285p = parcel.createByteArray();
    }
}
