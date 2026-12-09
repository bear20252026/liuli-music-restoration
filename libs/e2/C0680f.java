package e2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import x1.y;

/* renamed from: e2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0680f extends AbstractC0683i {
    public static final Parcelable.Creator<C0680f> CREATOR = new C0021j(29);

    /* renamed from: o, reason: collision with root package name */
    public final String f9264o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9265p;

    /* renamed from: q, reason: collision with root package name */
    public final String f9266q;

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f9267r;

    public C0680f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f9264o = str;
        this.f9265p = str2;
        this.f9266q = str3;
        this.f9267r = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0680f.class != obj.getClass()) {
            return false;
        }
        C0680f c0680f = (C0680f) obj;
        return y.a(this.f9264o, c0680f.f9264o) && y.a(this.f9265p, c0680f.f9265p) && y.a(this.f9266q, c0680f.f9266q) && Arrays.equals(this.f9267r, c0680f.f9267r);
    }

    public final int hashCode() {
        String str = this.f9264o;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9265p;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9266q;
        return Arrays.hashCode(this.f9267r) + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": mimeType=" + this.f9264o + ", filename=" + this.f9265p + ", description=" + this.f9266q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9264o);
        parcel.writeString(this.f9265p);
        parcel.writeString(this.f9266q);
        parcel.writeByteArray(this.f9267r);
    }

    public C0680f(Parcel parcel) {
        super("GEOB");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9264o = readString;
        this.f9265p = parcel.readString();
        this.f9266q = parcel.readString();
        this.f9267r = parcel.createByteArray();
    }
}
