package e2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import x1.y;

/* renamed from: e2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0679e extends AbstractC0683i {
    public static final Parcelable.Creator<C0679e> CREATOR = new C0021j(28);

    /* renamed from: o, reason: collision with root package name */
    public final String f9261o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9262p;

    /* renamed from: q, reason: collision with root package name */
    public final String f9263q;

    public C0679e(String str, String str2, String str3) {
        super("COMM");
        this.f9261o = str;
        this.f9262p = str2;
        this.f9263q = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0679e.class != obj.getClass()) {
            return false;
        }
        C0679e c0679e = (C0679e) obj;
        return y.a(this.f9262p, c0679e.f9262p) && y.a(this.f9261o, c0679e.f9261o) && y.a(this.f9263q, c0679e.f9263q);
    }

    public final int hashCode() {
        String str = this.f9261o;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9262p;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9263q;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": language=" + this.f9261o + ", description=" + this.f9262p + ", text=" + this.f9263q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9273n);
        parcel.writeString(this.f9261o);
        parcel.writeString(this.f9263q);
    }

    public C0679e(Parcel parcel) {
        super("COMM");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9261o = readString;
        this.f9262p = parcel.readString();
        this.f9263q = parcel.readString();
    }
}
